package br.edu.infnet.firstperformancetest.autoconfig;

import br.edu.infnet.firstperformancetest.services.CalculatorService;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import java.math.RoundingMode;

@AutoConfiguration
@ConditionalOnClass(name = "org.springframework.web.bind.annotation.RestController")
@EnableConfigurationProperties(CalculatorProperties.class)
public class CalculatorAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public CalculatorService calculatorService(CalculatorProperties props) {
        RoundingMode mode = RoundingMode.valueOf(props.getRoundingMode());
        return new CalculatorService(props.getScale(), mode, props.isFailOnDivideByZero());
    }
}
