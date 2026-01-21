package com.bn.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequestModel {
		
	@NotNull
	@Size(min=2,message = "min length of firstName is 2")
		private String firstName;
	
	@NotNull
	@Size(min=2,message = "min length of firstName is 2")
		private String lastName;
		
	@NotNull
	@Size(message = "email can not be null")
	@Email
		private String email;
		
	@NotNull(message = "password can not be null")
	@Size(min=8,max=16,message = "password is not recomended size")
		private String password;
	
}


//package com.bn.dto;
//
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotNull;
//import jakarta.validation.constraints.Size;
//import lombok.Data;
//
//@Data
//public class UserRequestModel {
//
//    @NotNull(message = "First name cannot be null")
//    @Size(min = 2, message = "Minimum length of firstName is 2")
//    private String firstName;
//
//    @NotNull(message = "Last name cannot be null")
//    @Size(min = 2, message = "Minimum length of lastName is 2")
//    private String lastName;
//
//    @NotNull(message = "Email cannot be null")
//    @Email(message = "Email should be valid")
//    private String email;
//
//    @NotNull(message = "Password cannot be null")
//    @Size(min = 8, max = 16, message = "Password length should be 8-16 characters")
//    private String password;
//}

