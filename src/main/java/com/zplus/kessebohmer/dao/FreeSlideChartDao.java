package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.FreeSlideChartMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FreeSlideChartDao extends MongoRepository<FreeSlideChartMaster,String> {
  List<FreeSlideChartMaster> findAllByStatus(String active);
}
