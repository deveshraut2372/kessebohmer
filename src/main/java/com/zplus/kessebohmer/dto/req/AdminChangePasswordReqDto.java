package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;

@Getter@Setter
public class AdminChangePasswordReqDto {

    private String adminId;
    private String password;
}
