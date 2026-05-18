package com.shop.electronicshop.dto.response;

import lombok.Data;

@Data
public class ChangePasswordResponse {
    private boolean changeSuccess;
    private boolean changeFailed;
}
