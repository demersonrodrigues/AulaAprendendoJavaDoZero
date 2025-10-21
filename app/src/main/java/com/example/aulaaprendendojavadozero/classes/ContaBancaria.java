package com.example.aulaaprendendojavadozero.classes;

public class ContaBancaria {
    protected double saldo = 0;

    private void recuperarSaldo(){}
    public void sacar(){
        recuperarSaldo(); //ou o mais correto: this.recuperarSaldo();
    }
    public void transferir(){}
}
