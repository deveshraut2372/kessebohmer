package com.zplus.kessebohmer.dto.req;

import com.zplus.kessebohmer.model.FreeForteChartMaster;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class FreeForteChartReq {

  private String freeForteId;

  private Double height;

  private List<FreeForteSub> freeForteSubList;

  private String status;

  private Date date;

}
