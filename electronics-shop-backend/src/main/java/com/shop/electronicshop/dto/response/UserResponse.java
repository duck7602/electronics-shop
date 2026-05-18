package com.shop.electronicshop.dto.response;

import com.shop.electronicshop.entity.User;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

@Data
public class UserResponse {//UserDTO
    private Integer id;
    private String username;
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private String imageUrl;
    private String role;
    private String status;

    public UserResponse(User user) {
        this.id = user.getId();
        this.username = StringUtils.isEmpty(user.getUsername()) ? StringUtils.EMPTY : user.getUsername();
        this.fullName = StringUtils.isEmpty(user.getFullName()) ? StringUtils.EMPTY : user.getFullName();
        this.email = StringUtils.isEmpty(user.getEmail()) ? StringUtils.EMPTY : user.getEmail();
        this.phone = StringUtils.isEmpty(user.getPhone()) ? StringUtils.EMPTY : user.getPhone();
        this.address = StringUtils.isEmpty(user.getAddress()) ? StringUtils.EMPTY : user.getAddress();
        this.imageUrl = StringUtils.isEmpty(user.getImageUrl() ) ? StringUtils.EMPTY : user.getImageUrl();
        this.role = user.getRole().name();
        this.status = StringUtils.isEmpty(user.getStatus() ) ? StringUtils.EMPTY : user.getStatus();
    }
}
