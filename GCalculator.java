import java.awt.*;
import java.awt.event.*;

class GCalculator extends Frame implements ActionListener
 {
    TextField display;
    Button[] num = new Button[10];
    Button addBtn, subBtn, mulBtn, divBtn, eqBtn, clrBtn, backBtn;

    double n1 = 0, n2 = 0;
    String op = "";

    GCalculator() {

        setLayout(null);
        display = new TextField();
        display.setBounds(30, 50, 240, 30);
        add(display);

        int x = 30, y = 100;
        for (int i = 7; i <= 9; i++) {
            num[i] = new Button("" + i);
            num[i].setBounds(x, y, 50, 40);
            add(num[i]);
            num[i].addActionListener(this);
            x += 60;
        }

        y += 50; x = 30;
        for (int i = 4; i <= 6; i++) {
            num[i] = new Button("" + i);
            num[i].setBounds(x, y, 50, 40);
            add(num[i]);
            num[i].addActionListener(this);
            x += 60;
        }

        y += 50; x = 30;
        for (int i = 1; i <= 3; i++) {
            num[i] = new Button("" + i);
            num[i].setBounds(x, y, 50, 40);
            add(num[i]);
            num[i].addActionListener(this);
            x += 60;
        }

        num[0] = new Button("0");
        num[0].setBounds(30, y + 50, 110, 40);
        add(num[0]);
        num[0].addActionListener(this);

        addBtn  = new Button("+");
        subBtn  = new Button("-");
        mulBtn  = new Button("*");
        divBtn  = new Button("/");
        eqBtn   = new Button("=");
        clrBtn  = new Button("C");
        backBtn = new Button("<-");

        addBtn.setBounds(210, 100, 50, 40);
        subBtn.setBounds(210, 150, 50, 40);
        mulBtn.setBounds(210, 200, 50, 40);
        divBtn.setBounds(210, 250, 50, 40);
        clrBtn.setBounds(30, 300, 80, 40);
        backBtn.setBounds(120, 300, 80, 40);
        eqBtn.setBounds(210, 300, 50, 40);

        add(addBtn); add(subBtn); add(mulBtn); add(divBtn);
        add(clrBtn); add(backBtn); add(eqBtn);

        addBtn.addActionListener(this);
        subBtn.addActionListener(this);
        mulBtn.addActionListener(this);
        divBtn.addActionListener(this);
        eqBtn.addActionListener(this);
        clrBtn.addActionListener(this);
        backBtn.addActionListener(this);

        setTitle("Calculator");
        setSize(320, 400); 
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();

        if (s.charAt(0) >= '0' && s.charAt(0) <= '9') {
            display.setText(display.getText() + s);
        }

        else if (s.equals("C")) {
            display.setText("");
            n1 = n2 = 0;
            op = "";
        }
        else if (s.equals("<-")) {
            String txt = display.getText();
            if (txt.length() > 0)
                display.setText(txt.substring(0, txt.length() - 1));
        }
        else if (s.equals("=")) {
            if (display.getText().equals("")) return; 
            n2 = Double.parseDouble(display.getText());
            try {
                if (op.equals("+")) display.setText("" + (n1 + n2));
                if (op.equals("-")) display.setText("" + (n1 - n2));
                if (op.equals("*")) display.setText("" + (n1 * n2));
                if (op.equals("/")) {
                    if (n2 == 0) throw new ArithmeticException();
                    display.setText("" + (n1 / n2));
                }
            } catch (ArithmeticException ae) {
                display.setText("Divide by Zero");
            }
        }
        else {
            if (display.getText().equals("")) return; 
            n1 = Double.parseDouble(display.getText());
            op = s;
            display.setText("");
        }
    }

    public static void main(String[] args) {
        new GCalculator();
    }
}
