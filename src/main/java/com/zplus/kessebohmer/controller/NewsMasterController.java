package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//import com.zplus.dto.req.NewsMasterReqDto;
//import com.zplus.kessebohmer.model.NewsMaster;
//import com.zplus.service.NewsMasterService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@CrossOrigin("*")
//@RequestMapping(value = "/news_master")
//public class NewsMasterController {
//
//    @Autowired
//    private NewsMasterService newsMasterService;
//
//    @PostMapping("/saveNewsMaster")
//    public ResponseEntity saveNewsMaster(@RequestBody NewsMasterReqDto newsMasterReqDto) {
//        Boolean flag = newsMasterService.saveNewsMaster(newsMasterReqDto);
//        return new ResponseEntity(flag, HttpStatus.CREATED);
//    }
//
//    @PutMapping("/updateNewsMaster")
//    public ResponseEntity updateNewsMaster(@RequestBody NewsMasterReqDto newsMasterReqDto) {
//        Boolean flag = newsMasterService.updateNewsMaster(newsMasterReqDto);
//        return new ResponseEntity(flag, HttpStatus.OK);
//    }
//    @GetMapping("/getAllListNewsMaster")
//    public ResponseEntity getAllListNewsMaster() {
//        List<NewsMaster> newsMasterList = newsMasterService.getAllListNewsMaster();
//        return new ResponseEntity(newsMasterList, HttpStatus.OK);
//
//    }
//    @GetMapping("/getByNewsId/{newsId}")
//    public ResponseEntity getByNewsId(@PathVariable Integer newsId) {
//        NewsMaster newsMaster= newsMasterService.getByNewsId(newsId);
//        return new ResponseEntity(newsMaster, HttpStatus.OK);
//    }
//    @GetMapping(value = "/getActiveListNewsMaster")
//    private ResponseEntity getActiveListNewsMaster() {
//        List list = newsMasterService.getActiveListNewsMaster();
//        return new ResponseEntity(list, HttpStatus.OK);
//    }
//    @DeleteMapping("/deleteNewsMasterDetails/{newsId}")
//    private ResponseEntity deleteNewsMasterDetails(@PathVariable Integer newsId) {
//        Boolean flag = newsMasterService.deleteNewsMasterDetails(newsId);
//        return new ResponseEntity(flag, HttpStatus.OK);
//
//    }
//}
