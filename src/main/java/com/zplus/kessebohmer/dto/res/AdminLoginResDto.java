package com.zplus.kessebohmer.dto.res;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AdminLoginResDto {
  private Integer adminId;

  private String adminName;

  private String mobileNo;

  private String emailId;

  private String status;

  private String address;

  private String password;

  private String message;

  private Integer responseCode;
}
