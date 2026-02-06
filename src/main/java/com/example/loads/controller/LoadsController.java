package com.example.loads.controller;


import com.example.loads.dto.LoadsRequestDto;
import com.example.loads.dto.LoadsResponseDto;
import com.example.loads.service.LoadsService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("loads")
@AllArgsConstructor
@Slf4j
public class LoadsController {


    public LoadsController(LoadsService loadsService) {
        this.loadsService = loadsService;
    }

    private LoadsService loadsService;

    @PostMapping
    public LoadsResponseDto createLoad(@RequestBody LoadsRequestDto loadsRequestDto) {

        LoadsResponseDto loadsResponseDto = loadsService.createLoad(loadsRequestDto);

        return loadsResponseDto;
    }

}

