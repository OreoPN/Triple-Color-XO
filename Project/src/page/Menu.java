package page;
import javax.swing.*;
import java.awt.*;

public class Menu extends javax.swing.JFrame {

    private JPopupMenu settingsPopupMenu;

    private String player1Symbol = "x";
    private String player2Symbol = "o";
    private String player1Name = "";
    private String player2Name = "";
    private Boolean SelectPlayerStart = true;

    public Menu(String player1Name, String player2Name, String player1Symbol, String player2Symbol, Boolean start) {
        initComponents();
        initializeSettingsPopupMenu();
        this.setSize(500, 500);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        this.player1Symbol = player1Symbol;
        this.player2Symbol = player2Symbol;
        this.player1Name = player1Name;
        this.player2Name = player2Name;
        this.SelectPlayerStart = start;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenu1 = new javax.swing.JMenu();
        jLabel1 = new javax.swing.JLabel();
        btn_play = new javax.swing.JButton();
        btn_exit = new javax.swing.JButton();
        btn_setting = new javax.swing.JButton();

        jMenu1.setText("jMenu1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(500, 550));

        jLabel1.setFont(new java.awt.Font("Helvetica Neue", 0, 48)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Tic Tac Toe");
        jLabel1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel1.setPreferredSize(new java.awt.Dimension(300, 50));

        btn_play.setText("Play");
        btn_play.setPreferredSize(new java.awt.Dimension(100, 40));
        btn_play.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_playActionPerformed(evt);
            }
        });

        btn_exit.setText("exit");
        btn_exit.setPreferredSize(new java.awt.Dimension(100, 40));
        btn_exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_exitActionPerformed(evt);
            }
        });

        btn_setting.setText("setting");
        btn_setting.setPreferredSize(new java.awt.Dimension(100, 40));
        btn_setting.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_settingActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addContainerGap(122, Short.MAX_VALUE)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(100, 100, 100))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(198, 198, 198)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(btn_setting, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btn_exit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btn_play, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(100, 100, 100)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(47, 47, 47)
                                .addComponent(btn_play, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(29, 29, 29)
                                .addComponent(btn_setting, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(28, 28, 28)
                                .addComponent(btn_exit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(126, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void initializeSettingsPopupMenu() {
        settingsPopupMenu = new JPopupMenu();

        JMenuItem setPlayerName = new JMenuItem("Set Player Name");
        setPlayerName.addActionListener(e -> handleSetPlayerName());

        JMenuItem selectSymbolsItem = new JMenuItem("Select Player Symbols");
        selectSymbolsItem.addActionListener(e -> openSymbolSelectionDialog());

        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> handleAbout());

        JMenuItem SelectPlayerStartItem = new JMenuItem("Select Player Start");
        SelectPlayerStartItem.addActionListener(e -> handleSelectPlayerStart());

        settingsPopupMenu.add(setPlayerName);
        settingsPopupMenu.add(selectSymbolsItem);
        settingsPopupMenu.add(SelectPlayerStartItem);
        settingsPopupMenu.add(aboutItem);
    }

    private void btn_playActionPerformed(java.awt.event.ActionEvent evt) {
        Game gameWindow = new Game(this.player1Name, this.player2Name, this.player1Symbol, this.player2Symbol, this.SelectPlayerStart);
        gameWindow.setVisible(true);
        this.dispose();
    }

    private void btn_exitActionPerformed(java.awt.event.ActionEvent evt) {
        System.exit(0);
    }

    private void btn_settingActionPerformed(java.awt.event.ActionEvent evt) {
        settingsPopupMenu.show(btn_setting, btn_setting.getWidth() / 2, btn_setting.getHeight() / 2);
    }

    private void openSymbolSelectionDialog() {
        JDialog symbolDialog = new JDialog(this, "Select Player Symbols", true);
        symbolDialog.setSize(300, 200);
        symbolDialog.setLocationRelativeTo(this);

        JRadioButton player1X = new JRadioButton("Player 1: x , Player 2: o");
        JRadioButton player1O = new JRadioButton("Player 1: o , Player 2: x");
        ButtonGroup player1Group = new ButtonGroup();
        player1Group.add(player1X);
        player1Group.add(player1O);

        if(player1Symbol.equals("x")) {
            player1X.setSelected(true);
            player1O.setSelected(false);
        }else{
            player1X.setSelected(false);
            player1O.setSelected(true);
        }

        JButton confirmButton = new JButton("Confirm");
        confirmButton.addActionListener(e -> {
            if (player1X.isSelected()) {
                player1Symbol = "x";
                player2Symbol = "o";
            } else {
                player1Symbol = "o";
                player2Symbol = "x";
            }
            symbolDialog.dispose();
        });

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1));
        panel.add(player1X);
        panel.add(player1O);
        panel.add(confirmButton);

        symbolDialog.add(panel);
        symbolDialog.setVisible(true);
    }

    private void handleAbout() {
        JOptionPane.showMessageDialog(this, "About this Game\nTriple Tic Tac Toe\nVersion 1.0");
    }

    private void handleSelectPlayerStart() {
        JDialog playerStartDialog = new JDialog(this, "Select Player Start", true);
        playerStartDialog.setSize(300, 200);
        playerStartDialog.setLocationRelativeTo(this);

        JRadioButton player1 = new JRadioButton("Select Player1 First");
        JRadioButton player2 = new JRadioButton("Select Player2 First");
        ButtonGroup player1Group = new ButtonGroup();
        player1Group.add(player1);
        player1Group.add(player2);

        if(SelectPlayerStart){
            player1.setSelected(true);
            player2.setSelected(false);
        }else{
            player1.setSelected(false);
            player2.setSelected(true);
        }

        JButton confirmButton = new JButton("Confirm");

        confirmButton.addActionListener(e -> {
            if (player1.isSelected()) {
                SelectPlayerStart = true;
            } else {
                SelectPlayerStart = false;
            }
            playerStartDialog.dispose();
        });

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));
        panel.add(player1);
        panel.add(player2);
        panel.add(confirmButton);

        playerStartDialog.add(panel);
        playerStartDialog.setVisible(true);
    }

    private void handleSetPlayerName(){
        JDialog playerNameDialog = new JDialog(this, "Set Player Name", true);
        playerNameDialog.setSize(300, 200);
        playerNameDialog.setLocationRelativeTo(this);
        JLabel player1NameLabel = new JLabel("Player1 Name");
        JTextArea player1NameArea = new JTextArea();
        player1NameArea.setFont(new java.awt.Font("Helvetica Neue", 0, 15));
        player1NameArea.setText(player1Name);

        JLabel player2NameLabel = new JLabel("Player2 Name");
        JTextArea player2NameArea = new JTextArea();
        player2NameArea.setFont(new java.awt.Font("Helvetica Neue", 0, 15));
        player2NameArea.setText(player2Name);


        JButton confirmButton = new JButton("Confirm");
        confirmButton.addActionListener(e -> {
            player1Name = player1NameArea.getText();
            player2Name = player2NameArea.getText();
            playerNameDialog.dispose();
        });

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1));
        panel.add(player1NameLabel);
        panel.add(player1NameArea);
        panel.add(player2NameLabel);
        panel.add(player2NameArea);
        panel.add(confirmButton);
        playerNameDialog.add(panel);
        playerNameDialog.setVisible(true);
    }

    private javax.swing.JButton btn_exit;
    private javax.swing.JButton btn_play;
    private javax.swing.JButton btn_setting;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenu jMenu1;
}
