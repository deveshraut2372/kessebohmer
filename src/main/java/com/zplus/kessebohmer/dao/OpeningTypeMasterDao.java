package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.OpeningTypeMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OpeningTypeMasterDao extends MongoRepository<OpeningTypeMaster,String> {


  List<OpeningTypeMaster> findAllByStatus(String active);

    List<OpeningTypeMaster> findAllByOpeningType(String freeFold);

  List<OpeningTypeMaster> findAllByOpeningTypeAndStatus(String openingType, String active);
}
