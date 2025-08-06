package com.tech.assess.spring;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tech.assess.beans.VaRRequest;
import com.tech.assess.engine.VaREngine;

/**
 * Controller class to define logic for post requests
 */
@RestController
public class VaRController {
	
	@PostMapping(path= "/calculateTradeVaR", consumes = "application/json", produces = "application/json")
	public double calculateTradeVaR(@RequestBody VaRRequest vaRRequest) {
		VaREngine vaREngine = new VaREngine();
		double vaR = vaREngine.calculateTradeVaR(vaRRequest.getConfidenceLevel(), vaRRequest.getTrades().get(0));
		return vaR;
	}
	
	@PostMapping(path= "/calculatePortfolioVaR", consumes = "application/json", produces = "application/json")
	public double calculatePortfolioVaR(@RequestBody VaRRequest vaRRequest) {
		VaREngine vaREngine = new VaREngine();
		double vaR = vaREngine.calculatePortfolioVaR(vaRRequest.getConfidenceLevel(), vaRRequest.getTrades());
		return vaR;
	}

}
