package com.mycompany.app;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

final class FactorizerImpl implements Factorizer {

    private static volatile FactorizerImpl INSTANCE;

    private FactorizerImpl() {}

    static FactorizerImpl getInstance() {
        if (INSTANCE == null) {
            synchronized (FactorizerImpl.class) {
                if (INSTANCE == null) {
                    INSTANCE = new FactorizerImpl();
                }
            }
        }
        return INSTANCE;
    }

    @Override
    public void run(String[] args) {
        System.out.println("Hello Factorizer!");
        Stream.of(args).forEach(s -> {
            int n = Integer.parseInt(s);
            List<Integer> factors = factorize(n);
            boolean isPrime = (factors.size() == 1 && factors.get(0) == n);
            System.out.printf(" - n=%d -> %s%s%n",
                    n, factors, isPrime ? " (prime number)" : "");
        });
    }

    @Override
    public List<Integer> factorize(Integer n) {
        int x = n;
        List<Integer> res = new ArrayList<>();
        if (x <= 1) { res.add(x); return res; }

        // teile 2 so oft wie möglich
        while (x % 2 == 0) { res.add(2); x /= 2; }

        // ungerade Teiler bis sqrt(x)
        for (int f = 3; (long) f * f <= x; f += 2) {
            while (x % f == 0) { res.add(f); x /= f; }
        }

        // letzter Rest > 1 ist Primfaktor
        if (x > 1) res.add(x);
        return res;
    }
}
