import java.io.*;
import java.util.ArrayList;

public class GuildSystem {
    public static void main(String[] args) {
        
        System.out.println("=== SKENARIO 1: PROSES SAVE ===");
        // 1. Buat ArrayList dan isi dengan 3 objek Member
        ArrayList<Member> guildMembers = new ArrayList<>();
        guildMembers.add(new Member("GLD-001", "Pipi"));
        guildMembers.add(new Member("GLD-002", "Lala"));
        guildMembers.add(new Member("GLD-003", "Naura"));

        // 2. Tulis logika Serialization dengan Try-With-Resources
        try (FileOutputStream fos = new FileOutputStream("guild_data.dat");
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            
            // Menyimpan KESELURUHAN ArrayList secara langsung
            oos.writeObject(guildMembers);
            System.out.println("[SUCCESS] Data 3 Member Guild berhasil disave ke 'guild_data.dat'!\n");

        } catch (IOException e) {
            System.err.println("[ERROR] Gagal menyimpan data: " + e.getMessage());
        }


        System.out.println("=== SKENARIO 2: PROSES LOAD ===");
        // 3. Tulis logika Deserialization
        try (FileInputStream fis = new FileInputStream("guild_data.dat");
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            
            // ====================================================================================
            // // DOWNCASTING: Method readObject() selalu mengembalikan tipe data universal 'Object'.
            // // Karena kita tahu isi file tersebut adalah ArrayList<Member>, kita harus melakukan 
            // // konversi eksplisit (downcasting) agar JVM mengenalinya kembali sebagai ArrayList.
            // ====================================================================================
            @SuppressWarnings("unchecked")
            ArrayList<Member> loadedMembers = (ArrayList<Member>) ois.readObject();

            System.out.println("[SUCCESS] Memuat data dari harddisk...");
            
            // 4. Gunakan Foreach loop untuk mencetak data
            for (Member m : loadedMembers) {
                System.out.println("ID Member : " + m.getId() + " | Nama : " + m.getNama());
            }

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("[ERROR] Gagal memuat data: " + e.getMessage());
        }
    }
}
