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

	@ApiModelProperty(value = "목록 조회 시 null", readOnly = true)
	public Integer getBarCount() {
		return barList == null ? null : barList.size();
	}
	@ApiModelProperty(value = "목록 조회 시 null", readOnly = true)
	public Integer getVolumeSum() {
		return barList == null ? null : barList.stream().mapToInt(item -> item.volume).sum();
	}
	@ApiModelProperty(value = "목록 조회 시 null", readOnly = true)
	public String getResult() {
		return (barList == null || barList.isEmpty()) ? null : barList.get(barList.size() - 1).currentVolume > 0 ? "매도" : "매수";
	}
}
