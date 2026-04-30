package lk.ijse.cmjd112.FoodOrder.service;

import lk.ijse.cmjd112.FoodOrder.dto.request.PaymentRequestDto;
import lk.ijse.cmjd112.FoodOrder.dto.response.PaymentResponseDto;

public interface PaymentService {
    PaymentResponseDto processPayment(PaymentRequestDto request);
    PaymentResponseDto getPaymentByOrder(String orderId);
}
