package com.zplus.kessebohmer.model;

import lombok.Data;
import org.apache.commons.collections.bidimap.DualHashBidiMap;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "Height_master")
public class HeightWidthMaster {

  @Id
  private String heightWidthId;

  private String openingType;

  private Double heightMin;

  private Double heightMax;

  private Double widthMax;

  private Double widthMin;

  private String status;

  private String Date;


}
