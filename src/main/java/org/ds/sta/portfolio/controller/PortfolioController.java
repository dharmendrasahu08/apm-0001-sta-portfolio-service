package org.ds.sta.portfolio.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PortfolioController {
    @GetMapping("/info")
    public String info() {
        return "Portfolio Service";
    }
}
