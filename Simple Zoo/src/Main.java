
import java.util.ArrayList;
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author William
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Hewan> daftarHewan = new ArrayList ();
        while (true) {
            System.out.println("===== KEBUN BINATANG =====\n" +
                                "1. Tambah Hewan\n" +
                                "2. Tampilkan Semua Hewan\n" +
                                "3. Tampilkan Hewan yang Bisa Terbang\n" +
                                "4. Tampilkan Hewan yang Bisa Berenang\n" +
                                "5. Keluar");
            System.out.print("Pilih menu: ");
            int menu = scanner.nextInt();
            
            if (menu == 5) {
                break;
            }
            else if (menu > 5 || menu < 1) {
                continue;
            }
            else {
                if (menu == 1) {
                    System.out.print("Jenis hewan (1.Elang / 2.Lumba-lumba / 3.Bebek):");
                    int jenis = scanner.nextInt();
                    scanner.nextLine();
                    
                    if (jenis > 3 || jenis < 1) {
                        System.out.println("Harus dari 1 - 3");
                    }
                    else {
                        if (jenis == 1) {
                            System.out.print("Masukkan nama       : ");
                            String nama = scanner.nextLine();
                            
                            System.out.print("Masukkan asal daerah: ");
                            String daerah = scanner.nextLine();
                            
                            daftarHewan.add(new Elang(nama, daerah));
                            
                            System.out.println("Hewan berhasil ditambahkan!");
                        }
                        else if (jenis == 2) {
                            System.out.print("Masukkan nama       : ");
                            String nama = scanner.nextLine();
                            
                            System.out.print("Masukkan asal daerah: ");
                            String daerah = scanner.nextLine();
                            
                            daftarHewan.add(new Lumba2(nama, daerah));
                            
                            System.out.println("Hewan berhasil ditambahkan!");
                        }
                        else if (jenis == 3) {
                            System.out.print("Masukkan nama       : ");
                            String nama = scanner.nextLine();
                            
                            System.out.print("Masukkan asal daerah: ");
                            String daerah = scanner.nextLine();
                            
                            daftarHewan.add(new Bebek(nama, daerah));
                            
                            System.out.println("Hewan berhasil ditambahkan!");
                        }
                    }
                }
                else if (menu == 2) {
                    if (daftarHewan.isEmpty()) {
                        System.out.println("Daftar hewan masih kosong!");
                    }
                    else {
                        System.out.println("--- Daftar Semua Hewan ---");
                        for (Hewan hewan : daftarHewan) {
                            hewan.daftar();
                            System.out.println("");
                        }
                    }
                }
                else if(menu == 3) {
                    boolean ketemu = false;
                    System.out.println("--- Hewan yang Bisa Terbang ---");
                    for (Hewan hewan : daftarHewan) {
                        if (hewan instanceof Terbang) {
                            ketemu = true;
                            Terbang t = (Terbang) hewan;
                            t.terbang();
                        }
                        else {
                            continue;
                        }
                    }
                    
                    if (!ketemu) {
                        System.out.println("Belum ada hewan yang bisa memiliki kemampuan terbang");
                    }
                }
                else if(menu == 4) {
                    boolean ketemu = false;
                    System.out.println("--- Hewan yang Bisa Berenang ---");
                    for (Hewan hewan : daftarHewan) {
                        if (hewan instanceof Berenang) {
                            ketemu = true;
                            Berenang b = (Berenang) hewan;
                            b.renang();
                        }
                        else {
                            continue;
                        }
                    }
                    if (!ketemu) {
                        System.out.println("Belum ada hewan yang bisa memiliki kemampuan terbang");
                    }
                }
            }
        }
    }
    
}
