package com.tech.assess.beans;

import java.util.List;

/**
 * Bean to model trade object
 */
public class Trade {

	private List<Double> returns;
	private double weight;

	public Trade() {
		// TODO Auto-generated constructor stub
	}

	public Trade(List<Double> returns, double weight) {
		this.returns = returns;
		this.weight = weight;
	}

	public Trade(List<Double> returns) {
		this.returns = returns;
	}

	public List<Double> getReturns() {
		return returns;
	}

	public void setReturns(List<Double> returns) {
		this.returns = returns;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	@Override
	public String toString() {
		return "Trade [returns=" + returns + ", weight=" + weight + "]";
	}

}
