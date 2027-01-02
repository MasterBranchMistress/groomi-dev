package com.dev.groomi.auth.dto.register

data class RegisterRequest(val firstName: String,
                           val lastName: String,
                           val photoUrl: String? = "",
                           val phoneNumber: String,
                           val email: String,
                           val password: String
    )

//private String firstName;
//
//@NonNull
//private String lastName;
//private String photoUrl;
//@Pattern(
//    regexp = "^\\+?[0-9\\s\\-()]{10,20}$",
//    message = "Invalid Phone Number."
//)
//private String phoneNumber;
//
//@Email(message = "Invalid Email Address.")
//private String email;
//
//@Size(min = 6)
//private String password;

