package com.zplus.kessebohmer.model;


import com.zplus.kessebohmer.dto.req.FreeSwingSub;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Data
@Document(collection = "Free_Swing_Chart_Master")
public class FreeSwingChartMaster {

  @Id
  private String freeSwingId;

  private Double heightMin;

  private Double height;

  private List<FreeSwingSub> freeSwingSubList;

  private String status;

  private String date;

}
