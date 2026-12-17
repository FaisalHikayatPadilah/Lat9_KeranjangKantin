package view;

import java.util.ArrayList;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.ItemBelanja;

public class FormKeranjang extends javax.swing.JFrame {
    private final ArrayList<ItemBelanja> keranjang = new ArrayList<>();
    private DefaultTableModel tableModel;


    public FormKeranjang() {
        initComponents();
        String[] kolom = {"No", "Nama Item", "Harga", "Qty", "Subtotal"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblKeranjang.setModel(tableModel);
        gaya(tblKeranjang, new javax.swing.JButton[]{btnTambah, btnHapus},
                new javax.swing.JTextField[]{txtNamaItem, txtHarga, txtQty});
        setLocationRelativeTo(null);
        tampilData();
    }

    private void gaya(javax.swing.JTable tabel, javax.swing.JButton[] tombol, javax.swing.JTextField[] isian) {
        getContentPane().setBackground(java.awt.Color.WHITE);
        java.awt.Color garis = new java.awt.Color(203, 213, 225);
        for (javax.swing.JButton b : tombol) {
            b.setUI(new javax.swing.plaf.basic.BasicButtonUI());
            b.setFocusPainted(false);
            b.setBorder(javax.swing.BorderFactory.createLineBorder(
                    b.getBackground().equals(java.awt.Color.WHITE) ? garis : b.getBackground()));
            b.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        for (javax.swing.JTextField t : isian) {
            t.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(garis),
                    javax.swing.BorderFactory.createEmptyBorder(2, 10, 2, 10)));
        }
        javax.swing.table.DefaultTableCellRenderer kepala = new javax.swing.table.DefaultTableCellRenderer();
        kepala.setBackground(new java.awt.Color(241, 245, 249));
        kepala.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        tabel.getTableHeader().setDefaultRenderer(kepala);
        tabel.setRowHeight(28);
        tabel.setShowVerticalLines(false);
        tabel.setGridColor(new java.awt.Color(226, 232, 240));
        tabel.setSelectionBackground(new java.awt.Color(237, 233, 254));
        tabel.setSelectionForeground(java.awt.Color.BLACK);
        ((javax.swing.JScrollPane) tabel.getParent().getParent()).getViewport().setBackground(java.awt.Color.WHITE);
    }

    private void pesan(String teks) {
        JOptionPane.showMessageDialog(this, teks, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    private void tampilData() {
        tableModel.setRowCount(0);
        int no = 1;
        double grandTotal = 0;
        for (ItemBelanja i : keranjang) {
            tableModel.addRow(new Object[]{no++, i.getNamaItem(), rupiah(i.getHarga()),
                i.getQty(), rupiah(i.getSubtotal())});
            grandTotal += i.getSubtotal();
        }
        lblGrandTotal.setText(rupiah(grandTotal));
    }

    private String rupiah(double nilai) {
        return "Rp " + String.format(new Locale("id", "ID"), "%,.0f", nilai);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblHeader = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtNamaItem = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtHarga = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtQty = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKeranjang = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        lblGrandTotal = new javax.swing.JLabel();
        lblFooter = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Keranjang Kantin");
        setMinimumSize(new java.awt.Dimension(616, 515));
        getContentPane().setLayout(null);

        lblHeader.setBackground(new java.awt.Color(0, 51, 153));
        lblHeader.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setText("          KERANJANG KANTIN ");
        lblHeader.setOpaque(true);
        getContentPane().add(lblHeader);
        lblHeader.setBounds(0, 0, 600, 48);

        jLabel1.setText("Nama Item");
        jLabel1.setForeground(new java.awt.Color(30, 41, 59));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        getContentPane().add(jLabel1);
        jLabel1.setBounds(20, 62, 200, 20);

        txtNamaItem.setForeground(new java.awt.Color(30, 41, 59));
        txtNamaItem.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        getContentPane().add(txtNamaItem);
        txtNamaItem.setBounds(20, 84, 270, 28);

        jLabel2.setText("Harga");
        jLabel2.setForeground(new java.awt.Color(30, 41, 59));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        getContentPane().add(jLabel2);
        jLabel2.setBounds(310, 62, 200, 20);

        txtHarga.setForeground(new java.awt.Color(30, 41, 59));
        txtHarga.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        getContentPane().add(txtHarga);
        txtHarga.setBounds(310, 84, 150, 28);

        jLabel3.setText("Qty");
        jLabel3.setForeground(new java.awt.Color(30, 41, 59));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        getContentPane().add(jLabel3);
        jLabel3.setBounds(480, 62, 80, 20);

        txtQty.setForeground(new java.awt.Color(30, 41, 59));
        txtQty.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        getContentPane().add(txtQty);
        txtQty.setBounds(480, 84, 100, 28);

        btnTambah.setBackground(new java.awt.Color(0, 102, 204));
        btnTambah.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTambah.setForeground(new java.awt.Color(255, 255, 255));
        btnTambah.setText("Tambah");
        btnTambah.setOpaque(true);
        btnTambah.addActionListener(this::btnTambahActionPerformed);
        getContentPane().add(btnTambah);
        btnTambah.setBounds(20, 128, 130, 32);

        btnHapus.setText("Hapus");
        btnHapus.setBackground(new java.awt.Color(225, 29, 72));
        btnHapus.setForeground(new java.awt.Color(255, 255, 255));
        btnHapus.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnHapus.setOpaque(true);
        btnHapus.addActionListener(this::btnHapusActionPerformed);
        getContentPane().add(btnHapus);
        btnHapus.setBounds(163, 128, 130, 32);

        tblKeranjang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKeranjangMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblKeranjang);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 176, 560, 220);

        jLabel4.setText("Grand Total:");
        jLabel4.setBackground(new java.awt.Color(248, 250, 252));
        jLabel4.setForeground(new java.awt.Color(100, 116, 139));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setOpaque(true);
        getContentPane().add(jLabel4);
        jLabel4.setBounds(20, 430, 100, 20);

        lblGrandTotal.setText("Rp 0");
        lblGrandTotal.setBackground(new java.awt.Color(248, 250, 252));
        lblGrandTotal.setForeground(new java.awt.Color(4, 120, 87));
        lblGrandTotal.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblGrandTotal.setOpaque(true);
        getContentPane().add(lblGrandTotal);
        lblGrandTotal.setBounds(130, 426, 300, 28);

        lblFooter.setBackground(new java.awt.Color(248, 250, 252));
        lblFooter.setForeground(new java.awt.Color(30, 41, 59));
        lblFooter.setOpaque(true);
        getContentPane().add(lblFooter);
        lblFooter.setBounds(0, 412, 600, 64);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        String nama = txtNamaItem.getText().trim();
        if (nama.isEmpty()) {
            pesan("Nama item wajib diisi!");
            return;
        }
        try {
            // Harga ditulis angka bulat; titik ribuan (15.000) diperbolehkan
            int harga = Integer.parseInt(txtHarga.getText().trim().replace(".", ""));
            int qty = Integer.parseInt(txtQty.getText().trim());
            if (harga <= 0 || qty <= 0) {
                pesan("Harga dan Qty harus lebih dari 0!");
                return;
            }
            keranjang.add(new ItemBelanja(nama, harga, qty));
            tampilData();
            txtNamaItem.setText("");
            txtHarga.setText("");
            txtQty.setText("");
            txtNamaItem.requestFocus();
        } catch (NumberFormatException e) {
            pesan("Harga dan Qty harus berupa angka bulat!");
        }
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        int baris = tblKeranjang.getSelectedRow();
        if (baris == -1) {
            pesan("Pilih item yang ingin dihapus!");
            return;
        }
        keranjang.remove(baris);
        tampilData();
    }//GEN-LAST:event_btnHapusActionPerformed

    private void tblKeranjangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblKeranjangMouseClicked
        // Baris terpilih dipakai oleh tombol Hapus
    }//GEN-LAST:event_tblKeranjangMouseClicked

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new FormKeranjang().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnTambah;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblFooter;
    private javax.swing.JLabel lblGrandTotal;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JTable tblKeranjang;
    private javax.swing.JTextField txtHarga;
    private javax.swing.JTextField txtNamaItem;
    private javax.swing.JTextField txtQty;
    // End of variables declaration//GEN-END:variables
}
