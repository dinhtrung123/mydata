package com.webhuong.project.api.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.webhuong.project.analysiCorner.FixtureCorner;
import com.webhuong.project.analysiGoal.FixtureGoal;
import com.webhuong.project.analysis.FixtureNew;
import com.webhuong.project.dto.FixtureDto;
import com.webhuong.project.entity.FixtureEntity2;

@RestController
@RequestMapping("/api")
public class FixtureCornerApi {

	@Autowired
	private FixtureCorner fixtureCorner;
	
	@GetMapping("/corner")
	ResponseEntity<List<Float>> getFixturewGhiPhatGoc( @RequestParam(name = "phanTram") int phanTram) {
		FixtureEntity2 abv = new FixtureEntity2() ;
		List<Float> rows = fixtureCorner.getPhanTramGhiPhatGoc( abv, "", phanTram) ;
		if(rows.size() == 0)
		{
			 return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>(rows, HttpStatus.OK);
	}
//	
//
//	
//	@GetMapping("/cornekick")
//	ResponseEntity<List<FixtureDto>> getFixturewBiPhatGoc(@RequestParam(name="phanTram") int phanTram) {
//		List<FixtureDto> rows = fixtureCorner.getFixturewBiPhatGoc(phanTram ,null) ;
//		if(rows.size() == 0)
//		{
//			 return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//		}
//		return new ResponseEntity<>(rows, HttpStatus.OK);
//	}
	
	
}
