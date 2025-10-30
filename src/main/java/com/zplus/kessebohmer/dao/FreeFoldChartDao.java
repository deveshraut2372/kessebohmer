package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.FreeFoldChartMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FreeFoldChartDao extends MongoRepository<FreeFoldChartMaster,String> {
}
