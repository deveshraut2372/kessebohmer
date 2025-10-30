package com.zplus.kessebohmer.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@Document(collection = "Material_Master")
public class MaterialMaster {

  @Id
  private String materialId;

  private String material;

  private String materialImg;

  private Double density;

  private String status;

  private String date;
}
