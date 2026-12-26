package com.comento.oracleSpringBoot.rest.stock;

import com.comento.oracleSpringBoot.dto.stock.Stock;
import com.comento.oracleSpringBoot.mapper.StockMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/stock")
@CrossOrigin(origins = {"http://localhost:5173", "https://powerfulh.github.io"})
public class StockApi {
	@Autowired
	StockMapper mapper;

	@GetMapping
	public List<Stock> get() {
		return mapper.select();
	}
	@PostMapping
	public void post(@RequestBody Stock stock) {
		mapper.insert(stock);
	}
}
