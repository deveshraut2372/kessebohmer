package com.zplus.kessebohmer.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Free_Lift_Configurator_Master")
public class FreeLiftConfiguratorMaster {

  @Id
  private String freeLiftId;

  private String opeingType;

  private String frontType;

  private Integer frontPanelHeight;

  private Integer frontPanelWidth;

  private Integer frontPanelThickness;

  private String material;

  private Double weight;

}
