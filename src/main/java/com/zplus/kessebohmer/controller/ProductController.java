package com.zplus.kessebohmer.controller;//package com.zplus.controller;

//import com.zplus.dto.req.ProductReqDto;
//import com.zplus.dto.res.Message;
//import com.zplus.dto.res.ProductMasterResDto;
import com.zplus.kessebohmer.dto.req.ProductMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.ProductMaster;
import com.zplus.kessebohmer.service.ProductMasterService;
//import com.zplus.service.ProductMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "/product_master")
public class ProductController {
    @Autowired
    private ProductMasterService productMasterService;

    @PostMapping
    public ResponseEntity createProductMaster(@RequestBody ProductMasterReq productMasterReq) {
        Message message = new Message();
      System.out.println("productMasterReq ="+productMasterReq.toString());
        Boolean flag = productMasterService.createProductMaster(productMasterReq);
        if (Boolean.TRUE.equals(flag)) {
            message.setMessage("Product  Create");
            message.setFlag(flag);
            return new ResponseEntity(message, HttpStatus.CREATED);
        } else {
            message.setMessage("Product is Not Create");
            message.setFlag(flag);
            return new ResponseEntity(message, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping
    public ResponseEntity updateProductMaster(@RequestBody ProductMasterReq productMasterReq) {
        Message message = new Message();
        Boolean flag = productMasterService.updateProductMaster(productMasterReq);
        if (Boolean.TRUE.equals(flag)) {
            message.setMessage("Product update");
            message.setFlag(flag);
            return new ResponseEntity(message, HttpStatus.CREATED);
        } else {
            message.setMessage("Product is Not update");
            message.setFlag(flag);
            return new ResponseEntity(message, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity getAllProductMaster() {
        List list = productMasterService.getAllProductMaster();
        return new ResponseEntity(list, HttpStatus.OK);
    }

    @GetMapping(value = "/getProductActiveList")
    public ResponseEntity getProductActiveList()
    {
        List list = productMasterService.getProductActiveList();
        return new ResponseEntity(list,HttpStatus.OK);
    }

    @GetMapping(value = "getByProductId/{productId}")
    public ResponseEntity getByProductId(@PathVariable String productId) {
        ProductMaster productMaster = productMasterService.getByProductId(productId);
        return new ResponseEntity(productMaster, HttpStatus.OK);
    }
    @DeleteMapping("/deleteById/{productId}")
    public ResponseEntity deleteById(@PathVariable String productId)
    {
        Message message = new Message();
        Boolean flag = productMasterService.deleteById(productId);
        if (Boolean.TRUE.equals(flag)) {
            message.setMessage("record delete");
            message.setFlag(flag);
            return new ResponseEntity(message, HttpStatus.CREATED);
        } else {
            message.setMessage("Record not delete");
            message.setFlag(flag);
            return new ResponseEntity(message, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @GetMapping(value = "searchProductTypeWiseList/{searchText}")
    public ResponseEntity searchProductTypeWiseList(@PathVariable String searchText)
    {
        List list=productMasterService.searchProductTypeWiseList(searchText);
        return new ResponseEntity(list,HttpStatus.OK);
    }

    @GetMapping(value = "/getAllActiveProducts")
    public ResponseEntity getAllActiveProducts()
    {
        List<ProductMaster> list=productMasterService.getAllActiveProducts();
        return new ResponseEntity(list,HttpStatus.OK);
    }



}
