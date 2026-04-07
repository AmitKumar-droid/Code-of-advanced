package com.user.service.ApiException;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiException {
    private String message;
    private String httpStatus;
    private boolean success;
}
