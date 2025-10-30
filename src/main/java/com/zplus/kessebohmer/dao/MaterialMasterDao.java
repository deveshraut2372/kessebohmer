package com.zplus.kessebohmer.dao;

import com.zplus.kessebohmer.model.MaterialMaster;
import lombok.Data;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaterialMasterDao extends MongoRepository<MaterialMaster,String> {


  List<MaterialMaster> findAllByStatus(String active);

    MaterialMaster findByMaterial(String material);
}
