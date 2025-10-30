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
@Document(collection = "Opening_Type_Master")
public class OpeningTypeMaster {

  @Id
  private String openingTypeId;

  private String openingType;

  private String  openingTypeImg;

  private String openingImg2;

  private String status;

  private String date;


  // product
  private String resultImg1;

  //acce
  private String resultImg2;

//  rod
  private String resultImg3;

  //narrow
  private String resultNarrowImg1;

  //
  private String etouchImage1;

  //
  private String etouchImage2;

  private Double heightMin;

  private Double heightMax;

  private Double widthMax;

  private Double widthMin;

  private String description;

}
