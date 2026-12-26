package com.comento.oracleSpringBoot.service;

import com.comento.oracleSpringBoot.dto.stock.Bar;
import com.comento.oracleSpringBoot.dto.stock.WeeklyGame;
import com.comento.oracleSpringBoot.mapper.StockMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StockService {
  final StockMapper mapper;

  @Transactional
  public int postGame(WeeklyGame weeklyGame) {
	int game = mapper.insertGame(weeklyGame);
	int i = 0;
	for(Bar item: weeklyGame.getBarList()) {
		item.setGame(game);
		item.setI(i++);
		mapper.insertBar(item);
	}
	return game;
  }
}
