package com.zplus.kessebohmer.dao;



import com.zplus.kessebohmer.model.BannerMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

//@Repository
public interface BannerDao extends MongoRepository<BannerMaster,String> {

//    @Query("select bm from BannerMaster as bm where bm.status='Active'")
    List<BannerMaster> findByStatus(String active);

    @Query("{}")
  List<BannerMaster> getAll();
}
