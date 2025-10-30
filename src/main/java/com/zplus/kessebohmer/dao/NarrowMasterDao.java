package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.NarrowMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NarrowMasterDao extends MongoRepository<NarrowMaster,String> {


    List<NarrowMaster> findAllByStatus(String active);
}
