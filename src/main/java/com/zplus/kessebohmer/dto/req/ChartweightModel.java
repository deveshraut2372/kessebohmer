package com.zplus.kessebohmer.dto.req;

import lombok.Data;

@Data
public class ChartweightModel {

  private Double weightMin;

  private Double weightMax;

  private String forceType;

  private String modelNo;
}
