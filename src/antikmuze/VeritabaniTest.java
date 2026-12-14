package antikmuze;

import java.sql.Connection;

public class VeritabaniTest {

    public static void main(String[] args) {

        try {
            Connection baglanti = Veritabani.baglan();

            System.out.println("Veritabani baglantisi basarili!");

            baglanti.close();

        } catch (Exception e) {
            System.out.println("Baglanti hatasi: " + e.getMessage());
        }
    }
}