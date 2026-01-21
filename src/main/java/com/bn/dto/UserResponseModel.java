package com.bn.dto;

import lombok.Data;

@Data
public class UserResponseModel {

  private String userId;
	
	private String firstName;
	
	private String lastName;
	
	private String email;
}



//package com.bn.dto;
//
//import java.util.Set;
//
//import lombok.Data;
//
//@Data
//public class UserResponseModel {
//
//    private String userId;
//
//    private String firstName;
//
//    private String lastName;
//
//    private String email;
//
//    private Set<String> roles; // e.g., ROLE_USER, ROLE_ADMIN
//}
