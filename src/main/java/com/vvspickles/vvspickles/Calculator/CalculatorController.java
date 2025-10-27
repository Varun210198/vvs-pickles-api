package com.vvspickles.vvspickles.Calculator;

import jakarta.annotation.Resource;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calculator")
public class CalculatorController {
    private CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService){
        this.calculatorService = calculatorService;
    }

//    @GetMapping("/add")
//    public Page<Integer> add(@RequestParam Integer a , @RequestParam Integer b){
//        System.out.println("starting");
//       return  calculatorService.add(a, b);
//    }

    @GetMapping("/add")
    public int add(){
        System.out.println("starting");
        return  calculatorService.add(10, 5);
    }



}
