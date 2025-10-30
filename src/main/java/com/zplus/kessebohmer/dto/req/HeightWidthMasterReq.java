package com.zplus.kessebohmer.dto.req;

import lombok.Data;

@Data
public class HeightWidthMasterReq {

  private String heightWidthId;

  private String openingType;

  private Double heightMin;

  private Double heightMax;

  private Double widthMax;

  private Double widthMin;

  private String status;

  private String Date;

}
