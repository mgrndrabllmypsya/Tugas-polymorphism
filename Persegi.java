/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package e31251226_mohgarindrabellamypasya;

/**
 *
 * @author pasya
 */
public class Persegi extends BangunDatar {
    
    double sisi;

    public Persegi(double sisi){
        this.sisi = sisi;
    }

    public double luas(){
        return sisi * sisi;
    }

    public double keliling(){
        return 4 * sisi;
    }
}

