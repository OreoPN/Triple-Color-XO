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

    public void display(){
        if(Player1Turn){
            p1.setForeground(Color.green);
            p2.setForeground(Color.red);
        }else{
            p1.setForeground(Color.red);
            p2.setForeground(Color.green);
        }

        p1_red.setText("red: "+ Player1.amount.get("red"));
        p1_green.setText("green: "+ Player1.amount.get("green"));
        p1_yellow.setText("yellow: "+ Player1.amount.get("yellow"));

        p2_red.setText("red: "+ Player2.amount.get("red"));
        p2_yellow.setText("yellow: "+ Player2.amount.get("yellow"));
        p2_green.setText("green: "+ Player2.amount.get("green"));
    }

    //‎
    private void handleButtonClick(javax.swing.JToggleButton button) {
        if (Player1Turn) {
            if(Objects.equals(button.getText(), Player1.symbol)){
                return;
            }
            if(p1_red.isSelected()){
                if((int) Player1.amount.get("red") <= 0){
                    return;
                }
                if(button.getForeground() == Color.green || button.getForeground() == Color.yellow || Objects.equals(button.getText(), "") || Objects.equals(button.getText(), "\u200E")){
                    button.setText(this.Player1.symbol);
                    button.setForeground(Color.red);
                    int amount = (int) Player1.amount.get("red");
                    amount--;
                    Player1.amount.replace("red", amount);
                    this.Player1Turn = !this.Player1Turn;
                }
            }else if(p1_yellow.isSelected()){
                if((int) Player1.amount.get("yellow") <= 0){
                    return;
                }
                if(button.getForeground() == Color.green || Objects.equals(button.getText(), "") || Objects.equals(button.getText(), "\u200E")){
                    button.setText(this.Player1.symbol);
                    button.setForeground(Color.yellow);
                    int amount = (int) Player1.amount.get("yellow");
                    amount--;
                    Player1.amount.replace("yellow", amount);
                    this.Player1Turn = !this.Player1Turn;
                }
            }else if(p1_green.isSelected()) {
                if((int) Player1.amount.get("green") <= 0){
                    return;
                }
                if(Objects.equals(button.getText(), "") || Objects.equals(button.getText(), "\u200E")){
                    button.setText(this.Player1.symbol);
                    button.setForeground(Color.green);
                    int amount = (int) Player1.amount.get("green");
                    amount--;
                    Player1.amount.replace("green", amount);
                    this.Player1Turn = !this.Player1Turn;
                }
            }

        } else {
            if(Objects.equals(button.getText(), Player2.symbol)){
                return;
            }
            if(p2_red.isSelected()){
                if((int) Player2.amount.get("red") <= 0){
                    return;
                }
                if(button.getForeground() == Color.green || button.getForeground() == Color.yellow || Objects.equals(button.getText(), "") || Objects.equals(button.getText(), "\u200E")){
                    button.setText(this.Player2.symbol);
                    button.setForeground(Color.red);
                    int amount = (int) Player2.amount.get("red");
                    amount--;
                    Player2.amount.replace("red", amount);
                    this.Player1Turn = !this.Player1Turn;
                }
            }else if(p2_yellow.isSelected()){
                if((int) Player2.amount.get("yellow") <= 0){
                    return;
                }
                if(button.getForeground() == Color.green || Objects.equals(button.getText(), "") || Objects.equals(button.getText(), "\u200E")){
                    button.setText(this.Player2.symbol);
                    button.setForeground(Color.yellow);
                    int amount = (int) Player2.amount.get("yellow");
                    amount--;
                    Player2.amount.replace("yellow", amount);
                    this.Player1Turn = !this.Player1Turn;
                }
            }else if(p2_green.isSelected())  {
                if((int) Player2.amount.get("green") <= 0){
                    return;
                }
                if(Objects.equals(button.getText(), "") || Objects.equals(button.getText(), "\u200E")){
                    button.setText(this.Player2.symbol);
                    button.setForeground(Color.green);
                    int amount = (int) Player2.amount.get("green");
                    amount--;
                    Player2.amount.replace("green", amount);
                    this.Player1Turn = !this.Player1Turn;
                }
            }
        }
        button.setSelected(false);
        checkForWin();
        display();
//        if(button.getForeground() == Color.red){
//            button.setEnabled(false);
//        }
    }

    private void checkForWin() {
        String b1 = btn1.getText();
        String b2 = btn2.getText();
        String b3 = btn3.getText();
        String b4 = btn4.getText();
        String b5 = btn5.getText();
        String b6 = btn6.getText();
        String b7 = btn7.getText();
        String b8 = btn8.getText();
        String b9 = btn9.getText();

        if (checkMatch(b1, b2, b3) || checkMatch(b4, b5, b6) || checkMatch(b7, b8, b9)
                || checkMatch(b1, b4, b7) || checkMatch(b2, b5, b8) || checkMatch(b3, b6, b9)
                || checkMatch(b1, b5, b9) || checkMatch(b3, b5, b7)) {
            String winner = Player1Turn ? Player2.name : Player1.name;
            JOptionPane.showMessageDialog(this, winner + " Wins!");
            resetGame();
        } else if (isBoardFull()) {
            JOptionPane.showMessageDialog(this, "It's a Draw!");
            resetGame();
        }
    }

    private boolean checkMatch(String a, String b, String c) {
        return !a.equals("\u200E") && a.equals(b) && b.equals(c);
    }

    private boolean isBoardFull() {
        if(((int) Player1.amount.get("red") == 0 &&(int) Player1.amount.get("yellow") == 0) && ((int) Player2.amount.get("red") == 0 &&(int) Player2.amount.get("yellow") == 0)){
            return true;
        }
        return !btn1.isEnabled() && !btn2.isEnabled() && !btn3.isEnabled()
                && !btn4.isEnabled() && !btn5.isEnabled() && !btn6.isEnabled()
                && !btn7.isEnabled() && !btn8.isEnabled() && !btn9.isEnabled();
    }

    private void resetGame() {
        resetButton(btn1);
        resetButton(btn2);
        resetButton(btn3);
        resetButton(btn4);
        resetButton(btn5);
        resetButton(btn6);
        resetButton(btn7);
        resetButton(btn8);
        resetButton(btn9);

        Player1.amount.replace("green", 3);
        Player1.amount.replace("yellow", 3);
        Player1.amount.replace("red", 2);

        Player2.amount.replace("green", 3);
        Player2.amount.replace("yellow", 3);
        Player2.amount.replace("red", 2);


        Player1Turn = start;
    }

    private void resetButton(javax.swing.JToggleButton button) {
        button.setText("\u200E");
        button.setEnabled(true);
    }

    private void ToMenu(){
        Menu menuWindow = new Menu(Player1.name, Player2.name, Player1.symbol, Player2.symbol, start);
        menuWindow.setVisible(true);
        this.dispose();
    }

    private void info(){

        String text = """
                How to Play
                Player Turn: Look at the player's name. If it’s highlighted in green, it’s their turn.
                Rules: Similar to classic Tic-Tac-Toe, but with a twist — players can replace each other's moves according to the following rules:
                  - Red can replace Yellow and Green.
                  - Yellow can replace Green.
                  - Green cannot replace any other color.""";
        JOptionPane.showMessageDialog(this, text);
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
