package lt.webdev.currency.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lt.webdev.currency.validation.CurrencyCode;

public class CurrencyRateDTO {

    @CurrencyCode
    private String currency;

    @Min(value = 0, message = "Rate must be greater than 0")
    private double rate;

    @NotBlank(message = "Category must not be empty")
    private String category;


    public String getCurrency() {
        return currency;
    }
    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getRate() {
        return rate;
    }
    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
}
