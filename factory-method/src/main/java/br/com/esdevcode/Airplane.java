package br.com.esdevcode;

public class Airplane implements Transport{
    @Override
    public void deliver() {
        System.out.println(
            "Realizando entrega pelo ar."
        );
    }
}
