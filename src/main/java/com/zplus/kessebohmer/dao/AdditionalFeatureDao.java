package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.AdditionalFeatureMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdditionalFeatureDao extends MongoRepository<AdditionalFeatureMaster,String> {


  AdditionalFeatureMaster findByStatus(String active);

    AdditionalFeatureMaster findByOpeningTypeAndFrontType(String openingType, String frontType);
}
