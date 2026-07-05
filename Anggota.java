public class Anggota {
     String nama;
    private int id;
    private String jenis; //pakai 2 tipe data untuk 3 variabel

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
