# Solution Description

## Overview
This is a Spring Boot application which supports two API requests. One to calculate trade level VaR and one to calculate portfolio level VaR. The main bean defined is a trade which
has a list of historical returns (PnL values) which represent the historical profit and loss of the trade over a time period. A trade also has a weight which is required when evaluating the VaR of a portfolio of trades.
The VaREngine implements the business logic of the application. It performs some basic validation of the request to check if the confidence level is valid, are returns provided and, for portfolio VaR, if the provided weights sum to one. For trade level VaR, it then calculates the VaR using the Apache Common Math libary. For portfolio VaR, an additional step of calculating the portfolio returns as the sum of the weighted trade returns before calculating the VaR in the same way.

## Dependencies
The application depends on the following libraries, frameworks and build tools:
Java 21 (java 21.0.8), Maven 3.6.3, Spring Boot 3.5.4 (in Maven pom), Apache Commons Math 3.6.1 (in Maven pom)

## Download application
```
git clone https://github.com/williamfoster1/var-programmer.git
```

## Steps to run application
Open a Windows Command Prompt, cd to the root folder var-programmer, run following command
```
mvn clean package spring-boot:run
```
This should start a simple Spring Boot application server

## Steps to call APIs

Once the application is started run the following example commands from Windows command prompt

To calculate trade VaR at confidence level of 90 for the provided trade profit and loss values (returns). This test request should return a value of 900.
```
curl -L "http://localhost:8080/calculateTradeVaR" -H "Content-Type: application/json" -d "{\"confidenceLevel\": 90,\"trades\":[{\"returns\": [-1000.0,100.0,-600.0,-800.0,-700.0,700.0,-300.0,-200.0,1000.0,-100.0,0.0,200.0,300.0,400.0,500.0,-500.0,600.0,800.0,-900.0,900.0,-400.0],\"weight\":0.2}]}"
```
To calculate portfolio level VaR at confidence level of 95 for the provided two trade profit and loss values (returns) and provided portfolio weights. . This test request should return a value of 1040.
```
curl -L "http://localhost:8080/calculatePortfolioVaR" -H "Content-Type: application/json" -d "{\"confidenceLevel\": 95,\"trades\":[{\"returns\": [-1000.0,100.0,-600.0,-800.0,-700.0,700.0,-300.0,-200.0,1000.0,-100.0,0.0,200.0,300.0,400.0,500.0,-500.0,600.0,800.0,-900.0,900.0,-400.0],\"weight\":0.2},{\"returns\": [-700.0,300.0,100.0,-1100.0,-300.0,500.0,300.0,300.0,1200.0,-900.0,-200.0,700.0,100.0,300.0,600.0,-200.0,300.0,400.0,-600.0,1200.0,-200.0],\"weight\":0.8}]}"
```
