package com.webhuong.project.analysiGoal;

import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.toCollection;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webhuong.project.analysiCorner.FixtureCorner;
import com.webhuong.project.converterDto.FixtureConverterDto;
import com.webhuong.project.converterDto.TeamConverterDto;
import com.webhuong.project.dto.FixtureDto;
import com.webhuong.project.entity.FixtureEntity2;
import com.webhuong.project.entity.TeamEntity2;
import com.webhuong.project.repository.Fixture2Repository;
import com.webhuong.project.repository.Statistic2Repository;
@Service
public class FixtureGoal {
	@Autowired
	private Fixture2Repository fixtureRepository;

	@Autowired
	private FixtureConverterDto fixtureConverterDto;

	@Autowired
	private TeamConverterDto teamConverterDto;
	

	@Autowired
	private Statistic2Repository statisticRepository;
	
	@Autowired
	private FixtureCorner fixtureCorner ;
//	public List<FixtureDto> getFixturewBanThungLuoi(int soBanThung ,String date) {
//		List<FixtureDto> fixtureDtos = new ArrayList<>();
//		FixtureDto fixtureDto = new FixtureDto();
//	
//		List<FixtureEntity2> listFixtureDate = fixtureRepository.getAllFixtureInDate(date);
//
//		for (FixtureEntity2 fixtureDate : listFixtureDate) {
//			for (TeamEntity2 teamEntity : fixtureDate.getTeams()) {
//				if (fixtureRepository.getTongSoBanThungLuoi(teamEntity.getId() ,date) > soBanThung) {
//					fixtureDto = fixtureConverterDto.toDto(fixtureDate , date);
//					fixtureDtos.add(fixtureDto);
//				}
//			}
//		}
//		List<FixtureDto> listDuplicateFixtureDto = fixtureDtos.stream()
//                .collect(collectingAndThen(toCollection(() -> new TreeSet<>(Comparator.comparingLong(FixtureDto:: getId))),
//                                           ArrayList::new));
//		return listDuplicateFixtureDto;
//
//	}


//	public List<FixtureDto> getFixturewGhiBan(int soBanGhi ,String date) {
//		List<FixtureDto> fixtureDtos = new ArrayList<>();
//		FixtureDto fixtureDto = new FixtureDto();
//	
//		List<FixtureEntity2> listFixtureDate = fixtureRepository.getAllFixtureInDate(date);
//		
//		for (FixtureEntity2 fixtureDate : listFixtureDate) {
//			
//		}
//       
//		for (FixtureEntity2 fixtureDate : listFixtureDate) {
//			for (TeamEntity2 teamEntity : fixtureDate.getTeams()) {
//				if (fixtureRepository.getTongSoBanGhi(teamEntity.getId(),date ) > soBanGhi) {
//					fixtureDto = fixtureConverterDto.toDto(fixtureDate ,date);
//					fixtureDtos.add(fixtureDto);
//				}
//			}
//		}
//		List<FixtureDto> listDuplicateFixtureDto = fixtureDtos.stream()
//                .collect(collectingAndThen(toCollection(() -> new TreeSet<>(Comparator.comparingLong(FixtureDto:: getId))),
//                                           ArrayList::new));
//		return listDuplicateFixtureDto;
//
//
//	}

	
	public List<FixtureDto> getFixturewAll(int limitBanThang, String date , int limitTranDauGhiBan ,int limitBanDoiDau , int limitSoPhatGoc   ) {
		
		
		List<FixtureDto> fixtureDtos = new ArrayList<>();		
                       		List<FixtureEntity2> listFixtureDate = fixtureRepository.getAllFixtureInDate(date);		
		for (FixtureEntity2 fixtureDate : listFixtureDate) {	
			fixtureDtos.add(getFixturew(fixtureDate.getId(), limitBanThang, date, limitTranDauGhiBan,  limitBanDoiDau ,limitSoPhatGoc ));		
		}
	
		return fixtureDtos;
	}
	
	
	
	public FixtureDto getFixturew(Long id , int limitBanThang, String date , int limitTranDauGhiBan ,int  limitBanDoiDau  , int limitSoPhatGoc) {
		
		FixtureDto fixtureDto = new FixtureDto();
		FixtureEntity2 fixtureDate  = fixtureRepository.getOne(id) ;
		fixtureDto = fixtureConverterDto.toDto(fixtureDate);
		if(fixtureCorner.getPhanTramGhiPhatGoc(fixtureDate, date, limitTranDauGhiBan).size() >0)
		{
			
		    fixtureDto.getHashMapPhanTramGhiGoc().put(teamConverterDto.toDto(fixtureDate.getTeams().get(0)).getId(), fixtureCorner.getPhanTramGhiPhatGoc(fixtureDate, date, limitTranDauGhiBan).get(0));
			fixtureDto.getHashMapPhanTramGhiGoc().put(teamConverterDto.toDto(fixtureDate.getTeams().get(1)).getId(), fixtureCorner.getPhanTramGhiPhatGoc(fixtureDate, date, limitTranDauGhiBan).get(1));
			fixtureDto.getHashMapGhiPhatGoc().put(teamConverterDto.toDto(fixtureDate.getTeams().get(0)).getId(), statisticRepository.getTongghiPhatGoc(fixtureDate.getTeams().get(0).getId(), date, limitTranDauGhiBan));
			fixtureDto.getHashMapGhiPhatGoc().put(teamConverterDto.toDto(fixtureDate.getTeams().get(1)).getId(), statisticRepository.getTongghiPhatGoc(fixtureDate.getTeams().get(1).getId(), date, limitTranDauGhiBan));
		}
		if(fixtureCorner.getPhanTramBiPhatGoc(fixtureDate, date, limitTranDauGhiBan).size() >0)
		{
	     	fixtureDto.getHashMapPhanTramBiPhatGoc().put(teamConverterDto.toDto(fixtureDate.getTeams().get(0)).getId(), fixtureCorner.getPhanTramBiPhatGoc(fixtureDate, date, limitTranDauGhiBan).get(0));
			fixtureDto.getHashMapPhanTramBiPhatGoc().put(teamConverterDto.toDto(fixtureDate.getTeams().get(1)).getId(), fixtureCorner.getPhanTramBiPhatGoc(fixtureDate, date, limitTranDauGhiBan).get(1));
			fixtureDto.getHashMapBiPhatGoc().put(teamConverterDto.toDto(fixtureDate.getTeams().get(0)).getId(), statisticRepository.getTongBiPhatGoc(fixtureDate.getTeams().get(0).getId(), date, limitTranDauGhiBan));
			fixtureDto.getHashMapBiPhatGoc().put(teamConverterDto.toDto(fixtureDate.getTeams().get(1)).getId(), statisticRepository.getTongBiPhatGoc(fixtureDate.getTeams().get(1).getId(), date, limitTranDauGhiBan));
			
		}
//		if(fixtureRepository.getTongSoBanThungLuoi(fixtureDate.getTeams().get(0).getId(), date, limitThungBan) != null)
//		{
//			fixtureDto.getHashMapBanThung().put(teamConverterDto.toDto(fixtureDate.getTeams().get(0)) ,fixtureRepository.getTongSoBanThungLuoi(fixtureDate.getTeams().get(0).getId(), date, limitThungBan));
//		}
                    			    	if(getPhanTramThungBan(fixtureDate, limitBanThang, date, limitTranDauGhiBan).size() > 0) {
		fixtureDto.getHashMapPhanTramBanThung().put(teamConverterDto.toDto(fixtureDate.getTeams().get(0)).getId(), getPhanTramThungBan(fixtureDate, limitBanThang, date, limitTranDauGhiBan).get(0));
		fixtureDto.getHashMapPhanTramBanThung().put(teamConverterDto.toDto(fixtureDate.getTeams().get(1)).getId(), getPhanTramThungBan(fixtureDate, limitBanThang, date, limitTranDauGhiBan).get(1));
	
		fixtureDto.getHashMapBanThung().put(teamConverterDto.toDto(fixtureDate.getTeams().get(0)).getId(), fixtureRepository.getTongSoBanThungLuoi(fixtureDate.getTeams().get(0).getId() ,date,limitTranDauGhiBan)) ;
		fixtureDto.getHashMapBanThung().put(teamConverterDto.toDto(fixtureDate.getTeams().get(1)).getId(), fixtureRepository.getTongSoBanThungLuoi(fixtureDate.getTeams().get(1).getId() ,date,limitTranDauGhiBan)) ;
    	
    	}
		if(getPhanTramGhiBan(fixtureDate, limitBanThang, date, limitTranDauGhiBan).size() > 0) {
		fixtureDto.getHashMapPhanTramGhiBan().put(teamConverterDto.toDto(fixtureDate.getTeams().get(0)).getId(), getPhanTramGhiBan(fixtureDate, limitBanThang, date, limitTranDauGhiBan).get(0));
		fixtureDto.getHashMapPhanTramGhiBan().put(teamConverterDto.toDto(fixtureDate.getTeams().get(1)).getId(), getPhanTramGhiBan(fixtureDate, limitBanThang, date, limitTranDauGhiBan).get(1));
		fixtureDto.getHashMapBanGhi().put(teamConverterDto.toDto(fixtureDate.getTeams().get(0)).getId(), fixtureRepository.getTongSoBanGhi(fixtureDate.getTeams().get(0).getId() ,date,limitTranDauGhiBan)) ;
		fixtureDto.getHashMapBanGhi().put(teamConverterDto.toDto(fixtureDate.getTeams().get(1)).getId(), fixtureRepository.getTongSoBanGhi(fixtureDate.getTeams().get(1).getId() ,date,limitTranDauGhiBan)) ;
		}
		if(fixtureCorner.getPhanTramTheVang(fixtureDate, date, limitTranDauGhiBan).size() >0)
		{
			
		    fixtureDto.getHashMapPhanTramTheVang().put(teamConverterDto.toDto(fixtureDate.getTeams().get(0)).getId(), fixtureCorner.getPhanTramTheVang(fixtureDate, date, limitTranDauGhiBan).get(0));
			fixtureDto.getHashMapPhanTramTheVang().put(teamConverterDto.toDto(fixtureDate.getTeams().get(1)).getId(), fixtureCorner.getPhanTramTheVang(fixtureDate, date, limitTranDauGhiBan).get(1));
			fixtureDto.getHashMapTheVang().put(teamConverterDto.toDto(fixtureDate.getTeams().get(0)).getId(), statisticRepository.getTongTheVang(fixtureDate.getTeams().get(0).getId(), date, limitTranDauGhiBan));
			fixtureDto.getHashMapTheVang().put(teamConverterDto.toDto(fixtureDate.getTeams().get(1)).getId(), statisticRepository.getTongTheVang(fixtureDate.getTeams().get(1).getId(), date, limitTranDauGhiBan));
		}
	
		if(getPhanTramghiBanDoiDau(fixtureDate, limitBanThang, date, limitBanDoiDau).size() > 0) 
		{
			 fixtureDto.setPhanTramGhiBanDoiDau(getPhanTramghiBanDoiDau(fixtureDate, limitBanThang, date, limitBanDoiDau).get(0));
			 fixtureDto.setSoTranGhiBan(fixtureRepository.getTongSoTranGhiBanDoiDau(fixtureDate.getTeams().get(0).getId(),fixtureDate.getTeams().get(1).getId() ,date,limitBanDoiDau));
			 fixtureDto.setTongSoTranDoiDau(fixtureRepository.getTongSoTranDoiDau(fixtureDate.getTeams().get(0).getId(),fixtureDate.getTeams().get(1).getId() ,date));
		}
		
		if(getPhanTramghiPGDoiDau(fixtureDate, date, limitSoPhatGoc).size() > 0) 
		{
			fixtureDto.setPhanTramGocDoiDau(getPhanTramghiPGDoiDau(fixtureDate, date, limitSoPhatGoc).get(0));
			fixtureDto.setSoTranGhiGoc(fixtureRepository.getTongTranGhiPhatGoc(fixtureDate.getTeams().get(0).getId(),fixtureDate.getTeams().get(1).getId() ,date,limitSoPhatGoc) );
		}
		
		
		
		
		
		return fixtureDto; 
		
		
		
		
		
		
	}
	
	
	
	
	
	public List<Float> getPhanTramGhiBan (FixtureEntity2 fixtureEntity2  , int limitBanThang, String date , int limitTranDauGhiBan ) {
		 List<Float> listPhanTram = new ArrayList<Float>() ;
		 
		Integer ketqua1 =  fixtureRepository.getTongSoBanGhi(fixtureEntity2.getTeams().get(0).getId() ,date,limitTranDauGhiBan) ;
		Long team1 = fixtureEntity2.getTeams().get(0).getId() ;
		Long team2 = fixtureEntity2.getTeams().get(1).getId() ;
		Integer ketqua2 =  fixtureRepository.getTongSoBanGhi(fixtureEntity2.getTeams().get(0).getId() ,date,limitTranDauGhiBan) ;
		Integer ketqua3 =	fixtureRepository.getTongSoBanGhi(fixtureEntity2.getTeams().get(1).getId() ,date,limitTranDauGhiBan);
		if(fixtureRepository.getTongSoBanGhi(fixtureEntity2.getTeams().get(0).getId() ,date,limitTranDauGhiBan) != null 
				& fixtureRepository.getTongSoBanGhi(fixtureEntity2.getTeams().get(1).getId() ,date,limitTranDauGhiBan) !=null ) {
		float phanTramHome = ((float) Math
			.round(((float) fixtureRepository.getTongSoBanGhi(fixtureEntity2.getTeams().get(0).getId() ,date,limitTranDauGhiBan))/ limitBanThang * 1000)/ 10);
		float phanTramAway = ((float) Math
				.round(((float) fixtureRepository.getTongSoBanGhi(fixtureEntity2.getTeams().get(1).getId() ,date,limitTranDauGhiBan))/ limitBanThang * 1000)/ 10);
		listPhanTram.add(phanTramHome);
		listPhanTram.add(phanTramAway);
		}
		
		return listPhanTram ;
	}
	
	
	
	public List<Float> getPhanTramThungBan (FixtureEntity2 fixtureEntity2  , int limitBanThang, String date , int limitTranDauGhiBan ) {
		 List<Float> listPhanTram = new ArrayList<Float>() ;
		 
		Integer ketqua1 =  fixtureRepository.getTongSoBanGhi(fixtureEntity2.getTeams().get(0).getId() ,date,limitTranDauGhiBan) ;
		Long team1 = fixtureEntity2.getTeams().get(0).getId() ;
		Long team2 = fixtureEntity2.getTeams().get(1).getId() ;
		Integer ketqua2 =  fixtureRepository.getTongSoBanGhi(fixtureEntity2.getTeams().get(0).getId() ,date,limitTranDauGhiBan) ;
		
		if(fixtureRepository.getTongSoBanThungLuoi(fixtureEntity2.getTeams().get(0).getId() ,date,limitTranDauGhiBan) != null 
				& fixtureRepository.getTongSoBanThungLuoi(fixtureEntity2.getTeams().get(1).getId() ,date,limitTranDauGhiBan) !=null ) {
		float phanTramHome = ((float) Math
			.round(((float) fixtureRepository.getTongSoBanThungLuoi(fixtureEntity2.getTeams().get(0).getId() ,date,limitTranDauGhiBan))/ limitBanThang * 1000)/ 10);
		float phanTramAway = ((float) Math
				.round(((float) fixtureRepository.getTongSoBanThungLuoi(fixtureEntity2.getTeams().get(1).getId() ,date,limitTranDauGhiBan))/ limitBanThang * 1000)/ 10);
		listPhanTram.add(phanTramHome);
		listPhanTram.add(phanTramAway);
		}
		
		return listPhanTram ;
	}                                                                                                                          
	

	public List<Float> getPhanTramghiBanDoiDau (FixtureEntity2 fixtureEntity2  , int limitBanThang, String date , int limitGhiBan ) {
		 List<Float> listPhanTram = new ArrayList<Float>() ;
		 
		Integer ketqua1 =  fixtureRepository.getTongSoBanGhi(fixtureEntity2.getTeams().get(0).getId() ,date,limitGhiBan) ;
		Long team1 = fixtureEntity2.getTeams().get(0).getId() ;
		Long team2 = fixtureEntity2.getTeams().get(1).getId() ;
		Integer ketqua2 =  fixtureRepository.getTongSoBanGhi(fixtureEntity2.getTeams().get(0).getId() ,date,limitGhiBan) ;
		//fixtureRepository.getTongSoghiBanDoiDau(fixtureEntity2.getTeams().get(0).getId(),fixtureEntity2.getTeams().get(1).getId() ,date,limitTranDauGhiBan) ;
		
		
		if(fixtureRepository.getTongSoTranGhiBanDoiDau(fixtureEntity2.getTeams().get(0).getId(),fixtureEntity2.getTeams().get(1).getId() ,date,limitGhiBan) != null &
				fixtureRepository.getTongSoTranDoiDau(fixtureEntity2.getTeams().get(0).getId(),fixtureEntity2.getTeams().get(1).getId() ,date) != null ) {
		
		float phanTramBanThangDoiDau = ((float) Math
			.round(((float) fixtureRepository.getTongSoTranGhiBanDoiDau(fixtureEntity2.getTeams().get(0).getId(),fixtureEntity2.getTeams().get(1).getId() ,date,limitGhiBan) )/ fixtureRepository.getTongSoTranDoiDau(fixtureEntity2.getTeams().get(0).getId(),fixtureEntity2.getTeams().get(1).getId() ,date) * 1000)/ 10);
		
		listPhanTram.add(phanTramBanThangDoiDau);
		
		}
		
		
		return listPhanTram ;
	
}
	
	

	public List<Float> getPhanTramghiPGDoiDau (FixtureEntity2 fixtureEntity2  , String date , int limitSoPhatGoc ) {
		 List<Float> listPhanTram = new ArrayList<Float>() ;
	
		//fixtureRepository.getTongSoghiBanDoiDau(fixtureEntity2.getTeams().get(0).getId(),fixtureEntity2.getTeams().get(1).getId() ,date,limitTranDauGhiBan) ;
		
		
		if(fixtureRepository.getTongTranGhiPhatGoc(fixtureEntity2.getTeams().get(0).getId(),fixtureEntity2.getTeams().get(1).getId() ,date,limitSoPhatGoc) != null &
				fixtureRepository.getTongSoTranPhatGoc(fixtureEntity2.getTeams().get(0).getId(),fixtureEntity2.getTeams().get(1).getId() ,date) != null ) {
		
		float phanTramPhatGocDoiDau = ((float) Math
			.round(((float) fixtureRepository.getTongTranGhiPhatGoc(fixtureEntity2.getTeams().get(0).getId(),fixtureEntity2.getTeams().get(1).getId() ,date,limitSoPhatGoc) )/ fixtureRepository.getTongSoTranPhatGoc(fixtureEntity2.getTeams().get(0).getId(),fixtureEntity2.getTeams().get(1).getId() ,date) * 1000)/ 10);
		
		listPhanTram.add(phanTramPhatGocDoiDau);
		
		}
		
		
		return listPhanTram ;
	
}
	
	
	
	
	
	
	
}	
	