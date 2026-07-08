import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;  

public class Main { //class utama untuk menjalankan program
    public static void main(String[] args) {
        List<Anggota> daftarAnggota = new ArrayList<>();//agregasi, class main memiliki daftar anggota, class anggota tidak memiliki daftar anggota
        //DATA MAHASISWA (4digit terakhir)
        daftarAnggota.add(new Anggota("Reynata Mahessa", 0703, "Mahasiswa")); //
        daftarAnggota.add(new Anggota("John Doe", 1234, "Mahasiswa"));
        daftarAnggota.add(new Anggota("Jane Smith", 5678, "Mahasiswa"));
        daftarAnggota.add(new Anggota("Alice Johnson", 9012, "Mahasiswa"));
        daftarAnggota.add(new Anggota("Bob Williams", 3456, "Mahasiswa"));
        daftarAnggota.add(new Anggota("Emily Davis", 7890, "Mahasiswa"));
        daftarAnggota.add(new Anggota("Kevin Darieele", 2345, "Mahasiswa"));

        //DATA DOSEN (Tahun masuk __ 2 digit terakhir)
        daftarAnggota.add(new Anggota("Jane Smith", 202501, "Dosen"));
        daftarAnggota.add(new Anggota("John Doe", 202302, "Dosen"));
        daftarAnggota.add(new Anggota("Alice Johnson", 202303, "Dosen"));
        daftarAnggota.add(new Anggota("Bob Williams", 202304, "Dosen"));
        daftarAnggota.add(new Anggota("Emily Davis", 202305, "Dosen"));
        daftarAnggota.add(new Anggota("Michael Brown", 202306, "Dosen"));
        daftarAnggota.add(new Anggota("Sarah Wilson", 202307, "Dosen"));
        daftarAnggota.add(new Anggota("Kevin Darieele", 202308, "Dosen"));
        daftarAnggota.add(new Anggota("David Lee", 202309, "Dosen"));
        daftarAnggota.add(new Anggota("Olivia Martinez", 202310, "Dosen"));


        //DATA KARYAWAN (Tahun masuk + nomor instansi + 2 digit terakhir)
        daftarAnggota.add(new Anggota("Alice Johnson", 20230101, "Karyawan"));
        daftarAnggota.add(new Anggota("John Doe", 20230102, "Karyawan"));
        daftarAnggota.add(new Anggota("Jane Smith", 20230103, "Karyawan"));
        daftarAnggota.add(new Anggota("Bob Williams", 20230104, "Karyawan"));
        daftarAnggota.add(new Anggota("Emily Davis", 20230105, "Karyawan"));
        daftarAnggota.add(new Anggota("Michael Brown", 20230106, "Karyawan"));
        daftarAnggota.add(new Anggota("Sarah Wilson", 20230107, "Karyawan"));

        AnggotaFileIO.simpanAnggota(daftarAnggota, "daftar_anggota.txt");
    }

}
