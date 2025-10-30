package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.dto.req.AdditionalFeatureReq;
import com.zplus.kessebohmer.dto.res.AdditionalFeatureRes;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.AdditionalFeatureMaster;

import java.util.List;

public interface AdditionalFeatureService {
  Message saveAdditionalFeature(AdditionalFeatureReq additionalFeatureReq);

  Message updateAdditionalFeature(AdditionalFeatureReq additionalFeatureReq);

  List<AdditionalFeatureMaster> getAllListAdditionalFeature();

  AdditionalFeatureMaster getByAdditionalFeatureId(String additionalFeatureId);

  AdditionalFeatureMaster getActiveAdditionalFeatureService();

  Boolean deleteById(String additionalFeatureId);

  AdditionalFeatureRes getAdditionalFeatures(String openingType, String frontType);
}
