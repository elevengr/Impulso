package com.nunes.Impulso.core;

import org.springframework.stereotype.Service;

@Service
public class EMA {
    public Double calculateEMA () {

        double previousEMA = 0.0;

        Integer[] values = {1, 1, 0, 0, 0, 1, 1, 1, 1, 0, 1, 0, 1, 1};

        double a = 2.0 / (values.length + 1.0);

        for (var value : values) {
            previousEMA = a * value + (a - 1) * previousEMA;
        }

        return Math.round(previousEMA * 100.0) / 100.0;
    }
}
