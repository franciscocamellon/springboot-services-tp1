package br.edu.infnet.firstperformancetest.controllers;

import br.edu.infnet.firstperformancetest.dto.OperationPostRequest;
import br.edu.infnet.firstperformancetest.services.CalculatorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping("/add")
    public double add(@RequestParam double a, @RequestParam double b) {
        return calculatorService.sum(a, b);
    }

    @GetMapping("/subtract")
    public double subtract(@RequestParam double a, @RequestParam double b) {
        return calculatorService.subtraction(a, b);
    }

    @GetMapping("/multiply")
    public double multiply(@RequestParam double a, @RequestParam double b) {
        return calculatorService.multiplication(a, b);
    }

    @GetMapping("/divide")
    public double divide(@RequestParam double a, @RequestParam double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisor não pode ser zero.");
        }
        return calculatorService.division(a, b);
    }
    @GetMapping("/pow")
    public double pow(@RequestParam double a, @RequestParam double b) {
        return calculatorService.pow(a, b);
    }
    @PostMapping("/add")
    public double add(@RequestBody OperationPostRequest operationRequest) {
        return calculatorService.sum(operationRequest.getA(), operationRequest.getB());
    }

    @PostMapping("/subtract")
    public double subtract(@RequestBody OperationPostRequest operationRequest) {
        return calculatorService.subtraction(operationRequest.getA(), operationRequest.getB());
    }

    @PostMapping("/multiply")
    public double multiply(@RequestBody OperationPostRequest operationRequest) {
        return calculatorService.multiplication(operationRequest.getA(), operationRequest.getB());
    }

    @PostMapping("/divide")
    public double divide(@RequestBody OperationPostRequest operationRequest) {
        return calculatorService.division(operationRequest.getA(), operationRequest.getB());
    }

    @PostMapping("/pow")
    public double pow(@RequestBody OperationPostRequest operationRequest) {
        return calculatorService.pow(operationRequest.getA(), operationRequest.getB());
    }
}
