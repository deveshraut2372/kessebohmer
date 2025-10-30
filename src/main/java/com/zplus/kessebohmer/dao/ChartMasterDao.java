package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.FreeFoldChartMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChartMasterDao extends MongoRepository<FreeFoldChartMaster,String> {
  List findAllByStatus(String active);
}
