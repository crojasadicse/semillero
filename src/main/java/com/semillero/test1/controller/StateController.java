package com.semillero.test1.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.semillero.test1.commons.PaginationModel;
import com.semillero.test1.dto.StateRequestDto;
import com.semillero.test1.dto.StateResponseDto;

import com.semillero.test1.service.IStateService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/states")
public class StateController {

    private final IStateService stateService;
    

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<StateResponseDto> create( @Valid @RequestBody StateRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stateService.save(dto));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<StateResponseDto> update(@PathVariable Long id, @RequestBody StateRequestDto dto) {
        return ResponseEntity.status(HttpStatus.OK).body(stateService.update(id, dto));
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/{id}")
    public ResponseEntity<StateResponseDto> get(@PathVariable Long id) {

        return ResponseEntity.status(HttpStatus.OK).body(stateService.findById(id));

    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<StateResponseDto> delete(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(stateService.delete(id));
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping
    public ResponseEntity<Iterable<StateResponseDto>> getAll() {
        return ResponseEntity.status(HttpStatus.OK).body(stateService.findAll());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/pagination")
    public ResponseEntity<Iterable<StateResponseDto>> pagination(@RequestBody PaginationModel paginationModel) {

        var page = stateService.getPagination(paginationModel);

        return ResponseEntity.status(HttpStatus.OK).body(page);
    }

    

}
