package com.zplus.kessebohmer.controller;

import com.zplus.kessebohmer.dto.req.AccessoryMasterReq;
import com.zplus.kessebohmer.dto.req.FooterMasterReqDto;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.AccessoryMaster;
import com.zplus.kessebohmer.model.FooterMaster;
import com.zplus.kessebohmer.service.AccessoryMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/AccessoryMaster")
@CrossOrigin(origins = "*")
public class AccessoryMasterController {


  @Autowired
  private AccessoryMasterService accessoryMasterService;



  @PostMapping("/saveAccessoryMaster")
  public ResponseEntity saveAccessoryMaster(@RequestBody AccessoryMasterReq accessoryMasterReq) {

    Message message = accessoryMasterService.saveAccessoryMaster(accessoryMasterReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.CREATED);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @PutMapping("/updateAccessoryMaster")
  public ResponseEntity updateAccessoryMaster(@RequestBody AccessoryMasterReq accessoryMasterReq) {

    Message message = accessoryMasterService.updateAccessoryMaster(accessoryMasterReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.OK);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/getAllListAccessoryMaster")
  public ResponseEntity getAllListAccessoryMaster() {
    List<AccessoryMaster> accessoryMasterList=accessoryMasterService.getAllListAccessoryMaster();
    return new ResponseEntity(accessoryMasterList, HttpStatus.OK);
  }


  @GetMapping(value = "/getByAccessoryId/{accessoryId}")
  public ResponseEntity getByAccessoryId(@PathVariable("accessoryId") String accessoryId)
  {
    AccessoryMaster accessoryMaster=accessoryMasterService.getByAccessoryId(accessoryId);
    return new ResponseEntity(accessoryMaster,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllActiveAccessoryes")
  public ResponseEntity getAllActiveAccessoryes()
  {
    List<AccessoryMaster> accessoryMasterList=accessoryMasterService.getAllActiveAccessoryes();
    return new ResponseEntity(accessoryMasterList,HttpStatus.OK);
  }

  @DeleteMapping("/deleteById/{accessoryId}")
  public ResponseEntity deleteById(@PathVariable String accessoryId)
  {
    Boolean flag=accessoryMasterService.deleteById(accessoryId);
    return new ResponseEntity(flag,HttpStatus.OK);
  }


  @PostMapping(value = "/addFrameFrontData")
  public ResponseEntity addFrameFrontData()
  {
    Boolean flag;
    flag=accessoryMasterService.addFrameFrontData();
    return new ResponseEntity(flag,HttpStatus.OK);
  }


}
