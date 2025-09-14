package com.example.formAnalyzer.service;

import com.example.formAnalyzer.model.AnaliseResultado;
import org.opencv.core.Mat;

public interface AnaliseFormaService {

    AnaliseResultado analisarImagem(Mat imagem);


}
