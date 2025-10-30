package com.zplus.kessebohmer.service;//package com.zplus.service;

//import com.amazonaws.services.dynamodbv2.xspec.S;
import com.zplus.kessebohmer.dto.req.ProductMasterReq;
import com.zplus.kessebohmer.dto.res.ProductMasterResDto;
import com.zplus.kessebohmer.model.ProductMaster;

import java.util.List;

public interface ProductMasterService {
    Boolean createProductMaster(ProductMasterReq productMasterReq);

    Boolean updateProductMaster(ProductMasterReq productReqDto);

    List getAllProductMaster();



    ProductMaster getByProductId(String productId);

    Boolean deleteById(String productId);

    List getProductActiveList();

    List searchProductTypeWiseList(String searchText);

    List<ProductMaster> getAllActiveProducts();
}
