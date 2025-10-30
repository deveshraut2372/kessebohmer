package com.zplus.kessebohmer.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter@Setter
//@Entity
@Document(collection = "about_us_master")
//@Table(name = "about_us_master")
public class AboutUsMaster {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//
    private String aboutUsId;

//    (length = 1000)
    private String aboutUsDescription;

//    (length = 500)
//    private String name;

    private String aboutUSHeading1;

//    (length = 500)
//    private String aboutUSHeading2;

//    (length = 500)
//    private String missionHeading;
//
//    (length = 1000)
//    private String missionDescription;

//    (length = 500)
//    private String visionHeading;
//
//    (length = 1000)
//    private String visionDescription;

    private String aboutImage;

    private String status;

//    private String missionImage;
//
//    private String visionImage;

}
