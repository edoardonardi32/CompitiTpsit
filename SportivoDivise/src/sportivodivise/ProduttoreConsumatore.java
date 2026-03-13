/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportivodivise;

/**
 *
 * @author nardi
 */
import java.util.Random;

public class ProduttoreConsumatore extends Thread {

    private String nome;
    private String attivita;
    private IntBox scambioDivise;
    private int divisaInUso;
    private Random rnd = new Random();

    public ProduttoreConsumatore(String nome, String attivita, IntBox scambioDivise, int divisaIniziale) {
        this.nome = nome;
        this.attivita = attivita;
        this.scambioDivise = scambioDivise;
        this.divisaInUso = divisaIniziale;
    }

    public void run() {

        while (true) {

            System.out.println(nome + " " + attivita + " la divisa " + divisaInUso);

            try {
                Thread.sleep(rnd.nextInt(2000, 3000));
            } catch (InterruptedException e) {
            }

            if (scambioDivise.getNum() == 0) {

                System.out.println(nome + " trova il box vuoto, mette la divisa " + divisaInUso);

                scambioDivise.set(divisaInUso);

                while (scambioDivise.getNum() == divisaInUso) {

                    try {
                        Thread.sleep(rnd.nextInt(10, 20));
                    } catch (InterruptedException e) {
                    }

                }

                System.out.println(nome + " prende la divisa " + scambioDivise.getNum());

                divisaInUso = scambioDivise.getNum();
                scambioDivise.reset();

            } else {

                System.out.println(nome + " trova la divisa " + scambioDivise.getNum() + " e la scambia con la " + divisaInUso);

                int divisaTemp = divisaInUso;

                divisaInUso = scambioDivise.getNum();

                scambioDivise.set(divisaTemp);
            }
        }
    }
}
