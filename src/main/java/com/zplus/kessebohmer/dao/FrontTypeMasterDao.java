package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.FrontTypeMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FrontTypeMasterDao extends MongoRepository<FrontTypeMaster,String> {


  List<FrontTypeMaster> findAllByStatus(String active);


  List<FrontTypeMaster> findAllByOpeningType(String openType);
}
