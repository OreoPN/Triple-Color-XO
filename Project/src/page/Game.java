package page;

import project.Player;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class Game extends javax.swing.JFrame {

    private Player Player1;
    private Player Player2;
    private boolean Player1Turn;
    private boolean start;

    public Game(String player1Name, String player2Name, String player1Symbol, String player2Symbol, Boolean start ) {

        initPlayer(player1Name, player2Name, player1Symbol, player2Symbol);
        initComponents();
        this.setSize(550, 550);
        this.setLocationRelativeTo(null);
//        this.setResizable(false);

        player1Sym.setText(this.Player1.symbol);
        player2Sym.setText(this.Player2.symbol);
        p1.setText(Player1.name);
        p2.setText(Player2.name);

        p1_select.add(p1_red);
        p1_select.add(p1_yellow);
        p1_select.add(p1_green);

        p2_select.add(p2_red);
        p2_select.add(p2_yellow);
        p2_select.add(p2_green);

        p1_green.setSelected(true);
        p2_green.setSelected(true);

        this.Player1Turn = start;
        this.start = start;
        this.setTitle("Triple Color XO");
        display();
    }

    private void initPlayer(String player1Name, String player2Name, String player1Symbol, String player2Symbol) {
        if(!Objects.equals(player1Name, "")){
            this.Player1 = new Player(player1Name, player1Symbol);
        }else{
            this.Player1 = new Player("Player1", player1Symbol);
        }

        if(!Objects.equals(player2Name, "")){
            this.Player2 = new Player(player2Name, player2Symbol);
        }else{
            this.Player2 = new Player("Player2", player2Symbol);
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        p1_select = new javax.swing.ButtonGroup();
        p2_select = new javax.swing.ButtonGroup();
        btn3 = new javax.swing.JToggleButton();
        btn1 = new javax.swing.JToggleButton();
        btn2 = new javax.swing.JToggleButton();
        btn6 = new javax.swing.JToggleButton();
        btn5 = new javax.swing.JToggleButton();
        btn4 = new javax.swing.JToggleButton();
        btn9 = new javax.swing.JToggleButton();
        btn8 = new javax.swing.JToggleButton();
        btn7 = new javax.swing.JToggleButton();
        p1 = new javax.swing.JLabel();
        p2 = new javax.swing.JLabel();
        player2Sym = new javax.swing.JLabel();
        player1Sym = new javax.swing.JLabel();
        p1_green = new javax.swing.JRadioButton();
        p1_red = new javax.swing.JRadioButton();
        p1_yellow = new javax.swing.JRadioButton();
        p2_green = new javax.swing.JRadioButton();
        p2_red = new javax.swing.JRadioButton();
        p2_yellow = new javax.swing.JRadioButton();
        ToMenu = new javax.swing.JButton();
        info_btn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(500, 500));

        btn3.setFont(new java.awt.Font("Helvetica Neue", 0, 36)); // NOI18N
        btn3.setText("‎");
        btn3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btn3.setPreferredSize(new java.awt.Dimension(80, 80));
        btn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn3ActionPerformed(evt);
            }
        });

        btn1.setFont(new java.awt.Font("Helvetica Neue", 0, 36)); // NOI18N
        btn1.setText("‎");
        btn1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btn1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btn1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btn1.setPreferredSize(new java.awt.Dimension(80, 80));
        btn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn1ActionPerformed(evt);
            }
        });

        btn2.setFont(new java.awt.Font("Helvetica Neue", 0, 36)); // NOI18N
        btn2.setText("‎");
        btn2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btn2.setPreferredSize(new java.awt.Dimension(80, 80));
        btn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn2ActionPerformed(evt);
            }
        });

        btn6.setFont(new java.awt.Font("Helvetica Neue", 0, 36)); // NOI18N
        btn6.setText("‎");
        btn6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btn6.setPreferredSize(new java.awt.Dimension(80, 80));
        btn6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn6ActionPerformed(evt);
            }
        });

        btn5.setFont(new java.awt.Font("Helvetica Neue", 0, 36)); // NOI18N
        btn5.setText("‎");
        btn5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btn5.setPreferredSize(new java.awt.Dimension(80, 80));
        btn5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn5ActionPerformed(evt);
            }
        });

        btn4.setFont(new java.awt.Font("Helvetica Neue", 0, 36)); // NOI18N
        btn4.setText("‎");
        btn4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btn4.setPreferredSize(new java.awt.Dimension(80, 80));
        btn4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn4ActionPerformed(evt);
            }
        });

        btn9.setFont(new java.awt.Font("Helvetica Neue", 0, 36)); // NOI18N
        btn9.setText("‎");
        btn9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btn9.setPreferredSize(new java.awt.Dimension(80, 80));
        btn9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn9ActionPerformed(evt);
            }
        });

        btn8.setFont(new java.awt.Font("Helvetica Neue", 0, 36)); // NOI18N
        btn8.setText("‎");
        btn8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btn8.setPreferredSize(new java.awt.Dimension(80, 80));
        btn8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn8ActionPerformed(evt);
            }
        });

        btn7.setFont(new java.awt.Font("Helvetica Neue", 0, 36)); // NOI18N
        btn7.setText("‎");
        btn7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        btn7.setPreferredSize(new java.awt.Dimension(80, 80));
        btn7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn7ActionPerformed(evt);
            }
        });

        p1.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        p1.setText("Player1");

        p2.setFont(new java.awt.Font("Helvetica Neue", 0, 24)); // NOI18N
        p2.setText("Player2");

        player2Sym.setFont(new java.awt.Font("Helvetica Neue", 0, 36)); // NOI18N

        player1Sym.setFont(new java.awt.Font("Helvetica Neue", 0, 36)); // NOI18N

        p1_green.setText("green");

        p1_red.setText("red");

        p1_yellow.setText("yellow");

        p2_green.setText("green");

        p2_red.setText("red");

        p2_yellow.setText("yellow");

        ToMenu.setText("Back to Menu");
        ToMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ToMenuActionPerformed(evt);
            }
        });

        info_btn.setFont(new java.awt.Font("Helvetica Neue", 0, 18)); // NOI18N
        info_btn.setText("i");
        info_btn.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        info_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                info_btnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(45, 45, 45)
                                .addComponent(player1Sym)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(player2Sym)
                                .addGap(45, 45, 45))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addComponent(p1)
                                                                .addGap(306, 306, Short.MAX_VALUE))
                                                        .addGroup(layout.createSequentialGroup()
                                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(p1_yellow)
                                                                        .addComponent(p1_red)
                                                                        .addComponent(p1_green))
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                                                        .addGroup(layout.createSequentialGroup()
                                                                                .addComponent(btn4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addGap(0, 0, 0)
                                                                                .addComponent(btn5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addGap(0, 0, 0)
                                                                                .addComponent(btn6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                                                .addComponent(btn7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addGap(0, 0, 0)
                                                                                .addComponent(btn8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addGap(0, 0, 0)
                                                                                .addComponent(btn9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                                                .addComponent(btn1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addGap(0, 0, 0)
                                                                                .addComponent(btn2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addGap(0, 0, 0)
                                                                                .addComponent(btn3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                                .addGap(35, 35, 35)))
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(p2_yellow)
                                                        .addComponent(p2_red)
                                                        .addComponent(p2_green)
                                                        .addComponent(p2)))
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(ToMenu)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(info_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(30, 30, 30)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(p1)
                                        .addComponent(p2))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(player2Sym)
                                        .addComponent(player1Sym))
                                .addGap(47, 47, 47)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(p1_red)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(p1_yellow)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(p1_green))
                                        .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(btn3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(btn2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(btn1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(0, 0, 0)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(btn6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(btn5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(btn4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(p2_red)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(p2_yellow)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(p2_green)))
                                .addGap(0, 0, 0)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(btn9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btn8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btn7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 79, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(ToMenu)
                                        .addComponent(info_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(26, 26, 26))
        );
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private static final String EMPTY = "\u200E";
    private static final String[] COLORS = {"red", "yellow", "green"};

    public void display(){
        if(Player1Turn){
            p1.setForeground(Color.green);
            p2.setForeground(Color.red);
        }else{
            p1.setForeground(Color.red);
            p2.setForeground(Color.green);
        }

        p1_red.setText("red: " + getAmount(Player1, "red"));
        p1_yellow.setText("yellow: " + getAmount(Player1, "yellow"));
        p1_green.setText("green: " + getAmount(Player1, "green"));

        p2_red.setText("red: " + getAmount(Player2, "red"));
        p2_yellow.setText("yellow: " + getAmount(Player2, "yellow"));
        p2_green.setText("green: " + getAmount(Player2, "green"));

        updateColorChoice(Player1, p1_red, p1_yellow, p1_green);
        updateColorChoice(Player2, p2_red, p2_yellow, p2_green);
    }

    // ปิดตัวเลือกสีที่หมากหมดแล้ว และย้ายไปเลือกสีที่ยังเหลืออยู่ให้อัตโนมัติ
    private void updateColorChoice(Player player, JRadioButton red, JRadioButton yellow, JRadioButton green) {
        JRadioButton[] buttons = {red, yellow, green};
        for (int i = 0; i < COLORS.length; i++) {
            buttons[i].setEnabled(getAmount(player, COLORS[i]) > 0);
        }
        for (int i = 0; i < COLORS.length; i++) {
            if (buttons[i].isSelected() && !buttons[i].isEnabled()) {
                for (int j = COLORS.length - 1; j >= 0; j--) {
                    if (buttons[j].isEnabled()) {
                        buttons[j].setSelected(true);
                        break;
                    }
                }
                break;
            }
        }
    }

    private int getAmount(Player player, String color) {
        Integer amount = player.amount.get(color);
        return amount == null ? 0 : amount;
    }

    private Color toColor(String color) {
        switch (color) {
            case "red": return Color.red;
            case "yellow": return Color.yellow;
            default: return Color.green;
        }
    }

    private String selectedColor(boolean player1) {
        if (player1) {
            if (p1_red.isSelected()) return "red";
            if (p1_yellow.isSelected()) return "yellow";
            if (p1_green.isSelected()) return "green";
        } else {
            if (p2_red.isSelected()) return "red";
            if (p2_yellow.isSelected()) return "yellow";
            if (p2_green.isSelected()) return "green";
        }
        return null;
    }

    private boolean isEmptyCell(javax.swing.JToggleButton button) {
        String text = button.getText();
        return text == null || text.isEmpty() || text.equals(EMPTY);
    }

    // กติกา: ช่องว่างลงได้ทุกสี / แดงทับเหลืองหรือเขียวของอีกฝ่าย / เหลืองทับเขียวของอีกฝ่าย / เขียวลงได้เฉพาะช่องว่าง
    private boolean canPlace(javax.swing.JToggleButton button, Player player, String color) {
        if (color == null || getAmount(player, color) <= 0) {
            return false;
        }
        if (isEmptyCell(button)) {
            return true;
        }
        if (button.getText().equals(player.symbol)) {
            return false;
        }
        Color current = button.getForeground();
        if (color.equals("red")) {
            return Color.green.equals(current) || Color.yellow.equals(current);
        }
        if (color.equals("yellow")) {
            return Color.green.equals(current);
        }
        return false;
    }

    private javax.swing.JToggleButton[] boardButtons() {
        return new javax.swing.JToggleButton[]{btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9};
    }

    private boolean hasAnyMove(Player player) {
        for (javax.swing.JToggleButton button : boardButtons()) {
            for (String color : COLORS) {
                if (canPlace(button, player, color)) {
                    return true;
                }
            }
        }
        return false;
    }

    protected void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    private void handleButtonClick(javax.swing.JToggleButton button) {
        button.setSelected(false);
        Player current = Player1Turn ? Player1 : Player2;
        String color = selectedColor(Player1Turn);

        if (!canPlace(button, current, color)) {
            return;
        }

        button.setText(current.symbol);
        button.setForeground(toColor(color));
        current.amount.put(color, getAmount(current, color) - 1);
        Player1Turn = !Player1Turn;
        display();

        if (checkForWin()) {
            return;
        }
        checkNoMoves();
    }

    // ถ้าผู้เล่นที่ถึงตาไม่มีช่องให้ลงเลย ให้ข้ามตาไปอีกฝ่าย ถ้าทั้งสองฝ่ายลงไม่ได้ทั้งคู่ถือว่าเสมอ
    private void checkNoMoves() {
        Player current = Player1Turn ? Player1 : Player2;
        Player other = Player1Turn ? Player2 : Player1;
        if (hasAnyMove(current)) {
            return;
        }
        if (!hasAnyMove(other)) {
            showMessage("It's a Draw!");
            resetGame();
            return;
        }
        showMessage(current.name + " has no available move. " + other.name + " plays again.");
        Player1Turn = !Player1Turn;
        display();
    }

    private boolean checkForWin() {
        javax.swing.JToggleButton[] b = boardButtons();
        int[][] lines = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
        };
        for (int[] line : lines) {
            if (checkMatch(b[line[0]].getText(), b[line[1]].getText(), b[line[2]].getText())) {
                String winner = Player1Turn ? Player2.name : Player1.name;
                showMessage(winner + " Wins!");
                resetGame();
                return true;
            }
        }
        return false;
    }

    private boolean checkMatch(String a, String b, String c) {
        return a != null && !a.isEmpty() && !a.equals(EMPTY) && a.equals(b) && b.equals(c);
    }

    private void resetGame() {
        for (javax.swing.JToggleButton button : boardButtons()) {
            resetButton(button);
        }

        Player1.amount.put("red", 2);
        Player1.amount.put("yellow", 3);
        Player1.amount.put("green", 3);

        Player2.amount.put("red", 2);
        Player2.amount.put("yellow", 3);
        Player2.amount.put("green", 3);

        p1_green.setSelected(true);
        p2_green.setSelected(true);
        Player1Turn = start;
        display();
    }

    private void resetButton(javax.swing.JToggleButton button) {
        button.setText(EMPTY);
        button.setForeground(Color.black);
        button.setSelected(false);
        button.setEnabled(true);
    }

    private void ToMenu(){
        Menu menuWindow = new Menu(Player1.name, Player2.name, Player1.symbol, Player2.symbol, start);
        menuWindow.setTitle("Triple Color XO");
        menuWindow.setVisible(true);
        this.dispose();
    }

    private void info(){

        String text = """
                How to Play
                Player Turn: Look at the player's name. If it's highlighted in green, it's their turn.
                Rules: Similar to classic Tic-Tac-Toe, but with a twist. Players can replace each other's moves according to the following rules:
                  - Red can replace Yellow and Green.
                  - Yellow can replace Green.
                  - Green can only be placed on an empty square.
                If a player has no available move, the turn passes to the other player.
                If neither player can move, the game is a draw.""";
        showMessage(text);
    }

    private void btn1ActionPerformed(java.awt.event.ActionEvent evt) {
        handleButtonClick(btn1);
    }

    private void btn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn1ActionPerformed
        handleButtonClick(btn2);
    }

    private void btn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn3ActionPerformed
        handleButtonClick(btn3);
    }

    private void btn4ActionPerformed(java.awt.event.ActionEvent evt) {
        handleButtonClick(btn4);
    }

    private void btn5ActionPerformed(java.awt.event.ActionEvent evt) {
        handleButtonClick(btn5);
    }

    private void btn6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn6ActionPerformed
        handleButtonClick(btn6);
    }

    private void ToMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ToMenuActionPerformed
        ToMenu();
    }

    private void info_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_info_btnActionPerformed
        info();
    }

    private void btn7ActionPerformed(java.awt.event.ActionEvent evt) {
        handleButtonClick(btn7);
    }

    private void btn8ActionPerformed(java.awt.event.ActionEvent evt) {
        handleButtonClick(btn8);
    }

    private void btn9ActionPerformed(java.awt.event.ActionEvent evt) {
        handleButtonClick(btn9);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ToMenu;
    private javax.swing.JToggleButton btn1;
    private javax.swing.JToggleButton btn2;
    private javax.swing.JToggleButton btn3;
    private javax.swing.JToggleButton btn4;
    private javax.swing.JToggleButton btn5;
    private javax.swing.JToggleButton btn6;
    private javax.swing.JToggleButton btn7;
    private javax.swing.JToggleButton btn8;
    private javax.swing.JToggleButton btn9;
    private javax.swing.JButton info_btn;
    private javax.swing.JLabel p1;
    private javax.swing.JRadioButton p1_green;
    private javax.swing.JRadioButton p1_red;
    private javax.swing.ButtonGroup p1_select;
    private javax.swing.JRadioButton p1_yellow;
    private javax.swing.JLabel p2;
    private javax.swing.JRadioButton p2_green;
    private javax.swing.JRadioButton p2_red;
    private javax.swing.ButtonGroup p2_select;
    private javax.swing.JRadioButton p2_yellow;
    private javax.swing.JLabel player1Sym;
    private javax.swing.JLabel player2Sym;
    // End of variables declaration//GEN-END:variables
}
