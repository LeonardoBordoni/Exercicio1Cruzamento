package view;

import java.util.concurrent.Semaphore;
import controller.Carro;

public class Principal {
    public static void main(String[] args) {

        Semaphore cruzamento = new Semaphore(1);

        Carro carro1 = new Carro("CIMA → BAIXO (Seta vermelha)", cruzamento);
        Carro carro2 = new Carro("ESQUERDA → DIREITA (Seta verde)", cruzamento);
        Carro carro3 = new Carro("DIREITA → ESQUERDA (Seta azul)", cruzamento);
        Carro carro4 = new Carro("BAIXO → CIMA (Seta amarela)", cruzamento);

        carro1.start();
        carro2.start();
        carro3.start();
        carro4.start();
    }
}
