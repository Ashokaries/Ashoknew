package com.example.loads.controller;

import com.example.loads.Entity.Location;
import com.example.loads.dto.LocationDto;
import com.example.loads.service.LoadsService;
import com.example.loads.service.LocationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("location")
public class LocationController {

    private LocationService locationService;
    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }


    @PostMapping
    public void CreateLocation(@RequestBody LocationDto locationDto)
    {
    locationService.CreateLocation(locationDto);
    }

    @GetMapping
    public List<LocationDto> getLocation()
    {
        return  locationService.getLocation();
    }

}
