package com.camara.exchangerateproxy.Service;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ExchangeRateService {

    public String getRates() {
        String url = "https://api.exchangerate-api.com/v4/latest/USD";
        return new RestTemplate().getForObject(url, String.class);
    }
}