import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class BiodataMahasiswa extends JFrame {

    private JTextField txtNim, txtNama, txtProdi;
    private JTextArea txtOutput;
    private JButton btnTampilkan, btnReset;

    public BiodataMahasiswa() {
        setTitle("Aplikasi Biodata Mahasiswa");
        setSize(650, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ============ PANEL INPUT ============
        JPanel panelInput = new JPanel();
        panelInput.setBorder(new TitledBorder("Input Data"));
        panelInput.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Label & Field NIM
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.2;
        panelInput.add(new JLabel("NIM"), gbc);
        txtNim = new JTextField();
        gbc.gridx = 1; gbc.weightx = 0.8;
        panelInput.add(txtNim, gbc);

        // Label & Field Nama
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.2;
        panelInput.add(new JLabel("Nama"), gbc);
        txtNama = new JTextField();
        gbc.gridx = 1; gbc.weightx = 0.8;
        panelInput.add(txtNama, gbc);

        // Label & Field Program Studi
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.2;
        panelInput.add(new JLabel("Program Studi"), gbc);
        txtProdi = new JTextField();
        gbc.gridx = 1; gbc.weightx = 0.8;
        panelInput.add(txtProdi, gbc);

        // ============ PANEL TOMBOL ============
        JPanel panelTombol = new JPanel();
        panelTombol.setLayout(new FlowLayout(FlowLayout.CENTER));
        btnTampilkan = new JButton("Tampilkan");
        btnReset = new JButton("Reset");
        panelTombol.add(btnTampilkan);
        panelTombol.add(btnReset);

        // Gabungkan input + tombol di panel atas
        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.add(panelInput, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        // ============ PANEL OUTPUT ============
        JPanel panelOutput = new JPanel(new BorderLayout());
        panelOutput.setBorder(new TitledBorder("Output"));
        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(txtOutput);
        panelOutput.add(scrollPane, BorderLayout.CENTER);

        // Tambahkan ke frame
        add(panelAtas, BorderLayout.NORTH);
        add(panelOutput, BorderLayout.CENTER);

        // ============ AKSI TOMBOL ============
        btnTampilkan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tampilkanData();
            }
        });

        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetForm();
            }
        });
    }

    private void tampilkanData() {
        String nim = txtNim.getText().trim();
        String nama = txtNama.getText().trim();
        String prodi = txtProdi.getText().trim();

        StringBuilder sb = new StringBuilder();
        sb.append("========== BIODATA MAHASISWA ==========\n\n");
        sb.append(String.format("%-15s: %s\n", "NIM", nim));
        sb.append(String.format("%-15s: %s\n", "Nama", nama));
        sb.append(String.format("%-15s: %s\n", "Program Studi", prodi));

        txtOutput.setText(sb.toString());
    }

    private void resetForm() {
        txtNim.setText("");
        txtNama.setText("");
        txtProdi.setText("");
        txtOutput.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BiodataMahasiswa frame = new BiodataMahasiswa();
            frame.setVisible(true);
        });
    }
}
