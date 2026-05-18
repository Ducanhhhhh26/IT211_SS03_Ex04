package com.example.demo;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping
public class SinhVienController {

    @GetMapping(value = "/sinhvien", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public List<SinhVien> getAll() {
        return Arrays.asList(
                new SinhVien("SV001", "Nguyen Van A", 8.5),
                new SinhVien("SV002", "Tran Thi B", 7.2),
                new SinhVien("SV003", "Le Van C", 9.1)
        );
    }
}

