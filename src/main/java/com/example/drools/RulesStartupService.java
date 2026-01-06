package com.example.drools;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class RulesStartupService {

    @Autowired
    private RulesService rulesService;

    @PostConstruct
    public void init() {
        System.out.println("🚀 RulesStartupService started");
        rulesService.initializeRules();
    }
}
