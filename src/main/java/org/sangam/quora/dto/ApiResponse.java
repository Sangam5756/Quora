package org.sangam.quora.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ApiResponse {

    String message;
    String status;
    Object data;
    Object error;
}
