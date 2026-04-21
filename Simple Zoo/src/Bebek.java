/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author William
 */
public class Bebek extends Hewan implements Berenang, Terbang{

    public Bebek(String nama, String asal) {
        super(nama, asal);
    }
    
    @Override
    public void daftar() {
        System.out.println("Nama  : " + getNama());
        System.out.println("Asal  : " + getAsal());
        System.out.println("Suara : Kwek kwek!");
    }
    
    @Override
    public void renang() {
        System.out.println(getNama() + " berenang dengan kaki selaputnya!");
    }
    
    @Override
    public void terbang() {
        System.out.println(getNama() + " terbang dengan kepakan sayap kecilnya!");
    }
}
