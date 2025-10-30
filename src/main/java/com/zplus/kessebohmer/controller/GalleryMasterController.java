package com.zplus.kessebohmer.controller;//package com.zplus.controller;
//
//import com.zplus.dto.req.GalleryMasterReqDto;
//
//import com.zplus.dto.res.Message;
//import com.zplus.kessebohmer.model.GalleryMaster;
//import com.zplus.service.GalleryMasterService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping(value = "/Gallery")
//@CrossOrigin(origins = "*")
//public class GalleryMasterController {
//
//
////    GalleryMasterResDto
//
//    @Autowired
//    private GalleryMasterService galleryMasterService;
//
//    @PostMapping("/saveGallery")
//    public ResponseEntity saveGalleryMaster(@RequestBody GalleryMasterReqDto galleryMasterReqDto) {
//
//        Message message = galleryMasterService.saveGalleryMaster(galleryMasterReqDto);
//        if(message.getFlag()) {
//            return new ResponseEntity(message, HttpStatus.CREATED);
//        }else
//            return new ResponseEntity(message, HttpStatus.BAD_REQUEST);
//    }
//
//    @PutMapping("/updateGallery")
//    public ResponseEntity updateGallery(@RequestBody GalleryMasterReqDto galleryMasterReqDto) {
//        Message message = galleryMasterService.updatePortfolioData(galleryMasterReqDto);
//        return new ResponseEntity(message, HttpStatus.OK);
//    }
//
//    @GetMapping("/getAllGalleryMaster")
//    public ResponseEntity getAllListGalleryMaster() {
//        List<GalleryMaster> galleryMasterList = galleryMasterService.getAllListGalleryMaster();
//        return new ResponseEntity(galleryMasterList, HttpStatus.OK);
//    }
//
//    @GetMapping("/getAllActiveGalleryMaster")
//    public ResponseEntity getAllActiveGalleryMaster() {
//        List<GalleryMaster> galleryMasterList = galleryMasterService.getAllActiveGalleryMaster();
//        return new ResponseEntity(galleryMasterList, HttpStatus.OK);
//    }
//
//    @GetMapping("/getBygalleryId/{galleryId}")
//    public ResponseEntity getBygalleryId(@PathVariable("galleryId") Integer galleryId) {
//        GalleryMaster galleryMaster = galleryMasterService.getBygalleryId(galleryId);
//        return new ResponseEntity(galleryMaster, HttpStatus.OK);
//    }
//}
