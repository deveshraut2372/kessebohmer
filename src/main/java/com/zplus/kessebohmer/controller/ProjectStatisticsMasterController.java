package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//import com.zplus.dto.req.ProjectStatisticsReqDto;
//import com.zplus.kessebohmer.model.ProjectStatisticsMaster;
//import com.zplus.service.ProjectStatisticsService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@CrossOrigin(origins = "*")
//@RequestMapping(value = "/ProjectStatistic")
//public class ProjectStatisticsMasterController {
//
//
//    @Autowired
//    ProjectStatisticsService projectStatisticsService;
//
//    @PostMapping(value = "/createProjectStatistics")
//    public ResponseEntity createProjectStatistics(@RequestBody ProjectStatisticsReqDto projectStatisticsReqDto)
//    {
//        Boolean flag=projectStatisticsService.createProjectStatistics(projectStatisticsReqDto);
//
//        if(flag)
//        return new ResponseEntity(flag, HttpStatus.OK);
//        else
//            return new ResponseEntity(flag,HttpStatus.OK);
//
//
//    }
//
//    @PutMapping(value = "/updateProjectStatistics")
//    public ResponseEntity updateProjectStatistics(@RequestBody ProjectStatisticsReqDto projectStatisticsReqDto)
//    {
//        Boolean flag=projectStatisticsService.updateProjectStatistics(projectStatisticsReqDto);
//        if(flag)
//            return new ResponseEntity(flag, HttpStatus.OK);
//        else
//            return new ResponseEntity(flag,HttpStatus.OK);
//    }
//
//    @GetMapping(value = "/getAllProjectStatistics")
//    public ResponseEntity getAllProjectStatistics()
//    {
//        List<ProjectStatisticsMaster> list=projectStatisticsService.getAllProjectStatistics();
//        return new ResponseEntity(list,HttpStatus.OK);
//    }
//
//    @GetMapping(value = "/getByProjectStatisticsId/{projectStatisticsId}")
//    public ResponseEntity getByProjectStatisticsId(@PathVariable("projectStatisticsId") Integer projectStatisticsId)
//    {
//        ProjectStatisticsMaster projectStatisticsMaster=projectStatisticsService.getByProjectStatisticsId(projectStatisticsId);
//        return new ResponseEntity(projectStatisticsMaster,HttpStatus.OK);
//    }
//
//    @GetMapping(value = "/getActiveProjectStatistics")
//    public ResponseEntity getActiveProjectStatistics()
//    {
//        ProjectStatisticsMaster projectStatisticsMasterList=projectStatisticsService.getActiveProjectStatistics();
//
//        return new ResponseEntity(projectStatisticsMasterList,HttpStatus.OK);
//
//    }
//
//
//
//
//
//
//
//}
