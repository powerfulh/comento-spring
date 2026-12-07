package com.comento.oracleSpringBoot.rest.curtain;

import com.comento.oracleSpringBoot.dto.curtain.Board;
import com.comento.oracleSpringBoot.dto.curtain.Chart;
import com.comento.oracleSpringBoot.dto.curtain.Expired;
import com.comento.oracleSpringBoot.mapper.CurtainMapper;
import com.comento.oracleSpringBoot.service.CurtainService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/curtain")
@CrossOrigin(origins = {"http://localhost:5173", "https://powerfulh.github.io"})
public class CurtainApi {
	@Autowired
	CurtainMapper mapper;
	@Autowired
	CurtainService service;
	
	@GetMapping
	public List<Board> blind100() {
		return mapper.select100();
	}
	@GetMapping("{company}")
	public List<Board> blind100company(@PathVariable String company) {
		return mapper.select100comp(company);
	}
	@GetMapping("chart")
	public Chart getChart() {
		return Chart.builder().total(mapper.selectCnt().get(0)).comp(mapper.selectCompCnt()).topic(mapper.selectTopicCnt()).build();
	}
	@GetMapping("rand")
	public List<Board> blind100rand() {
		return mapper.select100rand();
	}
	@PostMapping("build/refresh")
	@ApiOperation(value = "최신 만 건 적재 후 적재된 최신 글 번호 응답")
	public int postRefresh() {
		return mapper.refreshCurtain();
	}
	@GetMapping("build/{key}")
	public List<Board> getCurtain(@PathVariable String key, int offset) {
		return mapper.selectChunk(key, offset);
	}
	@GetMapping("img/{n}")
	public ResponseEntity<byte[]> getImg(@PathVariable int n, Integer which) {
		byte[] bytes = which == null ? mapper.selectImg(n).get("img0") : (which > -1 && which < 5) ? mapper.selectImgMore(n, which).get("img") : null;
		return ResponseEntity.ok()
				.contentType(MediaType.IMAGE_JPEG)
				.body(bytes);
	}
	@GetMapping("latest/img")
	public List<Expired> getLatestImg(boolean refresh) {
		if (refresh) mapper.refreshCurtain();
		return service.getDeniedImg(refresh ? 50 : 100);
	}
	@PutMapping("fix/img/{n}")
	public void putImgUrl(@PathVariable int n) {
		mapper.updateImg0url(Expired.builder().blindN(n).build().getResourceUrl(), n);
	}
	@DeleteMapping("discard-expired/{n}")
	public void discardExpired(@PathVariable int n) {
		mapper.deactivate(n);
	}
}
