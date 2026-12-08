package com.csc340.prestopaws.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BuyerProfileForm {

    @NotBlank
    private String name;

    @NotBlank
    @Email
    private String email;

    private String password;
    private String confirmPassword;
    private String phoneNumber;
    private String shippingAddress;
    private String shippingCity;
    private String shippingState;
    private String shippingPostalCode;
}
