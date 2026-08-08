package com.svs.wheel_assist.service;

import com.svs.wheel_assist.dto.request.ForgotPasswordDTO;
import com.svs.wheel_assist.dto.request.LoginDTO;
import com.svs.wheel_assist.dto.request.ResetPasswordDTO;
import com.svs.wheel_assist.dto.response.AuthResponseDTO;

public interface AuthService {

    AuthResponseDTO login(LoginDTO dto);


     //Validates the email, generates a 6-digit OTP, stores it in the DB,
    void forgotPassword(ForgotPasswordDTO dto);


     //Validates the OTP, checks expiry, then updates the user's password.

    void resetPassword(ResetPasswordDTO dto);
}
