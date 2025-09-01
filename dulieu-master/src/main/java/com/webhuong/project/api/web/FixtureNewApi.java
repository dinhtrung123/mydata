package com.webhuong.project.api.web;

import java.util.List;

import org.springframework.http.MediaType;
import java.util.Map;

import org.apache.http.client.ResponseHandler;
import org.jsoup.Jsoup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.sun.xml.txw2.Document;
import com.webhuong.project.analysiGoal.FixtureGoal;
import com.webhuong.project.analysis.FixtureNew;
import com.webhuong.project.converter.Fixture2Converter;
import com.webhuong.project.converterDto.FixtureConverterDto;
import com.webhuong.project.converterDto.FixtureDtoAndPhanTich;
import com.webhuong.project.dto.FixtureDto;
import com.webhuong.project.entity.AwayEntity;
import com.webhuong.project.entity.FixtureEntity;
import com.webhuong.project.entity.FixtureEntity2;
import com.webhuong.project.entity.GoalEntity2;
import com.webhuong.project.repository.Fixture2Repository;
import com.webhuong.project.repository.FixtureRepository;
import com.webhuong.project.repository.IdTranDauRepository;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;

@RestController
@RequestMapping("/api")
public class FixtureNewApi {

	@Autowired
	private FixtureGoal fixtureGoal;

	@Autowired
	private Fixture2Repository fixtureRepository;

	@Autowired
	private FixtureConverterDto fixtureConverterDto;
	@Autowired
	private Fixture2Converter fixture2Converter ;
	
//	@GetMapping(value = "/conceded")
//	@ResponseBody
//	public ResponseEntity<List<FixtureDto>> getFixturewBanThungLuoi(
//			@RequestParam(name = "banThungLuoi") int banThungLuoi) {
//		List<FixtureDto> rows = fixtureGoal.getFixturewBanThungLuoi(banThungLuoi ,null);
//		return new ResponseEntity<>(rows, HttpStatus.OK);
//	}
//
//	@GetMapping(value ="/scored")
//	ResponseEntity<List<FixtureDto>> getFixtureGhiBan(@RequestParam(name = "soBanGhi") int soBanGhi) {
//		List<FixtureDto> rows = fixtureGoal.getFixturewGhiBan(soBanGhi ,null);
//		return new ResponseEntity<>(rows, HttpStatus.OK);
//
//	}
//
//	
//	
	@GetMapping("/allfixture")
	ResponseEntity<List<FixtureDto>> getFixtureAll(@RequestParam(name = "limitBanThang") int  limitBanThang 
			    , @RequestParam(name = "date") String  date ,@RequestParam(name = "limitTranDauGhiBan") int  limitTranDauGhiBan 
			    
		, @RequestParam(name = "limitBanDoiDau") int  limitBanDoiDau ,@RequestParam(name = "limitSoPhatGoc") int  limitSoPhatGoc 	    
			  ) {
		String strDate =null;
		try {
			 SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			 Date  datenew = formatter.parse(date);
			 SimpleDateFormat formatterString = new SimpleDateFormat("yyyy-MM-dd");
			  strDate = formatterString.format(datenew);
			
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			List<FixtureDto> rows = fixtureGoal.getFixturewAll( limitBanThang, strDate ,limitTranDauGhiBan,limitBanDoiDau,limitSoPhatGoc);
			//List<FixtureEntity2> listFixtureDate = fixtureRepository.findAll();
		return new ResponseEntity<>(rows, HttpStatus.OK);

	} 

	
	@GetMapping(value = "/fixture", produces = {MediaType.APPLICATION_JSON_VALUE})
	ResponseEntity<FixtureDto> getFixture(@RequestParam(name = "id") Long  id,@RequestParam(name = "limitBanThang") int  limitBanThang 
			    , @RequestParam(name = "date") String  date ,@RequestParam(name = "limitTranDauGhiBan") int  limitTranDauGhiBan ,
			    @RequestParam(name = "limitBanDoiDau") int  limitBanDoiDau ,@RequestParam(name = "limitSoPhatGoc") int  limitSoPhatGoc 
			  ) {
		
	
			FixtureDto rows = fixtureGoal.getFixturew(id, limitBanThang, date ,limitTranDauGhiBan,limitBanDoiDau ,limitSoPhatGoc);
		
			
		return new ResponseEntity<>(rows, HttpStatus.OK);

	}
	
	
	@GetMapping("/fixturehistory")
	ResponseEntity< List<FixtureDtoAndPhanTich>> getFixtureHistory(@RequestParam(name = "teamId") Long  teamId,@RequestParam(name = "date") String  date,@RequestParam(name = "limit") int  limit) {
	 
	
		List<FixtureDtoAndPhanTich> fixtureDtoAndPhanTichs = new ArrayList<>();
	
		List<FixtureEntity2> row =	fixtureRepository.getTranDauThanhTich(teamId, date ,limit) ;
		for (FixtureEntity2 fixtureEntity2 : row) {
			FixtureDto fixtureDto = fixtureConverterDto.toDto(fixtureEntity2);
			List<Object[]> thongkeHome = fixtureRepository.getTranDauThongKeThanhTich(fixtureEntity2.getTeams().get(0).getId() ,fixtureEntity2.getId() , date, limit) ;
			List<Object[]> thongkeAway = fixtureRepository.getTranDauThongKeThanhTich(fixtureEntity2.getTeams().get(1).getId() ,fixtureEntity2.getId() , date, limit) ;
			FixtureDtoAndPhanTich fixtureDtoAndPhanTich = new FixtureDtoAndPhanTich() ;
			fixtureDtoAndPhanTich.setFixtureDto(fixtureDto);
			fixtureDtoAndPhanTich.setThongKeHome(thongkeHome);	
			fixtureDtoAndPhanTich.setThongKeAway(thongkeAway);	
			fixtureDtoAndPhanTichs.add(fixtureDtoAndPhanTich);
		}
		
	
		
		return new ResponseEntity<>(fixtureDtoAndPhanTichs, HttpStatus.OK);

	}
	
	@GetMapping("/fixturedoidau")
	ResponseEntity< List<FixtureDtoAndPhanTich>> getFixtureDoiDau(@RequestParam(name = "home") Long  home,@RequestParam(name = "away") Long  away, 
			@RequestParam(name = "date") String date ,	@RequestParam(name = "limit") int  limit) {
		List<FixtureDto> fixtureDtos = new ArrayList<>();
		List<FixtureEntity2> row =	fixtureRepository.getTranDauDoiDau(home, away, date, limit) ; 
		
		List<FixtureDtoAndPhanTich> fixtureDtoAndPhanTichs = new ArrayList<>();
		
		for (FixtureEntity2 fixtureEntity2 : row) {
			FixtureDto fixtureDto = fixtureConverterDto.toDto(fixtureEntity2);
			List<Object[]> thongkeHome = fixtureRepository.getTranDauThongKeThanhTich(fixtureEntity2.getTeams().get(0).getId() ,fixtureEntity2.getId() , date, limit) ;
			List<Object[]> thongkeAway = fixtureRepository.getTranDauThongKeThanhTich(fixtureEntity2.getTeams().get(1).getId() ,fixtureEntity2.getId() , date, limit) ;
			
			FixtureDtoAndPhanTich fixtureDtoAndPhanTich = new FixtureDtoAndPhanTich() ;
			fixtureDtoAndPhanTich.setFixtureDto(fixtureDto);
			fixtureDtoAndPhanTich.setThongKeHome(thongkeHome);	
			fixtureDtoAndPhanTich.setThongKeAway(thongkeAway);	
			fixtureDtoAndPhanTichs.add(fixtureDtoAndPhanTich);
		}
		
		return new ResponseEntity<>(fixtureDtoAndPhanTichs, HttpStatus.OK);

	}
	
	
	
	@PostMapping("/fixture1")
	ResponseEntity<Long> getFixture1(@RequestParam(name = "id") Long  id
			  ) {
		
	
		Long id1 =  id ;
		
			
		return new ResponseEntity<>(id1, HttpStatus.OK);

	}
	@GetMapping("/updateFixturew")
	public void updateFixturew() {
		
		fixture2Converter.fixtureId() ;
	}
	
	
	
}
