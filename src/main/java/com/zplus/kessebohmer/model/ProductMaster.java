package com.zplus.kessebohmer.model;//package com.zplus.kessebohmer.model;

import com.zplus.kessebohmer.dto.req.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Data
@Document(collection = " Product_Master")
public class ProductMaster {

    @Id
    private String productId;

    private String image;

    private String foldType;

  private Double heightmin;

  private Double heightMax;

  private WidthReq widthReq;

  private String status;

  private String date;

}
