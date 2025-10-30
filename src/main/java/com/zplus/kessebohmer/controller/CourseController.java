package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//
//import com.zplus.kessebohmer.model.CourseMaster;
//import com.zplus.service.CourseMasterService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@CrossOrigin("*")
//@RequestMapping(value = "/course_master")
//public class CourseController {
//    @Autowired
//    private CourseMasterService courseMasterService;
//
//    @PostMapping
//    public ResponseEntity createCourseMaster(@RequestBody CourseMaster courseMaster) {
//        Boolean flag = courseMasterService.createCourseMaster(courseMaster);
//        if (Boolean.TRUE.equals(flag)) {
//            return new ResponseEntity(flag, HttpStatus.CREATED);
//        } else {
//            return new ResponseEntity(flag, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//
//    @PutMapping("/updateCourseData")
//    public ResponseEntity updateCourseData(@RequestBody CourseMaster courseMaster) {
//       Boolean flag = courseMasterService.updateCourseData(courseMaster);
//        return new ResponseEntity(flag, HttpStatus.OK);
//    }
//    @GetMapping
//    public ResponseEntity getAllCourseMaster() {
//        List list = courseMasterService.getAllCourseMaster();
//        return new ResponseEntity(list, HttpStatus.CREATED);
//    }
//    @GetMapping(value = "/editCourseMaster/{courseId}")
//    public ResponseEntity editCourseMaster(@PathVariable Integer courseId) {
//
//        CourseMaster courseMaster = courseMasterService.editCourseMaster(courseId);
//        if (courseMaster != null) {
//            return new ResponseEntity(courseMaster, HttpStatus.OK);
//        } else {
//            return new ResponseEntity(courseMaster, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//    @DeleteMapping("/deleteCourseMaster/{courseId}")
//    private ResponseEntity deleteCourseMaster(@PathVariable Integer courseId) {
//        Boolean flag = courseMasterService.deleteCourseMaster(courseId);
//        return new ResponseEntity(flag, HttpStatus.OK);
//
//    }
//    @DeleteMapping("/deleteById/{courseId}")
//    public ResponseEntity deleteById(@PathVariable Integer courseId)
//    {
//        Boolean flag=courseMasterService.deleteById(courseId);
//        return new ResponseEntity(flag,HttpStatus.OK);
//    }
//}
