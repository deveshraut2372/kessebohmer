package com.zplus.kessebohmer.dto.req;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class FreeFoldChartReq {

  private String chartId;

  private Double khMin;

  private Double khMax;

  private Double kValue;

  private List<ChartweightModel> chartweightModels;

  private String status;

  private Date date;

}
