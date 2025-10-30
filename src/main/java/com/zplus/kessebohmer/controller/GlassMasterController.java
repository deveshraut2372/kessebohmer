package com.zplus.kessebohmer.controller;

import com.zplus.kessebohmer.dto.req.FooterMasterReqDto;
import com.zplus.kessebohmer.dto.req.GlassMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FooterMaster;
import com.zplus.kessebohmer.model.GlassMaster;
import com.zplus.kessebohmer.service.GlassMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value = "/Glass_Master")
public class GlassMasterController {

  @Autowired
  private GlassMasterService glassMasterService;


  @PostMapping("/saveGlassMaster")
  public ResponseEntity saveGlassMaster(@RequestBody GlassMasterReq glassMasterReq) {
    Message message = glassMasterService.saveGlassMaster(glassMasterReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.CREATED);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @PutMapping("/updateGlassMaster")
  public ResponseEntity updateGlassMaster(@RequestBody GlassMasterReq glassMasterReq) {

    Message message = glassMasterService.updateGlassMaster(glassMasterReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.OK);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/getAllListGlassMaster")
  public ResponseEntity getAllListGlassMaster() {
    List<GlassMaster> glassMasterList=glassMasterService.getAllListGlassMaster();
    return new ResponseEntity(glassMasterList, HttpStatus.OK);

  }


  @GetMapping(value = "/getByGlassId/{glassId}")
  public ResponseEntity getByGlassId(@PathVariable("glassId") String glassId)
  {
    GlassMaster glassMaster=new GlassMaster();
    glassMaster=glassMasterService.getByGlassId(glassId);
    return new ResponseEntity(glassMaster,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllActiveGlasses/{frontType}")
  public ResponseEntity getAllActiveGlasses(@PathVariable("frontType") String frontType)
  {
    List<GlassMaster> glassMasterList=new ArrayList<>();
    glassMasterList=glassMasterService.getAllActiveGlasses(frontType);
    return new ResponseEntity(glassMasterList,HttpStatus.OK);
  }

  @DeleteMapping("/deleteById/{glassId}")
  public ResponseEntity deleteById(@PathVariable String glassId)
  {
    Boolean flag=glassMasterService.deleteById(glassId);
    return new ResponseEntity(flag,HttpStatus.OK);
  }

}
