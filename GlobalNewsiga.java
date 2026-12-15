/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cobacobauas;

/**
 *
 * @author youra
 */
import javax.swing.*;
import java.awt.*;
import java.util.Stack;
import java.util.Arrays;
import java.util.Comparator;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class GlobalNewsiga extends JFrame {

    // =====================================
    // CLASS BERITA
    // =====================================
    static class Berita {
        String judul;
        String kategori;
        String tanggal;
        String sumber;
        String isi;

        Berita(String judul, String kategori,
               String tanggal, String sumber, String isi) {

            this.judul = judul;
            this.kategori = kategori;
            this.tanggal = tanggal;
            this.sumber = sumber;
            this.isi = isi;
        }

        @Override
        public String toString() {
            return tanggal + "  |  " + judul;
        }
    }

    // =====================================
    // CLASS NODE DOUBLY LINKED LIST
    // =====================================
    static class Node {
        Berita data;
        Node next;
        Node prev;

        Node(Berita data) {
            this.data = data;
        }
    }

    // =====================================
    // ARRAY DATA BERITA
    // =====================================
    Berita[] daftarBerita = {

        new Berita(
            "Perkembangan Teknologi AI di Indonesia",
            "Teknologi", "20 November 2026",
            "www.kompas.com",
            """
            Perkembangan teknologi kecerdasan buatan atau Artificial
            Intelligence (AI) semakin pesat. Teknologi ini mulai
            digunakan dalam berbagai bidang, mulai dari pendidikan,
            kesehatan, bisnis, hingga industri kreatif.

            Pemanfaatan AI memberikan kemudahan dalam mengolah data,
            membantu pekerjaan administratif, serta meningkatkan
            efisiensi berbagai kegiatan. Beberapa perusahaan juga
            mulai mengembangkan layanan berbasis AI.

            Di bidang pendidikan, AI dapat membantu mahasiswa
            memahami materi pembelajaran melalui sistem interaktif.
            Teknologi ini juga dapat digunakan untuk membantu guru
            dalam menyusun materi pembelajaran.

            Meskipun memberikan banyak manfaat, penggunaan AI tetap
            membutuhkan pengawasan. Masyarakat perlu memahami
            batasan teknologi tersebut agar tidak sepenuhnya
            bergantung pada hasil kecerdasan buatan.

            Pemerintah dan berbagai pihak diharapkan dapat
            meningkatkan literasi digital agar masyarakat mampu
            menggunakan teknologi AI secara bijak dan bertanggung
            jawab.
            """
        ),

        new Berita(
            "Inovasi Robot untuk Membantu Pekerjaan Manusia",
            "Teknologi", "19 November 2026",
            "www.detik.com",
            """
            Perkembangan robotika telah membawa perubahan dalam
            berbagai bidang pekerjaan. Robot kini tidak hanya
            digunakan dalam industri manufaktur, tetapi juga
            dimanfaatkan dalam bidang kesehatan dan pertanian.

            Dalam industri, robot dapat membantu proses produksi
            yang membutuhkan ketelitian tinggi. Penggunaan robot
            juga dapat mengurangi risiko kecelakaan pada pekerjaan
            yang berbahaya bagi manusia.

            Di bidang kesehatan, robot dapat membantu tenaga medis
            melakukan sejumlah pekerjaan tertentu. Teknologi robot
            juga dikembangkan untuk mendukung rehabilitasi pasien.

            Walaupun demikian, penggunaan robot membutuhkan biaya
            pengembangan dan perawatan yang tidak sedikit. Tenaga
            kerja manusia tetap dibutuhkan untuk mengoperasikan
            dan mengawasi sistem tersebut.

            Perkembangan robotika perlu diimbangi dengan peningkatan
            kemampuan sumber daya manusia agar teknologi dapat
            memberikan manfaat secara maksimal.
            """
        ),

        new Berita(
            "Perkembangan Keamanan Siber di Era Digital",
            "Teknologi", "18 November 2026",
            "www.cnnindonesia.com",
            """
            Penggunaan internet yang semakin luas membuat keamanan
            siber menjadi perhatian penting di era digital.
            Berbagai aktivitas masyarakat kini dilakukan secara
            online, termasuk transaksi keuangan dan komunikasi.

            Kondisi tersebut juga meningkatkan risiko kejahatan
            digital. Beberapa ancaman yang sering ditemukan adalah
            pencurian data, penipuan online, phishing, dan
            penyebaran perangkat lunak berbahaya.

            Pengguna internet perlu menjaga keamanan akun dengan
            menggunakan kata sandi yang kuat dan berbeda untuk
            setiap layanan. Autentikasi dua faktor juga dapat
            memberikan perlindungan tambahan.

            Perusahaan perlu memperbarui sistem keamanan secara
            rutin untuk mengurangi kemungkinan kebocoran data
            dan serangan siber.

            Kesadaran masyarakat mengenai keamanan digital menjadi
            langkah penting dalam menciptakan lingkungan internet
            yang lebih aman.
            """
        ),

        new Berita(
            "Pemerintah Tingkatkan Kualitas Pendidikan Digital",
            "Pendidikan", "17 November 2026",
            "www.kompas.com",
            """
            Pemanfaatan teknologi digital dalam pendidikan menjadi
            salah satu upaya untuk meningkatkan kualitas pembelajaran.
            Teknologi memungkinkan siswa dan mahasiswa mengakses
            materi pembelajaran dari berbagai sumber.

            Platform pembelajaran online dapat digunakan untuk
            menyampaikan materi, mengumpulkan tugas, dan melakukan
            evaluasi pembelajaran. Penggunaan teknologi ini juga
            memberikan fleksibilitas dalam kegiatan belajar.

            Namun, penerapan pendidikan digital masih menghadapi
            sejumlah tantangan. Tidak semua wilayah memiliki akses
            internet yang stabil dan perangkat yang memadai.

            Guru dan tenaga pendidik juga perlu mendapatkan
            pelatihan agar mampu memanfaatkan teknologi secara
            efektif. Penggunaan teknologi sebaiknya tidak
            menggantikan seluruh proses pembelajaran langsung.

            Kerja sama antara pemerintah, sekolah, dan masyarakat
            diperlukan agar pendidikan digital dapat memberikan
            kesempatan belajar yang lebih merata.
            """
        ),

        new Berita(
            "Program Beasiswa untuk Mahasiswa Berprestasi",
            "Pendidikan", "16 November 2026",
            "www.antaranews.com",
            """
            Beasiswa menjadi salah satu bentuk dukungan untuk
            membantu mahasiswa melanjutkan pendidikan ke jenjang
            yang lebih tinggi. Program ini dapat memberikan bantuan
            biaya pendidikan kepada mahasiswa yang memenuhi syarat.

            Beberapa program beasiswa mempertimbangkan prestasi
            akademik, sedangkan program lainnya memberikan perhatian
            pada kondisi ekonomi dan kontribusi sosial calon penerima.

            Mahasiswa yang ingin mendaftar perlu memperhatikan
            jadwal, persyaratan dokumen, dan ketentuan seleksi.
            Informasi resmi sebaiknya diperoleh melalui situs
            penyelenggara beasiswa.

            Dokumen seperti transkrip nilai, surat rekomendasi,
            dan esai motivasi perlu disiapkan sesuai ketentuan.

            Program beasiswa diharapkan dapat memperluas kesempatan
            masyarakat untuk memperoleh pendidikan berkualitas.
            """
        ),

        new Berita(
            "Pemanfaatan Teknologi dalam Pembelajaran",
            "Pendidikan", "15 November 2026",
            "www.detik.com",
            """
            Teknologi memiliki peran penting dalam mendukung
            kegiatan pembelajaran modern. Penggunaan komputer,
            tablet, dan perangkat digital lainnya memungkinkan
            proses belajar berlangsung dengan berbagai metode.

            Materi pembelajaran dapat disampaikan melalui video,
            presentasi interaktif, simulasi, dan aplikasi pendidikan.
            Metode tersebut dapat membantu peserta didik memahami
            materi yang sulit dijelaskan secara konvensional.

            Teknologi juga memungkinkan siswa mengakses sumber
            belajar dari berbagai tempat. Mereka dapat mempelajari
            materi tambahan sesuai kebutuhan masing-masing.

            Namun, penggunaan perangkat digital perlu dibatasi
            secara bijak. Gangguan dari media sosial dan hiburan
            online dapat mengurangi konsentrasi.

            Peran guru tetap penting untuk membimbing peserta didik
            dalam memilih informasi dan menggunakan teknologi
            secara bertanggung jawab.
            """
        ),

        new Berita(
            "Timnas Indonesia Persiapkan Diri Menghadapi Kompetisi",
            "Olahraga", "14 November 2026",
            "www.bolasport.com",
            """
            Persiapan menghadapi kompetisi menjadi bagian penting
            bagi setiap tim sepak bola. Latihan rutin dilakukan
            untuk meningkatkan kemampuan fisik, teknik, dan
            kerja sama antarpemain.

            Selain latihan di lapangan, tim juga perlu
            memperhatikan strategi permainan. Pelatih biasanya
            melakukan evaluasi terhadap pertandingan sebelumnya
            untuk mengetahui kekurangan yang perlu diperbaiki.

            Kondisi fisik pemain menjadi salah satu faktor yang
            memengaruhi performa selama pertandingan. Oleh karena
            itu, jadwal latihan dan waktu istirahat perlu
            diperhatikan.

            Dukungan masyarakat juga dapat memberikan motivasi
            bagi para pemain. Namun, hasil pertandingan tetap
            dipengaruhi oleh kesiapan tim dan kualitas lawan.

            Persiapan yang matang diharapkan dapat membantu tim
            menampilkan permainan terbaik dalam setiap kompetisi.
            """
        ),

        new Berita(
            "Perkembangan Atlet Muda Indonesia",
            "Olahraga", "13 November 2026",
            "www.antaranews.com",
            """
            Pembinaan atlet muda merupakan salah satu langkah
            penting dalam meningkatkan prestasi olahraga Indonesia.
            Atlet muda membutuhkan latihan yang terarah agar
            kemampuan mereka dapat berkembang secara bertahap.

            Pembinaan dapat dilakukan melalui sekolah olahraga,
            klub, maupun program pelatihan yang diselenggarakan
            oleh organisasi olahraga.

            Selain kemampuan teknik, atlet juga perlu memiliki
            kedisiplinan dan mental yang kuat. Kedua hal tersebut
            berperan penting dalam menghadapi tekanan saat
            mengikuti pertandingan.

            Fasilitas latihan dan pendampingan dari pelatih juga
            memengaruhi perkembangan atlet. Dukungan keluarga
            dapat membantu menjaga motivasi mereka.

            Dengan pembinaan berkelanjutan, atlet muda diharapkan
            dapat menjadi generasi penerus yang mampu mengharumkan
            nama Indonesia di berbagai ajang olahraga.
            """
        ),

        new Berita(
            "Pemerintah Dorong Pertumbuhan UMKM",
            "Ekonomi", "12 November 2026",
            "www.kompas.com",
            """
            Usaha Mikro, Kecil, dan Menengah atau UMKM memiliki
            peran penting dalam perekonomian Indonesia. Sektor
            ini menjadi sumber penghasilan bagi banyak masyarakat
            dan membantu menciptakan lapangan pekerjaan.

            Perkembangan teknologi memberikan peluang bagi pelaku
            UMKM untuk memperluas jangkauan pasar. Penjualan produk
            kini dapat dilakukan melalui marketplace dan media sosial.

            Namun, pelaku usaha masih menghadapi sejumlah tantangan,
            seperti keterbatasan modal, persaingan pasar, dan
            kemampuan dalam mengelola bisnis secara digital.

            Pelatihan kewirausahaan dan akses pembiayaan dapat
            membantu meningkatkan kemampuan pelaku UMKM.
            Pengelolaan keuangan yang baik juga penting untuk
            menjaga keberlangsungan usaha.

            Dukungan berbagai pihak diharapkan dapat membantu
            UMKM berkembang dan memberikan kontribusi lebih besar
            terhadap perekonomian nasional.
            """
        ),

        new Berita(
            "Perkembangan Ekonomi Digital di Indonesia",
            "Ekonomi", "11 November 2026",
            "www.cnbcindonesia.com",
            """
            Ekonomi digital berkembang seiring meningkatnya
            penggunaan internet dan perangkat teknologi.
            Berbagai kegiatan ekonomi kini dapat dilakukan
            melalui platform digital, mulai dari transaksi
            jual beli hingga layanan keuangan.

            Perubahan ini memberikan kemudahan bagi masyarakat
            dalam melakukan aktivitas ekonomi. Konsumen dapat
            membandingkan produk dan melakukan pembelian tanpa
            harus datang langsung ke toko.

            Bagi pelaku usaha, platform digital dapat membantu
            memperluas jangkauan pelanggan. Data transaksi juga
            dapat dimanfaatkan untuk memahami kebutuhan konsumen.

            Di sisi lain, perkembangan ekonomi digital membutuhkan
            perlindungan konsumen dan keamanan transaksi.
            Masyarakat perlu berhati-hati terhadap penipuan online.

            Literasi digital dan penguatan infrastruktur menjadi
            bagian penting dalam mendukung pertumbuhan ekonomi
            digital yang berkelanjutan.
            """
        ),

        new Berita(
            "Pentingnya Menjaga Pola Hidup Sehat",
            "Kesehatan", "10 November 2026",
            "www.halodoc.com",
            """
            Menjaga pola hidup sehat merupakan salah satu cara
            untuk meningkatkan kualitas hidup. Kebiasaan sederhana
            seperti mengonsumsi makanan bergizi, berolahraga,
            dan tidur yang cukup memiliki manfaat bagi tubuh.

            Aktivitas fisik secara rutin dapat membantu menjaga
            kebugaran dan mendukung kesehatan jantung. Olahraga
            juga dapat membantu mengurangi stres apabila dilakukan
            sesuai kemampuan tubuh.

            Asupan makanan yang seimbang diperlukan untuk memenuhi
            kebutuhan nutrisi. Masyarakat disarankan memperhatikan
            konsumsi sayuran, buah-buahan, protein, dan air putih.

            Selain kesehatan fisik, kesehatan mental juga perlu
            diperhatikan. Mengatur waktu istirahat dan menjaga
            hubungan sosial dapat membantu meningkatkan kesejahteraan.

            Perubahan kebiasaan sebaiknya dilakukan secara bertahap
            agar pola hidup sehat dapat diterapkan dalam jangka panjang.
            """
        ),

        new Berita(
            "Edukasi Masyarakat Mengenai Kesehatan Mental",
            "Kesehatan", "9 November 2026",
            "www.alodokter.com",
            """
            Kesehatan mental merupakan bagian penting dari
            kesehatan secara keseluruhan. Kondisi mental dapat
            memengaruhi cara seseorang berpikir, merasakan sesuatu,
            dan menjalani aktivitas sehari-hari.

            Kesadaran mengenai kesehatan mental perlu ditingkatkan
            agar masyarakat dapat memahami pentingnya menjaga
            kesejahteraan psikologis.

            Lingkungan yang mendukung dapat membantu seseorang
            menghadapi tekanan kehidupan. Komunikasi yang terbuka
            dengan keluarga dan teman juga dapat menjadi bentuk
            dukungan sosial.

            Apabila seseorang mengalami kesulitan yang mengganggu
            kehidupan sehari-hari, mencari bantuan dari tenaga
            profesional merupakan langkah yang dapat dipertimbangkan.

            Edukasi yang tepat diharapkan dapat mengurangi stigma
            dan mendorong masyarakat untuk lebih peduli terhadap
            kesehatan mental.
            """
        ),

        new Berita(
            "Inovasi Energi Terbarukan untuk Masa Depan",
            "Lingkungan", "8 November 2026",
            "www.kompas.com",
            """
            Energi terbarukan menjadi salah satu alternatif
            untuk memenuhi kebutuhan energi dengan memanfaatkan
            sumber daya alam yang dapat diperbarui.

            Beberapa sumber energi terbarukan yang telah banyak
            dikembangkan adalah energi matahari, angin, air,
            dan panas bumi. Setiap sumber energi memiliki potensi
            yang berbeda sesuai kondisi wilayah.

            Panel surya dapat mengubah energi matahari menjadi
            energi listrik. Teknologi ini dapat digunakan pada
            bangunan rumah, fasilitas umum, dan industri.

            Pengembangan energi terbarukan membutuhkan investasi,
            penelitian, dan infrastruktur yang memadai.
            Pemerintah, perusahaan, serta masyarakat memiliki
            peran dalam mendukung penerapannya.

            Pemanfaatan energi terbarukan diharapkan dapat membantu
            mengurangi ketergantungan terhadap bahan bakar fosil
            dan mendukung pembangunan berkelanjutan.
            """
        ),

        new Berita(
            "Upaya Mengurangi Sampah Plastik",
            "Lingkungan", "7 November 2026",
            "www.antaranews.com",
            """
            Sampah plastik menjadi salah satu permasalahan
            lingkungan yang membutuhkan perhatian masyarakat.
            Penggunaan plastik sekali pakai secara berlebihan
            dapat meningkatkan jumlah sampah yang sulit terurai.

            Salah satu langkah sederhana untuk mengurangi sampah
            plastik adalah membawa tas belanja sendiri.
            Masyarakat juga dapat menggunakan botol minum dan
            wadah makanan yang dapat dipakai berulang kali.

            Pemilahan sampah perlu dilakukan agar plastik yang
            masih dapat didaur ulang tidak tercampur dengan
            jenis sampah lainnya.

            Kegiatan edukasi dan pengelolaan sampah berbasis
            masyarakat dapat membantu meningkatkan kesadaran
            mengenai pentingnya menjaga lingkungan.

            Perubahan kebiasaan sehari-hari dapat memberikan
            kontribusi apabila dilakukan secara konsisten
            oleh banyak orang.
            """
        ),

        new Berita(
            "Informasi Viral yang Belum Terverifikasi",
            "Teknologi", "6 November 2026",
            "www.detik.com",
            """
            Sebuah informasi yang beredar di media sosial
            mengklaim adanya peristiwa besar yang belum disertai
            sumber informasi yang dapat dipercaya.

            Informasi tersebut menyebar melalui beberapa unggahan
            dan pesan berantai. Namun, belum terdapat bukti yang
            cukup untuk memastikan kebenaran isi informasi tersebut.

            Masyarakat diimbau untuk tidak langsung mempercayai
            maupun menyebarkan informasi yang belum jelas sumbernya.

            Sebelum membagikan sebuah berita, pengguna internet
            sebaiknya memeriksa sumber asli, tanggal publikasi,
            dan membandingkan informasi dengan sumber lain.

            Berita ini merupakan data simulasi untuk menguji
            fitur pencarian dan kategori pada aplikasi Global News.
            """
        )
    };

    // =====================================
    // DOUBLY LINKED LIST
    // =====================================
    Node head;
    Node tail;
    Node current;

    void tambahBerita(Berita berita) {

        Node baru = new Node(berita);

        if (head == null) {
            head = baru;
            tail = baru;
        } else {
            tail.next = baru;
            baru.prev = tail;
            tail = baru;
        }
    }

    Node getNodeAt(int index) {

        Node temp = head;
        int posisi = 0;

        while (temp != null && posisi < index) {
            temp = temp.next;
            posisi++;
        }

        return temp;
    }

    // =====================================
    // PENGURUTAN BERITA BERDASARKAN TANGGAL
    // =====================================
    Date ubahTanggal(String tanggal) throws ParseException {

        SimpleDateFormat format = new SimpleDateFormat(
                "d MMMM yyyy", new Locale("id", "ID"));

        format.setLenient(false);

        return format.parse(tanggal);
    }

    void urutkanBeritaTerbaru() {

        Arrays.sort(daftarBerita, Comparator.comparing(
                (Berita berita) -> {

                    try {
                        return ubahTanggal(berita.tanggal);

                    } catch (ParseException e) {
                        return new Date(0);
                    }

                }).reversed());
    }

    // =====================================
    // MENAMBAHKAN BERITA KE ARRAY
    // =====================================
    void tambahDataBerita(Berita berita) {

        daftarBerita = Arrays.copyOf(
                daftarBerita, daftarBerita.length + 1);

        daftarBerita[daftarBerita.length - 1] = berita;

        urutkanBeritaTerbaru();

        filterBerita();
    }

    // =====================================
    // MENGHAPUS BERITA DARI ARRAY
    // =====================================
    void hapusDataBerita(Berita berita) {

        int index = -1;

        for (int i = 0; i < daftarBerita.length; i++) {

            if (daftarBerita[i] == berita) {
                index = i;
                break;
            }
        }

        if (index >= 0) {

            Berita[] dataBaru =
                    new Berita[daftarBerita.length - 1];

            for (int i = 0, j = 0; i < daftarBerita.length; i++) {

                if (i != index) {
                    dataBaru[j++] = daftarBerita[i];
                }
            }

            daftarBerita = dataBaru;

            // Hapus berita yang dihapus dari seluruh Stack.
            // Ini mencegah tombol Back/Next membuka berita yang sudah dihapus.
            hapusReferensiStack(riwayatBacaan, berita);
            hapusReferensiStack(backStack, berita);
            hapusReferensiStack(nextStack, berita);

            if (current != null && current.data == berita) {
                current = null;
            }

            filterBerita();
        }
    }

    // Menghapus semua referensi objek berita tertentu dari Stack.
    void hapusReferensiStack(Stack<Berita> stack, Berita berita) {
        stack.removeIf(item -> item == berita);
    }

    // Memastikan berita masih tersimpan di Array utama.
    boolean beritaMasihAda(Berita berita) {
        for (Berita item : daftarBerita) {
            if (item == berita) {
                return true;
            }
        }
        return false;
    }

    // =====================================
    // STACK RIWAYAT BACAAN
    // =====================================
    Stack<Berita> riwayatBacaan = new Stack<>();

    void simpanRiwayat(Berita berita) {

        if (riwayatBacaan.empty()
                || riwayatBacaan.peek() != berita) {

            riwayatBacaan.push(berita);
        }
    }

    // =====================================
    // STACK NAVIGASI BACK DAN NEXT
    // =====================================
    Stack<Berita> backStack = new Stack<>();
    Stack<Berita> nextStack = new Stack<>();

    // Mencari Node berdasarkan objek Berita.
    // Berita yang tidak ada di Array utama tidak boleh dibuka kembali.
    // Jika masih ada di Array tetapi tidak masuk filter saat ini,
    // dibuat Node mandiri agar navigasi riwayat tetap bisa digunakan.
    Node cariNodeBerita(Berita berita) {

        if (berita == null || !beritaMasihAda(berita)) {
            return null;
        }

        Node temp = head;

        while (temp != null) {
            if (temp.data == berita) {
                return temp;
            }
            temp = temp.next;
        }

        return new Node(berita);
    }

    // Dipakai ketika pengguna berpindah ke berita lain
    // melalui daftar berita atau tombol Previous/Next.
    void pindahKeBerita(Node tujuan) {

        if (tujuan == null) {
            return;
        }

        if (current != null && current.data != tujuan.data) {
            backStack.push(current.data);
            nextStack.clear();
        }

        current = tujuan;
        tampilkanDetail(true);
    }

    // Kembali ke berita yang sebelumnya dibuka.
    void navigasiBack() {

        if (current == null) {
            return;
        }

        while (!backStack.empty()) {
            Berita beritaTujuan = backStack.pop();
            Node nodeTujuan = cariNodeBerita(beritaTujuan);

            // Lewati data lama jika berita sudah tidak tersedia.
            if (nodeTujuan != null) {
                nextStack.push(current.data);
                current = nodeTujuan;
                tampilkanDetail(false);
                return;
            }
        }

        backHistoryButton.setEnabled(false);
    }

    // Maju ke berita yang ditinggalkan setelah menekan Back.
    void navigasiNext() {

        if (current == null) {
            return;
        }

        while (!nextStack.empty()) {
            Berita beritaTujuan = nextStack.pop();
            Node nodeTujuan = cariNodeBerita(beritaTujuan);

            // Lewati data lama jika berita sudah tidak tersedia.
            if (nodeTujuan != null) {
                backStack.push(current.data);
                current = nodeTujuan;
                tampilkanDetail(false);
                return;
            }
        }

        nextHistoryButton.setEnabled(false);
    }

    // =====================================
    // KOMPONEN GUI
    // =====================================
    CardLayout cardLayout;
    JPanel contentPanel;

    DefaultListModel<Berita> listModel;
    JList<Berita> listBerita;

    JComboBox<String> pilihanKategori;
    JTextField pencarian;

    JLabel judulLabel;
    JLabel kategoriLabel;
    JLabel tanggalLabel;
    JLabel sumberLabel;

    JTextArea isiArea;

    JButton nextButton;
    JButton prevButton;

    // Tombol tambahan untuk navigasi riwayat Stack
    JButton backHistoryButton;
    JButton nextHistoryButton;

    boolean sedangMemperbaruiList = false;

    // =====================================
    // CONSTRUCTOR
    // =====================================
    public GlobalNewsiga() {

        setTitle("Global News - Aplikasi Berita");
        setSize(900, 650);
        setMinimumSize(new Dimension(650, 450));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        buatHalamanBeranda();
        buatHalamanDetail();

        add(contentPanel);

        filterBerita();

        cardLayout.show(contentPanel, "BERANDA");

        setVisible(true);
    }

    // =====================================
    // HALAMAN BERANDA
    // =====================================
    void buatHalamanBeranda() {

        JPanel panel = new JPanel(
                new BorderLayout(10, 10));

        panel.setBorder(BorderFactory.createEmptyBorder(
                15, 15, 15, 15));

        // JUDUL APLIKASI
        JLabel header = new JLabel(
                "GLOBAL NEWS",
                SwingConstants.CENTER);

        header.setFont(new Font("Arial",
                Font.BOLD, 28));

        header.setForeground(new Color(30, 80, 150));

        panel.add(header, BorderLayout.NORTH);

        // PENCARIAN DAN KATEGORI
        JPanel panelAtas = new JPanel(
                new FlowLayout(FlowLayout.LEFT));

        pencarian = new JTextField(20);

        pilihanKategori = new JComboBox<>(
                new String[]{
                    "Semua Kategori",
                    "Teknologi",
                    "Pendidikan",
                    "Olahraga",
                    "Ekonomi",
                    "Kesehatan",
                    "Lingkungan"
                });

        JButton cariButton = new JButton("Cari");

        panelAtas.add(new JLabel("Pencarian:"));
        panelAtas.add(pencarian);
        panelAtas.add(new JLabel("Kategori:"));
        panelAtas.add(pilihanKategori);
        panelAtas.add(cariButton);

        // DAFTAR BERITA
        listModel = new DefaultListModel<>();

        listBerita = new JList<>(listModel);

        listBerita.setFont(new Font("Arial",
                Font.PLAIN, 15));

        listBerita.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollList = new JScrollPane(listBerita);

        JLabel labelDaftar = new JLabel("Daftar Berita");

        labelDaftar.setFont(new Font("Arial",
                Font.BOLD, 16));

        JPanel panelDaftar = new JPanel(
                new BorderLayout(5, 5));

        panelDaftar.add(labelDaftar, BorderLayout.NORTH);
        panelDaftar.add(scrollList, BorderLayout.CENTER);

        // PANEL ISI BERANDA
        JPanel panelIsi = new JPanel(
                new BorderLayout(5, 10));

        panelIsi.add(panelAtas, BorderLayout.NORTH);
        panelIsi.add(panelDaftar, BorderLayout.CENTER);

        panel.add(panelIsi, BorderLayout.CENTER);

        // TOMBOL KELOLA BERITA DAN RIWAYAT
        JButton tambahButton = new JButton("Tambah Berita");
        JButton hapusButton = new JButton("Hapus Berita");
        JButton riwayatButton = new JButton("Riwayat Bacaan");

        JPanel panelBawah = new JPanel(
                new FlowLayout(FlowLayout.RIGHT));

        panelBawah.add(tambahButton);
        panelBawah.add(hapusButton);
        panelBawah.add(riwayatButton);

        panel.add(panelBawah, BorderLayout.SOUTH);

        // EVENT PENCARIAN
        cariButton.addActionListener(e -> filterBerita());

        pencarian.addActionListener(e -> filterBerita());

        pilihanKategori.addActionListener(
                e -> filterBerita());

        // EVENT MEMBUKA BERITA
        listBerita.addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && !sedangMemperbaruiList) {

                bukaBeritaTerpilih();
            }
        });

        // EVENT TAMBAH BERITA
        tambahButton.addActionListener(
                e -> dialogTambahBerita());

        // EVENT HAPUS BERITA
        hapusButton.addActionListener(
                e -> hapusBeritaTerpilih());

        // EVENT RIWAYAT
        riwayatButton.addActionListener(
                e -> tampilkanRiwayat());

        contentPanel.add(panel, "BERANDA");
    }

    // =====================================
    // DIALOG TAMBAH BERITA
    // =====================================
    void dialogTambahBerita() {

        JTextField judulField = new JTextField(25);
        JComboBox<String> kategoriField = new JComboBox<>(
                new String[]{
                    "Teknologi",
                    "Pendidikan",
                    "Olahraga",
                    "Ekonomi",
                    "Kesehatan",
                    "Lingkungan"
                });
        JTextField tanggalField = new JTextField(25);
        JTextField sumberField = new JTextField(25);

        JTextArea isiField = new JTextArea(6, 25);

        isiField.setLineWrap(true);
        isiField.setWrapStyleWord(true);

        JScrollPane scrollIsi = new JScrollPane(isiField);

        scrollIsi.setPreferredSize(new Dimension(350, 120));

        // FORM DENGAN 2 KOLOM AGAR TIDAK MEMANJANG KE BAWAH
        JPanel form = new JPanel(
                new GridLayout(5, 2, 10, 10));

        form.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10));

        form.add(new JLabel("Judul Berita:"));
        form.add(judulField);

        form.add(new JLabel("Kategori:"));
        form.add(kategoriField);

        form.add(new JLabel("Tanggal (contoh: 12 Desember 2026):"));
        form.add(tanggalField);

        form.add(new JLabel("Sumber:"));
        form.add(sumberField);

        form.add(new JLabel("Isi Berita:"));
        form.add(scrollIsi);

        int pilihan = JOptionPane.showConfirmDialog(
                this,
                form,
                "Tambah Berita",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (pilihan == JOptionPane.OK_OPTION) {

            String judul = judulField.getText().trim();
            String kategori = kategoriField.getSelectedItem().toString();
            String tanggal = tanggalField.getText().trim();
            String sumber = sumberField.getText().trim();
            String isi = isiField.getText().trim();

            if (judul.isEmpty() || kategori.isEmpty()
                    || tanggal.isEmpty() || sumber.isEmpty()
                    || isi.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this, "Semua kolom harus diisi.");

                return;
            }

            try {
                ubahTanggal(tanggal);

            } catch (ParseException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Format tanggal salah! Contoh: 12 Desember 2026");

                return;
            }

            Berita beritaBaru = new Berita(
                    judul,
                    kategori,
                    tanggal,
                    sumber,
                    isi);

            tambahDataBerita(beritaBaru);

            JOptionPane.showMessageDialog(
                    this, "Berita berhasil ditambahkan.");
        }
    }

    // =====================================
    // HAPUS BERITA MELALUI GUI
    // =====================================
    void hapusBeritaTerpilih() {

        Berita beritaDipilih = listBerita.getSelectedValue();

        if (beritaDipilih == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih berita yang ingin dihapus terlebih dahulu.");

            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus berita berikut?\n"
                        + beritaDipilih.judul,
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);

        if (konfirmasi == JOptionPane.YES_OPTION) {

            hapusDataBerita(beritaDipilih);

            JOptionPane.showMessageDialog(
                    this, "Berita berhasil dihapus.");
        }
    }

    // =====================================
    // FILTER DAN PENCARIAN BERITA
    // =====================================
    void filterBerita() {

        sedangMemperbaruiList = true;

        listModel.clear();

        head = null;
        tail = null;
        current = null;

        String kategori = pilihanKategori
                .getSelectedItem().toString();

        String keyword = pencarian.getText()
                .trim().toLowerCase();

        // BERITA TERBARU DITAMPILKAN PALING ATAS
        urutkanBeritaTerbaru();

        for (Berita berita : daftarBerita) {

            boolean cocokKategori =
                    kategori.equals("Semua Kategori")
                    || berita.kategori.equals(kategori);

            boolean cocokJudul =
                    berita.judul.toLowerCase()
                    .contains(keyword);

            if (cocokKategori && cocokJudul) {

                tambahBerita(berita);

                listModel.addElement(berita);
            }
        }

        sedangMemperbaruiList = false;
    }

    // =====================================
    // MEMBUKA BERITA TERPILIH
    // =====================================
    void bukaBeritaTerpilih() {

        int index = listBerita.getSelectedIndex();

        if (index >= 0) {

            Node beritaBaru = getNodeAt(index);

            if (beritaBaru != null) {
                pindahKeBerita(beritaBaru);
            }
        }
    }

    // =====================================
    // HALAMAN DETAIL BERITA
    // =====================================
    void buatHalamanDetail() {

        JPanel panel = new JPanel(
                new BorderLayout(10, 10));

        panel.setBorder(BorderFactory.createEmptyBorder(
                15, 20, 15, 20));

        // INFORMASI BERITA
        JPanel panelInfo = new JPanel();

        panelInfo.setLayout(new BoxLayout(
                panelInfo, BoxLayout.Y_AXIS));

        judulLabel = new JLabel("Judul Berita");

        judulLabel.setFont(new Font("Arial",
                Font.BOLD, 24));

        kategoriLabel = new JLabel("Kategori");
        tanggalLabel = new JLabel("Tanggal");
        sumberLabel = new JLabel("Sumber");

        panelInfo.add(judulLabel);
        panelInfo.add(Box.createVerticalStrut(10));
        panelInfo.add(kategoriLabel);
        panelInfo.add(tanggalLabel);
        panelInfo.add(sumberLabel);

        // ISI BERITA
        isiArea = new JTextArea();

        isiArea.setFont(new Font("Arial",
                Font.PLAIN, 16));

        isiArea.setLineWrap(true);
        isiArea.setWrapStyleWord(true);
        isiArea.setEditable(false);

        isiArea.setMargin(new Insets(15, 15, 15, 15));

        // SCROLL ATAS DAN BAWAH
        JScrollPane scrollBerita = new JScrollPane(isiArea);

        scrollBerita.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        scrollBerita.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        // TOMBOL NAVIGASI
        JButton kembaliButton = new JButton("Kembali");

        prevButton = new JButton("Berita Sebelumnya");
        nextButton = new JButton("Berita Berikutnya");

        // TOMBOL TAMBAHAN UNTUK NAVIGASI RIWAYAT STACK
        backHistoryButton = new JButton("<");
        nextHistoryButton = new JButton(">");

        // PANEL NAVIGASI RIWAYAT DI KANAN ATAS
        JPanel panelNavigasiRiwayat = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 5, 0));

        panelNavigasiRiwayat.add(backHistoryButton);
        panelNavigasiRiwayat.add(nextHistoryButton);

        // PANEL ATAS: TOMBOL BACK/NEXT DI ATAS, INFORMASI BERITA DI BAWAH
        JPanel panelAtasDetail = new JPanel(new BorderLayout(5, 10));
        panelAtasDetail.add(panelNavigasiRiwayat, BorderLayout.NORTH);
        panelAtasDetail.add(panelInfo, BorderLayout.CENTER);

        // TOMBOL NAVIGASI BERITA TETAP DI BAGIAN BAWAH
        JPanel panelTombol = new JPanel(
                new FlowLayout(FlowLayout.CENTER));

        panelTombol.add(kembaliButton);
        panelTombol.add(prevButton);
        panelTombol.add(nextButton);

        // SUSUNAN DETAIL
        panel.add(panelAtasDetail, BorderLayout.NORTH);
        panel.add(scrollBerita, BorderLayout.CENTER);
        panel.add(panelTombol, BorderLayout.SOUTH);

        // EVENT KEMBALI
        kembaliButton.addActionListener(e -> {
            cardLayout.show(contentPanel, "BERANDA");
        });

        // EVENT BERITA SEBELUMNYA (DOUBLY LINKED LIST)
        prevButton.addActionListener(e -> {

            if (current != null && current.prev != null) {
                pindahKeBerita(current.prev);
            }
        });

        // EVENT BERITA BERIKUTNYA (DOUBLY LINKED LIST)
        nextButton.addActionListener(e -> {

            if (current != null && current.next != null) {
                pindahKeBerita(current.next);
            }
        });

        // EVENT BACK BERDASARKAN RIWAYAT STACK
        backHistoryButton.addActionListener(e -> {
            navigasiBack();
        });

        // EVENT NEXT BERDASARKAN RIWAYAT STACK
        nextHistoryButton.addActionListener(e -> {
            navigasiNext();
        });

        contentPanel.add(panel, "DETAIL");
    }

    // =====================================
    // MENAMPILKAN DETAIL BERITA
    // =====================================
    void tampilkanDetail(boolean simpan) {

        if (current == null) {
            return;
        }

        Berita berita = current.data;

        judulLabel.setText(berita.judul);

        kategoriLabel.setText(
                "Kategori: " + berita.kategori);

        tanggalLabel.setText(
                "Tanggal: " + berita.tanggal);

        sumberLabel.setText(
                "Sumber: " + berita.sumber);

        isiArea.setText(berita.isi);

        // SCROLL KEMBALI KE POSISI PALING ATAS
        isiArea.setCaretPosition(0);

        if (simpan) {
            simpanRiwayat(berita);
        }

        prevButton.setEnabled(current.prev != null);
        nextButton.setEnabled(current.next != null);

        // Tombol Back/Next aktif hanya jika Stack terkait berisi data.
        backHistoryButton.setEnabled(!backStack.empty());
        nextHistoryButton.setEnabled(!nextStack.empty());

        cardLayout.show(contentPanel, "DETAIL");
    }

    // =====================================
    // MENAMPILKAN RIWAYAT BACAAN
    // =====================================
    void tampilkanRiwayat() {

        if (riwayatBacaan.empty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Belum ada berita yang dibaca.",
                    "Riwayat Bacaan",
                    JOptionPane.INFORMATION_MESSAGE);

            return;
        }

        StringBuilder hasil = new StringBuilder();

        hasil.append("RIWAYAT BACAAN\n\n");

        // MENAMPILKAN DARI TERBARU
        for (int i = riwayatBacaan.size() - 1;
                i >= 0; i--) {

            hasil.append(riwayatBacaan.get(i).judul);
            hasil.append("\n\n");
        }

        // PEEK: MELIHAT DATA TERATAS STACK
        hasil.append("Terakhir dibaca: ");
        hasil.append(riwayatBacaan.peek().judul);

        JTextArea areaRiwayat = new JTextArea(
                hasil.toString());

        areaRiwayat.setEditable(false);

        areaRiwayat.setFont(new Font("Arial",
                Font.PLAIN, 14));

        JScrollPane scroll = new JScrollPane(areaRiwayat);

        scroll.setPreferredSize(new Dimension(450, 300));

        JButton hapusButton = new JButton("Hapus Terakhir");
        JButton tutupButton = new JButton("Tutup");

        JDialog dialog = new JDialog(
                this, "Riwayat Bacaan", true);

        dialog.setLayout(new FlowLayout());

        dialog.add(scroll);
        dialog.add(hapusButton);
        dialog.add(tutupButton);

        // POP: MENGHAPUS DATA TERATAS STACK
        hapusButton.addActionListener(e -> {

            if (!riwayatBacaan.empty()) {

                Berita dihapus = riwayatBacaan.pop();

                JOptionPane.showMessageDialog(
                        dialog,
                        "Riwayat dihapus: " + dihapus.judul);

                dialog.dispose();

                tampilkanRiwayat();
            }
        });

        tutupButton.addActionListener(
                e -> dialog.dispose());

        dialog.pack();

        dialog.setLocationRelativeTo(this);

        dialog.setVisible(true);
    }

    // =====================================
    // MAIN PROGRAM
    // =====================================
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new GlobalNewsiga();
        });
    }
}


