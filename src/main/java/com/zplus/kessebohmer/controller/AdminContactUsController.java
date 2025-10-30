package com.zplus.kessebohmer.controller;


import com.zplus.kessebohmer.dto.req.AdminContactUsReq;
import com.zplus.kessebohmer.model.AdminContactUsMaster;
import com.zplus.kessebohmer.service.AdminContactUsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value = "/Admin_contact_us_master")
public class AdminContactUsController {

  @Autowired
  private AdminContactUsService adminContactUsService;


  @PostMapping("/save")
  public ResponseEntity admincreateContactUs(@RequestBody AdminContactUsReq adminContactUsReq) {
    Boolean flag = adminContactUsService.admincreateContactUs(adminContactUsReq);
    if (Boolean.TRUE.equals(flag)) {
      return new ResponseEntity(flag, HttpStatus.CREATED);
    } else {
      return new ResponseEntity(flag, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  @PutMapping("/update")
  public ResponseEntity adminupdateContactUs(@RequestBody AdminContactUsReq adminContactUsReq) {
    Boolean flag = adminContactUsService.adminupdateContactUs(adminContactUsReq);
    if (Boolean.TRUE.equals(flag)) {
      return new ResponseEntity(flag, HttpStatus.CREATED);
    } else {
      return new ResponseEntity(flag, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }


  @GetMapping(value = "/getAllAdminContactUsMaster")
  public ResponseEntity getAllAdminContactUsMaster() {
    List list = adminContactUsService.getAllAdminContactUsMaster();
    return new ResponseEntity(list, HttpStatus.CREATED);
  }

  @GetMapping(value = "/editAdminContactUsMaster/{adminContactUsId}")
  public ResponseEntity editAdminContactUsMaster(@PathVariable String adminContactUsId) {
    com.zplus.kessebohmer.model.AdminContactUsMaster adminContactUsMaster = adminContactUsService.editAdminContactUsMaster(adminContactUsId);
    if (adminContactUsMaster != null) {
      return new ResponseEntity(adminContactUsMaster, HttpStatus.OK);
    } else {
      return new ResponseEntity(adminContactUsMaster, HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  @GetMapping
  public ResponseEntity getActiveAdminContactUsMaster() {
    AdminContactUsMaster adminContactUsMaster =new AdminContactUsMaster();
    adminContactUsMaster=adminContactUsService.getActiveAdminContactUsMaster();
    return new ResponseEntity(adminContactUsMaster, HttpStatus.OK);
  }

  @DeleteMapping("/deleteAdminContactMasterDetails/{adminContactUsId}")
  private ResponseEntity deleteAdminContactMasterDetails(@PathVariable String adminContactUsId) {
    Boolean flag = adminContactUsService.deleteAdminContactMasterDetails(adminContactUsId);
    return new ResponseEntity(flag, HttpStatus.OK);

  }

}
