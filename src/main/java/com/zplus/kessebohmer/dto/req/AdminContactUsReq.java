package com.zplus.kessebohmer.dto.req;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminContactUsReq {

  private String adminContactUsId;

  private String shopName;

  private String contactAddress;

  private String contactNo;

  private String contactEmail;

  private String contactWebsite;

  private String status;

  private String date;

  private String facebook;

  private String linkedin;

  private String youtube;

  private String instagram;

  private String xing;



}
