package project;

import page.Menu;

public class Project {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                Menu menuWindow = new Menu("", "", "x", "o", true);
                menuWindow.setTitle("Triple Color XO");
                menuWindow.setVisible(true);
            }
        });
    }
}
