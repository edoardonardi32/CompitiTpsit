/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sportivodivise;

/**
 *
 * @author nardi
 */
public class IntBox {
    
    private int num = 0; // 0 = box vuoto

    public synchronized void reset() {
        num = 0;
    }

    public synchronized void set(int valore) {
        num = valore;
    }

    public synchronized int getNum() {
        return num;
    }
}
