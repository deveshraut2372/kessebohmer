package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//import com.zplus.dto.req.TestimonialMasterReqDto;
//import com.zplus.kessebohmer.model.TestimonialMaster;
//import com.zplus.service.TestimonialMasterService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@CrossOrigin(origins = "*")
//@RequestMapping(value = "/Testimonial")
//public class TestimonialMasterController {
//
//    @Autowired
//    TestimonialMasterService testimonialMasterService;
//
//
//
//    @PostMapping(value = "/saveTestimonial")
//    public ResponseEntity saveTestimonial(@RequestBody TestimonialMasterReqDto testimonialMasterReqDto)
//    {
//        Boolean flag=testimonialMasterService.saveTestimonial(testimonialMasterReqDto);
//
//        if(flag)
//            return new ResponseEntity(flag, HttpStatus.OK);
//        else
//            return new ResponseEntity(flag,HttpStatus.BAD_REQUEST);
//
//    }
//
//    @PutMapping(value = "/updateTestimonial")
//    public ResponseEntity updateTestimonial(@RequestBody TestimonialMasterReqDto testimonialMasterReqDto)
//    {
//        Boolean flag=testimonialMasterService.updateTestimonial(testimonialMasterReqDto);
//
//        if(flag)
//            return new ResponseEntity(flag, HttpStatus.OK);
//        else
//            return new ResponseEntity(flag,HttpStatus.BAD_REQUEST);
//
//    }
//
//    @GetMapping(value = "/getAllTestimonial")
//    public ResponseEntity getAllTestimonial()
//    {
//        List<TestimonialMaster> testimonialMasterList=testimonialMasterService.getAllTestimonial();
//
//        return new ResponseEntity(testimonialMasterList,HttpStatus.OK);
//    }
//
//    @GetMapping(value = "/getAllActiveTestimonial")
//    public ResponseEntity getAllActiveTestimonial()
//    {
//        List<TestimonialMaster> testimonialMasterList=testimonialMasterService.getAllActiveTestimonial();
//
//        return new ResponseEntity(testimonialMasterList,HttpStatus.OK);
//    }
//
//    @GetMapping(value = "/getByTestimonialId/{testimonialId}")
//    public ResponseEntity getByTestimonialId(@PathVariable("testimonialId") Integer testimonialId)
//    {
//        TestimonialMaster testimonialMaster=testimonialMasterService.getByTestimonialId(testimonialId);
//        return new ResponseEntity(testimonialMaster,HttpStatus.OK);
//    }
//}
