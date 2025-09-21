package com.calc.kalkulator.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class KalkulatorController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/calculate")
    public String calculate(
            @RequestParam double number1,
            @RequestParam double number2,
            @RequestParam String operation,
            Model model

    ) {
        double result;
        switch (operation) {
            case "+": result = number1 + number2; break;
            case "-": result = number1 - number2; break;
            case "*": result = number1 * number2; break;
            case "/": result = number2 != 0 ? number1 / number2 : Double.NaN; break;
            case "%": result = number2 != 0 ? number1 % number2 : Double.NaN; break;
            default: result = Double.NaN; break;
        }
        model.addAttribute("number1", number1);
        model.addAttribute("number2", number2);
        model.addAttribute("operation", operation);
        model.addAttribute("result", result);
        return "index";
    }
}
