import java.io.Serializable;

public class Member implements Serializable {
    // Memastikan versi class tetap sinkron antara proses Save dan Load
    private static final long serialVersionUID = 1L; 
    
    private String id;
    private String nama;

    // Constructor untuk inisialisasi awal
    public Member(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    // Getter untuk mengakses atribut yang dienkapsulasi saat proses Print
    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }
}
