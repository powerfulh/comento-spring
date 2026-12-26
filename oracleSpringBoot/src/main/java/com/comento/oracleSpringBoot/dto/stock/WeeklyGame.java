package com.comento.oracleSpringBoot.dto.stock;

import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
public class WeeklyGame {
	@ApiModelProperty("Stock.n")
	int stock;
	String memo;
	@ApiModelProperty(readOnly = true)
	int n;
	@Setter
	@ApiModelProperty("목록 조회 시 null")
	List<Bar> barList;
}
