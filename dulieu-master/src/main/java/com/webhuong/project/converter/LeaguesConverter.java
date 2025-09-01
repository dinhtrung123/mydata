package com.webhuong.project.converter;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.webhuong.project.entity.CountryEntity;
import com.webhuong.project.entity.FixtureEntity;
import com.webhuong.project.entity.LeagueEntity;
import com.webhuong.project.entity.SeasonEntity;
import com.webhuong.project.model.Fixtures;
import com.webhuong.project.model.Leagues;
import com.webhuong.project.model.Season;
import com.webhuong.project.repository.CountryRepository;
import com.webhuong.project.repository.LeagueRepostitory;
import com.webhuong.project.repository.SeasonRepository;
@Component

public class LeaguesConverter {
	    @Autowired
	    private SeasonRepository seasonRepository;
	    
	    @Autowired
	    private CountryRepository countryRepository;
	    @Transactional
	public LeagueEntity toEntity (Leagues leagues){
		

			
			ModelMapper mapper = new ModelMapper();
			LeagueEntity leagueEntity = mapper.map(leagues.getLeague(), LeagueEntity.class);
		
			Optional<CountryEntity> countryEntity =	countryRepository.findByName(leagues.getCountry().getName());
			for (Season s : leagues.getSeasons()) {
				SeasonEntity seasonEntity = new SeasonEntity();				
				seasonEntity = mapper.map(s, SeasonEntity.class);
				Optional<SeasonEntity> sOptional = seasonRepository.findByCurrentAndEndAndStartAndYear(seasonEntity.getCurrent(), seasonEntity.getEnd(), seasonEntity.getStart(),seasonEntity.getYear() );
				if(sOptional.isPresent() == false) {
					
					seasonRepository.save(seasonEntity);
				}else
				{
					seasonEntity.setId(sOptional.get().getId());
				}
				  
			//		leagueEntity.getSeasons().add(seasonEntity);
			
				
					// TODO: handle exception
			}
			//leagueEntity.setSeasons(leagues.getSeasons());
			leagueEntity.setCountry(countryEntity.get());
			
			
			return leagueEntity ;

		
	
	}
	
	
}
