package com.orderService.services;

import com.orderService.dto.PaymentRequest;
import com.orderService.dto.PaymentResponse;
import com.orderService.dto.RefundRequest;
import com.orderService.dto.RefundResponse;
import com.orderService.security.ServiceJwtGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PaymentClient {

    Logger logger = LoggerFactory.getLogger(PaymentClient.class);
    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private ServiceJwtGenerator jwtGenerator;

    @Value("${payment.service.url}")
    private String paymentServiceUrl;

    @Value("${payment.service.refund.url}")
    private String refundUrl;

    @Value("${payment.service.partial.refund.url}")
    private String partialRefundUrl;

    public PaymentResponse createPayment(PaymentRequest request) {
        logger.info("Creating Payment Request");
        // Generate service-to-service JWT
        String jwtToken = jwtGenerator.generateToken();
logger.info("JWT Token: " + jwtToken);
        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(jwtToken);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Idempotency-Key", request.getReferenceId());

        HttpEntity<PaymentRequest> entity = new HttpEntity<>(request, headers);

        // Call Payment Service
        ResponseEntity<PaymentResponse> response = restTemplate.postForEntity(
                paymentServiceUrl,
                entity,
                PaymentResponse.class
        );
        logger.info("response:::"+response.getBody());
        return response.getBody();
    }


    public RefundResponse refundRequest(RefundRequest request) {
        logger.info("Creating Refund Request");
        // Generate service-to-service JWT
        String jwtToken = jwtGenerator.generateToken();
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(jwtToken);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Idempotency-Key", request.getReferenceId());

        HttpEntity<RefundRequest> entity = new HttpEntity<>(request, headers);

        // Call Payment Service
        ResponseEntity<RefundResponse> response = restTemplate.postForEntity(
                refundUrl,
                entity,
                RefundResponse.class
        );
        logger.info("response:::"+response.getBody());
        return response.getBody();
    }



    public RefundResponse PartialRefundRequest(RefundRequest request) {
        logger.info("Creating Partial Refund Request");
        // Generate service-to-service JWT
        String jwtToken = jwtGenerator.generateToken();
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(jwtToken);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Idempotency-Key", request.getReferenceId());

        HttpEntity<RefundRequest> entity = new HttpEntity<>(request, headers);

        // Call Payment Service
        ResponseEntity<RefundResponse> response = restTemplate.postForEntity(
                partialRefundUrl,
                entity,
                RefundResponse.class
        );
        logger.info("response:::"+response.getBody());
        return response.getBody();
    }



}
