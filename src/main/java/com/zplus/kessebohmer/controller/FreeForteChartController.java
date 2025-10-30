package com.zplus.kessebohmer.controller;

import com.zplus.kessebohmer.dto.req.FreeFoldChartReq;
import com.zplus.kessebohmer.dto.req.FreeForteChartReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeFoldChartMaster;
import com.zplus.kessebohmer.model.FreeForteChartMaster;
import com.zplus.kessebohmer.service.FreeFoldChartService;
import com.zplus.kessebohmer.service.FreeForteChartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(name = "/Free_Forte_Chart_Master")
@CrossOrigin(origins = "*")
public class FreeForteChartController {

  @Autowired
  private FreeForteChartService freeForteChartService;



  @PostMapping("/saveFreeForteChart")
  public ResponseEntity saveFreeForteChart(@RequestBody FreeForteChartReq freeForteChartReq) {

    Message message = freeForteChartService.saveFreeForteChart(freeForteChartReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.CREATED);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @PutMapping("/updateFreeForteChart")
  public ResponseEntity updateFreeForteChart(@RequestBody FreeForteChartReq freeForteChartReq) {
    Message message = freeForteChartService.updateFreeForteChart(freeForteChartReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.OK);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/getAllListFreeForteChart")
  public ResponseEntity getAllListFreeForteChart() {
    System.out.println("  get All Free Forte Chart");
    List<FreeForteChartMaster> freeForteChartMasters=freeForteChartService.getAllListFreeForteChart();
    return new ResponseEntity(freeForteChartMasters, HttpStatus.OK);
  }



  @GetMapping(value = "/getByFreeForteChart/{freeForteId}")
  public ResponseEntity getByFreeForteChart(@PathVariable("freeForteId") String freeForteId)
  {
    FreeForteChartMaster freeForteChartMaster=freeForteChartService.getByFreeForteChart(freeForteId);
    return new ResponseEntity(freeForteChartMaster,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllActiveFreeForteChart")
  public ResponseEntity getAllActiveFreeForteChart()
  {
    System.out.println(" Get All  Free Forte Chart ");
    List<FreeForteChartMaster> freeForteChartMasters=freeForteChartService.getAllActiveFreeForteChart();
    return new ResponseEntity(freeForteChartMasters,HttpStatus.OK);
  }

  @DeleteMapping("/deleteByIdFreeForte/{freeForteId}")
  public ResponseEntity deleteById(@PathVariable String freeForteId)
  {
    Boolean flag=freeForteChartService.deleteById(freeForteId);
    return new ResponseEntity(flag,HttpStatus.OK);
  }



}
