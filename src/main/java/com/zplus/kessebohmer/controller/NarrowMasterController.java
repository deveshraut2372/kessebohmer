package com.zplus.kessebohmer.controller;

import com.zplus.kessebohmer.dto.req.GlassMasterReq;
import com.zplus.kessebohmer.dto.req.NarrowMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.dto.res.NarrowMasterRes;
import com.zplus.kessebohmer.model.GlassMaster;
import com.zplus.kessebohmer.model.NarrowMaster;
import com.zplus.kessebohmer.service.NarrowMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value = "/NarrowMaster")
public class NarrowMasterController {

  @Autowired
  private NarrowMasterService narrowMasterService;


  @PostMapping("/saveNarrowMaster")
  public ResponseEntity saveNarrowMaster(@RequestBody NarrowMasterReq narrowMasterReq) {
    Message message = narrowMasterService.saveNarrowMaster(narrowMasterReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.CREATED);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @PutMapping("/updateNarrowMaster")
  public ResponseEntity updateNarrowMaster(@RequestBody NarrowMasterReq narrowMasterReq) {

    Message message = narrowMasterService.updateNarrowMaster(narrowMasterReq);
    if(message.getFlag())
      return new ResponseEntity(message, HttpStatus.OK);
    else
      return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/getAllListNarrowMaster")
  public ResponseEntity getAllListNarrowMaster() {
    List<NarrowMaster> narrowMasterList=narrowMasterService.getAllListNarrowMaster();
//    List<NarrowMasterRes> narrowMasterResList=narrowMasterService.getAllListNarrowMaster();
    return new ResponseEntity(narrowMasterList, HttpStatus.OK);
  }


  @GetMapping(value = "/getByNarrowId/{narrowId}")
  public ResponseEntity getByNarrowId(@PathVariable("narrowId") String narrowId)
  {
    NarrowMaster narrowMaster=new NarrowMaster();
    narrowMaster=narrowMasterService.getByNarrowId(narrowId);
    return new ResponseEntity(narrowMaster,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllActiveNarrow/{frontType}")
  public ResponseEntity getAllActiveNarrow(@PathVariable("frontType") String frontType)
  {
    List<NarrowMaster> narrowMasterList=new ArrayList<>();
//    narrowMasterList=narrowMasterService.getAllActiveNarrow(frontType);
    return new ResponseEntity(narrowMasterList,HttpStatus.OK);
  }

  @GetMapping(value = "/getAllActiveNarrow")
  public ResponseEntity getAllActiveNarrow()
  {
    List<NarrowMaster> narrowMasterList=new ArrayList<>();
    narrowMasterList=narrowMasterService.getAllActiveNarrow();
    return new ResponseEntity(narrowMasterList,HttpStatus.OK);
  }

  @DeleteMapping("/deleteById/{narrowId}")
  public ResponseEntity deleteById(@PathVariable String narrowId)
  {
    Boolean flag=narrowMasterService.deleteById(narrowId);
    return new ResponseEntity(flag,HttpStatus.OK);
  }



}
