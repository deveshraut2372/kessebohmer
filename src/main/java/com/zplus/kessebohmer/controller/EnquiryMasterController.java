package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//import com.zplus.dto.req.EnquiryMasterReqDto;
//import com.zplus.dto.res.EnquiryResDto;
//import com.zplus.service.EnquiryMasterService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@CrossOrigin(origins = "*")
//@RequestMapping(value = "/enquiry_master")
//public class EnquiryMasterController {
//
//    //Done
//    @Autowired
//    private EnquiryMasterService enquiryMasterService;
//
//    @PostMapping("/createEnquiryMaster")
//    public ResponseEntity createEnquiryMaster(@RequestBody EnquiryMasterReqDto enquiryMasterReqDto) {
//        Boolean flag = enquiryMasterService.createEnquiryMaster(enquiryMasterReqDto);
//        return new ResponseEntity(flag, HttpStatus.OK);
//    }
//
//    @PutMapping("/updateEnquiryMaster")
//    public ResponseEntity updateEnquiryMaster(@RequestBody EnquiryMasterReqDto  enquiryMasterReqDto) {
//        Boolean flag = enquiryMasterService.updateEnquiryMaster(enquiryMasterReqDto);
//        return new ResponseEntity(flag, HttpStatus.OK);
//    }
//
//    @GetMapping(value = "getByEnquiryId/{enquiryId}")
//    public ResponseEntity getByEnquiryId(@PathVariable Integer enquiryId) {
//        EnquiryResDto enquiryResDto = enquiryMasterService.getByEnquiryId(enquiryId);
//        return new ResponseEntity(enquiryResDto, HttpStatus.OK);
//    }
//
//    @GetMapping(value = "getAllEnquiryMaster")
//    public ResponseEntity getAllEnquiryMaster() {
//        List list = enquiryMasterService.getAllEnquiryMaster();
//        return new ResponseEntity(list, HttpStatus.OK);
//    }
//
//    @DeleteMapping("/deleteById/{enquiryId}")
//    public ResponseEntity deleteById(@PathVariable Integer enquiryId)
//    {
//        Boolean flag=enquiryMasterService.deleteById(enquiryId);
//        return new ResponseEntity(flag,HttpStatus.OK);
//    }
//
//}
