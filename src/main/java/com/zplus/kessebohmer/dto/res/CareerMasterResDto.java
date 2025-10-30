package com.zplus.kessebohmer.dto.res;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CareerMasterResDto {

  private Integer careerId;

  private String description;

  private String jobDescription;

  private String education;

  private String emailId;

  private String status;

  private Date date;

}
