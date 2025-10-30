package com.zplus.kessebohmer.dto.req;

import lombok.Data;

import java.util.List;

@Data
public class FreeSpaceChartMasterReq {

  private String FreeSpaceChartId;

  private Integer height;

  private Integer heightMin;

  private List<FreeSpaceWeightReq> freeSpaceWeightReqList;

  private String status;

  private String date;
}
