package com.zplus.kessebohmer.controller;


import com.zplus.kessebohmer.Exception.FreeLiftException;
import com.zplus.kessebohmer.dto.HeightCheckReq;
import com.zplus.kessebohmer.dto.req.FreeLiftConfiguratorReq;
import com.zplus.kessebohmer.dto.req.FreeLiftConfiguratorResultRes;
import com.zplus.kessebohmer.dto.req.WidthCheckReq;
import com.zplus.kessebohmer.dto.res.FreeLiftConfiguratorRes;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.service.FreeLiftConfiguratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value = "/Free_Lift_Configurator_Master")
public class FreeLiftConfiguratorController {


  @Autowired
  private FreeLiftConfiguratorService freeLiftConfiguratorService;


  @PostMapping(value = "/Find_Free_Lift_Configurator")
  public ResponseEntity findFreeLiftConfigurator(@RequestBody FreeLiftConfiguratorReq freeLiftConfiguratorReq) throws FreeLiftException {
    FreeLiftConfiguratorRes freeLiftConfiguratorRes = new FreeLiftConfiguratorRes();
    Double weight = 0.0;
//    weight=freeLiftConfiguratorService.findFreeLiftConfigurator(freeLiftConfiguratorReq);
    freeLiftConfiguratorRes = freeLiftConfiguratorService.findFreeLiftConfigurators(freeLiftConfiguratorReq);
    return new ResponseEntity(freeLiftConfiguratorRes, HttpStatus.OK);
  }

  @GetMapping(value = "/getFree_Lift_Coonfigurator")
  public ResponseEntity getFree_Lift_Coonfigurator(@RequestBody FreeLiftConfiguratorRes freeLiftConfiguratorRes)
  {
    List<FreeLiftConfiguratorResultRes> freeLiftConfiguratorResultResList=new ArrayList<>();
    freeLiftConfiguratorResultResList=freeLiftConfiguratorService.getFree_Lift_Coonfigurator(freeLiftConfiguratorRes);
    return new ResponseEntity(freeLiftConfiguratorResultResList, HttpStatus.OK);
  }

  @PostMapping("/checkHeight")
  public ResponseEntity checkHeight(@RequestBody HeightCheckReq heightCheckReq )
  {
    Message message=new Message();
    message=freeLiftConfiguratorService.checkHeight(heightCheckReq);
    return new ResponseEntity( message,HttpStatus.OK);
  }


  @PostMapping("/checkWidth")
  public ResponseEntity checkWidth(@RequestBody WidthCheckReq widthCheckReq )
  {
    Message message=new Message();
    message=freeLiftConfiguratorService.checkWidth(widthCheckReq);
    return new ResponseEntity( message,HttpStatus.OK);
  }


}
