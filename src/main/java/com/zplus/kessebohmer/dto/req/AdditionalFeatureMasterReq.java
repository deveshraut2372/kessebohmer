package com.zplus.kessebohmer.dto.req;

import lombok.Data;

import java.util.Date;

@Data
public class AdditionalFeatureMasterReq {

  private String additionalFeatureId;

  private String additionalFeatureImage;

  private String status;

  private String date;

}
