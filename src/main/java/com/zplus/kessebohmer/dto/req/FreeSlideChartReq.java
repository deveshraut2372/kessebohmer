package com.zplus.kessebohmer.dto.req;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class FreeSlideChartReq {

  private String freeSlideId;

  private Double khMin;

  private Double khMax;

  private Double lhValue;

  private List<FreeSlideSub> freeSlideSubList;

  private String status;

  private Date date;



}
