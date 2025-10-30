package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;

@Getter@Setter
public class AdminReqDto {
    private String adminId;

    private String adminName;

    private String mobileNo;

    private String emailId;

    private String status;

    private String address;

    private String password;
}
