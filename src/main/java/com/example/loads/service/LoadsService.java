package com.example.loads.service;

import com.example.loads.Entity.Load;
import com.example.loads.Entity.Location;
import com.example.loads.dto.LoadsRequestDto;
import com.example.loads.dto.LoadsResponseDto;
import com.example.loads.dto.LocationDto;
import com.example.loads.repository.LoadRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class LoadsService {


    private LoadRepository loadRepository;
    private ModelMapper modelMapper;

    public LoadsService(ModelMapper modelMapper, LoadRepository loadRepository) {
        this.modelMapper = modelMapper;
        this.loadRepository = loadRepository;
    }

    public LoadsResponseDto createLoad(LoadsRequestDto loadsRequestDto) {

        Load load = modelMapper.map(loadsRequestDto, Load.class);
        load.setStatus("AVAILABLE");

        Load savedload = loadRepository.save(load);

        LoadsResponseDto loadsResponseDto = modelMapper.map(savedload, LoadsResponseDto.class);
        return loadsResponseDto;

    }
}
