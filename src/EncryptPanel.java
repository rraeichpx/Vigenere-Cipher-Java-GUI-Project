// EncryptPanel.java
import javax.swing.*;
import java.awt.*;

public class EncryptPanel extends JPanel {
    private JTextArea inputArea;
    private JTextField keyField;
    private JTextArea outputArea;

    public EncryptPanel() {
        setLayout(new BorderLayout(8,8));
        JPanel top = new JPanel(new BorderLayout(4,4));
        top.setBorder(BorderFactory.createEmptyBorder(8,8,0,8));

        inputArea = new JTextArea(6, 50);
        inputArea.setLineWrap(true);
        inputArea.setWrapStyleWord(true);
        top.add(new JLabel("Düz metin (Türkçe alfabetik karakterler):"), BorderLayout.NORTH);
        top.add(new JScrollPane(inputArea), BorderLayout.CENTER);

        JPanel keyRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        keyRow.add(new JLabel("Anahtar (örn: ANAHTAR):"));
        keyField = new JTextField(20);
        keyRow.add(keyField);
        JButton encryptBtn = new JButton("Şifrele");
        keyRow.add(encryptBtn);

        top.add(keyRow, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        encryptBtn.addActionListener(e -> onEncrypt());
    }

    private void onEncrypt() {
        String plain = inputArea.getText();
        String key = keyField.getText();
        if (plain == null || plain.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lütfen bir düz metin girin.", "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (key == null || key.trim().isEmpty() || VigenereCipher.keyToIndices(key).length == 0) {
            JOptionPane.showMessageDialog(this, "Anahtar hatalı! Anahtar en az bir geçerli Türkçe harf içermelidir.", "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String cipher = VigenereCipher.encrypt(plain, key);
        outputArea.setText(cipher);
    }
}
