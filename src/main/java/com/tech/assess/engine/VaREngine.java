package com.tech.assess.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.math3.stat.descriptive.rank.Percentile;
import org.apache.commons.math3.stat.descriptive.rank.Percentile.EstimationType;

import com.tech.assess.beans.Trade;

/**
 * Class used to implement trade and portfolio level value at risk (VaR)
 */
public class VaREngine {
	
	public VaREngine() {
		// TODO Auto-generated constructor stub
	}
	

	/**
	 * Method to calculate trade level VaR given a confidence level and trade object containing historical returns
	 * @param confidenceLevel - level to calculate VaR. confidenceLevel of 95 results in the 5th percentile value being returned
	 * @param trade - object representing a trade with a portfolio weight and a list of historical returns
	 * @return trade level VaR 
	 */
	public double calculateTradeVaR(double confidenceLevel, Trade trade) {
		isLevelValid(confidenceLevel);
		List<Double> returns = trade.getReturns();
		areReturnsValid(returns);
		double var = calculateVaR(confidenceLevel, returns);
		return var;
	}
	
	/**
	 * Method to calculate portfolio level VaR given a confidence level and trade objects containing portfolio weights and historical returns
	 * @param confidenceLevel
	 * @param trades
	 * @return portfolio level VaR
	 */
	public double calculatePortfolioVaR(double confidenceLevel, List<Trade> trades) {
		isLevelValid(confidenceLevel);
		areReturnsOfSameLength(trades);
		areWeightsValid(trades);
		List<Double> portfolioReturns = calculatePortfolioReturns(trades);
		double var = calculateVaR(confidenceLevel, portfolioReturns);
		return var;
	}
	
	/**
	 * Unbox the list of type Double to array of double primitives
	 * Sort the array as Percentile method expects a sorted array
	 * @param confidenceLevel
	 * @param returns
	 * @return VaR for the provided returns
	 */
	private double calculateVaR(double confidenceLevel, List<Double> returns) {
		double[] returnsArr = returns.stream().mapToDouble(d -> d.doubleValue()).toArray();
		Arrays.sort(returnsArr);
		Percentile percentileObj = new Percentile().withEstimationType(EstimationType.R_3);
		double percentile = 100 - confidenceLevel;
		double var = percentileObj.evaluate(returnsArr, percentile);
		return Math.abs(var);	}

	/**
	 * Method to calculate portfolio returns given a list of trades. Portfolio returns are the sum of the weighted returns
	 * @param trades - list of trades with weight values from 0 and 1
	 * @return portfolio returns
	 */
	private List<Double> calculatePortfolioReturns(List<Trade> trades) {
		int noOfReturns = trades.get(0).getReturns().size();
		List<Double> portfolioReturnsList = new ArrayList<Double>();
		for(int i = 0; i < noOfReturns; i++) {
			double portfolioReturns = 0.0;
			for(Trade trade : trades) {
				double tradeWeightedReturn = trade.getWeight() * trade.getReturns().get(i);
				portfolioReturns += tradeWeightedReturn;
			}
			portfolioReturnsList.add(portfolioReturns);
		}
		return portfolioReturnsList;
	}

	private void areWeightsValid(List<Trade> trades) {
		double totalWeight = trades.stream().mapToDouble(p -> p.getWeight()).sum();
		if(totalWeight != 1.0) {
			throw new IllegalArgumentException("Provided weights must sum to 1.0");
		}
		
	}

	private void areReturnsOfSameLength(List<Trade> trades) {
		long distinctReturnSizes = trades.stream().map(p -> p.getReturns().size()).distinct().count();
		if(distinctReturnSizes != 1) {
			throw new IllegalArgumentException("All provided returns must be of same length");
		}
		
	}

	private void isLevelValid(double confidenceLevel) {
		if(confidenceLevel < 0.0 || confidenceLevel >= 100.0) {
			throw new IllegalArgumentException(String.format("Confidence must be between 0 and 100. A level of %s was provided", confidenceLevel));
		}
	}

	private void areReturnsValid(List<Double> returns) {
		if(null == returns || returns.isEmpty()) {
			throw new IllegalArgumentException("Returns provided are null or empty");
		}
	}
	

}
