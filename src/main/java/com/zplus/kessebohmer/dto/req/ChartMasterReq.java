package com.zplus.kessebohmer.dto.req;

import lombok.Data;

import java.util.List;

@Data
public class ChartMasterReq {

  private String chartId;

  private Double khMin;

  private Double khMax;

  private Double kValue;

  private List<ChartweightModel> chartweightModels;

}
