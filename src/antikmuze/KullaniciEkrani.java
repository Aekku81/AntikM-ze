package antikmuze;

import java.awt.*;
import java.io.File;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

public class KullaniciEkrani extends JFrame {

    private JPanel icerik = new JPanel(new BorderLayout(15, 15));
    private JTextField arama = new JTextField(20);

    private int kullaniciId;
    private String adSoyad;

    public KullaniciEkrani(int kullaniciId, String adSoyad) {

        this.kullaniciId = kullaniciId;
        this.adSoyad = adSoyad == null ? "" : adSoyad;

        setTitle("Antik Müze | Ziyaretçi");
        setSize(1200, 780);
        setMinimumSize(new Dimension(950, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Stil.pencere(this);

        JPanel ust = new JPanel(new BorderLayout());
        ust.setBackground(Stil.KOYU_KAHVE);
        ust.setBorder(new EmptyBorder(17, 25, 17, 25));

        JLabel baslik = new JLabel("✦  ANTİK MÜZE");
        baslik.setFont(Stil.baslik(25));
        baslik.setForeground(Stil.PARSOMEN);

        ust.add(baslik, BorderLayout.WEST);

        JLabel hosgeldin = new JLabel(
            "HOŞ GELDİNİZ, " + this.adSoyad.toUpperCase()
        );

        hosgeldin.setFont(Stil.metin(12));
        hosgeldin.setForeground(Stil.ACIK_GOLD);

        ust.add(hosgeldin, BorderLayout.EAST);

        add(ust, BorderLayout.NORTH);

        JPanel menuDis = new JPanel(new BorderLayout());
        menuDis.setBackground(Stil.KOYU_KAHVE);
        menuDis.setPreferredSize(new Dimension(235, 0));
        menuDis.setBorder(new EmptyBorder(20, 12, 20, 12));

        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(Stil.KOYU_KAHVE);

        JLabel menuBaslik = new JLabel("  KEŞFET");
        menuBaslik.setFont(Stil.kalin(12));
        menuBaslik.setForeground(Stil.GOLD);
        menuBaslik.setBorder(new EmptyBorder(5, 5, 15, 5));

        menu.add(menuBaslik);

        String[] adlar = {
            "Müze Hakkında",
            "Tablolar",
            "Heykeller",
            "Tarihi Eserler",
            "Güncel Sergiler",
            "Yaklaşan Sergiler",
            "Biletlerim"
        };

        for (String ad : adlar) {

            JButton b = new JButton("  " + ad);

            Stil.menuButon(b);

            b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
            b.setAlignmentX(Component.LEFT_ALIGNMENT);

            menu.add(b);
            menu.add(Box.createVerticalStrut(5));

            b.addActionListener(e -> sayfaAc(ad));
        }

        menu.add(Box.createVerticalStrut(20));

        JLabel araBaslik = new JLabel("  ESER ARA");
        araBaslik.setFont(Stil.kalin(12));
        araBaslik.setForeground(Stil.GOLD);

        menu.add(araBaslik);
        menu.add(Box.createVerticalStrut(9));

        Stil.alan(arama);
        arama.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        menu.add(arama);
        menu.add(Box.createVerticalStrut(8));

        JButton ara = new JButton("Arama Yap");
        Stil.altinButon(ara);

        ara.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        menu.add(ara);

        ara.addActionListener(e ->
            eserleriGoster(null, arama.getText())
        );

        JButton cikis = new JButton("Çıkış Yap");
        Stil.buton(cikis);

        cikis.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        menu.add(Box.createVerticalStrut(18));
        menu.add(cikis);

        cikis.addActionListener(e -> {
            dispose();
            new GirisEkrani().setVisible(true);
        });

        menuDis.add(menu, BorderLayout.NORTH);

        add(menuDis, BorderLayout.WEST);

        JPanel merkez = new JPanel(new BorderLayout());
        merkez.setBackground(Stil.PARSOMEN);
        merkez.setBorder(new EmptyBorder(22, 25, 22, 25));

        icerik.setBackground(Stil.PARSOMEN);

        merkez.add(icerik, BorderLayout.CENTER);

        add(merkez, BorderLayout.CENTER);

        sayfaAc("Müze Hakkında");
    }

    private void sayfaAc(String ad) {

        icerik.removeAll();

        if (ad.equals("Müze Hakkında")) {

            String[] bilgi = VeriIslemleri.ayarlariGetir();

            JPanel ana = new JPanel(new BorderLayout(15, 20));
            ana.setBackground(Stil.PARSOMEN);

            JPanel ust = new JPanel();
            ust.setLayout(new BoxLayout(ust, BoxLayout.Y_AXIS));
            ust.setBackground(Stil.PARSOMEN);

            ust.add(Stil.etiket("ANTİK MÜZEYE HOŞ GELDİNİZ", 12));
            ust.add(Box.createVerticalStrut(10));
            ust.add(Stil.baslikEtiketi("Geçmişin İzlerini Keşfedin", 29));
            ust.add(Box.createVerticalStrut(12));

            JLabel aciklama = Stil.etiket(bilgi[2], 15);
            aciklama.setForeground(Stil.SOLUK);

            ust.add(aciklama);

            JPanel kartlar = new JPanel(new GridLayout(1, 2, 15, 15));
            kartlar.setBackground(Stil.PARSOMEN);

            kartlar.add(bilgiKarti(
                "ZİYARET SAATLERİ", bilgi[0]
            ));

            kartlar.add(bilgiKarti(
                "GİRİŞ ÜCRETİ", bilgi[1] + " TL"
            ));

            JPanel sergiler = new JPanel();
            sergiler.setLayout(new BoxLayout(sergiler, BoxLayout.Y_AXIS));
            sergiler.setBackground(Stil.PARSOMEN);

            sergiler.add(Stil.baslikEtiketi("Güncel Sergiler", 21));

            for (String[] s : VeriIslemleri.sergileriGetir("GUNCEL")) {
                sergiler.add(sergiKarti(s, false));
            }

            ana.add(ust, BorderLayout.NORTH);
            ana.add(kartlar, BorderLayout.CENTER);
            ana.add(new JScrollPane(sergiler), BorderLayout.SOUTH);

            icerik.add(ana, BorderLayout.CENTER);

        } else if (ad.equals("Tablolar")) {

            eserleriGoster("Tablo", "");

        } else if (ad.equals("Heykeller")) {

            eserleriGoster("Heykel", "");

        } else if (ad.equals("Tarihi Eserler")) {

            eserleriGoster("Tarihi Eser", "");

        } else if (ad.equals("Güncel Sergiler")) {

            sergileriGoster("GUNCEL");

        } else if (ad.equals("Yaklaşan Sergiler")) {

            sergileriGoster("YAKLASAN");

        } else if (ad.equals("Biletlerim")) {

            biletlerimiGoster();
        }

        icerik.revalidate();
        icerik.repaint();
    }

    private JPanel bilgiKarti(String baslik, String deger) {

        JPanel kart = Stil.kart();

        kart.setLayout(new BoxLayout(kart, BoxLayout.Y_AXIS));

        kart.add(Stil.etiket(baslik, 12));
        kart.add(Box.createVerticalStrut(12));
        kart.add(Stil.baslikEtiketi(deger, 21));

        return kart;
    }

    private void eserleriGoster(String kategori, String kelime) {

        icerik.removeAll();

        JPanel ana = new JPanel(new BorderLayout(12, 15));
        ana.setBackground(Stil.PARSOMEN);

        String baslik = kategori == null
            ? "Eser Arama Sonuçları"
            : kategori.equals("Tablo")
                ? "Tablo Koleksiyonu"
                : kategori.equals("Heykel")
                    ? "Heykel Koleksiyonu"
                    : "Tarihi Eser Koleksiyonu";

        ana.add(
            Stil.baslikPaneli(
                baslik,
                "Müze koleksiyonundaki eserleri keşfedin."
            ),
            BorderLayout.NORTH
        );

        JPanel liste = new JPanel(new GridLayout(0, 3, 16, 16));
        liste.setBackground(Stil.PARSOMEN);

        List<String[]> eserler =
            VeriIslemleri.eserleriGetir(kategori, kelime);

        if (eserler.isEmpty()) {
            liste.add(Stil.etiket(
                "Bu kategoriye ait eser bulunamadı.", 15
            ));
        }

        for (String[] eser : eserler) {

            JPanel kart = Stil.kart();
            kart.setLayout(new BorderLayout(8, 10));

            JLabel resim = new JLabel("GÖRSEL", SwingConstants.CENTER);

            resim.setPreferredSize(new Dimension(220, 160));
            resim.setOpaque(true);
            resim.setBackground(Stil.KREM);
            resim.setForeground(Stil.BRONZ);

            if (eser[6] != null && !eser[6].isEmpty()
                    && new File(eser[6]).exists()) {

                ImageIcon icon = new ImageIcon(eser[6]);

                Image img = icon.getImage().getScaledInstance(
                    220, 160, Image.SCALE_SMOOTH
                );

                resim.setText("");
                resim.setIcon(new ImageIcon(img));
            }

            JLabel isim = Stil.baslikEtiketi(eser[1], 16);
            isim.setHorizontalAlignment(SwingConstants.CENTER);

            JButton detay = new JButton("ESER DETAYLARI");
            Stil.altinButon(detay);

            kart.add(isim, BorderLayout.NORTH);
            kart.add(resim, BorderLayout.CENTER);
            kart.add(detay, BorderLayout.SOUTH);

            detay.addActionListener(e ->
                new EserDetayPenceresi(this, eser).setVisible(true)
            );

            resim.addMouseListener(new java.awt.event.MouseAdapter() {

                public void mouseClicked(java.awt.event.MouseEvent e) {
                    new EserDetayPenceresi(
                        KullaniciEkrani.this, eser
                    ).setVisible(true);
                }
            });

            liste.add(kart);
        }

        ana.add(new JScrollPane(liste), BorderLayout.CENTER);

        icerik.add(ana, BorderLayout.CENTER);

        icerik.revalidate();
        icerik.repaint();
    }

    private void sergileriGoster(String tur) {

        icerik.removeAll();

        JPanel ana = new JPanel(new BorderLayout(12, 15));
        ana.setBackground(Stil.PARSOMEN);

        String baslik = tur.equals("GUNCEL")
            ? "Güncel Sergiler"
            : "Yaklaşan Sergiler";

        ana.add(
            Stil.baslikPaneli(
                baslik,
                "Sergi seçerek bilet satın alabilirsiniz."
            ),
            BorderLayout.NORTH
        );

        JPanel liste = new JPanel();
        liste.setLayout(new BoxLayout(liste, BoxLayout.Y_AXIS));
        liste.setBackground(Stil.PARSOMEN);

        List<String[]> sergiler =
            VeriIslemleri.sergileriGetir(tur);

        if (sergiler.isEmpty()) {
            liste.add(Stil.etiket(
                "Gösterilecek sergi bulunamadı.", 15
            ));
        }

        for (String[] s : sergiler) {

            liste.add(sergiKarti(s, true));
            liste.add(Box.createVerticalStrut(12));
        }

        ana.add(new JScrollPane(liste), BorderLayout.CENTER);

        icerik.add(ana, BorderLayout.CENTER);

        icerik.revalidate();
        icerik.repaint();
    }

    private JPanel sergiKarti(String[] s, boolean satinAl) {

        JPanel kart = Stil.kart();
        kart.setLayout(new BorderLayout(12, 8));

        JPanel bilgi = new JPanel();
        bilgi.setLayout(new BoxLayout(bilgi, BoxLayout.Y_AXIS));
        bilgi.setBackground(Stil.BEYAZ);

        bilgi.add(Stil.baslikEtiketi(s[1], 19));
        bilgi.add(Box.createVerticalStrut(6));

        bilgi.add(Stil.etiket("Konum: " + s[3], 13));
        bilgi.add(Stil.etiket(
            "Tarih: " + s[4] + " - " + s[5], 13
        ));

        JLabel fiyat = Stil.etiket(
            "Bilet: " + s[6] + " TL", 14
        );

        fiyat.setForeground(Stil.BRONZ);
        bilgi.add(fiyat);

        JTextArea aciklama = new JTextArea(s[2]);
        Stil.metinAlani(aciklama);

        aciklama.setEditable(false);
        aciklama.setBackground(Stil.BEYAZ);

        bilgi.add(aciklama);

        kart.add(bilgi, BorderLayout.CENTER);

        if (satinAl) {

            JButton al = new JButton("BİLET SATIN AL");
            Stil.altinButon(al);

            kart.add(al, BorderLayout.EAST);

            al.addActionListener(e -> biletSatinAl(s));
        }

        return kart;
    }

    private void biletSatinAl(String[] sergi) {

        JSpinner adet = new JSpinner(
            new SpinnerNumberModel(1, 1, 20, 1)
        );

        JLabel toplam = new JLabel();

        Runnable hesapla = () -> {

            double fiyat = Double.parseDouble(sergi[6]);

            toplam.setText(
                String.format(
                    "%.2f TL",
                    fiyat * (int) adet.getValue()
                )
            );
        };

        hesapla.run();

        adet.addChangeListener(e -> hesapla.run());

        JPanel panel = new JPanel(new GridLayout(2, 2, 8, 8));

        panel.add(new JLabel("Bilet adedi:"));
        panel.add(adet);

        panel.add(new JLabel("Toplam tutar:"));
        panel.add(toplam);

        int cevap = JOptionPane.showConfirmDialog(
            this,
            panel,
            sergi[1] + " - Bilet Seçimi",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (cevap != JOptionPane.OK_OPTION) {
            return;
        }

        int adetSayisi = (int) adet.getValue();

        double tutar =
            Double.parseDouble(sergi[6]) * adetSayisi;

        OdemeEkrani odeme = new OdemeEkrani(
            this, sergi[1], adetSayisi, tutar
        );

        odeme.setVisible(true);

        if (odeme.odemeBasarili()) {

            boolean sonuc = VeriIslemleri.rezervasyonEkle(
                kullaniciId,
                Integer.parseInt(sergi[0]),
                sergi[1],
                adetSayisi,
                tutar
            );

            JOptionPane.showMessageDialog(
                this,
                sonuc
                    ? "Bilet satın alma işlemi tamamlandı."
                    : "Rezervasyon kaydedilemedi."
            );
        }
    }

    private void biletlerimiGoster() {

        icerik.removeAll();

        JPanel ana = new JPanel(new BorderLayout(12, 15));
        ana.setBackground(Stil.PARSOMEN);

        ana.add(
            Stil.baslikPaneli(
                "Biletlerim",
                "Satın aldığınız biletleri görüntüleyebilir ve iptal edebilirsiniz."
            ),
            BorderLayout.NORTH
        );

        String[] sutunlar = {
            "ID",
            "Sergi",
            "Bilet",
            "Toplam (TL)",
            "Satın Alma Tarihi",
            "Durum"
        };

        DefaultTableModel model = new DefaultTableModel(
            sutunlar, 0
        ) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        JTable tablo = new JTable(model);
        Stil.tablo(tablo);

        for (String[] b :
                VeriIslemleri.kullaniciBiletleriGetir(kullaniciId)) {

            model.addRow(b);
        }

        JButton iptal = new JButton("Seçili Bileti İptal Et");
        Stil.altinButon(iptal);

        iptal.addActionListener(e -> {

            int satir = tablo.getSelectedRow();

            if (satir == -1) {
                JOptionPane.showMessageDialog(
                    this, "Önce bir bilet seçin."
                );
                return;
            }

            if (!model.getValueAt(satir, 5).toString().equals("AKTIF")) {
                JOptionPane.showMessageDialog(
                    this, "Bu bilet zaten iptal edilmiş."
                );
                return;
            }

            int id = Integer.parseInt(
                model.getValueAt(satir, 0).toString()
            );

            int onay = JOptionPane.showConfirmDialog(
                this,
                "Bileti iptal etmek istiyor musunuz?",
                "Bilet İptali",
                JOptionPane.YES_NO_OPTION
            );

            if (onay == JOptionPane.YES_OPTION) {

                boolean sonuc = VeriIslemleri.rezervasyonIptal(
                    id, kullaniciId
                );

                JOptionPane.showMessageDialog(
                    this,
                    sonuc ? "Bilet iptal edildi." : "İptal yapılamadı."
                );

                sayfaAc("Biletlerim");
            }
        });

        JPanel alt = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        alt.setBackground(Stil.PARSOMEN);
        alt.add(iptal);

        ana.add(new JScrollPane(tablo), BorderLayout.CENTER);
        ana.add(alt, BorderLayout.SOUTH);

        icerik.add(ana, BorderLayout.CENTER);

        icerik.revalidate();
        icerik.repaint();
    }
}