package com.zplus.kessebohmer.dto.req;

import lombok.Data;

@Data
public class AccessoryMasterReq {

  private String accessoryId;

  private String accessoryImg;

  private String accessoryName;

  private String accessoryDescription;

  private String openingType;

  private String frontType;

  private Boolean etouch;

  private String Status;

  private String date;

  private String modelNo;

  private String sets;

  private Double widthMax;

  private Double widthMin;
}
