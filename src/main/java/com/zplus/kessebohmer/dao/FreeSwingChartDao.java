package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.FreeSwingChartMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FreeSwingChartDao extends MongoRepository<FreeSwingChartMaster,String>
{


  List<FreeSwingChartMaster> findAllByStatus(String active);
}
