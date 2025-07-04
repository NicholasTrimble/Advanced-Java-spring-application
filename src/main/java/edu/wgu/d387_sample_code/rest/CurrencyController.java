package edu.wgu.d387_sample_code.rest;

import edu.wgu.d387_sample_code.service.CurrencyService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/currency")
@CrossOrigin
public class CurrencyController {

    private final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @GetMapping("/convert")
    public String convertPrice(@RequestParam String price) {
        return currencyService.convertToAllCurrencies(price);
    }
}