package com.camara.exchangerateproxy.Model;

import lombok.Data;
import java.util.Map;

@Data
public class ExchangeRate {
    private String base;
    private Map<String, Double> rates;
}
