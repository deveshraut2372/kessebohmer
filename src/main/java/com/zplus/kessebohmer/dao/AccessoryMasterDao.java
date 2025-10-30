package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.AccessoryMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface  AccessoryMasterDao extends MongoRepository<AccessoryMaster,String> {
  List<AccessoryMaster> findAllByStatus(String active);

    List<AccessoryMaster> findAllByopeningTypeAndFrontType(String openingType, String frontType);


  List<AccessoryMaster> findAllByOpeningTypeAndFrontTypeAndEtouch(String openingType, String frontType, Boolean additionalFeature);

  List<AccessoryMaster> findAllByOpeningTypeAndFrontType(String openingType, String frontType);

  List findAllByOpeningTypeAndEtouch(String openingType, Boolean additionalFeature);

    List<AccessoryMaster> findAllByFrontType(String fullFront);
}
