package com.example.formAnalyzer.repository;


import java.util.List;
import java.util.Map;

import org.opencv.core.Mat;


public interface AnaliseFormaRepository {

    List<Map<String, Object>> detectarPontosChave(Mat imagem);

}
