package br.com.mycompany.tabelaFipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record YearsData(@JsonAlias("codigo") String code,
                        @JsonAlias("nome") String yearsDescription) {
    @Override
    public String toString() {
        return "Código: " + code + " - Marca: " + yearsDescription;
    }
}
