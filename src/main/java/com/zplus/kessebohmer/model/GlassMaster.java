package com.zplus.kessebohmer.model;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "Glass_Master")
public class GlassMaster {

  @Id
  private String glassId;

  private Double thickness;

  private String status;

  private String date;

  private String frontType;


}
