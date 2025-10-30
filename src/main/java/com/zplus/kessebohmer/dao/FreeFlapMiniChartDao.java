package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.FreeFlapMiniChartMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FreeFlapMiniChartDao extends MongoRepository<FreeFlapMiniChartMaster,String> {


  List<FreeFlapMiniChartMaster> findAllByStatus(String active);
}
