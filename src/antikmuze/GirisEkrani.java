package antikmuze;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class GirisEkrani extends JFrame {

    private JTextField kullanici = new JTextField(20);
    private JPasswordField sifre = new JPasswordField(20);

    private JComboBox<String> rol =
        new JComboBox<>(new String[]{"Ziyaretçi", "Yönetici"});

    public GirisEkrani() {
        setTitle("Antik Müze | Giriş");
        setSize(900, 560);
        setMinimumSize(new Dimension(780, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Stil.pencere(this);
        setLayout(new GridLayout(1, 2));

        JPanel sol = new JPanel();
        sol.setBackground(Stil.KOYU_KAHVE);
        sol.setLayout(new BoxLayout(sol, BoxLayout.Y_AXIS));
        sol.setBorder(new EmptyBorder(65, 48, 55, 48));

        JLabel amblem = new JLabel("✦");
        amblem.setFont(new Font("Serif", Font.PLAIN, 54));
        amblem.setForeground(Stil.GOLD);

        JLabel muze = new JLabel("ANTİK MÜZE");
        muze.setFont(Stil.baslik(34));
        muze.setForeground(Stil.PARSOMEN);

        JLabel cizgi = new JLabel("━━━━━━━━━━━━━━━━━━━━");
        cizgi.setForeground(Stil.GOLD);

        JLabel slogan = new JLabel(
            "<html>Geçmişin izlerini<br>bugünün gözünden keşfedin.</html>"
        );
        slogan.setFont(Stil.metin(18));
        slogan.setForeground(Stil.ACIK_GOLD);

        JLabel aciklama = new JLabel(
            "<html><div style='width:270px;'>Tarihin farklı dönemlerinden günümüze ulaşan eserleri keşfedin.</div></html>"
        );
        aciklama.setFont(Stil.metin(14));
        aciklama.setForeground(new Color(220, 207, 185));

        sol.add(amblem);
        sol.add(Box.createVerticalStrut(20));
        sol.add(muze);
        sol.add(Box.createVerticalStrut(15));
        sol.add(cizgi);
        sol.add(Box.createVerticalStrut(28));
        sol.add(slogan);
        sol.add(Box.createVerticalStrut(20));
        sol.add(aciklama);

        JPanel sag = new JPanel(new GridBagLayout());
        sag.setBackground(Stil.PARSOMEN);
        sag.setBorder(new EmptyBorder(35, 45, 35, 45));

        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.gridy = 0;
        g.gridwidth = 2;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(8, 5, 8, 5);
        g.weightx = 1;

        sag.add(Stil.baslikEtiketi("Hoş Geldiniz", 27), g);

        g.gridy++;

        JLabel alt = Stil.etiket(
            "Devam etmek için hesabınıza giriş yapın.", 13
        );
        alt.setForeground(Stil.SOLUK);
        sag.add(alt, g);

        g.gridwidth = 1;
        g.gridy++;
        sag.add(Stil.etiket("Kullanıcı adı", 13), g);

        g.gridy++;
        g.gridwidth = 2;
        Stil.alan(kullanici);
        sag.add(kullanici, g);

        g.gridy++;
        g.gridwidth = 1;
        sag.add(Stil.etiket("Şifre", 13), g);

        g.gridy++;
        g.gridwidth = 2;
        Stil.alan(sifre);
        sag.add(sifre, g);

        g.gridy++;
        g.gridwidth = 1;
        sag.add(Stil.etiket("Giriş türü", 13), g);

        g.gridy++;
        g.gridwidth = 2;

        rol.setFont(Stil.metin(14));
        rol.setBackground(Stil.BEYAZ);
        sag.add(rol, g);

        JButton giris = new JButton("GİRİŞ YAP");
        JButton kayit = new JButton("Hesap Oluştur");

        Stil.altinButon(giris);
        Stil.buton(kayit);

        g.gridy++;
        g.insets = new Insets(25, 5, 8, 5);
        sag.add(giris, g);

        g.gridy++;
        sag.add(kayit, g);

        add(sol);
        add(sag);

        giris.addActionListener(e -> girisYap());

        kayit.addActionListener(e ->
            new KayitEkrani().setVisible(true)
        );

        getRootPane().setDefaultButton(giris);
    }

    private void girisYap() {

        String ad = kullanici.getText().trim();
        String parola = new String(sifre.getPassword());

        String rolKodu = rol.getSelectedItem().toString().equals("Yönetici")
            ? "ADMIN" : "USER";

        if (ad.isEmpty() || parola.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Tüm alanları doldurun."
            );
            return;
        }

        String[] bilgi = VeriIslemleri.kullaniciBilgisiGetir(
            ad, parola, rolKodu
        );

        if (bilgi == null) {
            JOptionPane.showMessageDialog(
                this, "Kullanıcı adı, şifre veya giriş türü hatalı."
            );
            return;
        }

        dispose();

        if (rolKodu.equals("ADMIN")) {
            new YoneticiEkrani().setVisible(true);
        } else {
            new KullaniciEkrani(
                Integer.parseInt(bilgi[0]),
                bilgi[1]
            ).setVisible(true);
        }
    }
}