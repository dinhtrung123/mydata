package com.webhuong.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webhuong.project.converter.CountryConverter;
import com.webhuong.project.converter.LeaguesConverter;
import com.webhuong.project.entity.LeagueEntity;
import com.webhuong.project.model.Leagues;
import com.webhuong.project.repository.LeagueRepostitory;
import com.webhuong.project.util.HttpUtil;

@Service
public class LeagueService {
	   @Autowired
	    private LeaguesConverter leaguesConverter;
	   
	   @Autowired
	    private LeagueRepostitory leagueRepostitory;
	   
	public void  saveAll () {
		List<Leagues> list = HttpUtil.getOject("https://v3.football.api-sports.io/leagues",
				"response", Leagues.class);
		for (Leagues leagues : list) {
			LeagueEntity leagueEntity = leaguesConverter.toEntity(leagues);
			   leagueRepostitory.save(leagueEntity);
		}
		    
		 
	}
}
