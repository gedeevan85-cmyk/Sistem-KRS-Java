/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import controller.StudentController;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import model.Student;
import javax.swing.JOptionPane;

/**
 *
 * @author gedee
 */
public class MahasiswaForm extends javax.swing.JFrame {
    private StudentController studentController;
    private ArrayList<Student> studentList;
    private int selectedStudentID = -1;
    private int currentPage = 1;
    private final int pageSize = 1;
    private int totalPage = 1;
    private DashboardForm dashboard;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MahasiswaForm.class.getName());

    /**
     * Creates new form MahasiswaForm
     */
    public MahasiswaForm(DashboardForm dashboard) {
        initComponents();
        
        studentController = new StudentController();        
        this.dashboard = dashboard;

        loadStudyProgram();       
        loadTable();       
        clearForm();
        
        setSize(1100,780);
        setLocationRelativeTo(null);
        setResizable(false);       
    }
    
    private void loadStudyProgram() {

        jComboBoxPilihProdi.removeAllItems();

        jComboBoxPilihProdi.addItem("Ilmu Komputer");

        jComboBoxPilihProdi.addItem("Sistem Informasi");

        jComboBoxPilihProdi.addItem("Pendidikan Teknik Informatika");
        
        jComboBoxPilihProdi.addItem("Teknologi Rekayasa Perangkat Lunak");
    }
    
    private void loadTable() {

        studentList = studentController.findAll();

        currentPage = 1;

        refreshTable();
    }
    
    private void loadTable(ArrayList<Student> students) {

        DefaultTableModel model = (DefaultTableModel) jTableDataMahasiswa.getModel();

        model.setRowCount(0);

        for (Student student : students) {

            Object[] row = {

                student.getNim(),
                student.getName(),
                student.getStudyProgram(),
                student.getCardID()
            };

            model.addRow(row);
        }
    }
    
    private void refreshTable() {

        int totalData = studentList.size();

        totalPage = (int) Math.ceil((double) totalData / pageSize);

        if (totalPage == 0) {

            totalPage = 1;

        }

        int fromIndex = (currentPage - 1) * pageSize;

        int toIndex = Math.min(fromIndex + pageSize, totalData);

        ArrayList<Student> currentData = new ArrayList<>( studentList.subList(fromIndex, toIndex));

        loadTable(currentData);

        jLabelPage.setText("Halaman " + currentPage + " / " + totalPage);

        jButtonPrevious.setEnabled(currentPage > 1);

        jButtonNext.setEnabled(currentPage < totalPage);

    }
    
    private void clearForm() {

        jTextFieldNIMIsi.setText("");

        jTextFieldNamaIsi.setText("");

        jTextFieldCardIDIsi.setText("");

        jComboBoxPilihProdi.setSelectedIndex(0);

        selectedStudentID = -1;

        jTextFieldNIMIsi.requestFocus();
    }
    
    private boolean validateInput() {

        if (jTextFieldNIMIsi.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,"NIM tidak boleh kosong.");

            jTextFieldNIMIsi.requestFocus();

            return false;
        }
        
        if (!jTextFieldNIMIsi.getText().matches("\\d+")) {

            JOptionPane.showMessageDialog(this,"NIM harus berupa angka.");

            jTextFieldNIMIsi.requestFocus();

            return false;
        }

        if (jTextFieldNamaIsi.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,"Nama tidak boleh kosong.");

            jTextFieldNamaIsi.requestFocus();

            return false;
        }

        if (jTextFieldCardIDIsi.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,"Card ID tidak boleh kosong.");

            jTextFieldCardIDIsi.requestFocus();

            return false;
        }
        
        if (!jTextFieldCardIDIsi.getText().matches("\\d+")) {

            JOptionPane.showMessageDialog(this,"Card ID harus berupa angka.");

            jTextFieldCardIDIsi.requestFocus();

            return false;
        }

        if (jComboBoxPilihProdi.getSelectedIndex() == -1) {

            JOptionPane.showMessageDialog(this,"Silakan pilih Program Studi.");

            jComboBoxPilihProdi.requestFocus();

            return false;
        }

        return true;
    }
    
    private Student getStudentFromForm() {

        Student student = new Student();

        student.setCardID(jTextFieldCardIDIsi.getText());

        student.setNim(jTextFieldNIMIsi.getText());

        student.setName(jTextFieldNamaIsi.getText());

        student.setStudyProgram(jComboBoxPilihProdi.getSelectedItem().toString());

        return student;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelJudul = new javax.swing.JLabel();
        jLabelNIM = new javax.swing.JLabel();
        jLabelNama = new javax.swing.JLabel();
        jLabelProdi = new javax.swing.JLabel();
        jLabelCardID = new javax.swing.JLabel();
        jButtonSave = new javax.swing.JButton();
        jButtonUpdate = new javax.swing.JButton();
        jButtonDelete = new javax.swing.JButton();
        jButtonClear = new javax.swing.JButton();
        jTextFieldNIMIsi = new javax.swing.JTextField();
        jTextFieldNamaIsi = new javax.swing.JTextField();
        jTextFieldCardIDIsi = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableDataMahasiswa = new javax.swing.JTable();
        jComboBoxPilihProdi = new javax.swing.JComboBox<>();
        jLabelSearchMhs = new javax.swing.JLabel();
        jTextFieldCariMhsIsi = new javax.swing.JTextField();
        jButtonPrevious = new javax.swing.JButton();
        jLabelPage = new javax.swing.JLabel();
        jButtonNext = new javax.swing.JButton();
        jButtonDashboard = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabelJudul.setText("Data Mahasiswa");

        jLabelNIM.setText("NIM      : ");

        jLabelNama.setText("Nama   : ");

        jLabelProdi.setText("Prodi    :");

        jLabelCardID.setText("Card ID : ");

        jButtonSave.setText("Save");
        jButtonSave.addActionListener(this::jButtonSaveActionPerformed);

        jButtonUpdate.setText("Update");
        jButtonUpdate.addActionListener(this::jButtonUpdateActionPerformed);

        jButtonDelete.setText("Delete");
        jButtonDelete.addActionListener(this::jButtonDeleteActionPerformed);

        jButtonClear.setText("Clear");
        jButtonClear.addActionListener(this::jButtonClearActionPerformed);

        jTableDataMahasiswa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "NIM", "Nama", "Prodi", "ID Card"
            }
        ));
        jTableDataMahasiswa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableDataMahasiswaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableDataMahasiswa);

        jComboBoxPilihProdi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBoxPilihProdi.addActionListener(this::jComboBoxPilihProdiActionPerformed);

        jLabelSearchMhs.setText("Cari Mahasiswa");

        jTextFieldCariMhsIsi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextFieldCariMhsIsiKeyReleased(evt);
            }
        });

        jButtonPrevious.setText("Previous");
        jButtonPrevious.addActionListener(this::jButtonPreviousActionPerformed);

        jLabelPage.setText("Halaman 1 /  1");

        jButtonNext.setText("Next");
        jButtonNext.addActionListener(this::jButtonNextActionPerformed);

        jButtonDashboard.setText("Dashboard");
        jButtonDashboard.addActionListener(this::jButtonDashboardActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jButtonDashboard)
                .addGap(14, 14, 14))
            .addGroup(layout.createSequentialGroup()
                .addGap(99, 99, 99)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabelNama, javax.swing.GroupLayout.DEFAULT_SIZE, 49, Short.MAX_VALUE)
                    .addComponent(jLabelNIM, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jTextFieldNamaIsi, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 212, Short.MAX_VALUE)
                    .addComponent(jTextFieldNIMIsi, javax.swing.GroupLayout.Alignment.LEADING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 64, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelProdi, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelCardID, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTextFieldCardIDIsi, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButtonDelete))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jComboBoxPilihProdi, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(70, 70, 70)
                        .addComponent(jButtonSave)))
                .addGap(42, 42, 42)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButtonUpdate)
                    .addComponent(jButtonClear))
                .addGap(55, 55, 55))
            .addGroup(layout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelSearchMhs, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jTextFieldCariMhsIsi, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButtonPrevious)
                                .addGap(267, 267, 267)
                                .addComponent(jLabelPage)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButtonNext)))
                        .addGap(162, 162, 162))))
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabelJudul)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabelJudul)
                .addGap(50, 50, 50)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelNIM)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jTextFieldNIMIsi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabelProdi)
                        .addComponent(jComboBoxPilihProdi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButtonSave)
                        .addComponent(jButtonUpdate)))
                .addGap(57, 57, 57)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelNama)
                    .addComponent(jTextFieldNamaIsi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelCardID)
                    .addComponent(jTextFieldCardIDIsi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonDelete)
                    .addComponent(jButtonClear))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 122, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelSearchMhs)
                    .addComponent(jTextFieldCariMhsIsi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonPrevious)
                    .addComponent(jLabelPage)
                    .addComponent(jButtonNext))
                .addGap(29, 29, 29)
                .addComponent(jButtonDashboard)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSaveActionPerformed
        if (!validateInput()) {

            return;
        }
        
        Student student = getStudentFromForm();

        boolean success = studentController.save(student);

        if (success) {

            JOptionPane.showMessageDialog(this,"Data berhasil disimpan.");

            loadTable();

            clearForm();
        } else {

            JOptionPane.showMessageDialog(this,"Data gagal disimpan.");
        }
    }//GEN-LAST:event_jButtonSaveActionPerformed

    private void jTableDataMahasiswaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableDataMahasiswaMouseClicked
        int selectedRow = jTableDataMahasiswa.getSelectedRow();
        
        if (selectedRow == -1) {
            return;
        }

        int actualIndex =(currentPage - 1) * pageSize + selectedRow;
        
        if (actualIndex >= studentList.size()) {
            return;
        }

        Student student = studentList.get(actualIndex);

        selectedStudentID = student.getStudentID();

        jTextFieldNIMIsi.setText(student.getNim());

        jTextFieldNamaIsi.setText(student.getName());

        jTextFieldCardIDIsi.setText(student.getCardID());

        jComboBoxPilihProdi.setSelectedItem(student.getStudyProgram());
    }//GEN-LAST:event_jTableDataMahasiswaMouseClicked

    private void jButtonUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonUpdateActionPerformed
        if (!validateInput()) {

            return;
        } 
        
        if (selectedStudentID == -1) {

            JOptionPane.showMessageDialog(this,"Silakan pilih mahasiswa terlebih dahulu.");

            return;
        }

        Student student = getStudentFromForm();

        student.setStudentID(selectedStudentID);

        boolean success = studentController.update(student);

        if (success) {

            JOptionPane.showMessageDialog(this,"Data berhasil diupdate.");

            loadTable();

            clearForm();

            selectedStudentID = -1;
        } else {

            JOptionPane.showMessageDialog(this,"Data gagal diupdate.");
        }
    }//GEN-LAST:event_jButtonUpdateActionPerformed

    private void jButtonClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonClearActionPerformed
        clearForm();
    }//GEN-LAST:event_jButtonClearActionPerformed

    private void jButtonDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDeleteActionPerformed
        if (selectedStudentID == -1) {

            JOptionPane.showMessageDialog(this,"Silakan pilih mahasiswa terlebih dahulu.");

            return;
        }

        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Apakah Anda yakin ingin menghapus data ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);

        if (pilihan == JOptionPane.YES_OPTION) {

            boolean success = studentController.delete(selectedStudentID);

            if (success) {

                JOptionPane.showMessageDialog(this,"Data berhasil dihapus.");

                loadTable();

                clearForm();
            } else {

                JOptionPane.showMessageDialog(this,"Data gagal dihapus.");
            }
        }
    }//GEN-LAST:event_jButtonDeleteActionPerformed

    private void jTextFieldCariMhsIsiKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextFieldCariMhsIsiKeyReleased
        String keyword = jTextFieldCariMhsIsi.getText();

        studentList = studentController.search(keyword);

        currentPage = 1;

        refreshTable();
    }//GEN-LAST:event_jTextFieldCariMhsIsiKeyReleased

    private void jButtonPreviousActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPreviousActionPerformed
        if (currentPage > 1) {

            currentPage--;

            refreshTable();
        }
    }//GEN-LAST:event_jButtonPreviousActionPerformed

    private void jButtonNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonNextActionPerformed
        if (currentPage < totalPage) {

            currentPage++;

            refreshTable();
        }
    }//GEN-LAST:event_jButtonNextActionPerformed

    private void jComboBoxPilihProdiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxPilihProdiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxPilihProdiActionPerformed

    private void jButtonDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDashboardActionPerformed
        dashboard.loadStatistic();
        
        dashboard.setVisible(true);

        dispose();
    }//GEN-LAST:event_jButtonDashboardActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonClear;
    private javax.swing.JButton jButtonDashboard;
    private javax.swing.JButton jButtonDelete;
    private javax.swing.JButton jButtonNext;
    private javax.swing.JButton jButtonPrevious;
    private javax.swing.JButton jButtonSave;
    private javax.swing.JButton jButtonUpdate;
    private javax.swing.JComboBox<String> jComboBoxPilihProdi;
    private javax.swing.JLabel jLabelCardID;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JLabel jLabelNIM;
    private javax.swing.JLabel jLabelNama;
    private javax.swing.JLabel jLabelPage;
    private javax.swing.JLabel jLabelProdi;
    private javax.swing.JLabel jLabelSearchMhs;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableDataMahasiswa;
    private javax.swing.JTextField jTextFieldCardIDIsi;
    private javax.swing.JTextField jTextFieldCariMhsIsi;
    private javax.swing.JTextField jTextFieldNIMIsi;
    private javax.swing.JTextField jTextFieldNamaIsi;
    // End of variables declaration//GEN-END:variables
}
