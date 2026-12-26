package com.comento.oracleSpringBoot.mapper;

import com.comento.oracleSpringBoot.dto.stock.Stock;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StockMapper {
	List<Stock> select();
	void insert(Stock stock);
}
