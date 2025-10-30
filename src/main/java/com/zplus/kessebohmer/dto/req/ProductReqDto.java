package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter@Setter
public class ProductReqDto {

    private Integer productId;

    private String productTitle;

    private String  productLogo;

    private String productName;

    private String productImages;

    private String productDescription;

    private String verticles;

    private String features;

    private String featureTitle;

    private String featureDescription;

    private String benefits;

    private String productType;

    private String status;

    private Date date;
}
