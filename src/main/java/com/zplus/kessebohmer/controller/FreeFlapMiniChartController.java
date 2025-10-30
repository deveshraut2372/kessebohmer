package com.zplus.kessebohmer.controller;

import com.zplus.kessebohmer.dto.req.FreeFlapMiniChartReq;
import com.zplus.kessebohmer.dto.req.FrontTypeReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeFlapMiniChartMaster;
import com.zplus.kessebohmer.model.FrontTypeMaster;
import com.zplus.kessebohmer.service.FreeFlapMiniChartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(name = "/Free_Flap_Mini_Chart")
@CrossOrigin(origins = "*")
public class FreeFlapMiniChartController {

  @Autowired
  private FreeFlapMiniChartService freeFlapMiniChartService;


  @PostMapping("/saveFreeFlapMiniChart")
  public ResponseEntity saveFreeFlapMiniChart(@RequestBody FreeFlapMiniChartReq freeFlapMiniChartReq) {
    Message message = freeFlapMiniChartService.saveFreeFlapMiniChart(freeFlapMiniChartReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.CREATED);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @PutMapping("/updateFreeFlapMiniChart")
  public ResponseEntity updateFreeFlapMiniChart(@RequestBody FreeFlapMiniChartReq freeFlapMiniChartReq) {
    Message message = freeFlapMiniChartService.updateFreeFlapMiniChart(freeFlapMiniChartReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.OK);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/getAllListFreeFlapMiniChart")
  public ResponseEntity getAllListFreeFlapMiniChart() {
    List<FreeFlapMiniChartMaster> freeFlapMiniChartMasterList=freeFlapMiniChartService.getAllListFreeFlapMiniChart();
    return new ResponseEntity(freeFlapMiniChartMasterList, HttpStatus.OK);
  }



  @GetMapping(value = "/getByFreeFlapMiniChart/{freeFlapMiniId}")
  public ResponseEntity getByFreeFlapMiniChart(@PathVariable("freeFlapMiniId") String freeFlapMiniId)
  {
    FreeFlapMiniChartMaster freeFlapMiniChartMaster=freeFlapMiniChartService.getByFreeFlapMiniChart(freeFlapMiniId);
    return new ResponseEntity(freeFlapMiniChartMaster,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllActiveFreeFlapMiniChart")
  public ResponseEntity getAllActiveFreeFlapMiniChart()
  {
    System.out.println("  get All Free Flap Mini chart");
    List<FreeFlapMiniChartMaster> freeFlapMiniChartMasterList=freeFlapMiniChartService.getAllActiveFreeFlapMiniChart();
    return new ResponseEntity(freeFlapMiniChartMasterList,HttpStatus.OK);
  }

  @DeleteMapping("/deleteByIdFreeFlap/{freeFlapMiniId}")
  public ResponseEntity deleteById(@PathVariable String freeFlapMiniId)
  {
    Boolean flag=freeFlapMiniChartService.deleteById(freeFlapMiniId);
    return new ResponseEntity(flag,HttpStatus.OK);
  }



}
