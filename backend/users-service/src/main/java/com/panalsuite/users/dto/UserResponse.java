package com.panalsuite.users.dto;
import com.panalsuite.users.entity.*;
public record UserResponse(Long id,String username,Role role) {
 public static UserResponse from(Account a){return new UserResponse(a.id,a.username,a.role);}
}