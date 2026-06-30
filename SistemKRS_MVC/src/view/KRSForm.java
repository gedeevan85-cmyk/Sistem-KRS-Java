/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import controller.KRSController;
import controller.StudentController;
import controller.LecturerController;
import controller.CourseController;

import model.Student;
import model.Course;
import model.Lecturer;
import model.KRS;

import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author gedee
 */
public class KRSForm extends javax.swing.JFrame {
    
    private KRSController krsController;
    private StudentController studentController;
    private CourseController courseController;
    private LecturerController lecturerController;
    private ArrayList<KRS> krsList;
    private int selectedKrsID = -1;
    private int currentPage = 1;
    private final int pageSize = 10;
    private int totalPage = 1;
    private DashboardForm dashboard;
   
    DefaultComboBoxModel<Student> comboModelMhs;
    DefaultComboBoxModel<Course> comboModelCourse;
    DefaultComboBoxModel<String> comboModelSemester;
    DefaultComboBoxModel<Lecturer> comboModelLecturer;
    
    Student selectedStudent;
    Course selectedCourse;
    Lecturer selectedLecturer;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(KRSForm.class.getName());

    /**
     * Creates new form NewJFrameTampilan
     */
    public KRSForm(DashboardForm dashboard) {
        initComponents();
        
        krsController = new KRSController();
        studentController = new StudentController();
        courseController = new CourseController();
        lecturerController = new LecturerController();
        
        comboModelMhs = new DefaultComboBoxModel<>();
        comboModelCourse = new DefaultComboBoxModel<>();
        comboModelSemester = new DefaultComboBoxModel<>();
        comboModelLecturer = new DefaultComboBoxModel<>();
        
        jComboBoxDaftarMhs.setModel(comboModelMhs);
        jComboBoxPilihMatkul.setModel(comboModelCourse);
        jComboBoxIsiSemester.setModel(comboModelSemester);
        jComboBoxLecturer.setModel(comboModelLecturer);
        
        this.dashboard = dashboard;
        
        loadStudents();
        loadCourses();
        loadLecturers();
        loadSemester();
        loadTable();
        clearForm();
        
        setSize(1100,780);
        setLocationRelativeTo(null);
        setResizable(false);
    }
    
    private void loadStudents(){
        comboModelMhs.removeAllElements();

        comboModelMhs.addElement(null);

        ArrayList<Student> students = studentController.findAll();

        for (Student student : students) {

            comboModelMhs.addElement(student);
        }
    }

    private void loadCourses(){
        comboModelCourse.removeAllElements();

        comboModelCourse.addElement(null);

        ArrayList<Course> courses = courseController.findAll();

        for (Course course : courses) {

            comboModelCourse.addElement(course);
        }           
    }

    private void loadLecturers(){
        comboModelLecturer.removeAllElements();

        comboModelLecturer.addElement(null);

        ArrayList<Lecturer> lecturers = lecturerController.findAll();

        for (Lecturer lecturer : lecturers) {

            comboModelLecturer.addElement(lecturer);
        }
    }

    private void loadSemester(){
        comboModelSemester.removeAllElements();

        comboModelSemester.addElement("");

        for (int i = 1; i <= 8; i++) {

            comboModelSemester.addElement(String.valueOf(i));
        }
    }
    
    private KRS getKRSFromForm() {

        KRS krs = new KRS();

        Student student = (Student) jComboBoxDaftarMhs.getSelectedItem();

        Course course = (Course) jComboBoxPilihMatkul.getSelectedItem();

        Lecturer lecturer = (Lecturer) jComboBoxLecturer.getSelectedItem();

        krs.setNim(student.getNim());

        krs.setCode(course.getCode());

        krs.setNidn(lecturer.getNidn());

        krs.setSemester(Integer.parseInt(jComboBoxIsiSemester.getSelectedItem().toString()));

        krs.setScore(new java.math.BigDecimal(jTextFieldSikap.getText()));

        krs.setGrade(jLabelIsiNilaiHuruf.getText());

        return krs;

    }
    
    private boolean validateInput() {

        if (jComboBoxDaftarMhs.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(this,"Silakan pilih mahasiswa.");

            return false;
        }

        if (jComboBoxPilihMatkul.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(this,"Silakan pilih mata kuliah.");

            return false;
        }

        if (jComboBoxLecturer.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(this,"Silakan pilih dosen.");

            return false;
        }

        if (jTextFieldSikap.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,"Nilai tidak boleh kosong.");

            jTextFieldSikap.requestFocus();

            return false;
        }

        try {

            new java.math.BigDecimal(jTextFieldSikap.getText());
            
        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,"Nilai harus berupa angka.");

            jTextFieldSikap.requestFocus();

            return false;
        }

        return true;
    }
    
    private void calculateGrade() {

        String nilaiText = jTextFieldSikap.getText().trim();

        if (nilaiText.isEmpty()) {

            jLabelIsiNilaiHuruf.setText("-");

            return;
        }

        try {

            double nilai = Double.parseDouble(nilaiText);

            if (nilai >= 85) {

                jLabelIsiNilaiHuruf.setText("A");

            } else if (nilai >= 70) {

                jLabelIsiNilaiHuruf.setText("B");

            } else if (nilai >= 55) {

                jLabelIsiNilaiHuruf.setText("C");

            } else if (nilai >= 40) {

                jLabelIsiNilaiHuruf.setText("D");

            } else {

                jLabelIsiNilaiHuruf.setText("E");

            }

        } catch (NumberFormatException e) {

            jLabelIsiNilaiHuruf.setText("-");
        }
    }
    
    private void loadTable() {

        krsList = krsController.findAll();

        currentPage = 1;

        refreshTable();
    }
    
    private void refreshTable(){
        int totalData = krsList.size();

        totalPage = (int) Math.ceil((double) totalData / pageSize);

        if (totalPage == 0) {

            totalPage = 1;
        }

        int fromIndex = (currentPage - 1) * pageSize;

        int toIndex = Math.min(fromIndex + pageSize, totalData);

        ArrayList<KRS> currentData =new ArrayList<>(krsList.subList(fromIndex, toIndex));

        loadTable(currentData);

        jLabelPage.setText("Halaman " + currentPage + " / " + totalPage);

        jButtonPrevious.setEnabled(currentPage > 1);

        jButtonNext.setEnabled(currentPage < totalPage);
    }
    
    private void loadTable(ArrayList<KRS> list) {

        DefaultTableModel model =(DefaultTableModel)jTableData.getModel();

        model.setRowCount(0);

        for (KRS krs : list) {

            model.addRow(new Object[]{

                getStudentName(krs.getNim()),

                getCourseName(krs.getCode()),

                getLecturerName(krs.getNidn()),

                krs.getSemester(),

                krs.getScore(),

                krs.getGrade()
            });
        }
    }
    
    private void clearForm() {

        jComboBoxDaftarMhs.setSelectedIndex(0);

        jComboBoxPilihMatkul.setSelectedIndex(0);

        jComboBoxLecturer.setSelectedIndex(0);

        jComboBoxIsiSemester.setSelectedIndex(0);

        jTextFieldSikap.setText("");

        jLabelIsiNilaiHuruf.setText("-");

        jLabelIsiNimDanProdi.setText("-");

        jLabelIsiKodeSks.setText("-");

        selectedKrsID = -1;
    }
    
    private void selectStudent(String nim) {

        for (int i = 0; i < comboModelMhs.getSize(); i++) {

            Student student = comboModelMhs.getElementAt(i);

            if (student != null && student.getNim().equals(nim)) {

                jComboBoxDaftarMhs.setSelectedIndex(i);

                break;
            }
        }
    }
    
    private void selectCourse(String code) {

        for (int i = 0; i < comboModelCourse.getSize(); i++) {

            Course course = comboModelCourse.getElementAt(i);

            if (course != null && course.getCode().equals(code)) {

                jComboBoxPilihMatkul.setSelectedIndex(i);

                break;
            }
        }
    }
    
    private void selectLecturer(String nidn) {

        for (int i = 0; i < comboModelLecturer.getSize(); i++) {

            Lecturer lecturer = comboModelLecturer.getElementAt(i);

            if (lecturer != null && lecturer.getNidn().equals(nidn)) {

                jComboBoxLecturer.setSelectedIndex(i);

                break;
            }
        }
    }
    
    private String getStudentName(String nim) {

        ArrayList<Student> students = studentController.findAll();

        for (Student student : students) {

            if (student.getNim().equals(nim)) {

                return student.getName();
            }
        }

        return nim;
    }
    
    private String getCourseName(String code) {

        ArrayList<Course> courses = courseController.findAll();

        for (Course course : courses) {

            if (course.getCode().equals(code)) {

                return course.getName();
            }
        }

        return code;
    }
    
    private String getLecturerName(String nidn) {

        ArrayList<Lecturer> lecturers = lecturerController.findAll();

        for (Lecturer lecturer : lecturers) {

            if (lecturer.getNidn().equals(nidn)) {

                return lecturer.getName();
            }
        }

        return nidn;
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
        jPanelIdentitasMahasiswa = new javax.swing.JPanel();
        jLabelNamaMhs = new javax.swing.JLabel();
        jComboBoxDaftarMhs = new javax.swing.JComboBox<>();
        jLabelNimDanProdi = new javax.swing.JLabel();
        jLabelIsiNimDanProdi = new javax.swing.JLabel();
        jPanelIdentitasMataKuliah = new javax.swing.JPanel();
        jLabelMatkul = new javax.swing.JLabel();
        jComboBoxPilihMatkul = new javax.swing.JComboBox<>();
        jLabelKodeDanSks = new javax.swing.JLabel();
        jLabelIsiKodeSks = new javax.swing.JLabel();
        jLabelNilai = new javax.swing.JLabel();
        jTextFieldSikap = new javax.swing.JTextField();
        jLabelSemester = new javax.swing.JLabel();
        jComboBoxIsiSemester = new javax.swing.JComboBox<>();
        jLabelNilaiHuruf = new javax.swing.JLabel();
        jLabelIsiNilaiHuruf = new javax.swing.JLabel();
        jButtonSave = new javax.swing.JButton();
        jButtonUpdate = new javax.swing.JButton();
        jButtonDelete = new javax.swing.JButton();
        jButtonClear = new javax.swing.JButton();
        jLabelDosen = new javax.swing.JLabel();
        jComboBoxLecturer = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableData = new javax.swing.JTable();
        jLabelCari = new javax.swing.JLabel();
        jTextFieldCariIsi = new javax.swing.JTextField();
        jButtonPrevious = new javax.swing.JButton();
        jLabelPage = new javax.swing.JLabel();
        jButtonNext = new javax.swing.JButton();
        jButtonDashboard = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabelJudul.setText("Form Input Nilai");

        jPanelIdentitasMahasiswa.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Identitas Mahasiswa", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jLabelNamaMhs.setText("Nama");

        jComboBoxDaftarMhs.addActionListener(this::jComboBoxDaftarMhsActionPerformed);

        jLabelNimDanProdi.setText("NIM & Prodi");

        jLabelIsiNimDanProdi.setText("-");

        javax.swing.GroupLayout jPanelIdentitasMahasiswaLayout = new javax.swing.GroupLayout(jPanelIdentitasMahasiswa);
        jPanelIdentitasMahasiswa.setLayout(jPanelIdentitasMahasiswaLayout);
        jPanelIdentitasMahasiswaLayout.setHorizontalGroup(
            jPanelIdentitasMahasiswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelIdentitasMahasiswaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelIdentitasMahasiswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelNimDanProdi)
                    .addComponent(jLabelNamaMhs, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelIdentitasMahasiswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelIsiNimDanProdi, javax.swing.GroupLayout.DEFAULT_SIZE, 227, Short.MAX_VALUE)
                    .addComponent(jComboBoxDaftarMhs, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanelIdentitasMahasiswaLayout.setVerticalGroup(
            jPanelIdentitasMahasiswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelIdentitasMahasiswaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelIdentitasMahasiswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelNamaMhs)
                    .addComponent(jComboBoxDaftarMhs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(jPanelIdentitasMahasiswaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelNimDanProdi)
                    .addComponent(jLabelIsiNimDanProdi))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        jPanelIdentitasMataKuliah.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Identitas Matakuliah", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jLabelMatkul.setText("Matakuliah");

        jComboBoxPilihMatkul.addActionListener(this::jComboBoxPilihMatkulActionPerformed);

        jLabelKodeDanSks.setText("Kode & SKS");

        jLabelIsiKodeSks.setText("-");

        jLabelNilai.setText("Nilai");

        jTextFieldSikap.addActionListener(this::jTextFieldSikapActionPerformed);
        jTextFieldSikap.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextFieldSikapKeyReleased(evt);
            }
        });

        jLabelSemester.setText("Semester");

        jComboBoxIsiSemester.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8" }));
        jComboBoxIsiSemester.addActionListener(this::jComboBoxIsiSemesterActionPerformed);

        jLabelNilaiHuruf.setText("Nilai Huruf");

        jLabelIsiNilaiHuruf.setText("-");

        jButtonSave.setText("Save");
        jButtonSave.addActionListener(this::jButtonSaveActionPerformed);

        jButtonUpdate.setText("Update");
        jButtonUpdate.addActionListener(this::jButtonUpdateActionPerformed);

        jButtonDelete.setText("Delete");
        jButtonDelete.addActionListener(this::jButtonDeleteActionPerformed);

        jButtonClear.setText("Clear");
        jButtonClear.addActionListener(this::jButtonClearActionPerformed);

        jLabelDosen.setText("Dosen Pengampu");

        jComboBoxLecturer.addActionListener(this::jComboBoxLecturerActionPerformed);

        javax.swing.GroupLayout jPanelIdentitasMataKuliahLayout = new javax.swing.GroupLayout(jPanelIdentitasMataKuliah);
        jPanelIdentitasMataKuliah.setLayout(jPanelIdentitasMataKuliahLayout);
        jPanelIdentitasMataKuliahLayout.setHorizontalGroup(
            jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelIdentitasMataKuliahLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelIdentitasMataKuliahLayout.createSequentialGroup()
                        .addGroup(jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelMatkul)
                            .addComponent(jLabelKodeDanSks, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(28, 28, 28)
                        .addGroup(jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelIsiKodeSks, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jComboBoxPilihMatkul, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanelIdentitasMataKuliahLayout.createSequentialGroup()
                        .addComponent(jLabelDosen)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboBoxLecturer, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanelIdentitasMataKuliahLayout.createSequentialGroup()
                        .addGroup(jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanelIdentitasMataKuliahLayout.createSequentialGroup()
                                    .addComponent(jLabelNilai, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(63, 63, 63))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelIdentitasMataKuliahLayout.createSequentialGroup()
                                    .addComponent(jLabelSemester)
                                    .addGap(51, 51, 51)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelIdentitasMataKuliahLayout.createSequentialGroup()
                                .addComponent(jButtonSave)
                                .addGap(28, 28, 28)))
                        .addGroup(jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelIdentitasMataKuliahLayout.createSequentialGroup()
                                .addGroup(jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanelIdentitasMataKuliahLayout.createSequentialGroup()
                                        .addComponent(jComboBoxIsiSemester, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(76, 76, 76))
                                    .addComponent(jTextFieldSikap, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE))
                                .addGap(58, 58, 58))
                            .addGroup(jPanelIdentitasMataKuliahLayout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(jButtonUpdate)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButtonDelete)))
                        .addGroup(jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelIdentitasMataKuliahLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabelNilaiHuruf)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabelIsiNilaiHuruf, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelIdentitasMataKuliahLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButtonClear)))))
                .addContainerGap())
        );
        jPanelIdentitasMataKuliahLayout.setVerticalGroup(
            jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelIdentitasMataKuliahLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBoxPilihMatkul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelMatkul))
                .addGap(18, 18, 18)
                .addGroup(jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelIsiKodeSks)
                    .addComponent(jLabelKodeDanSks))
                .addGap(18, 18, 18)
                .addGroup(jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelDosen)
                    .addComponent(jComboBoxLecturer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelIdentitasMataKuliahLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelNilai)
                            .addComponent(jLabelNilaiHuruf)
                            .addComponent(jLabelIsiNilaiHuruf)))
                    .addGroup(jPanelIdentitasMataKuliahLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jTextFieldSikap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelSemester)
                    .addComponent(jComboBoxIsiSemester, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 45, Short.MAX_VALUE)
                .addGroup(jPanelIdentitasMataKuliahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonSave)
                    .addComponent(jButtonUpdate)
                    .addComponent(jButtonDelete)
                    .addComponent(jButtonClear))
                .addGap(11, 11, 11))
        );

        jTableData.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mahasiswa", "Matakuliah", "Dosen", "Semester", "Nilai", "Grade"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jTableData.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableDataMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableData);

        jLabelCari.setText("Cari");

        jTextFieldCariIsi.addActionListener(this::jTextFieldCariIsiActionPerformed);
        jTextFieldCariIsi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextFieldCariIsiKeyReleased(evt);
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
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabelJudul))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addGap(44, 44, 44)
                            .addComponent(jPanelIdentitasMahasiswa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanelIdentitasMataKuliah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addGap(43, 43, 43)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jLabelCari, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jTextFieldCariIsi, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 789, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jButtonPrevious)
                                    .addGap(273, 273, 273)
                                    .addComponent(jLabelPage))))))
                .addContainerGap(58, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jButtonNext)
                        .addGap(58, 58, 58))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jButtonDashboard)
                        .addGap(28, 28, 28))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabelJudul)
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanelIdentitasMahasiswa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanelIdentitasMataKuliah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelCari)
                    .addComponent(jTextFieldCariIsi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonPrevious)
                    .addComponent(jLabelPage)
                    .addComponent(jButtonNext))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButtonDashboard)
                .addGap(24, 24, 24))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBoxDaftarMhsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxDaftarMhsActionPerformed

        selectedStudent = (Student) jComboBoxDaftarMhs.getSelectedItem();
        
        if(selectedStudent != null){
            jLabelIsiNimDanProdi.setText(selectedStudent.getNim()+ " - " + selectedStudent.getStudyProgram());
        }
        else{
            jLabelIsiNimDanProdi.setText("-");
        }
    }//GEN-LAST:event_jComboBoxDaftarMhsActionPerformed

    private void jComboBoxPilihMatkulActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxPilihMatkulActionPerformed
        
        selectedCourse = (Course) jComboBoxPilihMatkul.getSelectedItem();
        
        if(selectedCourse != null){
            jLabelIsiKodeSks.setText(selectedCourse.getCode() + " - " + selectedCourse.getSks() + " SKS");
        }
        else{
            jLabelIsiKodeSks.setText("-");
        }
    }//GEN-LAST:event_jComboBoxPilihMatkulActionPerformed

    private void jTextFieldSikapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldSikapActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldSikapActionPerformed

    private void jComboBoxIsiSemesterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxIsiSemesterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxIsiSemesterActionPerformed

    private void jComboBoxLecturerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxLecturerActionPerformed
        selectedLecturer = (Lecturer) jComboBoxLecturer.getSelectedItem();
    }//GEN-LAST:event_jComboBoxLecturerActionPerformed

    private void jTextFieldSikapKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextFieldSikapKeyReleased
        calculateGrade();
    }//GEN-LAST:event_jTextFieldSikapKeyReleased

    private void jButtonSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSaveActionPerformed
        if (!validateInput()) {
            return;

        }

        KRS krs = getKRSFromForm();

        boolean success = krsController.save(krs);

        if (success) {

            JOptionPane.showMessageDialog(this,"Data berhasil disimpan.");

            loadTable();

            clearForm();

        } else {

            JOptionPane.showMessageDialog(this,"Data gagal disimpan.");
        }
    }//GEN-LAST:event_jButtonSaveActionPerformed

    private void jTableDataMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableDataMouseClicked
        int selectedRow = jTableData.getSelectedRow();

        if (selectedRow == -1) {
            return;
        }

       int actualIndex = (currentPage - 1) * pageSize + selectedRow;

       if (actualIndex >= krsList.size()) {
            return;
        }

        KRS krs = krsList.get(actualIndex);

        selectedKrsID =
                krs.getKrsID();
        
        selectStudent(krs.getNim());

        selectCourse(krs.getCode());

        selectLecturer(krs.getNidn());

        jComboBoxIsiSemester.setSelectedItem(String.valueOf(krs.getSemester()));

        if (krs.getScore() != null) {

            jTextFieldSikap.setText(krs.getScore().toString());
        } else {

            jTextFieldSikap.setText("");
        }
        
        jLabelIsiNilaiHuruf.setText(krs.getGrade());
    }//GEN-LAST:event_jTableDataMouseClicked

    private void jButtonUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonUpdateActionPerformed
        if (selectedKrsID == -1) {

            JOptionPane.showMessageDialog(this,"Silakan pilih data yang akan diupdate.");

            return;
        }

        if (!validateInput()) {

            return;
        }

        KRS krs = getKRSFromForm();

        krs.setKrsID(selectedKrsID);

        boolean success =
                krsController.update(krs);

        if (success) {

            JOptionPane.showMessageDialog(this,"Data berhasil diupdate.");

            loadTable();

            clearForm();

        } else {

            JOptionPane.showMessageDialog(this,"Data gagal diupdate.");
        }
    }//GEN-LAST:event_jButtonUpdateActionPerformed

    private void jButtonDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDeleteActionPerformed
        if (selectedKrsID == -1) {

            JOptionPane.showMessageDialog(this, "Silakan pilih data yang akan dihapus.");

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus data ini?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {

            boolean success = krsController.delete(selectedKrsID);

            if (success) {

                JOptionPane.showMessageDialog(this,"Data berhasil dihapus.");

                loadTable();

                clearForm();
            } else {

                JOptionPane.showMessageDialog(this,"Data gagal dihapus."
                );
            }
        }
    }//GEN-LAST:event_jButtonDeleteActionPerformed

    private void jTextFieldCariIsiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldCariIsiActionPerformed

    }//GEN-LAST:event_jTextFieldCariIsiActionPerformed

    private void jButtonClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonClearActionPerformed
        clearForm();
    }//GEN-LAST:event_jButtonClearActionPerformed

    private void jTextFieldCariIsiKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextFieldCariIsiKeyReleased
        String keyword = jTextFieldCariIsi.getText();

        krsList = krsController.search(keyword);

        currentPage = 1;

        refreshTable();
    }//GEN-LAST:event_jTextFieldCariIsiKeyReleased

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
    private javax.swing.JComboBox<Student> jComboBoxDaftarMhs;
    private javax.swing.JComboBox<String> jComboBoxIsiSemester;
    private javax.swing.JComboBox<Lecturer> jComboBoxLecturer;
    private javax.swing.JComboBox<Course> jComboBoxPilihMatkul;
    private javax.swing.JLabel jLabelCari;
    private javax.swing.JLabel jLabelDosen;
    private javax.swing.JLabel jLabelIsiKodeSks;
    private javax.swing.JLabel jLabelIsiNilaiHuruf;
    private javax.swing.JLabel jLabelIsiNimDanProdi;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JLabel jLabelKodeDanSks;
    private javax.swing.JLabel jLabelMatkul;
    private javax.swing.JLabel jLabelNamaMhs;
    private javax.swing.JLabel jLabelNilai;
    private javax.swing.JLabel jLabelNilaiHuruf;
    private javax.swing.JLabel jLabelNimDanProdi;
    private javax.swing.JLabel jLabelPage;
    private javax.swing.JLabel jLabelSemester;
    private javax.swing.JPanel jPanelIdentitasMahasiswa;
    private javax.swing.JPanel jPanelIdentitasMataKuliah;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableData;
    private javax.swing.JTextField jTextFieldCariIsi;
    private javax.swing.JTextField jTextFieldSikap;
    // End of variables declaration//GEN-END:variables
}
