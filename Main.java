/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package e31251226_mohgarindrabellamypasya;

/**
 *
 * @author pasya
 */
public class Main {

    public static void main(String[] args) {

        BangunDatar bd;

        bd = new Persegi(4);
        System.out.println("Luas Persegi : " + bd.luas());

        bd = new Lingkaran(7);
        System.out.println("Luas Lingkaran : " + bd.luas());

        bd = new Segitiga(6, 8);
        System.out.println("Luas Segitiga : " + bd.luas());
    }
}
