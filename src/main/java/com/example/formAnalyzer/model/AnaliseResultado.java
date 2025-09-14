package com.example.formAnalyzer.model;


import lombok.Data;

import java.util.List;

@Data
public class AnaliseResultado {


    private String feedback;
    private List<PontoChave> pontoChaves;


}
