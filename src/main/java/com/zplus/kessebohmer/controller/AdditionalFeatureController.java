package com.zplus.kessebohmer.controller;

import com.zplus.kessebohmer.dto.req.AdditionalFeatureReq;
import com.zplus.kessebohmer.dto.req.FooterMasterReqDto;
import com.zplus.kessebohmer.dto.res.AdditionalFeatureRes;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.AdditionalFeatureMaster;
import com.zplus.kessebohmer.model.FooterMaster;
import com.zplus.kessebohmer.service.AdditionalFeatureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/Additional_Feature")
@CrossOrigin(origins = "*")
public class AdditionalFeatureController {


  @Autowired
  private AdditionalFeatureService additionalFeatureService;


  @PostMapping("/saveAdditionalFeature")
  public ResponseEntity saveAdditionalFeature(@RequestBody AdditionalFeatureReq additionalFeatureReq) {

    Message message = additionalFeatureService.saveAdditionalFeature(additionalFeatureReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.CREATED);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @PutMapping("/updateAdditionalFeature")
  public ResponseEntity updateAdditionalFeature(@RequestBody AdditionalFeatureReq additionalFeatureReq) {

    Message message = additionalFeatureService.updateAdditionalFeature(additionalFeatureReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.OK);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/getAllListAdditionalFeature")
  public ResponseEntity getAllListAdditionalFeature() {
    List<AdditionalFeatureMaster> additionalFeatureMasterList=additionalFeatureService.getAllListAdditionalFeature();
    return new ResponseEntity(additionalFeatureMasterList, HttpStatus.OK);

  }


  @GetMapping(value = "/getByAdditionalFeatureId/{additionalFeatureId}")
  public ResponseEntity getByAdditionalFeatureId(@PathVariable("additionalFeatureId") String additionalFeatureId)
  {
    AdditionalFeatureMaster additionalFeatureMaster=additionalFeatureService.getByAdditionalFeatureId(additionalFeatureId);

    return new ResponseEntity(additionalFeatureMaster,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllActiveAdditionalFeatures")
  public ResponseEntity getAllActiveFooters()
  {
    AdditionalFeatureMaster additionalFeatureMaster=additionalFeatureService.getActiveAdditionalFeatureService();
    return new ResponseEntity(additionalFeatureMaster,HttpStatus.OK);
  }

  @DeleteMapping("/deleteById/{additionalFeatureId}")
  public ResponseEntity deleteById(@PathVariable String additionalFeatureId)
  {
    Boolean flag=additionalFeatureService.deleteById(additionalFeatureId);
    return new ResponseEntity(flag,HttpStatus.OK);
  }

  @GetMapping(value = "/getAdditionalFeatures/{openingType}/{frontType}")
  public ResponseEntity getAdditionalFeatures(@PathVariable("openingType") String openingType,@PathVariable("frontType") String frontType)
  {
    AdditionalFeatureRes additionalFeatureRes=additionalFeatureService.getAdditionalFeatures(openingType,frontType);
    return new ResponseEntity(additionalFeatureRes,HttpStatus.OK);
  }




}
