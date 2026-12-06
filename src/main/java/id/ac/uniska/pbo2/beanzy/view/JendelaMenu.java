package id.ac.uniska.pbo2.beanzy.view;

/** Jendela sementara yang hanya berisi PanelMenu. Pada Checkpoint 4 diganti JendelaUtama. */
public class JendelaMenu extends javax.swing.JFrame {

    /** Membuat jendela baru dengan judul tertentu. */
    public JendelaMenu(String judul) {
        initComponents();
        setTitle(judul);
        setSize(900, 520);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        menuPanel = new id.ac.uniska.pbo2.beanzy.view.PanelMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new java.awt.BorderLayout());

        getContentPane().add(menuPanel, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /** Panel menu di dalam jendela, dipakai MenuController untuk memasang listener. */
    public PanelMenu getMenuPanel() {
        return menuPanel;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private id.ac.uniska.pbo2.beanzy.view.PanelMenu menuPanel;
    // End of variables declaration//GEN-END:variables
}
