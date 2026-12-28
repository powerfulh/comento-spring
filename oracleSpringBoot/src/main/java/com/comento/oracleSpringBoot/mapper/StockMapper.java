package com.comento.oracleSpringBoot.mapper;

import com.comento.oracleSpringBoot.dto.stock.Bar;
import com.comento.oracleSpringBoot.dto.stock.Stock;
import com.comento.oracleSpringBoot.dto.stock.WeeklyGame;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StockMapper {
	List<Stock> select();
	void insert(Stock stock);
	int insertGame(WeeklyGame game);
	void insertBar(Bar bar);
	List<WeeklyGame> selectGameList();
	WeeklyGame selectGame(int game);
	List<Bar> selectAccumulatedVolume(int game);
	void deactivateGame(int n);
}
