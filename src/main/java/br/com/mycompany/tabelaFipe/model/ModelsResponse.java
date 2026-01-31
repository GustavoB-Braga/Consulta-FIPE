package br.com.mycompany.tabelaFipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ModelsResponse(@JsonAlias("modelos") List<ModelData> models,
                             @JsonAlias("anos") List<YearsData> years) {
}
