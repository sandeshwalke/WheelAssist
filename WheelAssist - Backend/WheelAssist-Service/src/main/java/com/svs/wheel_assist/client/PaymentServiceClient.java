package com.svs.wheel_assist.client;

import com.svs.wheel_assist.dto.request.PaymentVerifyDTO;
import com.svs.wheel_assist.dto.response.PaymentOrderResponseDTO;
import com.svs.wheel_assist.dto.response.PaymentResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Map;


 // Internal REST client that talks to Payment-Service.

@Component
@RequiredArgsConstructor
public class PaymentServiceClient {

    private final RestTemplate restTemplate;

    @Value("${paymentservice.internal.base-url}")
    private String baseUrl;

    @Value("${paymentservice.internal.api-key}")
    private String apiKey;


    public PaymentOrderResponseDTO createOrder(Long invoiceId, BigDecimal amount) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Internal-Api-Key", apiKey);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = Map.of(
                "invoiceId", invoiceId,
                "amount", amount
        );

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);
        String url = baseUrl + "/api/payments/create-order";

        return restTemplate.postForObject(url, entity, PaymentOrderResponseDTO.class);
    }


    public PaymentResponseDTO verifyPayment(PaymentVerifyDTO dto) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        // no internal key -- Payment-Service's /verify is a public endpoint

        HttpEntity<PaymentVerifyDTO> entity = new HttpEntity<>(dto, headers);
        String url = baseUrl + "/api/payments/verify";

        return restTemplate.postForObject(url, entity, PaymentResponseDTO.class);
    }


    public void deleteByInvoiceId(Long invoiceId) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Internal-Api-Key", apiKey);
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        String url = baseUrl + "/internal/payments/by-invoice/" + invoiceId;

        try {
            restTemplate.exchange(url, HttpMethod.DELETE, entity, Void.class);
        } catch (HttpClientErrorException.NotFound e) {
            // 404 means no payments exist for this invoice -- that's fine, nothing to delete.
        }
    }
}
