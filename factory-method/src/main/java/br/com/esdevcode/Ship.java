package br.com.esdevcode;

public class Ship implements Transport {
    @Override
    public void deliver() {
        System.out.println(
            "Realizando entrega pelo mar"
        );
    }
}
