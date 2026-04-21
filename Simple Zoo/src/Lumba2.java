/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author William
 */
public class Lumba2 extends Hewan implements Berenang{

    public Lumba2(String nama, String asal) {
        super(nama, asal);
    }
    
    @Override
    public void daftar() {
        System.out.println("Nama  : " + getNama());
        System.out.println("Asal  : " + getAsal());
        System.out.println("Suara : Cit cit cit!");
    }

    @Override
    public void renang() {
        System.out.println(getNama() + " berenang dengan melompat-lompat di air!");
    }
    
    
}
