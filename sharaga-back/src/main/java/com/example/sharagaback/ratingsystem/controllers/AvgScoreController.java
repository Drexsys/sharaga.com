package com.example.sharagaback.ratingsystem.controllers;

import com.example.sharagaback.ratingsystem.services.AvgScoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/avgscore")
@RequiredArgsConstructor
public class AvgScoreController {

    private final AvgScoreService avgScoreService;

}
