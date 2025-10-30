package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.GlassMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GlassMasterDao extends MongoRepository<GlassMaster,String> {

  List<GlassMaster> findAllByStatus(String active);
}
