package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//import com.zplus.dto.req.VideoMasterReqDto;
//import com.zplus.kessebohmer.model.VideoMaster;
//import com.zplus.service.VideoMasterService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@CrossOrigin("*")
//@RequestMapping("/video_master")
//public class VideoMasterController {
//
//    @Autowired
//    private VideoMasterService videoMasterService;
//
//
//    @PostMapping
//    public ResponseEntity create(@RequestBody VideoMasterReqDto videoMasterReqDto){
//        boolean flag=videoMasterService.create(videoMasterReqDto);
//        if(flag) {
//            return new ResponseEntity(flag, HttpStatus.OK);
//        }else {
//            return new ResponseEntity(flag,HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//
//    @PutMapping
//    public ResponseEntity update(@RequestBody VideoMasterReqDto videoMasterReqDto){
//        boolean flag=videoMasterService.update(videoMasterReqDto);
//        if(flag) {
//            return new ResponseEntity(flag, HttpStatus.OK);
//        }else {
//            return new ResponseEntity(flag,HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//    @GetMapping(value = "getByVideoId/{videoId}")
//    public ResponseEntity getByVideoId(@PathVariable Integer videoId) {
//        VideoMaster videoMaster = videoMasterService.getByVideoId(videoId);
//        return new ResponseEntity(videoMaster, HttpStatus.OK);
//    }
//
//    @GetMapping(value = "getAllVideoMaster")
//    public ResponseEntity getAllVideoMaster() {
//        List list = videoMasterService.getAllVideoMaster();
//        return new ResponseEntity(list, HttpStatus.OK);
//    }
//    @GetMapping("/activeVideoMaster")
//    public ResponseEntity activeVideoMaster() {
//        List list = videoMasterService.activeVideoMaster();
//
//        return new ResponseEntity(list, HttpStatus.OK);
//    }
//    @DeleteMapping("/deleteVideoMaster/{videoId}")
//    public ResponseEntity deleteVideoMaster(@PathVariable Integer videoId) {
//        Boolean flag = videoMasterService.deleteVideoMaster(videoId);
//
//        return new ResponseEntity(flag, HttpStatus.OK);
//    }
//
//}
