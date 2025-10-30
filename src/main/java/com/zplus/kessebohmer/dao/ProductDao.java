package com.zplus.kessebohmer.dao;//package com.zplus.dao;

//import com.amazonaws.services.dynamodbv2.xspec.S;
import com.zplus.kessebohmer.model.ProductMaster;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductDao extends MongoRepository<ProductMaster,String> {

    List findAllByStatus(String active);

//  List<ProductMaster> searchTopicWiseList(String searchText);

//    @Query("select pm from ProductMaster as pm where (pm.productType like %:searchText% )")
//    List<ProductMaster> searchTopicWiseList(@Param("searchText") String searchText);

//    @Query(" select new com.zplus.dto.res.ProductMasterResDto(pm.productId,pm.productTitle,pm.productLogo,pm.date) from ProductMaster as pm where pm.status='Active' ")
//    List<ProductMasterResDto> getAllActiveProducts();
}
