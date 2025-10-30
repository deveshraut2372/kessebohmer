package com.zplus.kessebohmer.dto.res;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter@Setter@AllArgsConstructor@NoArgsConstructor
public class ProductMasterResDto {

    private Integer productId;

    private String productTitle;

    private String  productLogo;

    private Date date;

}

