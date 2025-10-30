package com.zplus.kessebohmer.model;

import com.zplus.kessebohmer.dto.req.FreeSlideSub;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Data
@Document(collection = "Free_Slide_Chart_Master")
public class FreeSlideChartMaster {

  @Id
  private String freeSlideId;

  private Double khMin;

  private Double khMax;

  private Double lhValue;

 private List<FreeSlideSub> freeSlideSubList;

 private String status;

 private String date;




}
