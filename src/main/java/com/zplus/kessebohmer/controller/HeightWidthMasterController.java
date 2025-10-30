package com.zplus.kessebohmer.controller;


import com.zplus.kessebohmer.dao.HeightWidthDao;
import com.zplus.kessebohmer.dao.OpeningTypeMasterDao;
import com.zplus.kessebohmer.dto.req.HeightWidthMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.HeightWidthMaster;
import com.zplus.kessebohmer.service.HeightWidthMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value = "/Height_Width_Master")
public class HeightWidthMasterController {

  @Autowired
  private HeightWidthMasterService heightWidthMasterService;
  @Autowired
  private HeightWidthDao heightWidthDao;
  @Autowired
  private OpeningTypeMasterDao openingTypeMasterDao;


  @PostMapping("/saveHeightMaster")
  public ResponseEntity saveHeightMaster(@RequestBody HeightWidthMasterReq heightWidthMasterReq) {
    Message message = heightWidthMasterService.saveHeightMaster(heightWidthMasterReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.CREATED);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @PutMapping("/updateHeightMaster")
  public ResponseEntity updateHeightMaster(@RequestBody HeightWidthMasterReq heightWidthMasterReq) {

    Message message = heightWidthMasterService.updateHeightMaster(heightWidthMasterReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.OK);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/getAllListHeightMaster")
  public ResponseEntity getAllListHeightMaster() {
    List<HeightWidthMaster> heightWidthMasters = heightWidthMasterService.getAllListHeightMaster();
    return new ResponseEntity(heightWidthMasters, HttpStatus.OK);

  }


  @GetMapping(value = "/getByHeightId/{heightId}")
  public ResponseEntity getByHeightId(@PathVariable("heightId") String heightId)
  {
    HeightWidthMaster heightWidthMaster =new HeightWidthMaster();
    heightWidthMaster = heightWidthMasterService.getByHeightId(heightId);
    return new ResponseEntity(heightWidthMaster,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllActiveHeights/{openingType}")
  public ResponseEntity getAllActiveHeights(@PathVariable("openingType") String openingType)
  {
    List<HeightWidthMaster> heightWidthMasters =new ArrayList<>();
    heightWidthMasters = heightWidthMasterService.getAllActiveHeights(openingType);
    return new ResponseEntity(heightWidthMasters,HttpStatus.OK);
  }

  @DeleteMapping("/deleteById/{heightId}")
  public ResponseEntity deleteById(@PathVariable String heightId)
  {
    Boolean flag= heightWidthMasterService.deleteById(heightId);
    return new ResponseEntity(flag,HttpStatus.OK);
  }

}
