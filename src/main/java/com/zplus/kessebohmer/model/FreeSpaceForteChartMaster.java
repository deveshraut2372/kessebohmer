package com.zplus.kessebohmer.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@Document(collection = "Free_Space_Forte_Chart_Master")
public class FreeSpaceForteChartMaster {

  @Id
  private String freeSpaceForteId;

  private String freeSpaceForteName;

  private String modelNo;

  private  String status;

  private String date;

  private String img;


}
