package com.svs.wheel_assist.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentOrderResponseDTO {

    private String razorpayOrderId;
    private String razorpayKeyId;
    private Long amountInPaise;
    private String currency;
    private Long invoiceId;
}
