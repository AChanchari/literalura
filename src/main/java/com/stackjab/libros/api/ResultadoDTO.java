package com.stackjab.libros.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResultadoDTO {
    private List<LibroDTO> results;

    public List<LibroDTO> getResults() { return results;}

    public void setResults(List<LibroDTO> results){this.results = results;}
}