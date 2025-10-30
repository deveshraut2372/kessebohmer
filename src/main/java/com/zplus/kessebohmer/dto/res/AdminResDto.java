package com.zplus.kessebohmer.dto.res;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter@Setter@AllArgsConstructor
public class AdminResDto {

    private Integer adminId;

    private String adminName;

    private String mobileNo;

    private String emailId;

    private String status;

    private String address;

    private String password;

    public AdminResDto() {

    }
}
