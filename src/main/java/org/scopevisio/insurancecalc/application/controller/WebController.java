package org.scopevisio.insurancecalc.application.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class WebController {

    @PostMapping("/post")
    public ResponseEntity<String> postSt() {
        return ResponseEntity.ok("return String");
    }
}
