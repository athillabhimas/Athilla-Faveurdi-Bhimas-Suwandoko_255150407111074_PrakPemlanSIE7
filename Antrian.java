package Modul7;

import java.util.LinkedList;
import java.util.Deque;
import java.util.Scanner;

public class Antrian {
    
    public static void main(String[] args) {
        Deque<String> queue = new LinkedList<> ();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Menu Antrian Pelanggan:");
            System.out.println("1. Tambah Pelanggan");
            System.out.println("2. Layani Pelanggan");
            System.out.println("3. Tampilkan Antrian paling depan");
            System.out.println("4. Tampilkan Antrian");
            System.out.println("5. Keluar");
            System.out.print("Pilih (1-5): ");
            try {
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1: 
                        System.out.print("Masukan Nama Pelanggan: ");
                        String name = sc.nextLine();

                        if (name.equals("Budi")){
                            queue.offerFirst(name);
                        } else {
                            queue.offer(name);
                        }
                        System.out.println(name + " ditambahkan ke antrian.");
                        break;
                    case 2: 
                        if (queue.isEmpty())
                            System.out.println("Antrian kosong.");
                        else {
                            String nama = queue.poll();
                            System.out.println("Melayani pelanggan : " + nama);
                        }
                        break;
                    case 3:
                        if (queue.isEmpty()) {
                            System.out.println("Tidak ada antrian");
                        } else {
                            System.out.println("Antrian paling depan: " + queue.peek());
                        }
                        break;
                    case 4:
                        System.out.println("Antrian saat ini: " + queue);
                        break;
                    case 5: 
                        System.out.println("Keluar.");
                        sc.close();
                        return;
                    default: 
                        throw new Exception("Invalid input.");
                }
            } catch(Exception e) {
                System.out.println("Invalid input.");
                sc.next();
            }
        }
    }
}
