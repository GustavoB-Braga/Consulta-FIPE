package br.com.mycompany.tabelaFipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record VehicleData(@JsonAlias("Valor") String value,
                          @JsonAlias("Modelo") String model,
                          @JsonAlias("AnoModelo") int year,
                          @JsonAlias("Combustivel") String fuelType) {

    @Override
    public String toString() {
        return "\n*------ Veículo ano " + year + "------*\n→ Modelo: " + model + "\n→Tipo de combustível: " + fuelType + "\n→Valor: " + value + "\n*----------------------------*";
    }
}
