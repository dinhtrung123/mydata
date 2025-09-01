package com.webhuong.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.webhuong.project.converter.CountryConverter;
import com.webhuong.project.entity.CountryEntity;
import com.webhuong.project.model.Country;
import com.webhuong.project.repository.CountryRepository;
import com.webhuong.project.util.HttpUtil;

@Service
public class CountryService {
	@Autowired
	private CountryRepository countryRepository;

	@Autowired
	private CountryConverter countryConverter;

	public void saveAll() {

		List<Country> list = HttpUtil.getOject("https://v3.football.api-sports.io/countries", "response",
				Country.class);
		CountryEntity countryEntity = new CountryEntity();
		for (Country country2 : list) {
			Optional<CountryEntity> cOptional = countryRepository.findByName(country2.getName());
			countryEntity = countryConverter.toEntity(country2);
			if (cOptional.isPresent() == true) {
				countryEntity.setId(cOptional.get().getId());
			}
			countryRepository.save(countryEntity);
		}

	}

}
