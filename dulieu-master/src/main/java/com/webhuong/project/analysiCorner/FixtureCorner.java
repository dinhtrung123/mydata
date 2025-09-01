package com.webhuong.project.analysiCorner;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webhuong.project.converterDto.FixtureConverterDto;
import com.webhuong.project.converterDto.TeamConverterDto;
import com.webhuong.project.dto.FixtureDto;
import com.webhuong.project.entity.FixtureEntity2;
import com.webhuong.project.repository.Fixture2Repository;
import com.webhuong.project.repository.Statistic2Repository;

@Service
public class FixtureCorner {

	@Autowired
	private Statistic2Repository statisticRepository;

	@Autowired
	private Fixture2Repository fixtureRepository;
	
	@Autowired 
	private  FixtureConverterDto fixtureConverterDto ;
	
	@Autowired
	private  TeamConverterDto teamConverterDto ;

//	public List<FixtureDto> getFixturewGhiPhatGoc(int phanTram  ,String date) {
//		List<FixtureDto> fixtureNews = new ArrayList<>();
//		FixtureDto fixtureDto = new FixtureDto();
//		
//		List<FixtureEntity2> listFixtureDate = fixtureRepository.getAllFixtureInDate(date);
//		for (FixtureEntity2 fixtureDate : listFixtureDate) {
//           Long id  = fixtureDate.getTeams().get(0).getId() ;
//           long id2 = fixtureDate.getId() ;
//          if( statisticRepository.getTongghiPhatGoc(fixtureDate.getTeams().get(0).getId()) != null &
//        		   statisticRepository.getTongghiPhatGoc(fixtureDate.getTeams().get(1).getId()) != null) {
//        	   
//           
//			float tongPhatGocTeam = statisticRepository.getTongghiPhatGoc(fixtureDate.getTeams().get(0).getId())
//					+ statisticRepository.getTongghiPhatGoc(fixtureDate.getTeams().get(1).getId());
//			float	 phanTramHome =  ((float) Math.round(((float)statisticRepository.getTongghiPhatGoc(fixtureDate.getTeams().get(0).getId()))/tongPhatGocTeam * 1000) / 10);	
//			float phanTramAway = 100- phanTramHome ;
//           
//            if(phanTramHome > phanTram | phanTramAway > phanTram) {
//            	fixtureDto = fixtureConverterDto.toDto(fixtureDate);
//            	fixtureNews.add(fixtureDto);
//           }
//		}
//              
//		}
//	
//
//	return fixtureNews;
//
//	}
	
	public List<Float> getPhanTramGhiPhatGoc(FixtureEntity2 fixtureDate ,String date , int limitTranDAuGhiGoc) {
		List<Float> listPhanTramGhiPhatGoc = new ArrayList<Float>() ;
		if(statisticRepository.getTongghiPhatGoc(fixtureDate.getTeams().get(0).getId(),date , limitTranDAuGhiGoc ) != null &
				statisticRepository.getTongghiPhatGoc(fixtureDate.getTeams().get(1).getId(),date ,limitTranDAuGhiGoc) !=null ) {
			
		float tongPhatGocTeam = statisticRepository.getTongghiPhatGoc(fixtureDate.getTeams().get(0).getId(),date , limitTranDAuGhiGoc )
				+ statisticRepository.getTongghiPhatGoc(fixtureDate.getTeams().get(1).getId(),date ,limitTranDAuGhiGoc);
		float	 phanTramHome =  ((float) Math.round(((float)statisticRepository.getTongghiPhatGoc(fixtureDate.getTeams().get(0).getId(),date,limitTranDAuGhiGoc))/tongPhatGocTeam * 1000) / 10);	
		float	 phanTramAway =  ((float) Math.round(((float)statisticRepository.getTongghiPhatGoc(fixtureDate.getTeams().get(1).getId(),date,limitTranDAuGhiGoc))/tongPhatGocTeam * 1000) / 10);	
		listPhanTramGhiPhatGoc.add(phanTramHome);
		listPhanTramGhiPhatGoc.add(phanTramAway);
		}
		return listPhanTramGhiPhatGoc ;
	}
	
	
	public List<Float> getPhanTramBiPhatGoc(FixtureEntity2 fixtureDate ,String date , int limitTranDauBiPhatGoc) {
		List<Float> listPhanTramBiPhatGoc = new ArrayList<Float>() ;
		Integer ketqua1 =  fixtureRepository.getTongSoBanGhi(fixtureDate.getTeams().get(0).getId() ,date,limitTranDauBiPhatGoc) ;
		Long team1 = fixtureDate.getTeams().get(0).getId() ;
		Long team2 = fixtureDate.getTeams().get(1).getId() ;
		Integer ketqua2 =  fixtureRepository.getTongSoBanGhi(fixtureDate.getTeams().get(0).getId() ,date,limitTranDauBiPhatGoc) ;
 		if(statisticRepository.getTongBiPhatGoc(fixtureDate.getTeams().get(0).getId(),date , limitTranDauBiPhatGoc ) !=null
				& statisticRepository.getTongBiPhatGoc(fixtureDate.getTeams().get(1).getId(),date ,limitTranDauBiPhatGoc) != null ) {
			
		float tongPhatGocTeam = statisticRepository.getTongBiPhatGoc(fixtureDate.getTeams().get(0).getId(),date , limitTranDauBiPhatGoc )
				+ statisticRepository.getTongBiPhatGoc(fixtureDate.getTeams().get(1).getId(),date ,limitTranDauBiPhatGoc);
		float	 phanTramHome =  ((float) Math.round(((float)statisticRepository.getTongBiPhatGoc(fixtureDate.getTeams().get(0).getId(),date,limitTranDauBiPhatGoc))/tongPhatGocTeam * 1000) / 10);	
		float	 phanTramAway =  ((float) Math.round(((float)statisticRepository.getTongBiPhatGoc(fixtureDate.getTeams().get(1).getId(),date,limitTranDauBiPhatGoc))/tongPhatGocTeam * 1000) / 10);	
		listPhanTramBiPhatGoc.add(phanTramHome);
		listPhanTramBiPhatGoc.add(phanTramAway);
		}
		return listPhanTramBiPhatGoc ;
	}
	
	
	public List<Float> getPhanTramTheVang(FixtureEntity2 fixtureDate ,String date , int limitTranDAuGhiGoc) {
		List<Float> listPhanTramTheVang = new ArrayList<Float>() ;
		if(statisticRepository.getTongTheVang(fixtureDate.getTeams().get(0).getId(),date , limitTranDAuGhiGoc ) != null &
				statisticRepository.getTongTheVang(fixtureDate.getTeams().get(1).getId(),date ,limitTranDAuGhiGoc) !=null ) {
			
		float tongPhatTheVang = statisticRepository.getTongTheVang(fixtureDate.getTeams().get(0).getId(),date , limitTranDAuGhiGoc )
				+ statisticRepository.getTongTheVang(fixtureDate.getTeams().get(1).getId(),date ,limitTranDAuGhiGoc);
		float	 phanTramHome =  ((float) Math.round(((float)statisticRepository.getTongTheVang(fixtureDate.getTeams().get(0).getId(),date,limitTranDAuGhiGoc))/tongPhatTheVang * 1000) / 10);	
		float	 phanTramAway =  ((float) Math.round(((float)statisticRepository.getTongTheVang(fixtureDate.getTeams().get(1).getId(),date,limitTranDAuGhiGoc))/tongPhatTheVang * 1000) / 10);	
		listPhanTramTheVang.add(phanTramHome);
		listPhanTramTheVang.add(phanTramAway);
		}
		return listPhanTramTheVang ;
	}
	
	
//
//	public List<FixtureDto> getFixturewBiPhatGoc(int phanTram , String date) {
//		List<FixtureDto> fixtureNews = new ArrayList<>();
//		FixtureDto fixtureDto = new FixtureDto();
//		List<FixtureEntity2> listFixtureDate = fixtureRepository.getAllFixtureInDate(date);
//		for (FixtureEntity2 fixtureDate : listFixtureDate) {
//		
//
//			int tongPhatGocTeam = statisticRepository.getTongBiPhatGoc(fixtureDate.getTeams().get(0).getId())	
//					+ statisticRepository.getTongBiPhatGoc(fixtureDate.getTeams().get(1).getId());
//			float	 phanTramHome =  ((float) Math.round(((float)statisticRepository.getTongBiPhatGoc(fixtureDate.getTeams().get(0).getId()))/tongPhatGocTeam * 1000) / 10);
//			if(phanTramHome >0) {
//				float phanTramAway = 100- phanTramHome ;
//				 if(phanTramHome > phanTram || phanTramAway > phanTram) {
//		            	fixtureDto = fixtureConverterDto.toDto(fixtureDate);
//		            	fixtureNews.add(fixtureDto);
//		            }
//			}
//			
//			
//		}
//
//		return fixtureNews;
//
//	}

}
