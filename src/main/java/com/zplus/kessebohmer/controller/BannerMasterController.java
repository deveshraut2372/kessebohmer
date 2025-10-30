package com.zplus.kessebohmer.controller;


import com.zplus.kessebohmer.dto.req.BannerMasterReqDto;
import com.zplus.kessebohmer.model.BannerMaster;
import com.zplus.kessebohmer.service.BannerMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(value = "/banner_master")
public class BannerMasterController {

    //DONE
    @Autowired
    private BannerMasterService bannerMasterService;

    @PostMapping
    public ResponseEntity createBannerData(@RequestBody BannerMasterReqDto bannerMasterReqDto) {
        Boolean flag = bannerMasterService.createBannerData(bannerMasterReqDto);
        if (Boolean.TRUE.equals(flag)) {
            return new ResponseEntity(flag, HttpStatus.CREATED);
        } else {
            return new ResponseEntity(flag, HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping
    public ResponseEntity updateBannerData(@RequestBody BannerMasterReqDto bannerMasterReqDto) {
        Boolean flag = bannerMasterService.updateBannerData(bannerMasterReqDto);
        if (Boolean.TRUE.equals(flag)) {
            return new ResponseEntity(flag, HttpStatus.OK);
        } else {
            return new ResponseEntity(flag, HttpStatus.BAD_REQUEST);
        }
    }

//    @GetMapping(value = "/getAllListBannerMaster")
    @GetMapping(value = "/getAllListBannerMaster")
    public ResponseEntity getAllListBannerMaster() {

      System.out.println("  get All Banner ");
        List<BannerMaster> bannerMasterList = bannerMasterService.getAllListBannerMaster();
        return new ResponseEntity(bannerMasterList, HttpStatus.OK);

    }

    @GetMapping("/getByBannerId/{bannerId}")
    public ResponseEntity getByBannerId(@PathVariable String bannerId) {
        BannerMaster bannerMaster = bannerMasterService.getByBannerId(bannerId);
        return new ResponseEntity(bannerMaster, HttpStatus.OK);
    }

    @GetMapping(value = "/getActiveListBannerMaster")
    private ResponseEntity activeBanner() {
      System.out.println("  get All Banner ");
        List list = bannerMasterService.getActiveListBannerMaster();
        return new ResponseEntity(list, HttpStatus.OK);
    }

    @DeleteMapping("/deleteById/{bannerId}")
    public ResponseEntity deleteById(@PathVariable String bannerId)
    {
        Boolean flag=bannerMasterService.deleteById(bannerId);
        return new ResponseEntity(flag,HttpStatus.OK);
    }


}
