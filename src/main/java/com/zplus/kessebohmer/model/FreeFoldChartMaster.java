package com.zplus.kessebohmer.model;

import com.zplus.kessebohmer.dto.req.ChartweightModel;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;


@Data
@Document(collection = "Free_Fold_chart_Master")
public class FreeFoldChartMaster {

  @Id
  private String freeFoldChartId;

  private Double khMin;

  private Double khMax;

  private Double kValue;

  private List<ChartweightModel> chartweightModels;

  private String status;

  private String date;

}
