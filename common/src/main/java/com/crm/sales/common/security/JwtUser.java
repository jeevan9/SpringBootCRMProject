package com.crm.sales.common.security;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class JwtUser {
    private Long userId;
    private String username;
    private List<String> roles;
    private Long resourceId;
}
