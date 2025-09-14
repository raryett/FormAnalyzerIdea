package com.example.formAnalyzer.service;

import com.example.formAnalyzer.model.AnaliseResultado;
import org.opencv.core.Mat;

public class AnaliseFormaServiceImp  implements AnaliseFormaService {

    @Override
    public AnaliseResultado analisarImagem(Mat imagem) {
        return new AnaliseResultado();
    }
}
