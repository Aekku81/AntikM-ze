package antikmuze;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VeriIslemleri {

    public static boolean giris(String ad, String sifre, String rol) {
        String sql = "SELECT id FROM kullanicilar WHERE kullanici_adi=? AND sifre=SHA2(?,256) AND rol=?";

        try (Connection c = Veritabani.baglan();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, ad);
            p.setString(2, sifre);
            p.setString(3, rol);

            return p.executeQuery().next();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public static String[] kullaniciBilgisiGetir(String ad, String sifre, String rol) {
        String sql = "SELECT id,ad_soyad FROM kullanicilar WHERE kullanici_adi=? AND sifre=SHA2(?,256) AND rol=?";

        try (Connection c = Veritabani.baglan();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, ad);
            p.setString(2, sifre);
            p.setString(3, rol);

            ResultSet r = p.executeQuery();

            if (r.next()) {
                return new String[]{
                    r.getString("id"),
                    r.getString("ad_soyad")
                };
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    public static boolean kayit(String adSoyad, String kullaniciAdi, String sifre) {
        String sql = "INSERT INTO kullanicilar(ad_soyad,kullanici_adi,sifre,rol) VALUES(?,?,SHA2(?,256),'USER')";

        try (Connection c = Veritabani.baglan();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, adSoyad);
            p.setString(2, kullaniciAdi);
            p.setString(3, sifre);

            p.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public static List<String[]> eserleriGetir(String kategori, String arama) {
        List<String[]> liste = new ArrayList<>();

        String sql = "SELECT * FROM eserler WHERE kategori LIKE ? AND ad LIKE ? ORDER BY ad";

        try (Connection c = Veritabani.baglan();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, kategori == null ? "%" : kategori);
            p.setString(2, "%" + (arama == null ? "" : arama) + "%");

            ResultSet r = p.executeQuery();

            while (r.next()) {
                liste.add(new String[]{
                    r.getString("id"),
                    r.getString("ad"),
                    r.getString("kategori"),
                    r.getString("sanatci"),
                    r.getString("yil"),
                    r.getString("aciklama"),
                    r.getString("gorsel_yolu")
                });
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return liste;
    }

    public static boolean eserEkle(String ad, String kategori, String sanatci,
            String yil, String aciklama, String gorsel) {

        String sql = "INSERT INTO eserler(ad,kategori,sanatci,yil,aciklama,gorsel_yolu) VALUES(?,?,?,?,?,?)";

        try (Connection c = Veritabani.baglan();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, ad);
            p.setString(2, kategori);
            p.setString(3, sanatci);
            p.setString(4, yil);
            p.setString(5, aciklama);
            p.setString(6, gorsel);

            p.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // Sergi türleri: TUM, GUNCEL, YAKLASAN, GECMIS
    // Dönen dizi: ID, ad, açıklama, konum, başlangıç, bitiş, bilet ücreti.

    public static List<String[]> sergileriGetir(String tur) {
        List<String[]> liste = new ArrayList<>();

        String kosul = "1=1";

        if ("GUNCEL".equals(tur)) {
            kosul = "CURDATE() BETWEEN baslangic AND bitis";
        } else if ("YAKLASAN".equals(tur)) {
            kosul = "baslangic > CURDATE()";
        } else if ("GECMIS".equals(tur)) {
            kosul = "bitis < CURDATE()";
        }

        String sql = "SELECT * FROM sergiler WHERE " + kosul + " ORDER BY baslangic";

        try (Connection c = Veritabani.baglan();
             PreparedStatement p = c.prepareStatement(sql)) {

            ResultSet r = p.executeQuery();

            while (r.next()) {
                liste.add(new String[]{
                    r.getString("id"),
                    r.getString("ad"),
                    r.getString("aciklama"),
                    r.getString("konum"),
                    r.getString("baslangic"),
                    r.getString("bitis"),
                    r.getString("bilet_ucreti")
                });
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return liste;
    }

    public static boolean sergiEkle(String ad, String aciklama, String konum,
            String baslangic, String bitis, String biletUcreti) {

        String sql = "INSERT INTO sergiler(ad,aciklama,konum,baslangic,bitis,bilet_ucreti) VALUES(?,?,?,?,?,?)";

        try (Connection c = Veritabani.baglan();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, ad);
            p.setString(2, aciklama);
            p.setString(3, konum);
            p.setDate(4, Date.valueOf(baslangic));
            p.setDate(5, Date.valueOf(bitis));
            p.setBigDecimal(6,
                new java.math.BigDecimal(biletUcreti.replace(",", ".")));

            p.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public static boolean sergiSil(int id) {
        String sql = "DELETE FROM sergiler WHERE id=?";

        try (Connection c = Veritabani.baglan();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);
            return p.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public static boolean eserSil(int id) {
        String sql = "DELETE FROM eserler WHERE id=?";

        try (Connection c = Veritabani.baglan();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);
            return p.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public static String[] ayarlariGetir() {
        String sql = "SELECT ziyaret_saatleri,giris_ucreti,aciklama FROM muze_ayarlari WHERE id=1";

        try (Connection c = Veritabani.baglan();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {

            if (r.next()) {
                return new String[]{
                    r.getString("ziyaret_saatleri"),
                    r.getString("giris_ucreti"),
                    r.getString("aciklama")
                };
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return new String[]{"Bilgi yok", "0", "Antik Müze"};
    }

    public static boolean ayarlariKaydet(String saat, String ucret, String aciklama) {
        String sql = "UPDATE muze_ayarlari SET ziyaret_saatleri=?,giris_ucreti=?,aciklama=? WHERE id=1";

        try (Connection c = Veritabani.baglan();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, saat);
            p.setBigDecimal(2, new java.math.BigDecimal(ucret.replace(",", ".")));
            p.setString(3, aciklama);

            p.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public static boolean rezervasyonEkle(int kullaniciId, int sergiId,
            String sergiAdi, int adet, double toplam) {

        String sql = "INSERT INTO rezervasyonlar(kullanici_id,sergi_id,sergi_adi,bilet_adedi,toplam_tutar,satin_alma_tarihi,durum) VALUES(?,?,?,?,?,NOW(),'AKTIF')";

        try (Connection c = Veritabani.baglan();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, kullaniciId);
            p.setInt(2, sergiId);
            p.setString(3, sergiAdi);
            p.setInt(4, adet);
            p.setBigDecimal(5,
                new java.math.BigDecimal(String.valueOf(toplam)));

            p.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    
public static List<String[]> rezervasyonlariGetir() {
    List<String[]> liste = new ArrayList<>();

    String sql = "SELECT " +
        "COALESCE(NULLIF(TRIM(k.ad_soyad), ''), k.kullanici_adi) AS ziyaretci, " +
        "r.bilet_adedi, r.toplam_tutar, " +
        "DATE_FORMAT(r.satin_alma_tarihi,'%d.%m.%Y %H:%i') AS tarih, " +
        "r.sergi_adi, r.durum " +
        "FROM rezervasyonlar r " +
        "JOIN kullanicilar k ON r.kullanici_id=k.id " +
        "ORDER BY r.satin_alma_tarihi DESC";

    try (Connection c = Veritabani.baglan();
         PreparedStatement p = c.prepareStatement(sql)) {

        ResultSet r = p.executeQuery();

        while (r.next()) {
            liste.add(new String[]{
                r.getString("ziyaretci"),
                r.getString("bilet_adedi"),
                r.getString("toplam_tutar"),
                r.getString("tarih"),
                r.getString("sergi_adi"),
                r.getString("durum")
            });
        }

    } catch (SQLException e) {
        System.out.println(e.getMessage());
    }

    return liste;
}

public static List<String[]> kullaniciBiletleriGetir(int kullaniciId) {
    List<String[]> liste = new ArrayList<>();

    String sql = "SELECT id,sergi_adi,bilet_adedi,toplam_tutar," +
        "DATE_FORMAT(satin_alma_tarihi,'%d.%m.%Y %H:%i') AS tarih,durum " +
        "FROM rezervasyonlar WHERE kullanici_id=? " +
        "ORDER BY satin_alma_tarihi DESC";

    try (Connection c = Veritabani.baglan();
         PreparedStatement p = c.prepareStatement(sql)) {

        p.setInt(1, kullaniciId);

        ResultSet r = p.executeQuery();

        while (r.next()) {
            liste.add(new String[]{
                r.getString("id"),
                r.getString("sergi_adi"),
                r.getString("bilet_adedi"),
                r.getString("toplam_tutar"),
                r.getString("tarih"),
                r.getString("durum")
            });
        }

    } catch (SQLException e) {
        System.out.println(e.getMessage());
    }

    return liste;
}


    public static boolean rezervasyonIptal(int rezervasyonId, int kullaniciId) {
        String sql = "UPDATE rezervasyonlar SET durum='IPTAL' " +
            "WHERE id=? AND kullanici_id=? AND durum='AKTIF'";

        try (Connection c = Veritabani.baglan();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, rezervasyonId);
            p.setInt(2, kullaniciId);

            return p.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}