public class Anggota {
    private String nama; //encapsulation
    private int id; // encapsulation
    private String jenis; //pakai 2 tipe data untuk 3 variabel, encapsulation

    public Anggota(String nama, int id, String jenis) { //constructor
        this.nama = nama;
        this.id = id;
        this.jenis = jenis;
    }
    public String getNama() {//getter
        return nama;
    }
    public int getId() {//getter
        return id;
    }
    public String getJenis() {//getter
        return jenis;
    }
}
