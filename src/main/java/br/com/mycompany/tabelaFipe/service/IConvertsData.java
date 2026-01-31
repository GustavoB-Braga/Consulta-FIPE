package br.com.mycompany.tabelaFipe.service;

import com.fasterxml.jackson.core.type.TypeReference;

public interface IConvertsData {
    <T> T getData(String json, TypeReference<T> type);
}
