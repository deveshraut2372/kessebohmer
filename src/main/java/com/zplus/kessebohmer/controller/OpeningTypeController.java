package com.zplus.kessebohmer.controller;


import com.zplus.kessebohmer.dto.req.MaterialMasterReq;
import com.zplus.kessebohmer.dto.req.OpeningTypeReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.dto.res.OpeningTypeRes;
import com.zplus.kessebohmer.model.MaterialMaster;
import com.zplus.kessebohmer.model.OpeningTypeMaster;
import com.zplus.kessebohmer.service.OpeningTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value = "/Opening_Type_Master")
public class OpeningTypeController {

  @Autowired
  private OpeningTypeService openingTypeService;


  @PostMapping("/saveOpeningType")
  public ResponseEntity saveOpeningType(@RequestBody OpeningTypeReq openingTypeReq) {

    Message message = openingTypeService.saveOpeningType(openingTypeReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.CREATED);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @PutMapping("/updateOpeningType")
  public ResponseEntity updateOpeningType(@RequestBody OpeningTypeReq openingTypeReq) {

    System.out.println("  openingTypeReq  == "+openingTypeReq.toString());
    Message message = openingTypeService.updateOpeningType(openingTypeReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.OK);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/getAllListOpeningTypeMaster")
  public ResponseEntity getAllListMaterialMaster() {
    List<OpeningTypeMaster> openingTypeMasters=openingTypeService.getAllListOpeningTypeMaster();
    return new ResponseEntity(openingTypeMasters,HttpStatus.OK);
  }


  @GetMapping(value = "/getByOpeningTypeByOpeningTypeId/{openingTypeId}")
  public ResponseEntity getByOpeningTypeByOpeningTypeId(@PathVariable("openingTypeId") String openingTypeId)
  {
    OpeningTypeMaster openingTypeMaster =new OpeningTypeMaster();
    openingTypeMaster=openingTypeService.getByOpeningTypeByOpeningTypeId(openingTypeId);
    return new ResponseEntity(openingTypeMaster,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllActiveOpenTypes")
  public ResponseEntity getAllActiveOpenTypes()
  {
    List<OpeningTypeMaster> openingTypeMasterList=openingTypeService.getAllActiveOpenTypes();
    return new ResponseEntity(openingTypeMasterList,HttpStatus.OK);
  }

  @DeleteMapping("/deleteById/{openingTypeId}")
  public ResponseEntity deleteById(@PathVariable String openingTypeId)
  {
    Boolean flag=openingTypeService.deleteById(openingTypeId);
    return new ResponseEntity(flag,HttpStatus.OK);
  }

//  @GetMapping("/getHeightsByOpeningType/{openingTypeId}")
//  public ResponseEntity getHeightsByOpeningType(@PathVariable String openingTypeId)
//  {
//    OpeningTypeRes openingTypeRes=new OpeningTypeRes();
//    openingTypeRes=openingTypeService.getHeightsByOpeningType(openingTypeId);
//    return new ResponseEntity<>(openingTypeRes,HttpStatus.OK);
//  }

}
