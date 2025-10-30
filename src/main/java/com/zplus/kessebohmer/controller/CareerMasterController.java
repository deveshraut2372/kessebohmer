package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//import com.zplus.dto.req.CareerMasterReqDto;
//import com.zplus.kessebohmer.model.CareerMaster;
//import com.zplus.service.CareerMasterService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@CrossOrigin("*")
//@RequestMapping(value = "/Career_Master")
//public class CareerMasterController {
//
//
//    @Autowired
//    private CareerMasterService careerMasterService;
//
//    @PostMapping(value = "/createCareerMaster")
//    public ResponseEntity createCareerMaster(@RequestBody CareerMasterReqDto careerMasterReqDto) {
//        Boolean flag = careerMasterService.createCareerMaster(careerMasterReqDto);
//        if (Boolean.TRUE.equals(flag)) {
//            return new ResponseEntity(flag, HttpStatus.CREATED);
//        } else {
//            return new ResponseEntity(flag, HttpStatus.BAD_REQUEST);
//        }
//    }
//
//    @PutMapping(value = "/updateCareerMaster")
//    public ResponseEntity updateCareerMaster(@RequestBody CareerMasterReqDto careerMasterReqDto) {
//        Boolean flag = careerMasterService.updateCareerMaster(careerMasterReqDto);
//        if (Boolean.TRUE.equals(flag)) {
//            return new ResponseEntity(flag, HttpStatus.OK);
//        } else {
//            return new ResponseEntity(flag, HttpStatus.BAD_REQUEST);
//        }
//    }
//
//    @GetMapping(value = "/getAllCareerMaster")
//    public ResponseEntity getAllCareerMaster() {
//        List list = careerMasterService.getAllCareerMaster();
//        return new ResponseEntity(list, HttpStatus.OK);
//    }
//
//    @GetMapping(value = "/getActiveCareerMasterList")
//    public ResponseEntity getActiveCareerMasterList()
//    {
//        List list = careerMasterService.getActiveCareerMasterList();
//        return new ResponseEntity(list,HttpStatus.OK);
//    }
//
//    @GetMapping(value = "/getCareerMasterById/{careerId}")
//    public ResponseEntity getCareerMasterById(@PathVariable("careerId") Integer careerId) {
//        CareerMaster careerMaster = careerMasterService.getCareerMasterById(careerId);
//        return new ResponseEntity(careerMaster, HttpStatus.OK);
//    }
//
//
//    @DeleteMapping("/deleteCareerMasterDetails/{careerId}")
//    private ResponseEntity deleteCareerMasterDetails(@PathVariable Integer careerId) {
//        Boolean flag = careerMasterService.deleteCareerMasterDetails(careerId);
//        return new ResponseEntity(flag, HttpStatus.OK);
//
//    }
//
//}
