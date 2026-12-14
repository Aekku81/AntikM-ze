
package antikmuze;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class Stil {

    public static final Color KREM = new Color(239, 228, 205);
    public static final Color PARSOMEN = new Color(250, 244, 230);
    public static final Color KAHVE = new Color(69, 48, 32);
    public static final Color BRONZ = new Color(151, 111, 60);
    public static final Color YESIL = new Color(67, 82, 63);
    public static final Color GOLD = new Color(190, 151, 86);
    public static final Color ACIK_GOLD = new Color(222, 194, 143);
    public static final Color KOYU_KAHVE = new Color(45, 32, 24);
    public static final Color BEYAZ = new Color(255, 252, 245);
    public static final Color SOLUK = new Color(130, 112, 91);

    public static Font baslik(int boyut) {
        return new Font("Georgia", Font.BOLD, boyut);
    }

    public static Font metin(int boyut) {
        return new Font("Trebuchet MS", Font.PLAIN, boyut);
    }

    public static Font kalin(int boyut) {
        return new Font("Trebuchet MS", Font.BOLD, boyut);
    }

    public static void buton(JButton buton) {
        buton.setFont(kalin(13));
        buton.setBackground(KAHVE);
        buton.setForeground(PARSOMEN);
        buton.setFocusPainted(false);
        buton.setBorder(new CompoundBorder(
                new LineBorder(KAHVE, 1, true),
                new EmptyBorder(10, 17, 10, 17)
        ));
        buton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buton.setOpaque(true);
    }

    public static void altinButon(JButton buton) {
        buton.setFont(kalin(13));
        buton.setBackground(BRONZ);
        buton.setForeground(Color.WHITE);
        buton.setFocusPainted(false);
        buton.setBorder(new CompoundBorder(
                new LineBorder(GOLD, 1, true),
                new EmptyBorder(10, 17, 10, 17)
        ));
        buton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buton.setOpaque(true);
    }

    public static void menuButon(JButton buton) {
        buton.setFont(metin(14));
        buton.setBackground(KOYU_KAHVE);
        buton.setForeground(PARSOMEN);
        buton.setHorizontalAlignment(SwingConstants.LEFT);
        buton.setFocusPainted(false);
        buton.setBorder(new EmptyBorder(13, 18, 13, 12));
        buton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        buton.setOpaque(true);
    }

    public static JLabel etiket(String yazi, int boyut) {
        JLabel etiket = new JLabel(yazi);
        etiket.setFont(metin(boyut));
        etiket.setForeground(KAHVE);
        return etiket;
    }

    public static JLabel baslikEtiketi(String yazi, int boyut) {
        JLabel etiket = new JLabel(yazi);
        etiket.setFont(baslik(boyut));
        etiket.setForeground(KAHVE);
        return etiket;
    }

    public static void alan(JTextField alan) {
        alan.setFont(metin(14));
        alan.setBackground(BEYAZ);
        alan.setForeground(KAHVE);
        alan.setCaretColor(BRONZ);
        alan.setBorder(new CompoundBorder(
                new LineBorder(new Color(205, 187, 157), 1, true),
                new EmptyBorder(10, 12, 10, 12)
        ));
    }

    // Ödeme ekranındaki kart numarası ve CVV alanları
    public static void odemeAlani(JTextField alan) {
        alan.setFont(metin(20));
        alan.setBackground(Color.WHITE);
        alan.setForeground(Color.BLACK);
        alan.setCaretColor(KAHVE);

        alan.setPreferredSize(new Dimension(580, 55));
        alan.setMinimumSize(new Dimension(200, 55));

        alan.setEditable(true);
        alan.setEnabled(true);
        alan.setFocusable(true);

        alan.setBorder(new CompoundBorder(
                new LineBorder(new Color(180, 160, 130), 1, true),
                new EmptyBorder(10, 12, 10, 12)
        ));
    }

    public static void metinAlani(JTextArea alan) {
        alan.setFont(metin(14));
        alan.setBackground(BEYAZ);
        alan.setForeground(KAHVE);
        alan.setCaretColor(BRONZ);
        alan.setLineWrap(true);
        alan.setWrapStyleWord(true);
        alan.setBorder(new EmptyBorder(10, 12, 10, 12));
    }

    public static JPanel kart() {
        JPanel panel = new JPanel();
        panel.setBackground(BEYAZ);
        panel.setBorder(new CompoundBorder(
                new LineBorder(new Color(222, 207, 180), 1, true),
                new EmptyBorder(18, 18, 18, 18)
        ));
        return panel;
    }

    public static void panelAyarla(JPanel panel) {
        panel.setBackground(PARSOMEN);
    }

    public static void tablo(JTable tablo) {
        tablo.setFont(metin(13));
        tablo.setForeground(KAHVE);
        tablo.setBackground(BEYAZ);
        tablo.setRowHeight(34);
        tablo.setGridColor(new Color(230, 218, 196));
        tablo.setSelectionBackground(new Color(232, 216, 185));
        tablo.setSelectionForeground(KAHVE);
        tablo.setShowVerticalLines(false);
        tablo.setIntercellSpacing(new Dimension(0, 1));

        tablo.getTableHeader().setFont(kalin(13));
        tablo.getTableHeader().setBackground(KAHVE);
        tablo.getTableHeader().setForeground(PARSOMEN);
        tablo.getTableHeader().setPreferredSize(new Dimension(0, 38));
        tablo.getTableHeader().setBorder(null);
    }

    public static void pencere(JFrame pencere) {
        pencere.getContentPane().setBackground(KREM);
        pencere.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static JPanel baslikPaneli(String baslik, String altBaslik) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(PARSOMEN);
        panel.setBorder(new EmptyBorder(5, 5, 18, 5));

        JLabel ana = baslikEtiketi(baslik, 25);
        JLabel alt = etiket(altBaslik, 13);
        alt.setForeground(SOLUK);

        ana.setAlignmentX(Component.LEFT_ALIGNMENT);
        alt.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(ana);
        panel.add(Box.createVerticalStrut(6));
        panel.add(alt);

        return panel;
    }
}
