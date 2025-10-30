package com.zplus.kessebohmer.controller;

import com.zplus.kessebohmer.dto.req.FreeForteChartReq;
import com.zplus.kessebohmer.dto.req.FreeSlideChartReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeForteChartMaster;
import com.zplus.kessebohmer.model.FreeSlideChartMaster;
import com.zplus.kessebohmer.service.FreeSlideChartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "Free_Slide_Chart_Master")
@CrossOrigin(origins ="*")
public class FreeSlideChartController {


  @Autowired
  private FreeSlideChartService freeSlideChartService;



  @PostMapping("/saveFreeSlideChart")
  public ResponseEntity saveFreeSlideChart(@RequestBody FreeSlideChartReq freeSlideChartReq) {

    Message message = freeSlideChartService.saveFreeSlideChart(freeSlideChartReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.CREATED);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @PutMapping("/updateFreeSlideChart")
  public ResponseEntity updateFreeSlideChart(@RequestBody FreeSlideChartReq freeSlideChartReq) {
    Message message = freeSlideChartService.updateFreeSlideChart(freeSlideChartReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.OK);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/getAllListFreeSlideChart")
  public ResponseEntity getAllListFreeSlideChart() {
    System.out.println(" Get All Free Slide Chart ");
    List<FreeSlideChartMaster> freeSlideChartMasters=freeSlideChartService.getAllListFreeSlideChart();
    return new ResponseEntity(freeSlideChartMasters, HttpStatus.OK);
  }



  @GetMapping(value = "/getByFreeSlideChart/{freeSlideId}")
  public ResponseEntity getByFreeSlideChart(@PathVariable("freeSlideId") String freeSlideId)
  {
    FreeSlideChartMaster freeSlideChartMaster=freeSlideChartService.getByFreeSlideChart(freeSlideId);
    return new ResponseEntity(freeSlideChartMaster,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllActiveFreeSlideChart")
  public ResponseEntity getAllActiveFreeSlideChart()
  {
    System.out.println(" Get All Free Slide Chart ");
    List<FreeSlideChartMaster> freeSlideChartMasterList=freeSlideChartService.getAllActiveFreeSlideChart();
    return new ResponseEntity(freeSlideChartMasterList,HttpStatus.OK);
  }

  @DeleteMapping("/deleteById/{freeSlideId}")
  public ResponseEntity deleteById(@PathVariable String freeSlideId)
  {
    Boolean flag=freeSlideChartService.deleteById(freeSlideId);
    return new ResponseEntity(flag,HttpStatus.OK);
  }



}
