package com.zplus.kessebohmer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "Front_Type_Master")
public class FrontTypeMaster {

  @Id
  private String frontTypeId;

  private String frontType;

  private String frontTypeImage;

  private String status;

  private String date;

  private String openingType;

}
