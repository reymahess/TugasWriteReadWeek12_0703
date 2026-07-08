import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AnggotaFileIO { //method yang dipakai untuk menyimpan data anggota ke file
    public static void simpanAnggota(List<Anggota> daftarAnggota, String namaFILe){ //method yang dipakai untuk menyimpan data anggota ke file
        try (FileWriter writer = new FileWriter(namaFILe)) { //membuat file baru dengan nama yang diberikan
            for (Anggota b : daftarAnggota) {
                writer.write(b.getNama() + "," + b.getId() + "," + b.getJenis() + "\n");
            }
            System.out.println("Data anggota berhasil disimpan ke file: " + namaFILe);
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menyimpan data anggota: " + e.getMessage());
        }
    }
    public static List<Anggota> bacaDariFile(String namaFile) { //method yang dipakai untuk membaca data anggota dari file
        List<Anggota> daftarAnggota = new ArrayList<>(); //membuat list kosong untuk menyimpan data anggota yang dibaca dari file

        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) { //membaca data dari file
            String baris;
            while ((baris = reader.readLine()) != null) { //membaca setiap baris dari file
                if((baris.isBlank())) continue;
                String[] data = baris.split(",");
                String nama = data[0];
                int id = Integer.parseInt(data[1]);
                String jenis = data[2];
                daftarAnggota.add(new Anggota(nama, id, jenis));
                
            }
            
        } catch (IOException e) { //menangani kesalahan saat membaca data dari file
            System.out.println("Terjadi kesalahan saat membaca data anggota: " + e.getMessage());
        }


        return daftarAnggota; //mengembalikan daftar anggota yang telah dibaca dari file
    }
}   
