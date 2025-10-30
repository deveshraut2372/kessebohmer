package com.zplus.kessebohmer.controller;


import com.zplus.kessebohmer.dto.req.FreeSlideChartReq;
import com.zplus.kessebohmer.dto.req.FreeSwingChartReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeSlideChartMaster;
import com.zplus.kessebohmer.model.FreeSwingChartMaster;
import com.zplus.kessebohmer.service.FreeSwingChartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping(value = "Free_Swing_Chart_Master")
@CrossOrigin(origins ="*")
public class FreeSwingChartController {

  @Autowired
  private FreeSwingChartService freeSwingChartService;


  @PostMapping("/saveFreeSwingChart")
  public ResponseEntity saveFreeSwingChart(@RequestBody FreeSwingChartReq freeSwingChartReq) {

    Message message = freeSwingChartService.saveFreeSwingChart(freeSwingChartReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.CREATED);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @PutMapping("/updateFreeSwingChart")
  public ResponseEntity updateFreeSwingChart(@RequestBody FreeSwingChartReq freeSwingChartReq) {
    Message message = freeSwingChartService.updateFreeSwingChart(freeSwingChartReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.OK);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/getAllListFreeSwingChart")
  public ResponseEntity getAllListFreeSwingChart() {
    System.out.println(" Get All Free Swing Chart ");
    List<FreeSwingChartMaster> freeSwingChartMasters=freeSwingChartService.getAllListFreeSwingChart();
    return new ResponseEntity(freeSwingChartMasters, HttpStatus.OK);
  }



  @GetMapping(value = "/getByFreeSwingChart/{freeSwingId}")
  public ResponseEntity getByFreeSlideChart(@PathVariable("freeSwingId") String freeSwingId)
  {
    FreeSwingChartMaster freeSwingChartMaster=freeSwingChartService.getByFreeSwingChart(freeSwingId);
    return new ResponseEntity(freeSwingChartMaster,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllActiveFreeSwingChart")
  public ResponseEntity getAllActiveFreeSwingChart()
  {
    System.out.println(" Get All Free Swing Chart ");
    List<FreeSwingChartMaster> freeSwingChartMasters=freeSwingChartService.getAllActiveFreeSwingChart();
    return new ResponseEntity(freeSwingChartMasters,HttpStatus.OK);
  }

  @DeleteMapping("/deleteById/{freeSwingId}")
  public ResponseEntity deleteById(@PathVariable String freeSwingId)
  {
    Boolean flag=freeSwingChartService.deleteById(freeSwingId);
    return new ResponseEntity(flag,HttpStatus.OK);
  }




}
