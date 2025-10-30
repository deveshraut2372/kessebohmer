package com.zplus.kessebohmer.dto.req;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class FreeSwingChartReq {

  private String freeSwingId;

  private Double heightMin;

  private Double height;

  private List<FreeSwingSub> freeSwingSubList;

  private String status;

  private Date date;

}
