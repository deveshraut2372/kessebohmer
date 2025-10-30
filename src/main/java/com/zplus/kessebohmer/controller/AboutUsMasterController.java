package com.zplus.kessebohmer.controller;

import com.zplus.kessebohmer.dto.req.AboutUsMasterReqDto;
import com.zplus.kessebohmer.service.AboutUsMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins ="*")
@RequestMapping(value ="/about_us_master")
public class AboutUsMasterController {

    @Autowired
    private AboutUsMasterService aboutUsMasterService;

    @PostMapping(value = "/createAboutUs")
    public ResponseEntity createAboutUs(@RequestBody AboutUsMasterReqDto aboutUsMasterReqDto) {
        Boolean flag = aboutUsMasterService.create(aboutUsMasterReqDto);
        return new ResponseEntity(flag, HttpStatus.OK);
    }

    @PutMapping(value = "/updateAboutUs")
    public ResponseEntity updateAboutUs(@RequestBody AboutUsMasterReqDto aboutUsMasterReqDto) {
        Boolean flag = aboutUsMasterService.update(aboutUsMasterReqDto);
        return new ResponseEntity(flag, HttpStatus.OK);
    }

    @GetMapping(value = "getByAboutUsId/{aboutUsId}")
    public ResponseEntity getByAboutUsId(@PathVariable String aboutUsId) {
        com.zplus.kessebohmer.model.AboutUsMaster aboutUsMaster = aboutUsMasterService.getByAboutUsId(aboutUsId);
        return new ResponseEntity(aboutUsMaster, HttpStatus.OK);
    }

    @GetMapping(value = "getAllAboutUs")
    public ResponseEntity getAllAboutUs() {
      System.out.println("  get All AboutUs ");
        List list = aboutUsMasterService.getAllAboutUs();
        return new ResponseEntity(list, HttpStatus.OK);
    }

    @GetMapping(value = "/activeAboutUs")
    public ResponseEntity activeAboutUs() {

      System.out.println("  get All AboutUs ");
        List list = aboutUsMasterService.activeAboutUs();
        return new ResponseEntity(list, HttpStatus.OK);
    }
    @DeleteMapping(value = "/deleteById/{aboutUsId}")
    public ResponseEntity deleteById(@PathVariable String aboutUsId)
    {
        Boolean flag=aboutUsMasterService.deleteById(aboutUsId);
        return new ResponseEntity(flag,HttpStatus.OK);
    }

}
