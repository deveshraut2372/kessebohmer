package com.zplus.kessebohmer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "Additional_Feature_Master")
public class AdditionalFeatureMaster {

  @Id
  private String additionalFeatureId;

  private String additionalFeatureImage1;

  private String additionalFeatureFrameImage;

  private String openingType;

  private String frontType;

  private String status;

  private String date;

}
