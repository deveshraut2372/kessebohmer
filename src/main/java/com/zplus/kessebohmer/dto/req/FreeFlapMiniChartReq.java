package com.zplus.kessebohmer.dto.req;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FreeFlapMiniChartReq {

  private String freeFlapMiniId;

  private Double heightMin;

  private Double height;

  private List<FreeFlapMiniSub> freeFlapMiniSubList;

  private String status;

  private Date date;

}
