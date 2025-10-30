package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//import com.zplus.dto.req.ServiceReqDto;
//import com.zplus.dto.res.ServiceMasterRes;
//import com.zplus.service.ServiceMasterService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@CrossOrigin("*")
//@RequestMapping(value = "/service_master")
//public class ServiceMasterController {
//
//    @Autowired
//    private ServiceMasterService serviceMasterService;
//
//    @PostMapping
//    public ResponseEntity createServiceMaster(@RequestBody ServiceReqDto serviceReqDto) {
//        Boolean flag = serviceMasterService.createServiceMaster(serviceReqDto);
//        if (Boolean.TRUE.equals(flag)) {
//            return new ResponseEntity(flag, HttpStatus.CREATED);
//        } else {
//            return new ResponseEntity(flag, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//    @PutMapping
//    public ResponseEntity updateServiceMaster(@RequestBody ServiceReqDto serviceReqDto) {
//        Boolean flag = serviceMasterService.updateServiceMaster(serviceReqDto);
//        if (Boolean.TRUE.equals(flag)) {
//            return new ResponseEntity(flag, HttpStatus.CREATED);
//        } else {
//            return new ResponseEntity(flag, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//    @GetMapping
//    public ResponseEntity getAllServiceMaster() {
//        List list = serviceMasterService.getAllServiceMaster();
//        return new ResponseEntity(list, HttpStatus.CREATED);
//    }
//    @GetMapping(value = "/editServiceMaster/{serviceId}")
//    public ResponseEntity editServiceMaster(@PathVariable Integer serviceId) {
//        ServiceMasterRes serviceMasterRes = serviceMasterService.editServiceMaster(serviceId);
//        if (serviceMasterRes != null) {
//            return new ResponseEntity(serviceMasterRes, HttpStatus.OK);
//        } else {
//            return new ResponseEntity(serviceMasterRes, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//    @GetMapping(value = "/getActiveList")
//    public ResponseEntity getActiveServiceMaster()
//    {
//        List list = serviceMasterService.getActiveServiceMaster();
//        return new ResponseEntity(list,HttpStatus.OK);
//    }
//    @DeleteMapping("/deleteServiceMasterDetails/{adminId}")
//    private ResponseEntity deleteServiceMasterDetails(@PathVariable Integer adminId) {
//        Boolean flag = serviceMasterService.deleteServiceMasterDetails(adminId);
//        return new ResponseEntity(flag, HttpStatus.OK);
//
//    }
//}
