package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//import com.zplus.dto.req.CareerApplyFormReqDto;
//import com.zplus.kessebohmer.model.CareerApplyForm;
//import com.zplus.service.CareerApplyFormService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping
//public class CareerApplyFormController {
//
//    @Autowired
//    private CareerApplyFormService careerApplyFormService;
//
//    @PostMapping(value = "/createCareerApplyForm")
//    public ResponseEntity createCareerApplyForm(@RequestBody CareerApplyFormReqDto careerApplyFormReqDto) {
//        Boolean flag = careerApplyFormService.createCareerApplyForm(careerApplyFormReqDto);
//        if (Boolean.TRUE.equals(flag)) {
//            return new ResponseEntity(flag, HttpStatus.CREATED);
//        } else {
//            return new ResponseEntity(flag, HttpStatus.BAD_REQUEST);
//        }
//    }
//
//    @PutMapping(value = "/updateCareerApplyForm")
//    public ResponseEntity updateCareerApplyForm(@RequestBody CareerApplyFormReqDto careerApplyFormReqDto) {
//        Boolean flag = careerApplyFormService.updateCareerApplyForm(careerApplyFormReqDto);
//        if (Boolean.TRUE.equals(flag)) {
//            return new ResponseEntity(flag, HttpStatus.OK);
//        } else {
//            return new ResponseEntity(flag, HttpStatus.BAD_REQUEST);
//        }
//    }
//
//    @GetMapping(value = "/getAllCareerApplyForm")
//    public ResponseEntity getAllCareerApplyForm() {
//        List list = careerApplyFormService.getAllCareerApplyForm();
//        return new ResponseEntity(list, HttpStatus.OK);
//    }
//
//    @GetMapping(value = "/getActiveCareerApplyForm")
//    public ResponseEntity getActiveCareerApplyForm()
//    {
//        List list = careerApplyFormService.getActiveCareerApplyForm();
//        return new ResponseEntity(list,HttpStatus.OK);
//    }
//
//    @GetMapping(value = "/getCareerApplyFormById/{careerApplyFormId}")
//    public ResponseEntity getCareerApplyFormById(@PathVariable("careerApplyFormId") Integer careerApplyFormId) {
//        CareerApplyForm careerApplyForm = careerApplyFormService.getCareerApplyFormById(careerApplyFormId);
//        return new ResponseEntity(careerApplyForm, HttpStatus.OK);
//    }
//
//    @GetMapping(value = "/getCareerApplyFormByCareerId/{careerId}")
//    public ResponseEntity getCareerApplyFormByCareerId(@PathVariable("careerId") Integer careerId) {
//        List<CareerApplyForm> careerApplyFormList = careerApplyFormService.getCareerApplyFormByCareerId(careerId);
//        return new ResponseEntity(careerApplyFormList, HttpStatus.OK);
//    }
//
//
//
//}
