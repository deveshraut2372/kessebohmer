package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//import com.zplus.dto.req.AchievementReqDto;
//import com.zplus.dto.res.Message;
//import com.zplus.kessebohmer.model.AchievementMaster;
//import com.zplus.service.AchievementService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@CrossOrigin("*")
//@RequestMapping("/achievement_master")
//public class AchievementController {
//    @Autowired
//    private AchievementService achievementService;
//
//    @PostMapping
//    public ResponseEntity createAchievementMaster(@RequestBody AchievementReqDto achievementReqDto) {
//        Message message = new Message();
//        Boolean flag = achievementService.createAchievementMaster(achievementReqDto);
//        if (Boolean.TRUE.equals(flag)) {
//            message.setMessage("Achievement Create");
//            message.setFlag(flag);
//            return new ResponseEntity(message, HttpStatus.CREATED);
//        } else {
//            message.setMessage("Achievement is Not Create");
//            message.setFlag(flag);
//            return new ResponseEntity(message, HttpStatus.INTERNAL_SERVER_ERROR);
//         }
//    }
//
//    @PutMapping
//    public ResponseEntity updateAchievementMaster(@RequestBody AchievementReqDto achievementReqDto) {
//        Message message = new Message();
//        Boolean flag = achievementService.updateAchievementMaster(achievementReqDto);
//        if (Boolean.TRUE.equals(flag)) {
//            message.setMessage("Achievement update");
//            message.setFlag(flag);
//            return new ResponseEntity(message, HttpStatus.CREATED);
//        } else {
//            message.setMessage("Achievement is Not update");
//            message.setFlag(flag);
//            return new ResponseEntity(message, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//    @GetMapping
//    public ResponseEntity getAllAchievementMaster() {
//        List list = achievementService.getAllAchievementMaster();
//        return new ResponseEntity(list, HttpStatus.OK);
//    }
//    @GetMapping(value = "/getAchievementList")
//    public ResponseEntity getAchievementList()
//    {
//        List list = achievementService.getAchievementList();
//        return new ResponseEntity(list,HttpStatus.OK);
//    }
//    @GetMapping(value = "getByAchievementId/{achievementId}")
//    public ResponseEntity getByAchievementId(@PathVariable Integer achievementId) {
//        AchievementMaster achievementMaster = achievementService.getByAchievementId(achievementId);
//        return new ResponseEntity(achievementMaster, HttpStatus.OK);
//    }
//    @DeleteMapping("/deleteById/{achievementId}")
//    public ResponseEntity deleteById(@PathVariable Integer achievementId)
//    {
//        Message message = new Message();
//        Boolean flag = achievementService.deleteById(achievementId);
//        if (Boolean.TRUE.equals(flag)) {
//            message.setMessage("record delete");
//            message.setFlag(flag);
//            return new ResponseEntity(message, HttpStatus.CREATED);
//        } else {
//            message.setMessage("Record not delete");
//            message.setFlag(flag);
//            return new ResponseEntity(message, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//
//}
