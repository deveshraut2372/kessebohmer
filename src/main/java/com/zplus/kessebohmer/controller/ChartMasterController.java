package com.zplus.kessebohmer.controller;

import com.zplus.kessebohmer.dto.req.ChartMasterReq;
import com.zplus.kessebohmer.model.FreeFoldChartMaster;
import com.zplus.kessebohmer.service.ChartMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/Chart_Master")
@CrossOrigin(origins = "*")
public class ChartMasterController {

  @Autowired
  private ChartMasterService chartMasterService;



  @PostMapping("/save")
  public ResponseEntity createChartMaster(@RequestBody ChartMasterReq chartMasterReq) {
    Boolean flag = chartMasterService.createChartMaster(chartMasterReq);
    if (Boolean.TRUE.equals(flag)) {
      return new ResponseEntity(flag, HttpStatus.CREATED);
    } else {
      return new ResponseEntity(flag, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  @PutMapping("/update")
  public ResponseEntity updateChartMaster(@RequestBody ChartMasterReq chartMasterReq) {
    Boolean flag = chartMasterService.updateChartMaster(chartMasterReq);
    if (Boolean.TRUE.equals(flag)) {
      return new ResponseEntity(flag, HttpStatus.CREATED);
    }else{
      return new ResponseEntity(flag, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  @GetMapping
  public ResponseEntity getAllChartMaster() {

    System.out.println("  get All chart ");
    List list = chartMasterService.getAllChartMaster();
    return new ResponseEntity(list, HttpStatus.CREATED);
  }

  @GetMapping(value = "/editChartMaster/{chartId}")
  public ResponseEntity editChartMaster(@PathVariable String chartId) {
    FreeFoldChartMaster freeFoldChartMaster =new FreeFoldChartMaster();
    freeFoldChartMaster =chartMasterService.editChartMaster(chartId);
    if (freeFoldChartMaster != null) {
      return new ResponseEntity(freeFoldChartMaster, HttpStatus.OK);
    } else {
      return new ResponseEntity(freeFoldChartMaster, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  @GetMapping(value = "/getActiveList")
  public ResponseEntity getActiveChartMaster() {
    List list = chartMasterService.getActiveChartMaster();
    return new ResponseEntity(list, HttpStatus.OK);
  }

  @DeleteMapping("/deleteChartMasterDetails/{chartId}")
  private ResponseEntity deleteChartMasterDetails(@PathVariable String chartId) {
    Boolean flag = chartMasterService.deleteChartMasterDetails(chartId);
    return new ResponseEntity(flag, HttpStatus.OK);

  }

}
