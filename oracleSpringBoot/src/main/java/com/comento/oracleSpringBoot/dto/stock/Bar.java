package com.comento.oracleSpringBoot.dto.stock;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Bar {
	@ApiModelProperty(value = "WeeklyGame.n", readOnly = true)
	int game;
	@JsonIgnore
	int i;
	@ApiModelProperty("매수세, 아니면 매도세")
	boolean fire;
	int volume;
	@ApiModelProperty(readOnly = true)
	int currentVolume;
}
