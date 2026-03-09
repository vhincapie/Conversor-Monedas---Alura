package exchange;

import com.google.gson.annotations.SerializedName;

import java.util.Map;

public record ExchangeResponse(

        String status,

        @SerializedName("base_code")
        String monedaBase,

        @SerializedName("conversion_rates")
        Map<String, Double> tasasCambio

) {
}