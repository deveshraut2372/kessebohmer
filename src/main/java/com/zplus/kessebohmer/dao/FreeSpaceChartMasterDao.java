package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.FreeSpaceChartMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FreeSpaceChartMasterDao extends MongoRepository<FreeSpaceChartMaster,String> {


  List<FreeSpaceChartMaster> findByStatus(String active);

  List<FreeSpaceChartMaster> findAllByStatus(String active);

  @Query("{'FreeSpaceChartId':?0}")
    FreeSpaceChartMaster getById(String freeSpaceChartId);
}
