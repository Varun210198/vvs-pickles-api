package com.vvspickles.vvspickles.Calculator;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CalculatorService {
//    public Page<Integer> add(Integer a, Integer b){
//        List<Integer> result  = new ArrayList<>();
//        result.add(a+b);
//        return new PageImpl<Integer>(result);
//    }

    public int add(Integer a, Integer b){
        return a+b;
    }

}
