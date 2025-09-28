/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package formulir_peminjaman_buku;
import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;

/**
 *
 * @author rizkydani
 */
public class NewJPanel extends javax.swing.JPanel {
    public static void main (String [] args){
        //Membuat frame
        JFrame frame = new JFrame ("Form Peminjaman Buku");
        
        //membuat panel
        JPanel panel = new JPanel ();
        panel.setLayout(new GridLayout(9, 2));
        
        //Membuat label dan field untuk Nama
        JLabel labelNama = new JLabel ("Nama:");
        JTextField fieldNama = new JTextField();
        panel.add(labelNama);
        panel.add(fieldNama);
        
        //Membuat label dan field untuk NRP
        JLabel labelNRP = new JLabel ("NRP:");
        JTextField fieldNRP = new JTextField();
        panel.add(labelNRP);
        panel.add(fieldNRP);
        
        //Membuat label dan field untuk Judul Buku
        JLabel labelJudul = new JLabel ("Judul Buku:");
        JTextField fieldJudul = new JTextField();
        panel.add(labelJudul);
        panel.add(fieldJudul);
        
        //Membuat label dan field untuk Kode Buku
        JLabel labelKode = new JLabel ("Kode Buku:");
        JTextField fieldKode = new JTextField();
        panel.add(labelKode);
        panel.add(fieldKode);
        
        //Membuat label dan field untuk Tanggal Peminjaman
        JLabel labelTanggalPeminjaman = new JLabel("Tanggal Peminjaman:"); 
        JDateChooser calendar = new JDateChooser(); 
        panel.add(labelTanggalPeminjaman);
        panel.add(calendar);

        //membuat label dan field untuk Alamat peminjam
        JLabel labelAlamat = new JLabel("Alamat Peminjam:"); 
        JTextField fieldAlamat = new JTextField(); 
        panel.add(labelAlamat);
        panel.add(fieldAlamat);
        
        //Membuat label dan field untuk Email
        JLabel labelEmail = new JLabel("Email:"); 
        JTextField fieldEmail = new JTextField(); 
        panel.add(labelEmail); 
        panel.add(fieldEmail);
        
        //Membuat label dan field untuk Jenis Buku
        JLabel labelJenisBuku = new JLabel("Jenis Buku:"); 
        String[] jenisBukuOptions = {"-pilih-", "Saintek", "Soshum", "Lainnya"}; 
        JComboBox<String> jenisBukuComboBox = new JComboBox<>(jenisBukuOptions); 
        panel.add(labelJenisBuku);
        panel.add(jenisBukuComboBox);
        
        //Membuat tombol untuk mengirim formulir
        JButton submitButton = new JButton("Pinjam Buku"); 
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Mengambil data dari inputan
                String nama = fieldNama.getText();
                String nrp = fieldNRP.getText();
                String judulBuku = fieldJudul.getText(); 
                String kodeBuku = fieldKode.getText();
                Date tanggalPeminjaman = calendar.getDate(); 
                String alamat = fieldAlamat.getText(); 
                String email = fieldEmail.getText();
                String jenisBuku = (String) jenisBukuComboBox.getSelectedItem();
        
        //Menghitung tanggal pengembalian 
        Calendar cal = Calendar.getInstance();
        cal.setTime(tanggalPeminjaman);
        cal.add(Calendar.DATE,14);
        Date tanggalPengembalian = cal.getTime();
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        
        //menampilkan output
        String output = "Data Peminjaman Buku:\n" + 
                "Nama: " + nama + "\n" +
                "NRP: " + nrp + "\n" +
                "Judul Buku: " + judulBuku + "\n" + 
                "Kode Buku: " + kodeBuku + "\n" + 
                "Tanggal Peminjaman: " + dateFormat.format(tanggalPeminjaman) + "\n" +
                "Alamat Peminjam: " + alamat + "\n" + "Email: " + email + "\n" +
                "Jenis Buku: " + jenisBuku + "\n" + 
                "Tanggal Pengembalian: " + dateFormat.format(tanggalPengembalian); 
               JOptionPane.showMessageDialog(frame, output);

            } 
        });
        panel.add(submitButton);
        
        //menambahkan panel ke frame
        frame.getContentPane().add(panel);
        
        // Mengatur properti frame
        frame.setSize(500, 400); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true);
        
        
    }

    /**
     * Creates new form NewJPanel
     */
    public NewJPanel() {
        initComponents();
    }
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField2 = new javax.swing.JTextField();
        jInternalFrame1 = new javax.swing.JInternalFrame();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        Alamat = new javax.swing.JTextField();
        Email = new javax.swing.JTextField();
        Kode = new javax.swing.JTextField();
        Judul = new javax.swing.JTextField();
        NRP = new javax.swing.JTextField();
        Nama = new javax.swing.JTextField();
        Tanggal = new com.toedter.calendar.JDateChooser();
        Jenis = new javax.swing.JComboBox<>();
        Tombol = new javax.swing.JButton();

        jTextField2.setText("jTextField2");

        jInternalFrame1.setVisible(true);

        javax.swing.GroupLayout jInternalFrame1Layout = new javax.swing.GroupLayout(jInternalFrame1.getContentPane());
        jInternalFrame1.getContentPane().setLayout(jInternalFrame1Layout);
        jInternalFrame1Layout.setHorizontalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jInternalFrame1Layout.setVerticalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel1.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        jLabel1.setText("Form Peminjaman Buku");

        jLabel2.setText("Nama ");

        jLabel3.setText("NRP ");

        jLabel4.setText("Judul Buku");

        jLabel5.setText("Kode Buku");

        jLabel6.setText("Tanggal Peminjaman");

        jLabel7.setText("Alamat Peminjaman");

        jLabel8.setText("Email");

        jLabel9.setText("Jenis Buku");

        Nama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NamaActionPerformed(evt);
            }
        });

        Jenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-Pilih-", "Saintek", "Soshum", "Lainnya" }));
        Jenis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JenisActionPerformed(evt);
            }
        });

        Tombol.setBackground(new java.awt.Color(0, 255, 204));
        Tombol.setText("Pinjam");
        Tombol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TombolActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(Tombol, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel5)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9))
                        .addGap(52, 52, 52)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Nama)
                            .addComponent(NRP)
                            .addComponent(Judul)
                            .addComponent(Kode)
                            .addComponent(Tanggal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 292, Short.MAX_VALUE)
                            .addComponent(Alamat)
                            .addComponent(Email)
                            .addComponent(Jenis, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(Nama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(NRP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(Judul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(Kode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(Tanggal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(Alamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(Email, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(Jenis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Tombol, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void NamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NamaActionPerformed

    }//GEN-LAST:event_NamaActionPerformed

    private void TombolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TombolActionPerformed
        Tombol.addActionListener(new ActionListener() {
            @Override
             public void actionPerformed(ActionEvent e) {
                // Mengambil data dari inputan
                String nama = Nama.getText();
                String nrp = NRP.getText();
                String judulBuku = Judul.getText(); 
                String kodeBuku = Kode.getText();
                Date tanggalPeminjaman = Tanggal.getDate(); 
                String alamat = Alamat.getText(); 
                String email = Email.getText();
                String jenisBuku = (String) Jenis.getSelectedItem();
        
        //Menghitung tanggal pengembalian 
        Calendar cal = Calendar.getInstance();
        cal.setTime(tanggalPeminjaman);
        cal.add(Calendar.DATE,14);
        Date tanggalPengembalian = cal.getTime();
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        
        //menampilkan output
        String output = "Data Peminjaman Buku:\n" + 
                "Nama: " + Nama + "\n" +
                "NRP: " + NRP + "\n" +
                "Judul Buku: " + Judul + "\n" + 
                "Kode Buku: " + Kode + "\n" + 
                "Tanggal Peminjaman: " + dateFormat.format(Tanggal) + "\n" +
                "Alamat Peminjam: " + Alamat + "\n" + "Email: " + Email + "\n" +
                "Jenis Buku: " + Jenis + "\n" + 
                "Tanggal Pengembalian: " + dateFormat.format(tanggalPengembalian); 
               JOptionPane.showMessageDialog(null, output);

            } 
        });
        
    }//GEN-LAST:event_TombolActionPerformed

    private void JenisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JenisActionPerformed
       String[] jenisBukuOptions = {"Saintek", "Soshum", "Lainnya"}; 
        JComboBox<String> jenisBukuComboBox = new JComboBox<>(jenisBukuOptions); 
        
    }//GEN-LAST:event_JenisActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Alamat;
    private javax.swing.JTextField Email;
    private javax.swing.JComboBox<String> Jenis;
    private javax.swing.JTextField Judul;
    private javax.swing.JTextField Kode;
    private javax.swing.JTextField NRP;
    private javax.swing.JTextField Nama;
    private com.toedter.calendar.JDateChooser Tanggal;
    private javax.swing.JButton Tombol;
    private javax.swing.JInternalFrame jInternalFrame1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}
