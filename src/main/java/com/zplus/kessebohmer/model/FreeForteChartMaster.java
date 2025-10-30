package com.zplus.kessebohmer.model;

import com.zplus.kessebohmer.dto.req.FreeForteSub;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Data
@Document(collection = " Free_Forte_Chart_Master")
public class FreeForteChartMaster {

  @Id
  private String freeForteId;

  private Double height;

  private List<FreeForteSub> freeForteSubList;

  private String status;

  private String date;

}
