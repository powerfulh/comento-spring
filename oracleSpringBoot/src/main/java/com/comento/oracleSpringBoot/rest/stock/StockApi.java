package com.comento.oracleSpringBoot.rest.stock;

import com.comento.oracleSpringBoot.dto.stock.Stock;
import com.comento.oracleSpringBoot.dto.stock.WeeklyGame;
import com.comento.oracleSpringBoot.mapper.StockMapper;
import com.comento.oracleSpringBoot.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/stock")
@CrossOrigin(origins = {"http://localhost:5173", "https://powerfulh.github.io"})
public class StockApi {
	@Autowired
	StockMapper mapper;
	@Autowired
	StockService service;

	@GetMapping
	public List<Stock> get() {
		return mapper.select();
	}
	@PostMapping
	public void post(@RequestBody Stock stock) {
		mapper.insert(stock);
	}
	@PostMapping("game")
	public int postGame(@RequestBody WeeklyGame weeklyGame) {
		return service.postGame(weeklyGame);
	}
	@GetMapping("game")
	public List<WeeklyGame> getGameList() {
		return mapper.selectGameList();
	}
	@GetMapping("game/{n}")
	public WeeklyGame getGameDetail(@PathVariable int n) {
		WeeklyGame game = mapper.selectGame(n);
		game.setBarList(mapper.selectAccumulatedVolume(n));
		return game;
	}
}
