package com.example.loads.service;


import com.example.loads.Entity.Location;
import com.example.loads.dto.LocationDto;
import com.example.loads.repository.LocationRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocationService {

    private LocationRepository locationRepository;
    private ModelMapper  modelMapper;

    public LocationService(LocationRepository locationRepository, ModelMapper modelMapper) {
        this.locationRepository = locationRepository;
        this.modelMapper = modelMapper;
    }

    public void CreateLocation(LocationDto locationDto)
    {
        Location location = modelMapper.map(locationDto,Location.class);
        locationRepository.save(location);

    }


    public List<LocationDto> getLocation()
    {
     return locationRepository.findAll()
             .stream()
             .map(location -> modelMapper.map(location,LocationDto.class))
             .toList();


    }
}
