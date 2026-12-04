package br.com.esdevcode;

public class Truck  implements Transport {

    @Override
    public void deliver() {
        System.out.println(
            "Realizando entrega por terra"
        );
    }
}
