// VigenereGUI.java
import javax.swing.*;

public class VigenereGUI extends JFrame {
    public VigenereGUI() {
        super("BYM468 - Vigenere Şifreleme - OOP Kanka");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(920, 680);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Şifreleme", new EncryptPanel());
        tabs.addTab("De-Şifreleme", new DecryptPanel());
        tabs.addTab("Anahtar Uzunluğu", new KeyLengthPanel());

        add(tabs);
    }
}
