package com.zplus.kessebohmer.Exception;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FreeLiftException extends Throwable {

  private String message;

  private String status;

  private String responseCode;



}
