package com.zplus.kessebohmer.model;


import com.zplus.kessebohmer.dto.req.FreeSpaceWeightReq;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "Free_Space_Chart_Master")
public class FreeSpaceChartMaster {

  @Id
  private String freeSpaceChartId;

  private Integer height;

  private Integer heightMin;

  private List<FreeSpaceWeightReq> freeSpaceWeightReqList;

  private String status;

  private String date;

}
