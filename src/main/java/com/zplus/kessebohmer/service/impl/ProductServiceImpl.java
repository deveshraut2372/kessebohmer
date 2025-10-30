package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;

//import com.zplus.dao.ProductDao;
//import com.zplus.dto.req.ProductReqDto;
//import com.zplus.dto.res.ProductMasterResDto;
import com.zplus.kessebohmer.dao.ProductDao;
import com.zplus.kessebohmer.dto.req.ProductMasterReq;
import com.zplus.kessebohmer.model.ProductMaster;
import com.zplus.kessebohmer.service.ProductMasterService;
//import com.zplus.service.ProductMasterService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductMasterService {
    @Autowired
    private ProductDao productDao;

    @Override
    public Boolean createProductMaster(ProductMasterReq productReqDto) {
        ProductMaster productMaster = new ProductMaster();

        BeanUtils.copyProperties(productReqDto, productMaster);
        productMaster.setStatus("Active");
        productMaster.setDate(new Date().toString());

        try {
            productDao.save(productMaster);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean updateProductMaster(ProductMasterReq productReqDto) {
        ProductMaster productMaster = new ProductMaster();

        BeanUtils.copyProperties(productReqDto, productMaster);

        try {
            productDao.save(productMaster);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    @Override
    public List getAllProductMaster() {
        return productDao.findAll();
    }

    @Override
    public List getProductActiveList() {
        return productDao.findAllByStatus("Active");
    }

    @Override
    public List searchProductTypeWiseList(String searchText) {

        List<ProductMaster> productMasterList=new ArrayList<>();
//        productDao.searchTopicWiseList(searchText);
        return productMasterList;
    }



    @Override
    public ProductMaster getByProductId(String productId) {
        ProductMaster productMaster = new ProductMaster();

        try {
            Optional<ProductMaster> productMaster1=productDao.findById(productId);
            productMaster1.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, productMaster));
            return productMaster;
        }
        catch (Exception e) {
            e.printStackTrace();
            return productMaster;
        }
    }


    @Override
    public Boolean deleteById(String productId) {
        Boolean flag=false;
        try {
            productDao.deleteById(productId);
            flag=true;
        }catch (Exception e)
        {
            e.printStackTrace();
            flag=false;
        }
        return flag;
    }

    @Override
    public List<ProductMaster> getAllActiveProducts() {

        List<ProductMaster> productMasterResDtoList=productDao.findAllByStatus("Active");
        return productMasterResDtoList;
    }

}
