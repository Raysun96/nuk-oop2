import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Exercise2 extends JFrame implements ActionListener {

    String[] types = {"長度", "重量", "溫度"};
    String[] lengthUnits = {"公尺", "公分", "英吋", "英尺"};
    String[] weightUnits = {"公斤", "公克", "磅", "盎司"};
    String[] tempUnits = {"攝氏", "華氏", "克氏"};

    // 換成基準單位（公尺、公斤）的倍率
    double[] lengthRate = {1, 0.01, 0.0254, 0.3048};
    double[] weightRate = {1, 0.001, 0.45359237, 0.0283495};

    JComboBox<String> typeBox = new JComboBox<>(types);
    JTextField inputField = new JTextField();
    JTextField outputField = new JTextField();
    JComboBox<String> fromBox = new JComboBox<>();
    JComboBox<String> toBox = new JComboBox<>();
    JButton convertBtn = new JButton("換算");

    public Exercise2() {
        setTitle("單位換算器");
        setSize(480, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // NORTH
        add(typeBox, BorderLayout.NORTH);

        // CENTER：兩列
        JPanel center = new JPanel(new GridLayout(2, 2, 10, 10));
        center.add(inputField);
        center.add(fromBox);
        center.add(outputField);
        center.add(toBox);
        add(center, BorderLayout.CENTER);

        // SOUTH
        add(convertBtn, BorderLayout.SOUTH);

        // 放大字體
        Font font = new Font("Dialog", Font.PLAIN, 20);
        typeBox.setFont(font);
        inputField.setFont(font);
        outputField.setFont(font);
        fromBox.setFont(font);
        toBox.setFont(font);
        convertBtn.setFont(font);

        outputField.setEditable(false);
        updateUnits();

        typeBox.addActionListener(this);
        convertBtn.addActionListener(this);

        setVisible(true);
    }

    // 依換算類型更新兩個單位選單
    void updateUnits() {
        String[] units;
        int type = typeBox.getSelectedIndex();
        if (type == 0) {
            units = lengthUnits;
        } else if (type == 1) {
            units = weightUnits;
        } else {
            units = tempUnits;
        }

        fromBox.removeAllItems();
        toBox.removeAllItems();
        for (int i = 0; i < units.length; i++) {
            fromBox.addItem(units[i]);
            toBox.addItem(units[i]);
        }
        outputField.setText("");
    }

    // 溫度：先轉攝氏，再轉目標
    double convertTemp(double value, int from, int to) {
        double c;
        if (from == 0) {
            c = value;
        } else if (from == 1) {
            c = (value - 32) * 5 / 9;
        } else {
            c = value - 273.15;
        }

        if (to == 0) {
            return c;
        } else if (to == 1) {
            return c * 9 / 5 + 32;
        } else {
            return c + 273.15;
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == typeBox) {
            updateUnits();
            return;
        }

        // 按下換算
        double value;
        try {
            value = Double.parseDouble(inputField.getText());
        } catch (NumberFormatException ex) {
            outputField.setText("請輸入數字");
            return;
        }

        int type = typeBox.getSelectedIndex();
        int from = fromBox.getSelectedIndex();
        int to = toBox.getSelectedIndex();
        double result;

        if (type == 0) {
            result = value * lengthRate[from] / lengthRate[to];
        } else if (type == 1) {
            result = value * weightRate[from] / weightRate[to];
        } else {
            result = convertTemp(value, from, to);
        }

        outputField.setText(String.format("%.4f", result));
    }

    public static void main(String[] args) {
        new Exercise2();
    }
}