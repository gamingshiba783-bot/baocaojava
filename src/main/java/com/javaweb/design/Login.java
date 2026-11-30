package com.javaweb.design;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Login extends JFrame {
    private final String URL = "jdbc:mysql://localhost:3306/Librarys";
    private final String USER = "root";
    private final String PASS = "123456";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    private JTextField txtLoginPhone;
    private JPasswordField txtLoginPassword;

    public Login() {
        setTitle("Library Management - Login");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        add(createLoginPanel());
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2));

        JPanel left = new JPanel(new GridBagLayout());
        left.setBackground(new Color(52, 152, 247));
        JLabel welcome = new JLabel("WELCOME");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 38));
        welcome.setForeground(Color.WHITE);
        left.add(welcome);

        JPanel right = new JPanel(new GridBagLayout());
        right.setBackground(Color.WHITE);

        JPanel form = new JPanel();
        form.setBackground(Color.WHITE);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("ĐĂNG NHẬP");
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(new Color(52, 152, 247));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        txtLoginPhone = new JTextField();
        txtLoginPassword = new JPasswordField();
        styleField(txtLoginPhone);
        styleField(txtLoginPassword);

        JButton btnLogin = createButton("ĐĂNG NHẬP");

        JLabel lblPhone = new JLabel("Số điện thoại");
        lblPhone.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel lblPass = new JLabel("Mật khẩu");
        lblPass.setAlignmentX(Component.LEFT_ALIGNMENT);

        form.add(title);
        form.add(Box.createVerticalStrut(40));
        form.add(lblPhone);
        form.add(Box.createVerticalStrut(5));
        form.add(txtLoginPhone);
        form.add(Box.createVerticalStrut(20));
        form.add(lblPass);
        form.add(Box.createVerticalStrut(5));
        form.add(txtLoginPassword);
        form.add(Box.createVerticalStrut(30));
        form.add(btnLogin);
        right.add(form);

        btnLogin.addActionListener(e -> login());
        SwingUtilities.invokeLater(() -> getRootPane().setDefaultButton(btnLogin));

        panel.add(left);
        panel.add(right);
        return panel;
    }

    private void login() {
        String phone = txtLoginPhone.getText().trim();
        String password = new String(txtLoginPassword.getPassword());
        if (phone.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập số điện thoại và mật khẩu!");
            return;
        }

        String sql = "SELECT e.FullName, e.Status, r.RoleName "
                + "FROM employee e "
                + "LEFT JOIN role r ON e.RoleID = r.id "
                + "WHERE e.Phone = ? AND e.Password = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, phone);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    JOptionPane.showMessageDialog(this,
                            "Sai số điện thoại hoặc mật khẩu!");
                    return;
                }
                if (rs.getInt("Status") != 1) {
                    JOptionPane.showMessageDialog(this,
                            "Tài khoản đã nghỉ việc / bị khóa!");
                    return;
                }
                String role = rs.getString("RoleName");
                if (role == null) {
                    JOptionPane.showMessageDialog(this,
                            "Nhân viên chưa có vai trò hợp lệ trong bảng role!");
                    return;
                }
                if (!"ADMIN".equalsIgnoreCase(role)) {
                    JOptionPane.showMessageDialog(this,
                            "Chỉ tài khoản ADMIN mới được đăng nhập!");
                    return;
                }

                String fullName = rs.getString("FullName");
                Design design = Design.getInstance();
                if (design == null) {
                    design = new Design();
                }
                design.setNguoiDung(fullName);
                design.setVisible(true);
                dispose();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Lỗi kết nối: " + ex.getMessage());
        }
    }

    // ================= SUPPORT FUNCTIONS =================

    private void styleField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        field.setMaximumSize(new Dimension(350, 38));
        field.setPreferredSize(new Dimension(350, 38));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(52, 152, 247));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(true);
        button.setMaximumSize(new Dimension(350, 45));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}