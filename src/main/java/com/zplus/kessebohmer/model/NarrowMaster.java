package com.zplus.kessebohmer.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "")
public class NarrowMaster {

  @Id
  private String narrowId;

  private Double thickness;

  private String status;

  private String date;

}
