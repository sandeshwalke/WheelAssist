package com.svs.wheel_assist.service;

public interface EmailService {


     // Sends a rich HTML Tax Invoice email to the customer after their invoice is marked as paid.
    void sendInvoicePaidEmail(Long invoiceId);


     // Sends a password-reset OTP email to the given address.
    void sendPasswordResetEmail(String toEmail, String userName, String otp);
}
