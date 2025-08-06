package com.tech.assess.beans;

import java.util.List;


/**
 * Bean to model JSON request body from REST POST request
 */
public class VaRRequest {

	private double confidenceLevel;

	private List<Trade> trades;

	public double getConfidenceLevel() {
		return confidenceLevel;
	}

	public void setConfidenceLevel(double confidenceLevel) {
		this.confidenceLevel = confidenceLevel;
	}

	public List<Trade> getTrades() {
		return trades;
	}

	public void setTrades(List<Trade> trades) {
		this.trades = trades;
	}

	@Override
	public String toString() {
		return "VaRRequest [confidenceLevel=" + confidenceLevel + ", trades=" + trades + "]";
	}

}
