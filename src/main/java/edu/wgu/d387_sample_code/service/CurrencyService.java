package edu.wgu.d387_sample_code.service;

import org.springframework.stereotype.Service;
import java.text.DecimalFormat;

@Service
public class CurrencyService {

    private static final DecimalFormat df = new DecimalFormat("0.00");

    public String convertToAllCurrencies(String price) {
        try {
            double basePrice = Double.parseDouble(price);
            return String.format(
                    "USD: $%s\nCAD: C$%s\nEUR: €%s",
                    df.format(basePrice),
                    df.format(basePrice * 1.25),
                    df.format(basePrice * 0.85)
            );
        } catch (NumberFormatException e) {
            return "Price format error";
        }
    }
}