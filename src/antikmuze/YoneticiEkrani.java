package antikmuze;

import java.awt.*;
import java.io.File;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

public class YoneticiEkrani extends JFrame {

    private JPanel icerik;
    private CardLayout kartDuzeni;

    private JTextField eserAd = new JTextField(20);
    private JTextField sanatci = new JTextField(20);
    private JTextField yil = new JTextField(20);
    private JTextArea eserAciklama = new JTextArea(4, 20);
    private JTextField gorsel = new JTextField(20);

    private JComboBox<String> kategori =
        new JComboBox<>(new String[]{"Tablo", "Heykel", "Tarihi Eser"});

    private JTextField sergiAd = new JTextField(20);
    private JTextField konum = new JTextField(20);
    private JTextField baslangic = new JTextField("2027-01-01", 20);
    private JTextField bitis = new JTextField("2027-01-31", 20);
    private JTextField biletUcreti = new JTextField("100", 20);
    private JTextArea sergiAciklama = new JTextArea(4, 20);

    private JTextField saat = new JTextField(20);
    private JTextField ucret = new JTextField(20);
    private JTextArea muzeAciklama = new JTextArea(4, 20);

    private DefaultTableModel eserModel;
    private DefaultTableModel sergiModel;
    private DefaultTableModel rezervasyonModel;

    private JTable eserTablosu;
    private JTable sergiTablosu;

    public YoneticiEkrani() {

        setTitle("Antik Müze | Yönetim Paneli");
        setSize(1250, 800);
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Stil.pencere(this);

        JPanel sol = new JPanel();
        sol.setLayout(new BoxLayout(sol, BoxLayout.Y_AXIS));
        sol.setBackground(Stil.KOYU_KAHVE);
        sol.setPreferredSize(new Dimension(245, 0));
        sol.setBorder(new EmptyBorder(25, 13, 20, 13));

        JLabel logo = new JLabel("✦  ANTİK MÜZE");
        logo.setFont(Stil.baslik(21));
        logo.setForeground(Stil.PARSOMEN);

        JLabel baslik = new JLabel("  YÖNETİM PANELİ");
        baslik.setFont(Stil.kalin(11));
        baslik.setForeground(Stil.GOLD);
        baslik.setBorder(new EmptyBorder(8, 8, 25, 8));

        sol.add(logo);
        sol.add(baslik);

        sol.add(menuButonu("Genel Bakış", "ana"));
        sol.add(menuButonu("Eser Ekle", "eserEkle"));
        sol.add(menuButonu("Eserleri Yönet", "eserYonet"));
        sol.add(menuButonu("Sergi Yönetimi", "sergi"));
        sol.add(menuButonu("Rezervasyonlar", "rezervasyon"));
        sol.add(menuButonu("Müze Ayarları", "ayar"));

        sol.add(Box.createVerticalGlue());

        JButton cikis = new JButton("Çıkış Yap");
        Stil.altinButon(cikis);
        cikis.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        cikis.setAlignmentX(Component.LEFT_ALIGNMENT);

        sol.add(cikis);

        cikis.addActionListener(e -> {
            dispose();
            new GirisEkrani().setVisible(true);
        });

        JPanel sag = new JPanel(new BorderLayout());
        sag.setBackground(Stil.PARSOMEN);

        JPanel ust = new JPanel(new BorderLayout());
        ust.setBackground(Stil.PARSOMEN);
        ust.setBorder(new EmptyBorder(22, 28, 15, 28));

        JPanel yazi = new JPanel();
        yazi.setLayout(new BoxLayout(yazi, BoxLayout.Y_AXIS));
        yazi.setBackground(Stil.PARSOMEN);

        yazi.add(Stil.baslikEtiketi("Yönetim Merkezi", 24));

        JLabel alt = Stil.etiket("ANTİK MÜZE  /  YÖNETİCİ", 11);
        alt.setForeground(Stil.BRONZ);
        yazi.add(alt);

        ust.add(yazi, BorderLayout.WEST);
        sag.add(ust, BorderLayout.NORTH);

        kartDuzeni = new CardLayout();

        icerik = new JPanel(kartDuzeni);
        icerik.setBackground(Stil.PARSOMEN);
        icerik.setBorder(new EmptyBorder(5, 25, 25, 25));

        icerik.add(anaPaneli(), "ana");
        icerik.add(eserPaneli(), "eserEkle");
        icerik.add(eserYonetimPaneli(), "eserYonet");
        icerik.add(sergiPaneli(), "sergi");
        icerik.add(rezervasyonPaneli(), "rezervasyon");
        icerik.add(ayarPaneli(), "ayar");

        sag.add(icerik, BorderLayout.CENTER);

        add(sol, BorderLayout.WEST);
        add(sag, BorderLayout.CENTER);

        kartDuzeni.show(icerik, "ana");
    }

    private JButton menuButonu(String ad, String kart) {

        JButton b = new JButton("  " + ad);

        Stil.menuButon(b);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);

        b.addActionListener(e -> {

            if (kart.equals("ana")) {
                anaYenile();
            }

            if (kart.equals("eserYonet")) {
                eserleriListele();
            }

            if (kart.equals("sergi")) {
                sergileriListele();
            }

            if (kart.equals("rezervasyon")) {
                rezervasyonlariListele();
            }

            kartDuzeni.show(icerik, kart);
        });

        return b;
    }

    private JPanel anaPaneli() {

        JPanel panel = new JPanel(new BorderLayout(15, 20));
        panel.setBackground(Stil.PARSOMEN);

        JPanel ust = new JPanel();
        ust.setLayout(new BoxLayout(ust, BoxLayout.Y_AXIS));
        ust.setBackground(Stil.PARSOMEN);

        ust.add(Stil.baslikEtiketi("Genel Bakış", 25));
        ust.add(Box.createVerticalStrut(7));

        ust.add(Stil.etiket(
            "Müze sisteminin güncel durumunu buradan takip edebilirsiniz.",
            13
        ));

        JPanel kartlar = new JPanel(new GridLayout(1, 3, 15, 15));
        kartlar.setBackground(Stil.PARSOMEN);

        kartlar.add(istatistik(
            "TOPLAM ESER",
            String.valueOf(VeriIslemleri.eserleriGetir(null, "").size()),
            "Kayıtlı koleksiyon"
        ));

        kartlar.add(istatistik(
            "GÜNCEL SERGİ",
            String.valueOf(VeriIslemleri.sergileriGetir("GUNCEL").size()),
            "Devam eden sergiler"
        ));

        kartlar.add(istatistik(
            "YAKLAŞAN SERGİ",
            String.valueOf(VeriIslemleri.sergileriGetir("YAKLASAN").size()),
            "Programdaki sergiler"
        ));

        JPanel alt = new JPanel();
        alt.setLayout(new BoxLayout(alt, BoxLayout.Y_AXIS));
        alt.setBackground(Stil.PARSOMEN);
        alt.setBorder(new EmptyBorder(20, 0, 0, 0));

        alt.add(Stil.baslikEtiketi("Hızlı İşlemler", 20));

        JButton eser = new JButton("Yeni Eser Ekle");
        JButton sergi = new JButton("Yeni Sergi Oluştur");
        JButton rezervasyon = new JButton("Rezervasyonları Görüntüle");

        Stil.buton(eser);
        Stil.buton(sergi);
        Stil.buton(rezervasyon);

        alt.add(Box.createVerticalStrut(10));
        alt.add(eser);
        alt.add(Box.createVerticalStrut(8));
        alt.add(sergi);
        alt.add(Box.createVerticalStrut(8));
        alt.add(rezervasyon);

        eser.addActionListener(e ->
            kartDuzeni.show(icerik, "eserEkle")
        );

        sergi.addActionListener(e ->
            kartDuzeni.show(icerik, "sergi")
        );

        rezervasyon.addActionListener(e -> {
            rezervasyonlariListele();
            kartDuzeni.show(icerik, "rezervasyon");
        });

        panel.add(ust, BorderLayout.NORTH);
        panel.add(kartlar, BorderLayout.CENTER);
        panel.add(alt, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel istatistik(String baslik, String sayi, String aciklama) {

        JPanel kart = Stil.kart();
        kart.setLayout(new BoxLayout(kart, BoxLayout.Y_AXIS));

        JLabel etiket = Stil.etiket(baslik, 12);
        etiket.setForeground(Stil.BRONZ);

        JLabel deger = Stil.baslikEtiketi(sayi, 35);

        JLabel alt = Stil.etiket(aciklama, 12);
        alt.setForeground(Stil.SOLUK);

        kart.add(etiket);
        kart.add(Box.createVerticalStrut(14));
        kart.add(deger);
        kart.add(Box.createVerticalStrut(8));
        kart.add(alt);

        return kart;
    }

    private void anaYenile() {

        icerik.remove(icerik.getComponent(0));
        icerik.add(anaPaneli(), "ana");

        icerik.revalidate();
        icerik.repaint();
    }

    private JPanel baslikliPanel(String baslik, String aciklama) {

        JPanel p = new JPanel(new BorderLayout(10, 15));
        p.setBackground(Stil.PARSOMEN);

        p.add(
            Stil.baslikPaneli(baslik, aciklama),
            BorderLayout.NORTH
        );

        return p;
    }

    private JPanel formKutusu() {

        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Stil.BEYAZ);

        p.setBorder(new CompoundBorder(
            new LineBorder(new Color(222, 207, 180), 1, true),
            new EmptyBorder(18, 22, 18, 22)
        ));

        return p;
    }

    private void satir(
        JPanel p,
        GridBagConstraints g,
        int y,
        String ad,
        Component alan
    ) {

        g.gridx = 0;
        g.gridy = y;
        g.weightx = 0;
        g.fill = GridBagConstraints.HORIZONTAL;

        p.add(Stil.etiket(ad, 13), g);

        g.gridx = 1;
        g.weightx = 1;

        p.add(alan, g);
    }

    private JPanel eserPaneli() {

        JPanel ana = baslikliPanel(
            "Yeni Eser Ekle",
            "Müze koleksiyonuna yeni bir eser kaydedin."
        );

        JPanel form = formKutusu();

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 7, 8, 7);
        g.fill = GridBagConstraints.HORIZONTAL;

        Stil.alan(eserAd);
        Stil.alan(sanatci);
        Stil.alan(yil);
        Stil.alan(gorsel);
        Stil.metinAlani(eserAciklama);

        kategori.setFont(Stil.metin(14));
        kategori.setBackground(Stil.PARSOMEN);

        satir(form, g, 0, "Eser adı", eserAd);
        satir(form, g, 1, "Kategori", kategori);
        satir(form, g, 2, "Sanatçı", sanatci);
        satir(form, g, 3, "Yıl", yil);

        satir(
            form, g, 4, "Açıklama",
            new JScrollPane(eserAciklama)
        );

        JPanel resimPanel = new JPanel(new BorderLayout(8, 0));
        resimPanel.setBackground(Stil.BEYAZ);
        resimPanel.add(gorsel, BorderLayout.CENTER);

        JButton sec = new JButton("Dosya Seç");
        Stil.buton(sec);

        resimPanel.add(sec, BorderLayout.EAST);

        sec.addActionListener(e -> {

            JFileChooser secici = new JFileChooser();

            if (secici.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {

                File kaynak = secici.getSelectedFile();

                File klasor = new File("images");
                klasor.mkdirs();

                File hedef = new File(klasor, kaynak.getName());

                try {

                    java.nio.file.Files.copy(
                        kaynak.toPath(),
                        hedef.toPath(),
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING
                    );

                    gorsel.setText(hedef.getPath());

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Görsel kopyalanamadı: " + ex.getMessage()
                    );
                }
            }
        });

        satir(form, g, 5, "Eser görseli", resimPanel);

        JButton ekle = new JButton("ESERİ KAYDET");
        Stil.altinButon(ekle);

        g.gridx = 1;
        g.gridy = 6;

        form.add(ekle, g);

        ekle.addActionListener(e -> {

            if (eserAd.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                    this, "Eser adı boş bırakılamaz."
                );
                return;
            }

            boolean sonuc = VeriIslemleri.eserEkle(
                eserAd.getText(),
                kategori.getSelectedItem().toString(),
                sanatci.getText(),
                yil.getText(),
                eserAciklama.getText(),
                gorsel.getText()
            );

            JOptionPane.showMessageDialog(
                this,
                sonuc ? "Eser eklendi." : "Eser eklenemedi."
            );

            if (sonuc) {
                eserAd.setText("");
                sanatci.setText("");
                yil.setText("");
                eserAciklama.setText("");
                gorsel.setText("");
                kategori.setSelectedIndex(0);
            }
        });

        ana.add(form, BorderLayout.CENTER);

        return ana;
    }

    private JPanel eserYonetimPaneli() {

        JPanel ana = baslikliPanel(
            "Eserleri Yönet",
            "Eserleri listeleyin, ziyaretçi görünümünde önizleyin veya silin."
        );

        JPanel govde = new JPanel(new BorderLayout(10, 10));
        govde.setBackground(Stil.PARSOMEN);

        eserModel = new DefaultTableModel(
            new String[]{"ID", "Eser Adı", "Kategori", "Sanatçı", "Yıl"},
            0
        ) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        eserTablosu = new JTable(eserModel);
        Stil.tablo(eserTablosu);

        govde.add(
            new JScrollPane(eserTablosu),
            BorderLayout.CENTER
        );

        JPanel alt = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        alt.setBackground(Stil.PARSOMEN);

        JButton yenile = new JButton("Listeyi Yenile");
        JButton onizle = new JButton("Önizle");
        JButton sil = new JButton("Seçili Eseri Sil");

        Stil.buton(yenile);
        Stil.buton(onizle);
        Stil.altinButon(sil);

        alt.add(yenile);
        alt.add(onizle);
        alt.add(sil);

        govde.add(alt, BorderLayout.SOUTH);

        yenile.addActionListener(e -> eserleriListele());

        onizle.addActionListener(e -> eserOnizle());

        sil.addActionListener(e -> eserSil());

        ana.add(govde, BorderLayout.CENTER);

        return ana;
    }

    private void eserleriListele() {

        if (eserModel == null) {
            return;
        }

        eserModel.setRowCount(0);

        for (String[] e : VeriIslemleri.eserleriGetir(null, "")) {

            eserModel.addRow(new Object[]{
                e[0], e[1], e[2], e[3], e[4]
            });
        }
    }

    // YENİ ÖZELLİK: Seçilen eseri kullanıcı görünümünde açar.
    private void eserOnizle() {

        int satir = eserTablosu.getSelectedRow();

        if (satir == -1) {
            JOptionPane.showMessageDialog(
                this, "Önizlemek istediğiniz eseri seçin."
            );
            return;
        }

        int modelSatiri = eserTablosu.convertRowIndexToModel(satir);

        int id = Integer.parseInt(
            eserModel.getValueAt(modelSatiri, 0).toString()
        );

        // Seçilen eserin tüm bilgilerini veritabanından tekrar al.
        for (String[] eser : VeriIslemleri.eserleriGetir(null, "")) {

            if (Integer.parseInt(eser[0]) == id) {

                new EserDetayPenceresi(this, eser).setVisible(true);
                return;
            }
        }

        JOptionPane.showMessageDialog(
            this, "Eser bilgileri bulunamadı."
        );
    }

    private void eserSil() {

        int satir = eserTablosu.getSelectedRow();

        if (satir == -1) {
            JOptionPane.showMessageDialog(
                this, "Önce bir eser seçin."
            );
            return;
        }

        int modelSatiri = eserTablosu.convertRowIndexToModel(satir);

        int id = Integer.parseInt(
            eserModel.getValueAt(modelSatiri, 0).toString()
        );

        int onay = JOptionPane.showConfirmDialog(
            this,
            "Seçili eseri silmek istiyor musunuz?",
            "Eser Silme",
            JOptionPane.YES_NO_OPTION
        );

        if (onay == JOptionPane.YES_OPTION) {

            JOptionPane.showMessageDialog(
                this,
                VeriIslemleri.eserSil(id)
                    ? "Eser silindi."
                    : "Eser silinemedi."
            );

            eserleriListele();
        }
    }

    private JPanel sergiPaneli() {

        JPanel ana = baslikliPanel(
            "Sergi Yönetimi",
            "Sergi ekleyin ve tüm sergileri yönetebilirsiniz."
        );

        JPanel govde = new JPanel(new BorderLayout(10, 12));
        govde.setBackground(Stil.PARSOMEN);

        JPanel form = formKutusu();

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 7, 5, 7);
        g.fill = GridBagConstraints.HORIZONTAL;

        Stil.alan(sergiAd);
        Stil.alan(konum);
        Stil.alan(baslangic);
        Stil.alan(bitis);
        Stil.alan(biletUcreti);
        Stil.metinAlani(sergiAciklama);

        satir(form, g, 0, "Sergi adı", sergiAd);
        satir(form, g, 1, "Açıklama", new JScrollPane(sergiAciklama));
        satir(form, g, 2, "Konum", konum);
        satir(form, g, 3, "Başlangıç (YYYY-AA-GG)", baslangic);
        satir(form, g, 4, "Bitiş (YYYY-AA-GG)", bitis);
        satir(form, g, 5, "Bilet fiyatı (TL)", biletUcreti);

        JButton ekle = new JButton("SERGİYİ KAYDET");
        Stil.altinButon(ekle);

        g.gridx = 1;
        g.gridy = 6;

        form.add(ekle, g);

        ekle.addActionListener(e -> sergiEkle());

        sergiModel = new DefaultTableModel(
            new String[]{"ID", "Sergi", "Başlangıç", "Bitiş", "Bilet (TL)"},
            0
        ) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        sergiTablosu = new JTable(sergiModel);
        Stil.tablo(sergiTablosu);

        JPanel liste = new JPanel(new BorderLayout(8, 8));
        liste.setBackground(Stil.PARSOMEN);

        liste.add(Stil.etiket("Tüm sergiler", 14), BorderLayout.NORTH);
        liste.add(new JScrollPane(sergiTablosu), BorderLayout.CENTER);

        JPanel butonlar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        butonlar.setBackground(Stil.PARSOMEN);

        JButton yenile = new JButton("Listeyi Yenile");
        JButton sil = new JButton("Seçili Sergiyi Sil");

        Stil.buton(yenile);
        Stil.altinButon(sil);

        butonlar.add(yenile);
        butonlar.add(sil);

        liste.add(butonlar, BorderLayout.SOUTH);

        govde.add(form, BorderLayout.NORTH);
        govde.add(liste, BorderLayout.CENTER);

        ana.add(govde, BorderLayout.CENTER);

        yenile.addActionListener(e -> sergileriListele());
        sil.addActionListener(e -> sergiSil());

        return ana;
    }

    private void sergiEkle() {

        if (sergiAd.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Sergi adı boş bırakılamaz."
            );
            return;
        }

        try {

            double fiyat = Double.parseDouble(
                biletUcreti.getText().replace(",", ".")
            );

            if (fiyat < 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this, "Bilet fiyatı geçerli bir sayı olmalıdır."
            );
            return;
        }

        boolean sonuc = VeriIslemleri.sergiEkle(
            sergiAd.getText(),
            sergiAciklama.getText(),
            konum.getText(),
            baslangic.getText().trim(),
            bitis.getText().trim(),
            biletUcreti.getText()
        );

        JOptionPane.showMessageDialog(
            this,
            sonuc ? "Sergi kaydedildi." : "Sergi bilgilerini kontrol edin."
        );

        if (sonuc) {

            sergiAd.setText("");
            sergiAciklama.setText("");
            konum.setText("");
            baslangic.setText("");
            bitis.setText("");
            biletUcreti.setText("100");

            sergileriListele();
        }
    }

    private void sergileriListele() {

        if (sergiModel == null) {
            return;
        }

        sergiModel.setRowCount(0);

        for (String[] s : VeriIslemleri.sergileriGetir("TUM")) {

            sergiModel.addRow(new Object[]{
                s[0], s[1], s[4], s[5], s[6]
            });
        }
    }

    private void sergiSil() {

        int satir = sergiTablosu.getSelectedRow();

        if (satir == -1) {
            JOptionPane.showMessageDialog(
                this, "Önce silmek istediğiniz sergiyi seçin."
            );
            return;
        }

        int modelSatiri = sergiTablosu.convertRowIndexToModel(satir);

        int id = Integer.parseInt(
            sergiModel.getValueAt(modelSatiri, 0).toString()
        );

        String ad = sergiModel.getValueAt(modelSatiri, 1).toString();

        int onay = JOptionPane.showConfirmDialog(
            this,
            ad + " sergisini silmek istiyor musunuz?",
            "Sergi Silme",
            JOptionPane.YES_NO_OPTION
        );

        if (onay == JOptionPane.YES_OPTION) {

            JOptionPane.showMessageDialog(
                this,
                VeriIslemleri.sergiSil(id)
                    ? "Sergi silindi."
                    : "Sergi silinemedi."
            );

            sergileriListele();
        }
    }

    private JPanel rezervasyonPaneli() {

        JPanel ana = baslikliPanel(
            "Rezervasyonlar",
            "Ziyaretçilerin bilet işlemlerini görüntüleyin."
        );

        JPanel govde = new JPanel(new BorderLayout(10, 10));
        govde.setBackground(Stil.PARSOMEN);

        rezervasyonModel = new DefaultTableModel(
            new String[]{
                "Ziyaretçi", "Bilet Adedi", "Toplam (TL)",
                "Satın Alma Tarihi", "Sergi", "Durum"
            },
            0
        ) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        JTable tablo = new JTable(rezervasyonModel);
        Stil.tablo(tablo);

        JButton yenile = new JButton("Listeyi Yenile");
        Stil.buton(yenile);

        yenile.addActionListener(e -> rezervasyonlariListele());

        JPanel alt = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        alt.setBackground(Stil.PARSOMEN);
        alt.add(yenile);

        govde.add(new JScrollPane(tablo), BorderLayout.CENTER);
        govde.add(alt, BorderLayout.SOUTH);

        ana.add(govde, BorderLayout.CENTER);

        return ana;
    }

    private void rezervasyonlariListele() {

        if (rezervasyonModel == null) {
            return;
        }

        rezervasyonModel.setRowCount(0);

        for (String[] r : VeriIslemleri.rezervasyonlariGetir()) {
            rezervasyonModel.addRow(r);
        }
    }

    private JPanel ayarPaneli() {

        JPanel ana = baslikliPanel(
            "Müze Ayarları",
            "Müze bilgilerini ve ziyaret koşullarını düzenleyin."
        );

        JPanel form = formKutusu();

        String[] mevcut = VeriIslemleri.ayarlariGetir();

        saat.setText(mevcut[0]);
        ucret.setText(mevcut[1]);
        muzeAciklama.setText(mevcut[2]);

        Stil.alan(saat);
        Stil.alan(ucret);
        Stil.metinAlani(muzeAciklama);

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 7, 8, 7);
        g.fill = GridBagConstraints.HORIZONTAL;

        satir(form, g, 0, "Ziyaret saatleri", saat);
        satir(form, g, 1, "Giriş ücreti (TL)", ucret);
        satir(
            form, g, 2, "Müze açıklaması",
            new JScrollPane(muzeAciklama)
        );

        JButton kaydet = new JButton("AYARLARI KAYDET");
        Stil.altinButon(kaydet);

        g.gridx = 1;
        g.gridy = 3;

        form.add(kaydet, g);

        kaydet.addActionListener(e -> {

            boolean sonuc = VeriIslemleri.ayarlariKaydet(
                saat.getText(),
                ucret.getText(),
                muzeAciklama.getText()
            );

            JOptionPane.showMessageDialog(
                this,
                sonuc ? "Ayarlar güncellendi." : "Bilgileri kontrol edin."
            );
        });

        ana.add(form, BorderLayout.CENTER);

        return ana;
    }
}