package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//import com.zplus.dto.req.ServiceCountMasterReqDto;
//
//import com.zplus.dto.res.ServiceCountMasterResDto;
//import com.zplus.service.ServiceCountMasterService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@CrossOrigin(origins = "*")
//@RequestMapping(value = "/ServiceCount")
//public class ServiceCountMasterController {
//
//    @Autowired
//    private ServiceCountMasterService serviceCountMasterService;
//
//    @PostMapping(value = "/createServiceCountMasterService")
//    public ResponseEntity createserviceCountMaster(@RequestBody ServiceCountMasterReqDto serviceCountMasterReqDto) {
//        Boolean flag = serviceCountMasterService.createserviceCountMaster(serviceCountMasterReqDto);
//        if (Boolean.TRUE.equals(flag)) {
//            return new ResponseEntity(flag, HttpStatus.CREATED);
//        } else {
//            return new ResponseEntity(flag, HttpStatus.BAD_REQUEST);
//        }
//    }
//
//    @PutMapping(value = "/updateServiceCountMasterService")
//    public ResponseEntity updateServiceCountMasterService(@RequestBody ServiceCountMasterReqDto serviceCountMasterReqDto) {
//        Boolean flag = serviceCountMasterService.updateServiceCountMasterService(serviceCountMasterReqDto);
//        if (Boolean.TRUE.equals(flag)) {
//            return new ResponseEntity(flag, HttpStatus.OK);
//        } else {
//            return new ResponseEntity(flag, HttpStatus.BAD_REQUEST);
//        }
//    }
//
//    @GetMapping(value = "/getAllServiceCountMaster")
//    public ResponseEntity getAllServiceCountMaster() {
//        List list = serviceCountMasterService.getAllServiceCountMaster();
//        return new ResponseEntity(list, HttpStatus.OK);
//    }
//
//    @GetMapping(value = "/getServiceCountMasterByServiceCountId/{serviceCountId}")
//    public ResponseEntity getServiceCountMaster(@PathVariable Integer serviceCountId) {
//        ServiceCountMasterResDto serviceCountMasterResDto = serviceCountMasterService.getServiceCountMaster(serviceCountId);
//        if (serviceCountMasterResDto != null) {
//            return new ResponseEntity(serviceCountMasterResDto, HttpStatus.OK);
//        } else {
//            return new ResponseEntity(serviceCountMasterResDto, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//
//    @GetMapping(value = "/getActiveList")
//    public ResponseEntity getAllActiveServiceCountMaster()
//    {
//        List list = serviceCountMasterService.getAllActiveServiceCountMaster();
//        return new ResponseEntity(list,HttpStatus.OK);
//    }
//
//}
