package antikmuze;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class KayitEkrani extends JFrame {

    private JTextField adSoyad = new JTextField(20);
    private JTextField kullanici = new JTextField(20);
    private JPasswordField sifre = new JPasswordField(20);

    public KayitEkrani() {
        setTitle("Antik Müze | Hesap Oluştur");
        setSize(470, 470);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        Stil.pencere(this);

        JPanel ana = new JPanel(new BorderLayout());
        ana.setBackground(Stil.PARSOMEN);
        ana.setBorder(new EmptyBorder(28, 40, 28, 40));

        JPanel ust = new JPanel();
        ust.setLayout(new BoxLayout(ust, BoxLayout.Y_AXIS));
        ust.setBackground(Stil.PARSOMEN);

        ust.add(Stil.baslikEtiketi("Yeni Hesap Oluştur", 25));
        ust.add(Box.createVerticalStrut(8));

        JLabel alt = Stil.etiket(
            "Antik Müze ziyaretçi hesabınızı oluşturun.", 13
        );
        alt.setForeground(Stil.SOLUK);
        ust.add(alt);

        JPanel form = new JPanel(new GridLayout(3, 1, 8, 10));
        form.setBackground(Stil.PARSOMEN);
        form.setBorder(new EmptyBorder(20, 0, 20, 0));

        form.add(alanPaneli("Ad Soyad", adSoyad));
        form.add(alanPaneli("Kullanıcı adı", kullanici));
        form.add(alanPaneli("Şifre", sifre));

        JButton kaydet = new JButton("HESAP OLUŞTUR");
        Stil.altinButon(kaydet);

        ana.add(ust, BorderLayout.NORTH);
        ana.add(form, BorderLayout.CENTER);
        ana.add(kaydet, BorderLayout.SOUTH);

        add(ana);

        kaydet.addActionListener(e -> kayitOl());

        getRootPane().setDefaultButton(kaydet);
    }

    private JPanel alanPaneli(String baslik, JTextField alan) {

        JPanel p = new JPanel(new BorderLayout(5, 7));
        p.setBackground(Stil.PARSOMEN);

        p.add(Stil.etiket(baslik, 13), BorderLayout.NORTH);

        Stil.alan(alan);
        p.add(alan, BorderLayout.CENTER);

        return p;
    }

    private void kayitOl() {

        String isim = adSoyad.getText().trim();
        String ad = kullanici.getText().trim();
        String parola = new String(sifre.getPassword());

        if (isim.isEmpty() || ad.isEmpty() || parola.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Tüm alanları doldurun."
            );
            return;
        }

        if (parola.length() < 6) {
            JOptionPane.showMessageDialog(
                this, "Şifre en az 6 karakter olmalıdır."
            );
            return;
        }

        if (VeriIslemleri.kayit(isim, ad, parola)) {
            JOptionPane.showMessageDialog(
                this, "Hesabınız oluşturuldu."
            );
            dispose();
        } else {
            JOptionPane.showMessageDialog(
                this, "Bu kullanıcı adı kullanılıyor veya kayıt yapılamadı."
            );
        }
    }
}