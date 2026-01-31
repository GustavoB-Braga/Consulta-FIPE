package br.com.mycompany.tabelaFipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ModelData(@JsonAlias("codigo") String code,
                         @JsonAlias("nome") String descriptionModel) {

    @Override
    public String toString() {
        return "Código: " + code + " - Descrição: " + descriptionModel;
    }
}
