package com.zplus.kessebohmer.controller;


import com.zplus.kessebohmer.dao.MaterialMasterDao;

import com.zplus.kessebohmer.dto.req.MaterialMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FooterMaster;
import com.zplus.kessebohmer.model.MaterialMaster;

import com.zplus.kessebohmer.service.MaterialMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value = "/material_Master")
public class MaterialMasterController {
  @Autowired
  private MaterialMasterService materialMasterService;


  @PostMapping("/saveMaterialMaster")
  public ResponseEntity saveMaterialMaster(@RequestBody MaterialMasterReq saveMaterialMaster) {

    Message message = materialMasterService.saveMaterialMaster(saveMaterialMaster);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.CREATED);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @PutMapping("/updateMaterialMaster")
  public ResponseEntity updateMaterialMaster(@RequestBody MaterialMasterReq materialMasterReq) {

    Message message = materialMasterService.updateMaterialMaster(materialMasterReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.OK);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/getAllListMaterialMaster")
  public ResponseEntity getAllListMaterialMaster() {
    List<MaterialMaster> materialMasterList=materialMasterService.getAllListMaterialMaster();
    return new ResponseEntity(materialMasterList, HttpStatus.OK);

  }


  @GetMapping(value = "/getByMaterialId/{materialId}")
  public ResponseEntity getByMaterialId(@PathVariable("materialId") String materialId)
  {
    MaterialMaster materialMaster=materialMasterService.getByMaterialId(materialId);

    return new ResponseEntity(materialMaster,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllActiveMaterials")
  public ResponseEntity getAllActiveMaterials()
  {
    List<MaterialMaster> materialMasters=materialMasterService.getAllActiveMaterials();
    return new ResponseEntity(materialMasters,HttpStatus.OK);
  }

  @DeleteMapping("/deleteById/{materialId}")
  public ResponseEntity deleteById(@PathVariable String materialId)
  {
    Boolean flag=materialMasterService.deleteById(materialId);
    return new ResponseEntity(flag,HttpStatus.OK);
  }



}

