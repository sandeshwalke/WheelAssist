package com.svs.wheel_assist.controller;

import com.svs.wheel_assist.client.PaymentServiceClient;
import com.svs.wheel_assist.dto.request.PaymentVerifyDTO;
import com.svs.wheel_assist.dto.response.InvoiceResponseDTO;
import com.svs.wheel_assist.dto.response.PaymentOrderResponseDTO;
import com.svs.wheel_assist.dto.response.PaymentResponseDTO;
import com.svs.wheel_assist.service.InvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Gateway controller for payment operations.
 *
 * The browser never calls Payment-Service directly — it calls these endpoints
 * on WheelAssist-Service (port 8080, JWT-protected).  WheelAssist validates
 * ownership and injects the authoritative amount from its own DB, then
 * forwards to Payment-Service with the internal API key.
 */
@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final InvoiceService invoiceService;
    private final PaymentServiceClient paymentServiceClient;


    @PostMapping("/create-order/{invoiceId}")
    public ResponseEntity<PaymentOrderResponseDTO> createOrder(@PathVariable Long invoiceId) {
        InvoiceResponseDTO invoice = invoiceService.getInvoiceById(invoiceId);

        if (Boolean.TRUE.equals(invoice.getPaid())) {
            return ResponseEntity.badRequest().build();
        }

        PaymentOrderResponseDTO orderResponse =
                paymentServiceClient.createOrder(invoiceId, invoice.getTotalCost());

        return ResponseEntity.ok(orderResponse);
    }


    @PostMapping("/verify")
    public ResponseEntity<PaymentResponseDTO> verifyPayment(@RequestBody PaymentVerifyDTO dto) {
        if (dto.getAmount() == null) {
            InvoiceResponseDTO invoice = invoiceService.getInvoiceById(dto.getInvoiceId());
            dto.setAmount(invoice.getTotalCost());
        }

        PaymentResponseDTO verifyResponse = paymentServiceClient.verifyPayment(dto);
        return ResponseEntity.ok(verifyResponse);
    }
}
