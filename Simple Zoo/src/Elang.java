/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author William
 */
public class Elang extends Hewan implements Terbang{

    public Elang(String nama, String asal) {
        super(nama, asal);
    }
    
    @Override
    public void daftar() {
        System.out.println("Nama  : " + getNama());
        System.out.println("Asal  : " + getAsal());
        System.out.println("Suara : Kshhh!");
    }

    @Override
    public void terbang() {
        System.out.println(getNama() + " terbang dengan mengepakkan sayapnya!");
    }
    
    
}
