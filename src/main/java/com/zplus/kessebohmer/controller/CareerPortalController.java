package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//
//
//import com.zplus.dto.req.CareerPortalReqDto;
//import com.zplus.dto.res.CareerPortalRes;
//import com.zplus.service.CareerPortalService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@CrossOrigin("*")
//@RequestMapping(value = "/career_portal_master")
//public class CareerPortalController {
//
//    @Autowired
//    private CareerPortalService careerPortalService;
//
//    @PostMapping
//    public ResponseEntity createCareerPortal(@RequestBody CareerPortalReqDto careerPortalReqDto) {
//        Boolean flag = careerPortalService.createCareerPortal(careerPortalReqDto);
//        if (Boolean.TRUE.equals(flag)) {
//            return new ResponseEntity(flag, HttpStatus.CREATED);
//        } else {
//            return new ResponseEntity(flag, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//    @PutMapping
//    public ResponseEntity updateCareerPortal(@RequestBody CareerPortalReqDto careerPortalReqDto) {
//        Boolean flag = careerPortalService.updateCareerPortal(careerPortalReqDto);
//        if (Boolean.TRUE.equals(flag)) {
//            return new ResponseEntity(flag, HttpStatus.CREATED);
//        } else {
//            return new ResponseEntity(flag, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//    @GetMapping
//    public ResponseEntity getAllCareerPortalMaster() {
//        List list = careerPortalService.getAllCareerPortalMaster();
//        return new ResponseEntity(list, HttpStatus.CREATED);
//    }
//    @GetMapping(value = "/editCareerPortalMaster/{careerId}")
//    public ResponseEntity editCareerPortalMaster(@PathVariable Integer careerId) {
//        CareerPortalRes careerPortalRes = careerPortalService.editCareerPortalMaster(careerId);
//        if (careerPortalRes != null) {
//            return new ResponseEntity(careerPortalRes, HttpStatus.OK);
//        } else {
//            return new ResponseEntity(careerPortalRes, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//    @GetMapping(value = "/getActiveList")
//    public ResponseEntity getActiveCareerPortalMaster()
//    {
//        List list = careerPortalService.getActiveCareerPortalMaster();
//        return new ResponseEntity(list,HttpStatus.OK);
//    }
//    @DeleteMapping("/deleteCareerPortalMasterDetails/{careerId}")
//    private ResponseEntity deleteCareerPortalMasterDetails(@PathVariable Integer careerId) {
//        Boolean flag = careerPortalService.deleteCareerPortalMasterDetails(careerId);
//        return new ResponseEntity(flag, HttpStatus.OK);
//
//    }
//}
