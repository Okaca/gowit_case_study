package com.example.mockapi;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.example.mockapi.controller.OrderController;
import com.example.mockapi.dto.UpdateOrderStatus;
import com.example.mockapi.model.OrderStatus;

import tools.jackson.databind.ObjectMapper;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

  @Autowired
  private MockMvc mockMvc;

  // ---------- POST SUCCESS CASE ----------
  @Test
  void createOrder_success() throws Exception {
    String requestBody = """
        {
          "userId": 1001,
          "addressId": 3001,
          "productDetails": {
            "productId": 555,
            "quantity": 2
          }
        }
        """;

    mockMvc.perform(post("/orders")
        .contentType(MediaType.APPLICATION_JSON)
        .content(requestBody))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.orderId").exists())
        .andExpect(jsonPath("$.status").value("CREATED"))
        .andExpect(jsonPath("$.quantity").value(2));
  }

  // ---------- POST VALIDATION ERRORS ----------
  // ---------- MISSING USER ID ----------
  @Test
  void createOrder_missingUserId_shouldReturn400() throws Exception {
    String requestBody = """
        {
          "addressId": 3001,
          "productDetails": {
            "productId": 555,
            "quantity": 2
          }
        }
        """;

    mockMvc.perform(post("/orders")
        .contentType(MediaType.APPLICATION_JSON)
        .content(requestBody))
        .andExpect(status().isBadRequest());
  }

  // ---------- INVALID QUANTITY ----------
  @Test
  void createOrder_quantityZero_shouldReturn400() throws Exception {
    String requestBody = """
        {
          "userId": 1001,
          "addressId": 3001,
          "productDetails": {
            "productId": 555,
            "quantity": 0
          }
        }
        """;

    mockMvc.perform(post("/orders")
        .contentType(MediaType.APPLICATION_JSON)
        .content(requestBody))
        .andExpect(status().isBadRequest());
  }

  // ---------- BUSINESS RULE ----------
  // ---------- INVALID PRODUCT ID ----------
  @Test
  void createOrder_productNotFound_shouldReturn404() throws Exception {
    String requestBody = """
        {
          "userId": 1001,
          "addressId": 3001,
          "productDetails": {
            "productId": 999,
            "quantity": 1
          }
        }
        """;

    mockMvc.perform(post("/orders")
        .contentType(MediaType.APPLICATION_JSON)
        .content(requestBody))
        .andExpect(status().isNotFound())
        .andExpect(jsonPath("$.message").value("Product not found"));
  }

  // ---------- GET SUCCESS CASE ----------
  @Test
  void getOrder_success() throws Exception {
    mockMvc.perform(get("/orders/MOCK-ORDER-001"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.order.id").value("MOCK-ORDER-001"))
        .andExpect(jsonPath("$.order.status").value("CREATED"))
        .andExpect(jsonPath("$.item.productId").value(555))
        .andExpect(jsonPath("$.item.quantity").value(2))
        .andExpect(jsonPath("$.shipping.addressId").value(3001));
  }

  // ---------- GET VALIDATION ERRORS ----------
  // ---------- INVALID ORDER ID ----------
  @Test
  void getOrder_invalidOrderId_shouldReturn400() throws Exception {
    mockMvc.perform(get("/orders/123"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.message").value("Invalid orderId"));
  }

  // ---------- NOT FOUND ORDER ID ----------
  void getOrder_notFound_shouldReturn404() throws Exception {
    mockMvc.perform(get("/orders/MOCK-ORDER-999"))
        .andExpect(status().isNotFound())
        .andExpect(jsonPath("$.message").value("Order not found"));
  }

  // ---------- PUT SUCCESS CASE ----------
  @Test
  void updateOrder_success() throws Exception {
    String json = """
        {
            "userId": 1001,
            "addressId": 3001,
            "productDetails": {
                "productId": 555,
                "quantity": 5
            }
        }
        """;

    mockMvc.perform(put("/orders/MOCK-ORDER-001")
        .contentType(MediaType.APPLICATION_JSON)
        .content(json))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.orderId").value("MOCK-ORDER-001"))
        .andExpect(jsonPath("$.status").value("UPDATED"))
        .andExpect(jsonPath("$.quantity").value(5));
  }

  // ---------- GET VALIDATION ERRORS ----------
  // ---------- INVALID ORDER ID ----------
  @Test
  void updateOrder_invalidOrderId_shouldReturn400() throws Exception {
    String json = """
        {
            "userId": 1001,
            "addressId": 3001,
            "productDetails": {
                "productId": 555,
                "quantity": 5
            }
        }
        """;

    mockMvc.perform(put("/orders/123")
        .contentType(MediaType.APPLICATION_JSON)
        .content(json))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.message").value("Invalid orderId"));
  }

  // ---------- NOT FOUND ORDER ID ----------
  @Test
  void updateOrder_notFound_shouldReturn404() throws Exception {
    String json = """
        {
            "userId": 1001,
            "addressId": 3001,
            "productDetails": {
                "productId": 555,
                "quantity": 5
            }
        }
        """;

    mockMvc.perform(put("/orders/MOCK-ORDER-999")
        .contentType(MediaType.APPLICATION_JSON)
        .content(json))
        .andExpect(status().isNotFound())
        .andExpect(jsonPath("$.message").value("Order not found"));
  }

  // ---------- INVALID QUANTITY ----------
  @Test
  void updateOrder_invalidData_shouldReturn400() throws Exception {
    String json = """
        {
            "userId": 1001,
            "addressId": 3001,
            "productDetails": {
                "productId": 555,
                "quantity": 0
            }
        }
        """;

    mockMvc.perform(put("/orders/MOCK-ORDER-001")
        .contentType(MediaType.APPLICATION_JSON)
        .content(json))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.message").value("Invalid order data"));
  }

  // ---------- PATCH SUCCESS CASE ----------

  private final ObjectMapper objectMapper = new ObjectMapper();

  @Test
  void testPatchOrderStatusSuccess() throws Exception {
    UpdateOrderStatus request = new UpdateOrderStatus();
    request.setOrderId("MOCK-ORDER-001");
    request.setStatus(OrderStatus.SHIPPED);

    mockMvc.perform(patch("/orders/status")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.orderId").value("MOCK-ORDER-001"))
        .andExpect(jsonPath("$.status").value("SHIPPED"));
  }

  // ---------- PATCH VALIDATION ERRORS ----------
  // ---------- MISSING ORDER ----------
  @Test
  void testPatchOrderStatusMissingOrderId() throws Exception {
    UpdateOrderStatus request = new UpdateOrderStatus();
    request.setStatus(OrderStatus.DELIVERED);

    mockMvc.perform(patch("/orders/status")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.errors.orderId").exists());
  }

  // ---------- INVALID STATUS ----------
  @Test
  void testPatchOrderStatusInvalidStatus() throws Exception {
    // You can simulate invalid status by sending null or incorrect enum via JSON
    // string
    String invalidJson = """
        {
            "orderId": "MOCK-ORDER-001",
            "status": "INVALID_STATUS"
        }
        """;

    mockMvc.perform(patch("/orders/status")
        .contentType(MediaType.APPLICATION_JSON)
        .content(invalidJson))
        .andExpect(status().isBadRequest());
  }

}