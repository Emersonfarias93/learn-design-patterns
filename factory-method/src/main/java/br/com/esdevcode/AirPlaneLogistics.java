package br.com.esdevcode;

public class AirPlaneLogistics extends Logistics{

    @Override
    protected Transport createTransport() {
        return new Airplane();
    }
}
