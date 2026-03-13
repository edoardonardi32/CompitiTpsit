/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sportivodivise;

/**
 *
 * @author nardi
 */
public class SportivoDivise {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        IntBox box = new IntBox();

        box.reset();

        ProduttoreConsumatore lavanderia =
                new ProduttoreConsumatore("Lavanderia", "lava", box, 2);

        ProduttoreConsumatore sportivo =
                new ProduttoreConsumatore("Sportivo", "sporca", box, 1);

        lavanderia.start();
        sportivo.start();
    }
    
}
