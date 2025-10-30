package com.zplus.kessebohmer.controller;


import com.zplus.kessebohmer.dto.req.FooterMasterReqDto;
import com.zplus.kessebohmer.dto.req.FrontTypeReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FooterMaster;
import com.zplus.kessebohmer.model.FrontTypeMaster;
import com.zplus.kessebohmer.service.FrontTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value = "/front_Type_Master")
public class FrontTypeController {

  @Autowired
  private FrontTypeService frontTypeService;


  @PostMapping("/saveFrontType")
  public ResponseEntity saveFrontType(@RequestBody FrontTypeReq frontTypeReq) {

    Message message = frontTypeService.saveFrontType(frontTypeReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.CREATED);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @PutMapping("/updateFrontType")
  public ResponseEntity updateFrontType(@RequestBody FrontTypeReq frontTypeReq) {
    System.out.println("  updateFrontType req ="+frontTypeReq.toString());
    Message message = frontTypeService.updateFrontType(frontTypeReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.OK);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/getAllListfrontType")
  public ResponseEntity getAllListFooterMaster() {
    System.out.println(" Get All Front Type Chart ");
    List<FrontTypeMaster> frontTypeMasterList=frontTypeService.getAllListfrontType();
    return new ResponseEntity(frontTypeMasterList, HttpStatus.OK);
  }


  @GetMapping(value = "/getByFrontType/{frontTypeId}")
  public ResponseEntity getByFrontType(@PathVariable("frontTypeId") String frontTypeId)
  {
    FrontTypeMaster frontTypeMaster=frontTypeService.getByFrontType(frontTypeId);
    return new ResponseEntity(frontTypeMaster,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllActiveFrontType")
  public ResponseEntity getAllActiveFrontType()
  {
    System.out.println(" Get All Front Type  ");
    List<FrontTypeMaster> frontTypeMasterList=frontTypeService.getAllActiveFrontType();
    return new ResponseEntity(frontTypeMasterList,HttpStatus.OK);
  }

  @DeleteMapping("/deleteById/{frontTypeId}")
  public ResponseEntity deleteById(@PathVariable String frontTypeId)
  {
    Boolean flag=frontTypeService.deleteById(frontTypeId);
    return new ResponseEntity(flag,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllByOpenType/{openType}")
  public ResponseEntity getAllByOpenType(@PathVariable("openType") String openType)
  {
    System.out.println(" Get All Front Type  BY OpenTYpe  ");
    List<FrontTypeMaster> frontTypeMasterList=frontTypeService.getAllByOpenType(openType);
    return new ResponseEntity(frontTypeMasterList,HttpStatus.OK);
  }
}
