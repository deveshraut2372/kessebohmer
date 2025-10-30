package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.FreeForteChartMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FreeForteChartDao extends MongoRepository<FreeForteChartMaster,String> {
  List<FreeForteChartMaster> findAllByStatus(String active);
}
