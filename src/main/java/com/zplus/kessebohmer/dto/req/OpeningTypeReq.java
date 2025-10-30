package com.zplus.kessebohmer.dto.req;

import lombok.Data;

import java.util.Date;

@Data
public class OpeningTypeReq {

  private String openingTypeId;

  private String openingType;

  private String  openingTypeImg;

  private String openingImg2;

  private String status;

  private String date;


  // product
  private String resultImg1;

  //acce
  private String resultImg2;

  //  rod
  private String resultImg3;

  //narrow
  private String resultNarrowImg1;

  // wired
  private String etouchImage1;

  //machine
  private String etouchImage2;

  private Double heightMin;

  private Double heightMax;

  private Double widthMax;

  private Double widthMin;

  private String description;


}
