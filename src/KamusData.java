import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class KamusData {

    private final HashMap<String, String> kamus = new HashMap<>();

    public KamusData() {
        isiKamus();
    }

    // DATABASE KOSAKATA
    private void isiKamus() {

        String[][] data = {
                {"apple", "Apel"},
                {"application", "Aplikasi"},
                {"apply", "Menerapkan"},
                {"apartment", "Apartemen"},
                {"ant", "Semut"},
                {"animal", "Hewan"},
                {"airplane", "Pesawat"},
                {"answer", "Jawaban"},
                {"arm", "Lengan"},
                {"art", "Seni"},
                {"book", "Buku"},
                {"beautiful", "Cantik"},
                {"banana", "Pisang"},
                {"ball", "Bola"},
                {"bird", "Burung"},
                {"boy", "Anak laki-laki"},
                {"baby", "Bayi"},
                {"bed", "Tempat tidur"},
                {"blue", "Biru"},
                {"bread", "Roti"},
                {"brother", "Saudara laki-laki"},
                {"car", "Mobil"},
                {"cat", "Kucing"},
                {"chair", "Kursi"},
                {"computer", "Komputer"},
                {"city", "Kota"},
                {"country", "Negara"},
                {"cold", "Dingin"},
                {"clean", "Bersih"},
                {"class", "Kelas"},
                {"dog", "Anjing"},
                {"door", "Pintu"},
                {"doctor", "Dokter"},
                {"drink", "Minum"},
                {"day", "Hari"},
                {"difficult", "Sulit"},
                {"dirty", "Kotor"},
                {"eat", "Makan"},
                {"easy", "Mudah"},
                {"elephant", "Gajah"},
                {"evening", "Sore"},
                {"eye", "Mata"},
                {"family", "Keluarga"},
                {"friend", "Teman"},
                {"flower", "Bunga"},
                {"food", "Makanan"},
                {"father", "Ayah"},
                {"fast", "Cepat"},
                {"fish", "Ikan"},
                {"good", "Baik"},
                {"girl", "Anak perempuan"},
                {"garden", "Taman"},
                {"green", "Hijau"},
                {"great", "Hebat"},
                {"happy", "Bahagia"},
                {"house", "Rumah"},
                {"hospital", "Rumah sakit"},
                {"hot", "Panas"},
                {"help", "Membantu"},
                {"hungry", "Lapar"},
                {"ice", "Es"},
                {"important", "Penting"},
                {"interesting", "Menarik"},
                {"job", "Pekerjaan"},
                {"jump", "Melompat"},
                {"king", "Raja"},
                {"kind", "Baik hati"},
                {"kitchen", "Dapur"},
                {"learn", "Belajar"},
                {"love", "Cinta"},
                {"library", "Perpustakaan"},
                {"listen", "Mendengarkan"},
                {"laptop", "Laptop"},
                {"long", "Panjang"},
                {"mother", "Ibu"},
                {"market", "Pasar"},
                {"mountain", "Gunung"},
                {"morning", "Pagi"},
                {"money", "Uang"},
                {"night", "Malam"},
                {"new", "Baru"},
                {"name", "Nama"},
                {"orange", "Jeruk"},
                {"office", "Kantor"},
                {"old", "Tua"},
                {"open", "Membuka"},
                {"people", "Orang-orang"},
                {"phone", "Telepon"},
                {"play", "Bermain"},
                {"pretty", "Cantik"},
                {"pen", "Pulpen"},
                {"pencil", "Pensil"},
                {"queen", "Ratu"},
                {"question", "Pertanyaan"},
                {"quick", "Cepat"},
                {"read", "Membaca"},
                {"red", "Merah"},
                {"river", "Sungai"},
                {"run", "Berlari"},
                {"remember", "Mengingat"},
                {"school", "Sekolah"},
                {"student", "Siswa"},
                {"sister", "Saudara perempuan"},
                {"study", "Belajar"},
                {"sleep", "Tidur"},
                {"small", "Kecil"},
                {"sky", "Langit"},
                {"sea", "Laut"},
                {"star", "Bintang"},
                {"table", "Meja"},
                {"teacher", "Guru"},
                {"tomato", "Tomat"},
                {"train", "Kereta"},
                {"think", "Berpikir"},
                {"tired", "Lelah"},
                {"tree", "Pohon"},
                {"time", "Waktu"},
                {"umbrella", "Payung"},
                {"understand", "Memahami"},
                {"village", "Desa"},
                {"voice", "Suara"},
                {"water", "Air"},
                {"window", "Jendela"},
                {"write", "Menulis"},
                {"work", "Bekerja"},
                {"walk", "Berjalan"},
                {"white", "Putih"},
                {"want", "Menginginkan"},
                {"yellow", "Kuning"},
                {"yesterday", "Kemarin"},
                {"zebra", "Zebra"},
                {"zero", "Nol"},

                // ===== KOSAKATA TAMBAHAN =====
                {"bag", "Tas"},
                {"bus", "Bus"},
                {"bridge", "Jembatan"},
                {"beach", "Pantai"},
                {"bicycle", "Sepeda"},
                {"black", "Hitam"},
                {"brown", "Cokelat"},
                {"butter", "Mentega"},
                {"breakfast", "Sarapan"},
                {"bottle", "Botol"},
                {"cloud", "Awan"},
                {"coffee", "Kopi"},
                {"cow", "Sapi"},
                {"chicken", "Ayam"},
                {"child", "Anak"},
                {"cheap", "Murah"},
                {"expensive", "Mahal"},
                {"clock", "Jam"},
                {"dinner", "Makan malam"},
                {"dream", "Mimpi"},
                {"ear", "Telinga"},
                {"earth", "Bumi"},
                {"egg", "Telur"},
                {"engine", "Mesin"},
                {"fire", "Api"},
                {"forest", "Hutan"},
                {"fruit", "Buah"},
                {"foot", "Kaki"},
                {"glass", "Gelas"},
                {"gold", "Emas"},
                {"grass", "Rumput"},
                {"hand", "Tangan"},
                {"head", "Kepala"},
                {"heart", "Hati"},
                {"horse", "Kuda"},
                {"hair", "Rambut"},
                {"island", "Pulau"},
                {"jacket", "Jaket"},
                {"juice", "Jus"},
                {"key", "Kunci"},
                {"lake", "Danau"},
                {"lamp", "Lampu"},
                {"letter", "Surat"},
                {"light", "Cahaya"},
                {"lunch", "Makan siang"},
                {"milk", "Susu"},
                {"moon", "Bulan"},
                {"music", "Musik"},
                {"nose", "Hidung"},
                {"news", "Berita"},
                {"paper", "Kertas"},
                {"rain", "Hujan"},
                {"rice", "Nasi"},
                {"road", "Jalan"},
                {"rock", "Batu"},
                {"salt", "Garam"},
                {"shirt", "Kemeja"},
                {"shoe", "Sepatu"}
        };

        for (String[] kata : data) {
            kamus.put(kata[0], kata[1]);
        }
    }

    // MENCARI ARTI KATA
    public String cariArti(String kata) {

        return kamus.get(
                kata.toLowerCase().trim()
        );
    }

    // MENGHITUNG JUMLAH KOSAKATA
    public int jumlahKata() {
        return kamus.size();
    }

    // MENCARI REKOMENDASI KATA
    public List<String> getSuggestions(String prefix) {

        List<String> suggestions = new ArrayList<>();

        String keyword = prefix.toLowerCase().trim();

        if (keyword.isEmpty()) {
            return suggestions;
        }

        for (String kata : kamus.keySet()) {

            if (kata.startsWith(keyword)
                    && !kata.equals(keyword)) {

                suggestions.add(kata);
            }
        }

        Collections.sort(suggestions);

        // Maksimal 8 rekomendasi
        if (suggestions.size() > 8) {

            return new ArrayList<>(
                    suggestions.subList(0, 8)
            );
        }

        return suggestions;
    }
}