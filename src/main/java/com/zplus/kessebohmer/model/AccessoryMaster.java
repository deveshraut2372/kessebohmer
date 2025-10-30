package com.zplus.kessebohmer.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Collections;

@Data
@Document(collection = "Accessory_Master")
public class AccessoryMaster {

  @Id
  private String accessoryId;

  private String accessoryImg;

  private String accessoryName;

  private String accessoryDescription;

  private String openingType;

  private String frontType;

  private Boolean etouch;

  private String Status;

  private String date;

  private String modelNo;

  private String sets;

  private Double widthMax;

  private Double widthMin;

}
