package com.zplus.kessebohmer.dao;


import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FooterDao extends MongoRepository<com.zplus.kessebohmer.model.FooterMaster,String> {

//   @Query(" select fm from FooterMaster as fm ORDER BY footerId DESC ")
    com.zplus.kessebohmer.model.FooterMaster getByStatus();
}
