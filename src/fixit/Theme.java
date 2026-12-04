package fixit;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.JTableHeader;

public class Theme {
    public static final Color NAVY   = new Color(0x0A1F44);
    public static final Color SILVER = new Color(0xC0C0C0);
    public static final Color LIGHT  = new Color(0xECEFF3);
    public static final Color WHITE  = Color.WHITE;
    public static final Font  FONT   = new Font("SansSerif", Font.PLAIN, 13);

    // Panggil Theme.apply(this); di akhir konstruktor setiap JFrame
    public static void apply(Container c) {
        style(c);
        if (c instanceof JComboBox || c instanceof JSpinner) return;
        for (Component k : c.getComponents()) {
            if (k instanceof Container) apply((Container) k); else style(k);
        }
    }

    private static void style(Component k) {
        k.setFont(k instanceof JLabel && "judul".equals(k.getName())
                ? FONT.deriveFont(Font.BOLD, 20f) : FONT);
        Border line = new LineBorder(SILVER);
        if (k instanceof JButton) {
            JButton b = (JButton) k;
            b.setBackground(NAVY); b.setForeground(WHITE);
            b.setOpaque(true); b.setContentAreaFilled(true); b.setFocusPainted(false);
            b.setBorder(new CompoundBorder(new LineBorder(SILVER), new EmptyBorder(6, 14, 6, 14)));
            b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        } else if (k instanceof JLabel) {
            k.setForeground("judul".equals(k.getName()) ? WHITE : NAVY);
        } else if (k instanceof JTextField || k instanceof JComboBox) {
            k.setBackground(WHITE); k.setForeground(NAVY);
            if (k instanceof JTextField)
                ((JTextField) k).setBorder(new CompoundBorder(line, new EmptyBorder(3, 5, 3, 5)));
        } else if (k instanceof JTextArea) {
            k.setBackground(WHITE); k.setForeground(NAVY);
            ((JTextArea) k).setBorder(new EmptyBorder(3, 5, 3, 5));
        } else if (k instanceof JTable) {
            JTable t = (JTable) k;
            t.setBackground(WHITE); t.setForeground(NAVY); t.setGridColor(SILVER);
            t.setSelectionBackground(NAVY); t.setSelectionForeground(WHITE); t.setRowHeight(26);
        } else if (k instanceof JTableHeader) {
            k.setBackground(NAVY); k.setForeground(WHITE);
        } else if (k instanceof JScrollPane) {
            ((JScrollPane) k).setBorder(line);
        } else if (k instanceof JViewport) {
            k.setBackground(WHITE);
        } else if (k instanceof JPanel) {
            ((JPanel) k).setOpaque(true);
            k.setBackground("header".equals(k.getName()) ? NAVY : LIGHT);
        }
    }

    // Memuat foto dan memperkecilnya secara proporsional
    public static ImageIcon loadFoto(String path, int w, int h) {
        try {
            if (path == null) return null;
            File f = new File(path);
            if (!f.exists()) return null;
            BufferedImage img = ImageIO.read(f);
            if (img == null) return null;
            double r = Math.min((double) w / img.getWidth(), (double) h / img.getHeight());
            r = Math.min(r, 1.0);
            return new ImageIcon(img.getScaledInstance(
                    (int) (img.getWidth() * r), (int) (img.getHeight() * r), Image.SCALE_SMOOTH));
        } catch (Exception e) {
            return null;
        }
    }
}