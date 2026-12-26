package com.comento.oracleSpringBoot.dto.stock;

import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;

@Getter
public class Stock {
	String name;
	@ApiModelProperty("아니면 코스닥")
	boolean kospi;
	@ApiModelProperty(readOnly = true)
	int n;
}
