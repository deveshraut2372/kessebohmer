package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//import com.zplus.dto.req.OurClientReqDto;
//import com.zplus.kessebohmer.model.OurClientMaster;
//import com.zplus.service.OurClientService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@CrossOrigin("*")
//@RequestMapping(value = "/our_client_master")
//public class OurClientMasterController {
//
//    @Autowired
//    private OurClientService ourClientService;
//
//    @PostMapping("/saveOurClientMaster")
//    public ResponseEntity saveOurClientMaster(@RequestBody OurClientReqDto ourClientReqDto) {
//        Boolean flag = ourClientService.saveOurClientMaster(ourClientReqDto);
//        return new ResponseEntity(flag, HttpStatus.CREATED);
//    }
//
//    @PutMapping("/updateOurClientMaster")
//    public ResponseEntity updateOurClientMaster(@RequestBody OurClientReqDto ourClientReqDto) {
//        Boolean flag = ourClientService.updateOurClientMaster(ourClientReqDto);
//        return new ResponseEntity(flag, HttpStatus.OK);
//    }
//
//    @GetMapping("/getAllListOurClientMaster")
//    public ResponseEntity getAllListOurClientMaster() {
//        List<OurClientMaster> ourClientMasterList = ourClientService.getAllListOurClientMaster();
//        return new ResponseEntity(ourClientMasterList, HttpStatus.OK);
//
//    }
//
//    @GetMapping("/getByOurClientId/{ourClientId}")
//    public ResponseEntity getByOurClientId(@PathVariable Integer ourClientId) {
//        OurClientMaster ourClientMaster = ourClientService.getByOurClientId(ourClientId);
//        return new ResponseEntity(ourClientMaster, HttpStatus.OK);
//    }
//
//    @GetMapping(value = "/getActiveListOurClientMaster")
//    private ResponseEntity getActiveListOurClientMaster() {
//        List list = ourClientService.getActiveListOurClientMaster();
//        return new ResponseEntity(list, HttpStatus.OK);
//
//    }
//}
