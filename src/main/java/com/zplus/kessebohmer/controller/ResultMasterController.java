package com.zplus.kessebohmer.controller;

import com.zplus.kessebohmer.dto.req.GlassMasterReq;
import com.zplus.kessebohmer.dto.req.ResultMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.GlassMaster;
import com.zplus.kessebohmer.model.ResultMaster;
import com.zplus.kessebohmer.service.ResultMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

public class ResultMasterController {

  @Autowired
  private ResultMasterService resultMasterService;



  @PostMapping("/saveResultMaster")
  public ResponseEntity saveResultMaster(@RequestBody ResultMasterReq resultMasterReq) {
    Message message = resultMasterService.saveResultMaster(resultMasterReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.CREATED);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @PutMapping("/updateResultMaster")
  public ResponseEntity updateResultMaster(@RequestBody ResultMasterReq resultMasterReq) {
    Message message = resultMasterService.updateResultMaster(resultMasterReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.OK);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/getAllListResultMaster")
  public ResponseEntity getAllListResultMaster() {
    List<ResultMaster> resultMasterList=resultMasterService.getAllListResultMaster();
    return new ResponseEntity(resultMasterList, HttpStatus.OK);

  }


  @GetMapping(value = "/getByResultId/{resultId}")
  public ResponseEntity getByResultId(@PathVariable("resultId") String resultId)
  {
    ResultMaster resultMaster=new ResultMaster();
    resultMaster=resultMasterService.getByResultId(resultId);
    return new ResponseEntity(resultMaster,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllActiveResults")
  public ResponseEntity getAllActiveResults()
  {
    List<ResultMaster> resultMasterList=new ArrayList<>();
    resultMasterList=resultMasterService.getAllActiveResults();
    return new ResponseEntity(resultMasterList,HttpStatus.OK);
  }

  @DeleteMapping("/deleteById/{resultId}")
  public ResponseEntity deleteById(@PathVariable String resultId)
  {
    Boolean flag=resultMasterService.deleteById(resultId);
    return new ResponseEntity(flag,HttpStatus.OK);
  }

  @GetMapping("/getResult/{openingType}/{frontType}")
  public ResponseEntity getResult(@PathVariable("openingType") String openingType ,@PathVariable("frontType") String frontType)
  {
    ResultMaster resultMaster=new ResultMaster();
    resultMaster=resultMasterService.getResult(openingType,frontType);
    return new ResponseEntity(resultMaster,HttpStatus.OK);
  }


}
