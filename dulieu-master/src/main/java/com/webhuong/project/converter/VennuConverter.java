package com.webhuong.project.converter;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.webhuong.project.entity.VenueEntity;
import com.webhuong.project.model.Venue;

@Component
public class VennuConverter {
	public VenueEntity toEntity(Venue venue) {

		ModelMapper mapper = new ModelMapper();
		VenueEntity venueEntity = mapper.map(venue, VenueEntity.class);

		return venueEntity;
	}

}
