package com.zplus.kessebohmer.controller;


import com.zplus.kessebohmer.dto.req.FreeSlideChartReq;
import com.zplus.kessebohmer.dto.req.FreeSpaceChartMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeSlideChartMaster;
import com.zplus.kessebohmer.model.FreeSpaceChartMaster;
import com.zplus.kessebohmer.service.FreeSpaceChartMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "Free_Space_Chart")
@CrossOrigin(origins ="*")
public class FreeSpaceChartController {


  @Autowired
  private FreeSpaceChartMasterService freeSpaceChartMasterService;


  @PostMapping("/saveFreeSpaceChartMaster")
  public ResponseEntity saveFreeSpaceChartMaster(@RequestBody FreeSpaceChartMasterReq freeSpaceChartMasterReq) {

    Message message = freeSpaceChartMasterService.saveFreeSpaceChartMaster(freeSpaceChartMasterReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.CREATED);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @PutMapping("/updateFreeSpaceChartMaster")
  public ResponseEntity updateFreeSpaceChartMaster(@RequestBody FreeSpaceChartMasterReq freeSpaceChartMasterReq) {
    Message message = freeSpaceChartMasterService.updateFreeSpaceChartMaster(freeSpaceChartMasterReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.OK);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/getAllListFreeSpaceChartMaster")
  public ResponseEntity getAllListFreeSpaceChartMaster() {
    System.out.println(" Get All Free Slide Chart ");
    List<FreeSpaceChartMaster> freeSlideChartMasters=freeSpaceChartMasterService.getAllListFreeSpaceChartMaster();
    return new ResponseEntity(freeSlideChartMasters, HttpStatus.OK);
  }



  @GetMapping(value = "/getByFreeSpaceChartMaster/{FreeSpaceChartId}")
  public ResponseEntity getByFreeSpaceChartId(@PathVariable("FreeSpaceChartId") String freeSpaceChartId)
  {
    FreeSpaceChartMaster freeSpaceChartMaster=freeSpaceChartMasterService.getByFreeSpaceChartId(freeSpaceChartId);
    return new ResponseEntity(freeSpaceChartMaster,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllActiveFreeSpaceChartMaster")
  public ResponseEntity getAllActiveFreeSlideChart()
  {
    System.out.println(" Get All Free Slide Chart ");
    List<FreeSpaceChartMaster> freeSlideChartMasterList=freeSpaceChartMasterService.getAllActiveFreeSlideChart();
    return new ResponseEntity(freeSlideChartMasterList,HttpStatus.OK);
  }

  @DeleteMapping("/deleteById/{FreeSpaceChartId}")
  public ResponseEntity deleteById(@PathVariable String freeSpaceChartId)
  {
    Boolean flag=freeSpaceChartMasterService.deleteById(freeSpaceChartId);
    return new ResponseEntity(flag,HttpStatus.OK);
  }


}
