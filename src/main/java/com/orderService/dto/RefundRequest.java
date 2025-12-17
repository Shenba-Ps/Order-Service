package com.orderService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RefundRequest {
    private String referenceId;
    private String paymentId;   // PaymentIntent ID
    private Long amount;
}
