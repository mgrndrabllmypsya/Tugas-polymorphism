/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package e31251226_mohgarindrabellamypasya;

/**
 *
 * @author pasya
 */
public class Segitiga extends BangunDatar {
  
    double alas;
    double tinggi;

    public Segitiga(double alas, double tinggi){
       this.alas = alas;
       this.tinggi = tinggi;
    }

    public double luas(){
       return 0.5 * alas * tinggi;
    }

    public double keliling(){
       return alas + tinggi + Math.sqrt((alas*alas)+(tinggi*tinggi));
    }
}