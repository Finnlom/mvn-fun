package com.mycompany.app;

import java.util.List;

public interface Factorizer {

    void run(String[] args);

    List<Integer> factorize(Integer n);

    static Factorizer getInstance() {
        return FactorizerImpl.getInstance();
    }
}
