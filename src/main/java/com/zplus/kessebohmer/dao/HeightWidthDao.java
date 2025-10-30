package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.HeightWidthMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
  public interface HeightWidthDao extends MongoRepository<HeightWidthMaster,String> {
  List<HeightWidthMaster> findAllByOpeningType(String openingType);
}
