package com.zplus.kessebohmer.model;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@Document(collection = "Free_Space_Mini_Chart_Master")
public class FreeSpaceMiniChartMaster {

  @Id
  private String freeSpaceMiniId;

  private String freeSpaceName;

  private String modelNo;

  private String status;

  private String date;

  private String img;

}
