package main;

import model.Guerreiro;
import model.Mago;

public class Main {
    public static void main(String[] args) {
        Guerreiro protagonista = new Guerreiro("Rafael");
        Mago inimigo = new Mago("Saruman");

        do{
            protagonista.atacar(inimigo);
            if(inimigo.estaVivo()) {
                inimigo.atacar(protagonista);
            }
            protagonista.mostraStatus();
            inimigo.mostraStatus();
            System.out.println("-----------");
        } while(protagonista.estaVivo() && inimigo.estaVivo());
    }
}
