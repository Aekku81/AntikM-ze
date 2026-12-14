
package antikmuze;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class OdemeEkrani extends JDialog {

    private JTextField kartNo = new JTextField(20);
    private JPasswordField cvv = new JPasswordField(8);

    private boolean basarili = false;

    public OdemeEkrani(JFrame sahip, String sergi, int adet, double toplam) {

        super(sahip, "Bilet Ödeme", true);

        setSize(700, 520);
        setMinimumSize(new Dimension(600, 480));
        setLocationRelativeTo(sahip);
        setLayout(new BorderLayout(12, 12));

        getContentPane().setBackground(Stil.PARSOMEN);

        JPanel ust = new JPanel();
        ust.setLayout(new BoxLayout(ust, BoxLayout.Y_AXIS));
        ust.setBackground(Stil.PARSOMEN);
        ust.setBorder(new EmptyBorder(28, 35, 20, 35));

        ust.add(Stil.baslikEtiketi("Bilet Satın Alma", 30));
        ust.add(Box.createVerticalStrut(14));
        ust.add(Stil.etiket("Sergi: " + sergi, 17));
        ust.add(Stil.etiket("Bilet adedi: " + adet, 17));

        JLabel fiyat = Stil.baslikEtiketi(
            String.format("%.2f TL", toplam), 28
        );
        fiyat.setForeground(Stil.BRONZ);
        ust.add(Box.createVerticalStrut(5));
        ust.add(fiyat);

        JPanel form = new JPanel(new GridLayout(2, 1, 10, 18));
        form.setBackground(Stil.BEYAZ);
        form.setBorder(new CompoundBorder(
            new LineBorder(new Color(222, 207, 180)),
            new EmptyBorder(25, 32, 25, 32)
        ));

       kartNo.setFont(new Font("Arial", Font.PLAIN, 18));
cvv.setFont(new Font("Arial", Font.PLAIN, 18));

kartNo.setForeground(Color.BLACK);
cvv.setForeground(Color.BLACK);

kartNo.setBackground(Color.WHITE);
cvv.setBackground(Color.WHITE);

kartNo.setCaretColor(Color.BLACK);
cvv.setCaretColor(Color.BLACK);

kartNo.setBorder(BorderFactory.createCompoundBorder(
    BorderFactory.createLineBorder(new Color(180, 160, 130)),
    BorderFactory.createEmptyBorder(5, 8, 5, 8)
));

cvv.setBorder(BorderFactory.createCompoundBorder(
    BorderFactory.createLineBorder(new Color(180, 160, 130)),
    BorderFactory.createEmptyBorder(5, 8, 5, 8)
));

kartNo.setEditable(true);
cvv.setEditable(true);

kartNo.setEnabled(true);
cvv.setEnabled(true);

kartNo.setFocusable(true);
cvv.setFocusable(true);

        kartNo.setFont(new Font("Arial", Font.PLAIN, 18));
        cvv.setFont(new Font("Arial", Font.PLAIN, 18));

        kartNo.setPreferredSize(new Dimension(580, 42));
        cvv.setPreferredSize(new Dimension(580, 42));

        kartNo.setMinimumSize(new Dimension(200, 42));
        cvv.setMinimumSize(new Dimension(100, 42));

        kartNo.setEditable(true);
        cvv.setEditable(true);

        kartNo.setEnabled(true);
        cvv.setEnabled(true);

        kartNo.setFocusable(true);
        cvv.setFocusable(true);

        form.add(alanPaneli("Kart numarası (16 rakam)", kartNo));
        form.add(alanPaneli("CVV (3 rakam)", cvv));

        JButton ode = new JButton("ÖDEMEYİ TAMAMLA");
        Stil.altinButon(ode);
        ode.setPreferredSize(new Dimension(580, 55));
        ode.setFont(new Font("Arial", Font.BOLD, 17));

        JPanel alt = new JPanel(new BorderLayout(5, 12));
        alt.setBackground(Stil.PARSOMEN);
        alt.setBorder(new EmptyBorder(12, 35, 25, 35));

        alt.add(ode, BorderLayout.CENTER);

        JLabel bilgi = Stil.etiket(
            "Demo ödeme ekranıdır; gerçek banka işlemi yapılmaz.", 12
        );
        bilgi.setForeground(Stil.SOLUK);

        alt.add(bilgi, BorderLayout.SOUTH);

        add(ust, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(alt, BorderLayout.SOUTH);

        ode.addActionListener(e -> odemeKontrol());

        kartNo.addActionListener(e -> cvv.requestFocusInWindow());
        cvv.addActionListener(e -> odemeKontrol());

        setVisible(false);
    }

    private JPanel alanPaneli(String baslik, JTextField alan) {

        JPanel p = new JPanel(new BorderLayout(5, 10));
        p.setBackground(Stil.BEYAZ);

        JLabel etiket = Stil.etiket(baslik, 16);

        p.add(etiket, BorderLayout.NORTH);
        p.add(alan, BorderLayout.CENTER);

        return p;
    }

    private void odemeKontrol() {

        String no = kartNo.getText().replaceAll("\\s", "");
        String guvenlik = new String(cvv.getPassword());

        if (!no.matches("[0-9]{16}")) {
            JOptionPane.showMessageDialog(
                this, "Kart numarası 16 rakam olmalıdır."
            );
            kartNo.requestFocusInWindow();
            return;
        }

        if (!guvenlik.matches("[0-9]{3}")) {
            JOptionPane.showMessageDialog(
                this, "CVV 3 rakam olmalıdır."
            );
            cvv.requestFocusInWindow();
            return;
        }

        basarili = true;

        JOptionPane.showMessageDialog(
            this, "Demo ödeme başarılı."
        );

        dispose();
    }

    public boolean odemeBasarili() {
        return basarili;
    }
}
