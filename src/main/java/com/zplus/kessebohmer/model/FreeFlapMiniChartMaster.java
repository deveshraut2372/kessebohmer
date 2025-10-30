package com.zplus.kessebohmer.model;

import com.zplus.kessebohmer.dto.req.FreeFlapMiniSub;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Data
@Document(collection = "Free_Flap_Mini_Chart_Master")
public class FreeFlapMiniChartMaster {

  @Id
  private String freeFlapMiniId;

  private Double heightMin;

  private Double height;

  private List<FreeFlapMiniSub> freeFlapMiniSubList;

  private String status;

  private String date;












}
