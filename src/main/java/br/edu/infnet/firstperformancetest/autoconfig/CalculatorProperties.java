package br.edu.infnet.firstperformancetest.autoconfig;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "app.calculator")
public class CalculatorProperties {

    private int scale = 4;
    private String roundingMode = "HALF_UP";
    private boolean failOnDivideByZero = true;
}
