package com.zplus.kessebohmer.controller;

import com.zplus.kessebohmer.dto.req.ContactUsReqDto;
import com.zplus.kessebohmer.service.ContactUsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value = "/contact_us_master")
public class ContactUsController {

    @Autowired
    private ContactUsService contactUsService;

    @PostMapping("/save")
    public ResponseEntity createContactUs(@RequestBody ContactUsReqDto contactUsReqDto) {
        Boolean flag = contactUsService.createContactUs(contactUsReqDto);
        if (Boolean.TRUE.equals(flag)) {
            return new ResponseEntity(flag, HttpStatus.CREATED);
        } else {
            return new ResponseEntity(flag, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/update")
    public ResponseEntity updateContactUsMaster(@RequestBody ContactUsReqDto contactUsReqDto) {
        Boolean flag = contactUsService.updateContactUsMaster(contactUsReqDto);
        if (Boolean.TRUE.equals(flag)) {
            return new ResponseEntity(flag, HttpStatus.CREATED);
        } else {
            return new ResponseEntity(flag, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity getAllContactUsMaster() {
        List list = contactUsService.getAllContactUsMaster();
        return new ResponseEntity(list, HttpStatus.CREATED);
    }

    @GetMapping(value = "/editContactUsMaster/{contactId}")
    public ResponseEntity editContactUsMaster(@PathVariable String contactId) {
        com.zplus.kessebohmer.model.ContactUsMaster contactUsMaster = contactUsService.editContactUsMaster(contactId);
        if (contactUsMaster != null) {
            return new ResponseEntity(contactUsMaster, HttpStatus.OK);
        } else {
            return new ResponseEntity(contactUsMaster, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(value = "/getActiveList")
    public ResponseEntity getActiveContactUsMaster() {
        List list = contactUsService.getActiveContactUsMaster();
        return new ResponseEntity(list, HttpStatus.OK);
    }

    @DeleteMapping("/deleteContactMasterDetails/{contactId}")
    private ResponseEntity deleteContactMasterDetails(@PathVariable String contactId) {
        Boolean flag = contactUsService.deleteContactMasterDetails(contactId);
        return new ResponseEntity(flag, HttpStatus.OK);

    }
}
