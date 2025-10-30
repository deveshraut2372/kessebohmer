package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//
//import com.zplus.dto.req.PortfolioMasterReqDto;
//import com.zplus.kessebohmer.model.PortfolioMaster;
//import com.zplus.service.PortfolioService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//
//import com.zplus.dto.res.Message;
//import java.util.List;
//
//@RestController
//@CrossOrigin("*")
//@RequestMapping(value = "/port_folio_master")
//public class PortfolioController {
//    @Autowired
//    private PortfolioService portfolioService;
//
//    @PostMapping("/savePortfolioData")
//    public ResponseEntity savePortfolioData(@RequestBody PortfolioMasterReqDto portfolioMasterReqDto) {
//
//        Message message = portfolioService.savePortfolioData(portfolioMasterReqDto);
//        if(message.getFlag()) {
//            return new ResponseEntity(message, HttpStatus.CREATED);
//        }else
//            return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
//    }
//
//    @PutMapping("/updatePortfolioData")
//    public ResponseEntity updatePortfolioData(@RequestBody PortfolioMasterReqDto portfolioMasterReqDto) {
//        Message message = portfolioService.updatePortfolioData(portfolioMasterReqDto);
//        return new ResponseEntity(message, HttpStatus.OK);
//    }
//
//    @GetMapping("/getAllListProtfolioMaster")
//    public ResponseEntity getAllListProtfolioMaster() {
//        List<PortfolioMaster> portfolioMasterList = portfolioService.getAllListProtfolioMaster();
//        return new ResponseEntity(portfolioMasterList, HttpStatus.OK);
//
//    }
//
//    @GetMapping("/getByPortfolioId/{portfolioId}")
//    public ResponseEntity getByBannerId(@PathVariable Integer portfolioId) {
//        PortfolioMaster portfolioMaster= portfolioService.getByPortfolioId(portfolioId);
//        return new ResponseEntity(portfolioMaster, HttpStatus.OK);
//    }
//    @GetMapping(value = "/getActiveListPortfolioMaster")
//    private ResponseEntity getActiveListPortfolioMaster() {
//        List list = portfolioService.getActiveListPortfolioMaster();
//        return new ResponseEntity(list, HttpStatus.OK);
//    }
//
//    @DeleteMapping("/deleteById/{portfolioId}")
//    public ResponseEntity deleteById(@PathVariable Integer portfolioId)
//    {
//        Boolean flag=portfolioService.deleteById(portfolioId);
//        return new ResponseEntity(flag,HttpStatus.OK);
//    }
//
//    @GetMapping(value = "searchProductTypeWiseList/{searchText}")
//    public ResponseEntity searchProductTypeWiseList(@PathVariable String searchText)
//    {
//        List list=portfolioService.searchProductTypeWiseList(searchText);
//        return new ResponseEntity(list,HttpStatus.OK);
//    }
//
//
//
//}
