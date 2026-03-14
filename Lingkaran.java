/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package e31251226_mohgarindrabellamypasya;

/**
 *
 * @author pasya
 */
public class Lingkaran extends BangunDatar {

    double r;

    public Lingkaran(double r){
        this.r = r;
    }

    public double luas(){
        return Math.PI * r * r;
    }

    public double keliling(){
        return 2 * Math.PI * r;
    }
}