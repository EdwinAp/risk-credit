package com.edwinagv.risk_credit.controller;

import com.edwinagv.risk_credit.dto.RequestCredit;
import com.edwinagv.risk_credit.dto.domain.RiskEvaluationResult;
import com.edwinagv.risk_credit.engine.OrdenarisRiskEngine;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/api/risk")
public class RiskController {

    private final OrdenarisRiskEngine engine;

    @PostMapping("/evaluate")
    public RiskEvaluationResult evaluate(@RequestBody RequestCredit request) {
        request.setRequestDate(LocalDate.now());

        return engine.getRuleEngine().evaluate(request);
    }

    @GetMapping("/ping")
    public Map<String, String> ping() {
        Map<String, String> res = new HashMap<>();
        res.put("status", "ok");
        return res;
    }


}
