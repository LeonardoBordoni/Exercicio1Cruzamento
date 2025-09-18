package controller;

import java.util.concurrent.Semaphore;

public class Carro extends Thread {
    private String sentido;
    private Semaphore cruzamento;

    public Carro(String sentido, Semaphore cruzamento) {
        this.sentido = sentido;
        this.cruzamento = cruzamento;
    }

    @Override
    public void run() {
    	
    	int tid = (int) threadId();
    	
        try {
            cruzamento.acquire();

            System.out.println("Carro " + tid + " atravessando do sentido: " + sentido);

            Thread.sleep(2000);

            System.out.println("Carro " + tid + " saiu do cruzamento (" + sentido + ")");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            cruzamento.release();
        }
    }
}
