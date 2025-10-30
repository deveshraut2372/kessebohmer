package com.zplus.kessebohmer.controller;

import com.zplus.kessebohmer.dto.req.FooterMasterReqDto;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.service.FooterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value = "/footer_Master")
public class FooterMasterController {

    @Autowired
    private FooterService footerService;


    @PostMapping("/saveFooterMaster")
    public ResponseEntity saveFooterMaster(@RequestBody FooterMasterReqDto footerMasterReqDto) {

        Message message = footerService.saveFooterMaster(footerMasterReqDto);
        if(message.getFlag())
            return new ResponseEntity(message, HttpStatus.CREATED);
        else
            return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
    }

    @PutMapping("/updateFooterMaster")
    public ResponseEntity updateFooterMaster(@RequestBody FooterMasterReqDto footerMasterReqDto) {

        Message message = footerService.updateFooterMaster(footerMasterReqDto);
        if(message.getFlag())
            return new ResponseEntity(message, HttpStatus.OK);
        else
            return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/getAllListFooterMaster")
    public ResponseEntity getAllListFooterMaster() {
        List<com.zplus.kessebohmer.model.FooterMaster> footerMasterList=footerService.getAllListFooterMaster();
        return new ResponseEntity(footerMasterList, HttpStatus.OK);

    }


    @GetMapping(value = "/getByFooterId/{footerId}")
    public ResponseEntity getByFooterId(@PathVariable("footerId") String footerId)
    {
        com.zplus.kessebohmer.model.FooterMaster footerMaster=footerService.getByFooterId(footerId);

        return new ResponseEntity(footerMaster,HttpStatus.OK);
    }

    @GetMapping(value = "/getAllActiveFooters")
    public ResponseEntity getAllActiveFooters()
    {
        com.zplus.kessebohmer.model.FooterMaster footerMaster=footerService.getAllActiveFooters();
        return new ResponseEntity(footerMaster,HttpStatus.OK);
    }

    @DeleteMapping("/deleteById/{footerId}")
    public ResponseEntity deleteById(@PathVariable String footerId)
    {
        Boolean flag=footerService.deleteById(footerId);
        return new ResponseEntity(flag,HttpStatus.OK);
    }

}
