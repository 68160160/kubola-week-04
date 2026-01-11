import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lab04_4 {
    public static void main(String[] args) {

        JFrame f = new JFrame("Gradeing Program: Patcharapa Chu 68160160 n88");
        f.setSize(500, 300);
        f.setLayout(new FlowLayout());

        // คะแนนตัวที่ 1 (Midterm)
        JTextField midbox = new JTextField(5);
        // คะแนนตัวที่ 2 (Final)
        JTextField finbox = new JTextField(5);
        // คะแนนตัวที่ 3 (Homework)
        JTextField hwbox = new JTextField(5);

        JButton b1 = new JButton("Grade");
        JLabel label1 = new JLabel();

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String strmid = midbox.getText().toString();
                String strfin = finbox.getText().toString();
                String strhw = hwbox.getText().toString(); // ในรูปตัวแปรนี้หายไปนิดหน่อย แต่เดาว่าเป็น strhw

                // แปลง String เป็นตัวเลข (double)
                double mid = Double.parseDouble(strmid);
                double fin = Double.parseDouble(strfin);
                double hw = Double.parseDouble(strhw); // บรรทัดนี้ในรูปที่ 1 มีการประกาศตัวแปร double hw

                double total = mid + fin + hw;
                char grade;

                // ตรวจสอบเงื่อนไขเกรด
                if (total >= 80)
                    grade = 'A';
                else if (total >= 70)
                    grade = 'B';
                else if (total >= 60)
                    grade = 'C';
                else if (total >= 50)
                    grade = 'D';
                else
                    grade = 'F';

                // แสดงผลลัพธ์
                label1.setText("" + grade);
            }
        });

        // เพิ่ม Component ลงใน Frame
        f.add(midbox);
        f.add(finbox);
        f.add(hwbox);
        f.add(b1);
        f.add(label1);

        f.setVisible(true);
    }
}