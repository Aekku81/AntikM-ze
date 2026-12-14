package antikmuze;

import java.awt.*;
import java.io.File;
import javax.swing.*;
import javax.swing.border.*;

public class EserDetayPenceresi extends JDialog {

    public EserDetayPenceresi(JFrame sahip, String[] eser) {

        super(sahip, eser[1], true);

        setSize(760, 500);
        setMinimumSize(new Dimension(650, 430));
        setLocationRelativeTo(sahip);
        setLayout(new BorderLayout());

        getContentPane().setBackground(Stil.PARSOMEN);

        JPanel ust = new JPanel(new BorderLayout());
        ust.setBackground(Stil.KOYU_KAHVE);
        ust.setBorder(new EmptyBorder(18, 25, 18, 25));

        JLabel baslik = new JLabel("✦  " + eser[1]);
        baslik.setFont(Stil.baslik(25));
        baslik.setForeground(Stil.PARSOMEN);

        ust.add(baslik);

        JPanel govde = new JPanel(new GridLayout(1, 2, 18, 0));
        govde.setBackground(Stil.PARSOMEN);
        govde.setBorder(new EmptyBorder(22, 22, 22, 22));

        JPanel resimPanel = Stil.kart();
        resimPanel.setLayout(new BorderLayout());

        JLabel resim = new JLabel(
            "GÖRSEL BULUNAMADI", SwingConstants.CENTER
        );

        resim.setOpaque(true);
        resim.setBackground(Stil.KREM);
        resim.setForeground(Stil.BRONZ);

        if (eser[6] != null && !eser[6].isEmpty()
                && new File(eser[6]).exists()) {

            ImageIcon icon = new ImageIcon(eser[6]);

            Image img = icon.getImage().getScaledInstance(
                300, 330, Image.SCALE_SMOOTH
            );

            resim.setText("");
            resim.setIcon(new ImageIcon(img));
        }

        resimPanel.add(resim);

        JPanel bilgi = Stil.kart();
        bilgi.setLayout(new BoxLayout(bilgi, BoxLayout.Y_AXIS));

        bilgi.add(Stil.etiket("ESER BİLGİLERİ", 12));
        bilgi.add(Box.createVerticalStrut(12));
        bilgi.add(Stil.baslikEtiketi(eser[1], 22));
        bilgi.add(Box.createVerticalStrut(15));

        bilgi.add(bilgiSatiri("Kategori", eser[2]));
        bilgi.add(bilgiSatiri("Sanatçı", bos(eser[3])));
        bilgi.add(bilgiSatiri("Yıl", bos(eser[4])));

        bilgi.add(Box.createVerticalStrut(12));
        bilgi.add(Stil.etiket("AÇIKLAMA", 12));

        JTextArea aciklama = new JTextArea(bos(eser[5]));
        Stil.metinAlani(aciklama);
        aciklama.setEditable(false);

        JScrollPane kaydir = new JScrollPane(aciklama);
        kaydir.setBorder(null);

        bilgi.add(kaydir);

        govde.add(resimPanel);
        govde.add(bilgi);

        JButton kapat = new JButton("KAPAT");
        Stil.altinButon(kapat);

        JPanel alt = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        alt.setBackground(Stil.PARSOMEN);
        alt.setBorder(new EmptyBorder(0, 20, 15, 22));
        alt.add(kapat);

        add(ust, BorderLayout.NORTH);
        add(govde, BorderLayout.CENTER);
        add(alt, BorderLayout.SOUTH);

        kapat.addActionListener(e -> dispose());
    }

    private JPanel bilgiSatiri(String baslik, String deger) {

        JPanel p = new JPanel(new BorderLayout(5, 4));
        p.setBackground(Stil.BEYAZ);

        JLabel etiket = Stil.etiket(baslik, 12);
        etiket.setForeground(Stil.BRONZ);

        JLabel yazi = new JLabel(deger);
        yazi.setFont(Stil.kalin(14));
        yazi.setForeground(Stil.KAHVE);

        p.add(etiket, BorderLayout.NORTH);
        p.add(yazi, BorderLayout.CENTER);

        p.setBorder(new EmptyBorder(4, 0, 7, 0));

        return p;
    }

    private String bos(String s) {
        return s == null || s.trim().isEmpty()
            ? "Belirtilmemiş" : s;
    }
}