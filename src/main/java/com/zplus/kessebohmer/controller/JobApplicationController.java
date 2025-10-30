package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//import com.zplus.dto.req.JobApplicationReqDto;
//import com.zplus.dto.res.JobApplicationResDto;
//import com.zplus.service.JobApplicationService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@CrossOrigin("*")
//@RequestMapping(value = "/job_application_master")
//public class JobApplicationController {
//
//    @Autowired
//    private JobApplicationService jobApplicationService;
//
//    @PostMapping
//    public ResponseEntity createJobApplicationMaster(@RequestBody JobApplicationReqDto jobApplicationReqDto) {
//        Boolean flag = jobApplicationService.createJobApplicationMaster(jobApplicationReqDto);
//        if (Boolean.TRUE.equals(flag)) {
//            return new ResponseEntity(flag, HttpStatus.CREATED);
//        } else {
//            return new ResponseEntity(flag, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//    @PutMapping
//    public ResponseEntity updateJobApplicationMaster(@RequestBody JobApplicationReqDto jobApplicationReqDto) {
//        Boolean flag = jobApplicationService.updateJobApplicationMaster(jobApplicationReqDto);
//        if (Boolean.TRUE.equals(flag)) {
//            return new ResponseEntity(flag, HttpStatus.CREATED);
//        } else {
//            return new ResponseEntity(flag, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//    @GetMapping
//    public ResponseEntity getAllJobApplicationMaster() {
//        List list = jobApplicationService.getAllJobApplicationMaster();
//        return new ResponseEntity(list, HttpStatus.CREATED);
//    }
//    @GetMapping(value = "/editJobApplicationMaster/{jobApplicationId}")
//    public ResponseEntity editJobApplicationMaster(@PathVariable Integer jobApplicationId) {
//        JobApplicationResDto jobApplicationResDto = jobApplicationService.editJobApplicationMaster(jobApplicationId);
//        if (jobApplicationResDto != null) {
//            return new ResponseEntity(jobApplicationResDto, HttpStatus.OK);
//        } else {
//            return new ResponseEntity(jobApplicationResDto, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//    @DeleteMapping("/deleteJobApplicationMasterDetails/{jobApplicationId}")
//    private ResponseEntity deleteJobApplicationMasterDetails(@PathVariable Integer jobApplicationId) {
//        Boolean flag = jobApplicationService.deleteJobApplicationMasterDetails(jobApplicationId);
//        return new ResponseEntity(flag, HttpStatus.OK);
//
//    }
//}
