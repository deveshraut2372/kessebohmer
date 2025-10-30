package com.zplus.kessebohmer.dao;


import com.zplus.kessebohmer.model.AboutUsMaster;
import com.zplus.kessebohmer.model.AboutUsMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AboutUsDao extends MongoRepository<AboutUsMaster,String> {

    List findAllByStatus(String active);
}
