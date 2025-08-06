package com.tech.assess.tests;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.tech.assess.spring.VarProgammerApp;

import org.hamcrest.Matchers;

/**
 * 
 */
@SpringBootTest(classes = VarProgammerApp.class)
@AutoConfigureMockMvc
public class VaRControllerTest {
	
	@Autowired
	private MockMvc mvc;
	
	@Test
	public void testTradeVar() throws Exception {
		mvc.perform(MockMvcRequestBuilders.post("/calculateTradeVaR").accept(MediaType.APPLICATION_JSON).contentType(MediaType.APPLICATION_JSON)
				.content("{\"confidenceLevel\":90,\"trades\":[{\"returns\":[-1000.0,100.0,-600.0,-800.0,-700.0,700.0,-300.0,-200.0,1000.0,-100.0,0.0,200.0,300.0,400.0,500.0,-500.0,600.0,800.0,-900.0,900.0,-400.0],\"weight\":0.2}]}"))
				.andExpect(MockMvcResultMatchers.status().isOk())
				.andExpect(MockMvcResultMatchers.content().string(Matchers.equalTo("900.0")));
	}
	
	@Test
	public void testPortfolioVar() throws Exception {
		mvc.perform(MockMvcRequestBuilders.post("/calculatePortfolioVaR").accept(MediaType.APPLICATION_JSON).contentType(MediaType.APPLICATION_JSON)
				.content("{\r\n"
						+ "    \"confidenceLevel\": 95,\r\n"
						+ "    \"trades\":[{\r\n"
						+ "        \"returns\": [-1000.0,100.0,-600.0,-800.0,-700.0,700.0,-300.0,-200.0,1000.0,-100.0,0.0,200.0,300.0,400.0,500.0,-500.0,600.0,800.0,-900.0,900.0,-400.0],\r\n"
						+ "        \"weight\":0.2\r\n"
						+ "    },\r\n"
						+ "    {\r\n"
						+ "        \"returns\": [-700.0,300.0,100.0,-1100.0,-300.0,500.0,300.0,300.0,1200.0,-900.0,-200.0,700.0,100.0,300.0,600.0,-200.0,300.0,400.0,-600.0,1200.0,-200.0],\r\n"
						+ "        \"weight\":0.8\r\n"
						+ "    }]\r\n"
						+ "}"))
				.andExpect(MockMvcResultMatchers.status().isOk())
				.andExpect(MockMvcResultMatchers.content().string(Matchers.equalTo("1040.0")));
	}

}
