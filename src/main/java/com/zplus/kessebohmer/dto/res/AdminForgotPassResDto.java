package com.zplus.kessebohmer.dto.res;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AdminForgotPassResDto {

  private String adminId;

  private Boolean flag;
}
