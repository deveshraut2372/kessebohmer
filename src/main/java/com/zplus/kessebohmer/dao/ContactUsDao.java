package com.zplus.kessebohmer.dao;


import com.zplus.kessebohmer.model.ContactUsMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactUsDao extends MongoRepository<ContactUsMaster,String> {

    List findByStatus(String active);
}
