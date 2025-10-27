package com.vvspickles.vvspickles;

import com.vvspickles.vvspickles.Calculator.CalculatorController;
import com.vvspickles.vvspickles.Calculator.CalculatorService;
import com.vvspickles.vvspickles.Calculator.PageResultMatchers;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageImpl;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


//@SpringBootTest // no need to use for unit tests, its heavy
@ExtendWith(MockitoExtension.class) //Creates and injects mocks
class VvspicklesApplicationTests {

//	@Test
//	void contextLoads() {
//	}
	@Mock    //mocks it
	public CalculatorService calculatorService ;

	@InjectMocks //injects all mocks and mocks this too
	public CalculatorController calculatorController;

	private MockMvc mockMvc;

	/**
	 * Sets up the test environment
	 */
	@BeforeEach
    public void setup() {
		mockMvc = MockMvcBuilders.standaloneSetup(calculatorController).build();
	}

	@Test
	public void testAddWhenTwoIntegersArePassed() throws Exception {
		PageImpl<Integer> expectedResult = new PageImpl<>(Arrays.asList(15));

		when(calculatorService.add(any(),any())).thenReturn(15);

		Integer a = 5;
		Integer b = 10;
		System.out.println("tefhsvjshvisksjb");
		//mockMvc.perform(get("http://localhost:8080/calculator/add/?page=0&size=10")).andExpect(PageResultMatchers.pageEquals(expectedResult));
		mockMvc.perform(get("http://localhost:8080/calculator/add"))
				.andExpect(status().isOk())
				.andExpect(content().string("15"));
		;


//		int result = calculatorController.add(a,b);

		//Assertions.assertEquals(expectedResult, result);
	}

}
