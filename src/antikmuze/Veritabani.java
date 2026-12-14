package antikmuze;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Veritabani {

    private static final String URL =
        "jdbc:mysql://localhost:3306/antik_muze?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Europe/Istanbul";

    private static final String KULLANICI = "root";
    private static final String SIFRE = "ŞİFRE";

    public static Connection baglan() throws SQLException {
        return DriverManager.getConnection(URL, KULLANICI, SIFRE);
    }
}