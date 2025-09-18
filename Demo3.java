import java.awt.*;
 import javax.swing.*;
 import java.awt.event.*;
 class FDemo extends Frame implements ActionListener {
    Button b[][] = new Button[3][3];
    Label l1, l2, l3, l11, l22;
    int c = 0;
    boolean p1 = false, p2 = false;
    String win = "";
    int x = 10, y = 100, w = 100, h = 100;
    FDemo() {
        setLayout(null);
        setFont(new Font("Times New Roman", Font.BOLD, 40));
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                b[i][j] = new Button();
                b[i][j].setBounds(x, y, w, h);
                b[i][j].addActionListener(this);
                add(b[i][j]);
                x += 100;
            }
            x = 10;
            y += 100;
        }
 }
    public void paint(Graphics g) {
        if (p1) {
            p1 = false;
            g.drawString(win + " has Won", 10, 450);
        } else if (p2) {
            g.drawString("Match has Draw", 10, 450);
            p2 = false;
        } else if (c % 2 == 0)
            g.drawString("Player X's turn ", 10, 80);
        else
            g.drawString("Player 0's turn ", 10, 80);
    }
    public void actionPerformed(ActionEvent e) {
        String x = "X", o = "0";
        Button bn = (Button) e.getSource();
        if (c % 2 == 0) {
            repaint();
            bn.setLabel(x);
            bn.removeActionListener(this);
            c++;
        } else {
            repaint();
            bn.setLabel(o);
            bn.removeActionListener(this);
            c++;
        }
        repaint();
        String s[] = new String[9];
        int k = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                s[k++] = b[i][j].getLabel();
            }
        }
        if (s[0] == x && s[1] == x && s[2] == x || s[3] == x && s[4] == x && s[5] == x
                || s[6] == x && s[7] == x && s[8] == x || s[0] == x && s[3] == x && 
s[6] == x
                || s[1] == x && s[4] == x && s[7] == x || s[2] == x && s[5] == x && 
s[8] == x
                || s[0] == x && s[4] == x && s[8] == x || s[2] == x && s[4] == x && 
s[6] == x) {
            c = 0;
            p1 = true;
            p2 = false;
            win = x;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    b[i][j].setLabel("");
                    b[i][j].addActionListener(this);
                }
            }
            repaint();
        } else if (s[0] == o && s[1] == o && s[2] == o || s[3] == o && s[4] == o && 
s[5] == o
                || s[6] == o && s[7] == o && s[8] == o || s[0] == o && s[3] == o && 
s[6] == o
                || s[1] == o && s[4] == o && s[7] == o || s[2] == o && s[5] == o && 
s[8] == o
                || s[0] == o && s[4] == o && s[8] == o || s[2] == o && s[4] == o && 
s[6] == o) {
            c = 0;
            p1 = true;
            p2 = false;
            win = o;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    b[i][j].setLabel("");
                    b[i][j].addActionListener(this);
                }
            }
            repaint();
        } else if (c % 9 == 0) {
            c = 0;
            win = "";
            p2 = true;
            p1 = false;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    b[i][j].setLabel("");
                    b[i][j].addActionListener(this);
                }
  }
      }
      repaint();
    }// method
 }// class
 class Demo3 {
 public static void main(String[] ar) {
  FDemo f = new FDemo();
  f.setVisible(true);
  f.setBounds(100, 100, 500, 500);
    }
 }