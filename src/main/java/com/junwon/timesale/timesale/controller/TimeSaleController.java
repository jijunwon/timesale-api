package com.junwon.timesale.timesale.controller;

import com.junwon.timesale.timesale.dto.TimeSaleCreateRequest;
import com.junwon.timesale.timesale.dto.TimeSaleResponse;
import com.junwon.timesale.timesale.service.TimeSaleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/timesales")
public class TimeSaleController {

    private final TimeSaleService timeSaleService;

    public TimeSaleController(TimeSaleService timeSaleService) {
        this.timeSaleService = timeSaleService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TimeSaleResponse create(@Valid @RequestBody TimeSaleCreateRequest request) {
        return timeSaleService.create(request);
    }

    @GetMapping
    public List<TimeSaleResponse> getAll() {
        return timeSaleService.getAll();
    }

    @GetMapping("/active")
    public List<TimeSaleResponse> getActive() {
        return timeSaleService.getActive();
    }

    @GetMapping("/{id}")
    public TimeSaleResponse get(@PathVariable Long id) {
        return timeSaleService.get(id);
    }
}