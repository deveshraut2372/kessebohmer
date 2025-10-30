package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.FreeLiftConfiguratorMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FreeLiftConfiguratorDao  extends MongoRepository<FreeLiftConfiguratorMaster,String> {
}
