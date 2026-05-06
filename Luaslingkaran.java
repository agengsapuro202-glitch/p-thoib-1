/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package luaslingkaran;

/**
 *
 * @author user
 */
public class Luaslingkaran {

    public double luas_lingkaran(int diameter) {
        int jari2 = diameter / 2; 
        double luas = Math.PI * Math.pow(jari2, 2);
        return luas;
    }
    public static void main(String[] args) {
        Luaslingkaran mt = new Luaslingkaran();
        System.out.println(mt.luas_lingkaran(20));
        System.exit(0);
    }
    
}
