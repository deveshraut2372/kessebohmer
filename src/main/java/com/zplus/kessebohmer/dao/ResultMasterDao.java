package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.ResultMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResultMasterDao extends MongoRepository<ResultMaster,String> {
  List<ResultMaster> findAllByStatus(String active);

  ResultMaster findByOpeningTypeAndFrontType(String openingType, String frontType);
}
