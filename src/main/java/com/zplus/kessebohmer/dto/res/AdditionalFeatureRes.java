package com.zplus.kessebohmer.dto.res;

import lombok.Data;

@Data
public class AdditionalFeatureRes {

  private String additionalFeatureId;

  private String additionalFeatureImage1;

  private String additionalFeatureFrameImage;

  private String openingType;

  private String frontType;

  private String status;

  private String date;

  private Double heightMin;

  private Double heightMax;

  private Double widthMax;

  private Double widthMin;
}
