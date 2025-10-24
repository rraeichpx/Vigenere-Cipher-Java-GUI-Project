// KeyLengthPanel.java
import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class KeyLengthPanel extends JPanel {
    private JTextArea inputArea;
    private JTextField maxField;
    private JTextArea outputArea;

    public KeyLengthPanel() {
        setLayout(new BorderLayout(8,8));
        setBorder(BorderFactory.createEmptyBorder(8,8,8,8));

        JPanel top = new JPanel(new BorderLayout(4,4));
        inputArea = new JTextArea(6, 50);
        inputArea.setLineWrap(true);
        inputArea.setWrapStyleWord(true);
        top.add(new JLabel("Şifreli metin (Türkçe alfabetik karakterler):"), BorderLayout.NORTH);
        top.add(new JScrollPane(inputArea), BorderLayout.CENTER);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controls.add(new JLabel("Denenecek en büyük anahtar uzunluğu (max):"));
        maxField = new JTextField(5);
        controls.add(maxField);
        JButton runBtn = new JButton("Analiz Et");
        controls.add(runBtn);
        top.add(controls, BorderLayout.SOUTH);

        add(top, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        runBtn.addActionListener(e -> onAnalyze());
    }

    private void onAnalyze() {
        String cipher = inputArea.getText();
        if (cipher == null || cipher.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lütfen bir şifreli metin girin.", "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int max;
        try {
            max = Integer.parseInt(maxField.getText().trim());
            if (max < 1) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Lütfen geçerli bir pozitif tam sayı girin (max).", "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }
        Map<Integer,Integer> counts = VigenereCipher.coincidenceCounts(cipher, max);
        if (counts.isEmpty()) {
            outputArea.setText("Geçerli harf yok veya max çok küçük.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Shift (k) -> Eşleşme sayısı\n");
        sb.append("--------------------------\n");
        int bestK = -1;
        int bestVal = -1;
        for (Map.Entry<Integer,Integer> e : counts.entrySet()) {
            sb.append(String.format("%2d -> %d\n", e.getKey(), e.getValue()));
            if (e.getValue() > bestVal) {
                bestVal = e.getValue();
                bestK = e.getKey();
            }
        }
        sb.append("\nMuhtemel anahtar uzunluğu (en yüksek eşleşme): ").append(bestK)
            .append("  (eşleşme sayısı=").append(bestVal).append(")\n");
        sb.append("\nNot: Bu yöntem basit kaydırma-eşleşme (coincidence) analizidir; gerçek anahtar uzunluğu bazen diğerk değerlerinde de yüksek olabilir. En büyük değeri başlangıç noktası olarak kullanın.");
        outputArea.setText(sb.toString());
        outputArea.setCaretPosition(0);
    }
}
