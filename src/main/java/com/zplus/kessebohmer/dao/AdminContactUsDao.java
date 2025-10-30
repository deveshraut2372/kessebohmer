package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.AdminContactUsMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminContactUsDao extends MongoRepository<AdminContactUsMaster,String> {
  AdminContactUsMaster findByStatus(String active);
}
