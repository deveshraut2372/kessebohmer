package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;

@Getter@Setter
public class AdminValidateOtpReqDto {
    private String adminId;

    private Integer otp;
}
