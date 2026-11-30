package com.javaweb.design;/*
 * Click nbfs\://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs\://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

import com.javaweb.enums.GenderReader;
import com.javaweb.enums.LoanDetail;
import com.javaweb.enums.Loanstatus;
import com.javaweb.enums.ReaderStatus;
import com.javaweb.model.*;
import com.javaweb.service.*;

import javax.persistence.JoinColumn;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.toedter.calendar.JDateChooser;
/**
 *
 * @author ADMIN
 */
public class Design extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Design.class.getName());

    /**
     * Creates new form design
     */

    private static Design instance;
    private final JPanel jPanelStaff = new JPanel();
    private final JTable tblStaff = new JTable();
    private final JTable tblRole = new JTable();
    private final JScrollPane scrStaff = new JScrollPane(tblStaff);
    private final JScrollPane scrRole = new JScrollPane(tblRole);
    public void setNguoiDung(String ten) {
        jLabel19.setText(ten);
    }
    public static Design getInstance() {
        return instance;
    }
    public Design() {
        instance = this;
        initComponents();
        khoiTaoThanhPhanNhanVien();
        setTitle("Hệ thống quản lý thư viện");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1100, 700));
        lamDepGiaoDien();
        canChinhCacTrang();
        taoGiaoDienChinh();
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
    }
    private void khoiTaoThanhPhanNhanVien() {
        jPanel23 = new JPanel();
        jPanel26 = new JPanel();
        jLabel74 = new JLabel("Quản lý nhân viên");
        jLabel76 = new JLabel("Quản lý tài khoản nhân viên và vai trò (phân quyền).");
        jLabel79 = new JLabel("Tài khoản nhân viên");
        jLabel81 = new JLabel("Tên nhân viên:");
        jLabel82 = new JLabel("Ngày sinh:");
        jLabel83 = new JLabel("Giới tính:");
        jLabel84 = new JLabel("Địa chỉ:");
        jLabel85 = new JLabel("Mật khẩu:");
        jLabel86 = new JLabel("Ngày làm:");
        jLabel87 = new JLabel("Vai trò:");
        jLabel88 = new JLabel("SĐT:");
        jLabel89 = new JLabel("Email:");
        jLabel90 = new JLabel("Trạng thái:");

        jTextPane33 = new JTextPane();   jScrollPane47 = new JScrollPane(jTextPane33); // tên
        jTextPane26 = new JTextPane();   jScrollPane37 = new JScrollPane(jTextPane26); // địa chỉ
        jTextPane34 = new JTextPane();   jScrollPane48 = new JScrollPane(jTextPane34); // mật khẩu
        jTextPane35 = new JTextPane();   jScrollPane49 = new JScrollPane(jTextPane35); // SĐT
        jTextPane36 = new JTextPane();   jScrollPane50 = new JScrollPane(jTextPane36); // email
        jTextPane31 = new JTextPane();   jScrollPane45 = new JScrollPane(jTextPane31); // ô tìm kiếm

        jComboBox12 = new JComboBox<>();   // trạng thái
        jComboBox13 = new JComboBox<>();   // giới tính
        jComboBox14 = new JComboBox<>();   // vai trò
        jDateChooser7 = new JDateChooser(); // ngày làm
        jDateChooser8 = new JDateChooser(); // ngày sinh

        jTable10 = new JTable();
        jScrollPane24 = new JScrollPane(jTable10);

        jButton33 = new JButton("Xóa nhân viên");
        jButton39 = new JButton("Sửa nhân viên");
        jButton41 = new JButton("Thêm mới");
        jButton45 = new JButton("Tìm kiếm");
        jButton33.addActionListener(this::jButton33ActionPerformed);
        jButton39.addActionListener(this::jButton39ActionPerformed);
        jButton41.addActionListener(this::jButton41ActionPerformed);
        jButton45.addActionListener(this::jButton45ActionPerformed);

        // thanh tìm kiếm jPanel26
        jPanel26.setLayout(new BorderLayout(10, 0));
        jPanel26.setBackground(new Color(239, 246, 255));
        jPanel26.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        jLabel79.setFont(new Font("Segoe UI", Font.BOLD, 17));
        jScrollPane45.setPreferredSize(new Dimension(200, 34));
        styleButton(jButton45, new Color(37, 99, 235), Color.WHITE);
        JPanel right = new JPanel(new BorderLayout(8, 0));
        right.setOpaque(false);
        right.add(jScrollPane45, BorderLayout.CENTER);
        right.add(jButton45, BorderLayout.EAST);
        jPanel26.add(jLabel79, BorderLayout.WEST);
        jPanel26.add(right, BorderLayout.EAST);
    }
    private void lamDepGiaoDien() {

        Color nen = new Color(245, 247, 251);
        Color trang = Color.WHITE;
        Color xanh = new Color(37, 99, 235);
        Color xanhDam = new Color(30, 58, 95);
        Color chu = new Color(31, 41, 55);
        Color chuPhu = new Color(107, 114, 128);
        Font tieuDe = new Font("Segoe UI", Font.BOLD, 26);
        Font noiDung = new Font("Segoe UI", Font.PLAIN, 14);
        Font chuDam = new Font("Segoe UI", Font.BOLD, 14);
        getContentPane().setBackground(nen);
        jTabbedPane7.setBackground(trang);
        jTabbedPane7.setFont(chuDam);
        jTabbedPane7.setForeground(chu);

        // Tiêu đề
        jLabel1.setFont(tieuDe);
        jLabel20.setFont(tieuDe);
        jLabel2.setForeground(chuPhu);
        jLabel21.setForeground(chuPhu);
        JPanel[] cards = {
                jPanel10, jPanel11, jPanel12,
                jPanel13, jPanel14
        };

        Color[] cardColors = {
                new Color(219, 234, 254),
                new Color(220, 252, 231),
                new Color(237, 233, 254),
                new Color(254, 243, 199),
                new Color(254, 226, 226)
        };

        for (int i = 0; i < cards.length; i++) {
            cards[i].setBackground(cardColors[i]);
            cards[i].setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(
                                    new Color(229, 231, 235)
                            ),
                            BorderFactory.createEmptyBorder(10, 10, 10, 10)
                    )
            );
        }
        JLabel[] numbers = {
                jLabel3, jLabel6, jLabel9,
                jLabel12, jLabel15
        };
        for (JLabel label : numbers) {
            label.setFont(new Font("Segoe UI", Font.BOLD, 32));
            label.setForeground(xanhDam);
        }
        styleButton(jButton3, xanh, trang);
        styleButton(jButton6, new Color(22, 163, 74), trang);
        styleButton(jButton4, new Color(245, 158, 11), trang);
        styleButton(jButton5, new Color(220, 38, 38), trang);
        styleButton(jButton2, xanhDam, trang);
        styleButton(jButton1, xanh, trang);
        JTable[] tables = {
                jTable1, jTable2, jTable3, jTable4,
                jTable6, jTable7, jTable8, jTable9
        };
        for (JTable table : tables) {
            table.setFont(noiDung);
            table.setRowHeight(32);
            table.setForeground(chu);
            table.setBackground(trang);
            table.setSelectionBackground(new Color(219, 234, 254));
            table.setSelectionForeground(chu);
            table.setShowGrid(true);
            table.setGridColor(new Color(229, 231, 235));

            table.getTableHeader().setFont(chuDam);
            table.getTableHeader().setBackground(
                    new Color(239, 246, 255)
            );
            table.getTableHeader().setForeground(xanhDam);
            table.getTableHeader().setPreferredSize(
                    new java.awt.Dimension(0, 38)
            );
            table.setFillsViewportHeight(true);
        }
        JTextPane[] inputs = {
                jTextPane1, jTextPane2, jTextPane3,
                jTextPane4, jTextPane5, jTextPane7,
                jTextPane8, jTextPane9, jTextPane10,
                jTextPane11, jTextPane13, jTextPane17,
                jTextPane18, jTextPane19, jTextPane20,
                jTextPane21, jTextPane22, jTextPane23,
                jTextPane24
        };
        for (JTextPane input : inputs) {
            input.setFont(noiDung);
            input.setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(
                                    new Color(209, 213, 219)
                            ),
                            BorderFactory.createEmptyBorder(6, 8, 6, 8)
                    )
            );
        }
        JComboBox<?>[] combos = {
                jComboBox1, jComboBox2, jComboBox3,
                jComboBox4, jComboBox5, jComboBox6,
                jComboBox7, jComboBox8, jComboBox9,
                jComboBox10
        };
        for (JComboBox<?> combo : combos) {
            combo.setFont(noiDung);
            combo.setBackground(trang);
            combo.setPreferredSize(
                    new java.awt.Dimension(180, 32)
            );
        }
        jPanel2.setBackground(nen);
        jPanel3.setBackground(nen);
        jPanel4.setBackground(nen);
        jPanel5.setBackground(nen);
        jPanel6.setBackground(nen);
        jPanel22.setBackground(nen);

        jPanel7.setBackground(trang);
        jPanel8.setBackground(trang);
        jPanel9.setBackground(trang);
    }

    private void styleButton(
            JButton button, Color background, Color foreground) {

        button.setBackground(background);
        button.setForeground(foreground);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(
                BorderFactory.createEmptyBorder(9, 16, 9, 16)
        );
        button.setCursor(
                new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );
        button.setOpaque(true);
    }
    private void canChinhCacTrang() {
        taoLaiTrangSach();
        taoLaiTrangDocGia();
        taoLaiTrangMuonTra();
        taoLaiTrangTinhTrangSach();
        taoLaiTrangDanhMuc();
        taoTrangNhanVien();
    }

    private GridBagConstraints gbc(int x, int y, int width, double weight) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = x;
        c.gridy = y;
        c.gridwidth = width;
        c.weightx = weight;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(7, 9, 7, 9);
        return c;
    }

    private JPanel taoFormGrid() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setOpaque(false);
        return p;
    }

    private void themTruong(JPanel form, int row, int col,
                            JLabel label, JComponent input) {
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(new Color(51, 65, 85));
        label.setPreferredSize(new Dimension(112, 30));
        label.setHorizontalAlignment(SwingConstants.RIGHT);

        input.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        input.setPreferredSize(new Dimension(230, 34));
        input.setMinimumSize(new Dimension(120, 34));

        form.add(label, gbc(col * 2, row, 1, 0));
        GridBagConstraints c = gbc(col * 2 + 1, row, 1, 1);
        c.fill = GridBagConstraints.HORIZONTAL;
        form.add(input, c);
    }

    private JPanel taoThanhNut(JButton them, JButton sua, JButton xoa) {
        JPanel bar = new JPanel(new GridLayout(1, 3, 14, 0));
        bar.setOpaque(false);
        bar.setBorder(BorderFactory.createEmptyBorder(10, 8, 10, 8));

        JButton[] buttons = {them, sua, xoa};
        Color[] colors = {
                new Color(22, 163, 74),
                new Color(245, 158, 11),
                new Color(220, 38, 38)
        };

        for (int i = 0; i < buttons.length; i++) {
            JButton b = buttons[i];
            styleButton(b, colors[i], Color.WHITE);
            b.setPreferredSize(new Dimension(150, 40));
            b.setMinimumSize(new Dimension(100, 38));
            b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
            bar.add(b);
        }
        return bar;
    }

    private JPanel taoTieuDeTrang(JLabel title, JLabel subtitle) {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        title.setForeground(new Color(15, 23, 42));
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(100, 116, 139));
        p.add(title);
        p.add(Box.createVerticalStrut(5));
        p.add(subtitle);
        return p;
    }

    private void dinhDangBang(JTable table, JScrollPane scroll) {
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(32);
        table.setFillsViewportHeight(true);
        table.setSelectionBackground(new Color(219, 234, 254));
        table.setSelectionForeground(new Color(30, 41, 59));
        table.setGridColor(new Color(226, 232, 240));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(226, 232, 240));
        table.getTableHeader().setForeground(new Color(30, 58, 95));
        table.getTableHeader().setPreferredSize(new Dimension(0, 36));
        scroll.setBorder(BorderFactory.createLineBorder(new Color(203, 213, 225)));
    }

    private void taoLaiTrangSach() {
        jPanel3.removeAll();
        jPanel3.setLayout(new BorderLayout(0, 12));
        jPanel3.setBackground(new Color(245, 247, 251));
        jPanel3.setBorder(BorderFactory.createEmptyBorder(20, 22, 18, 22));

        JPanel north = new JPanel();
        north.setOpaque(false);
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(taoTieuDeTrang(jLabel20, jLabel21));
        north.add(Box.createVerticalStrut(14));

        JPanel form = taoFormGrid();
        themTruong(form, 0, 0, jLabel38, jScrollPane18);
        themTruong(form, 0, 1, jLabel40, jComboBox3);
        themTruong(form, 1, 0, jLabel41, jComboBox2);
        themTruong(form, 1, 1, jLabel37, jComboBox4);
        themTruong(form, 2, 0, jLabel39, jScrollPane19);
        north.add(form);
        north.add(Box.createVerticalStrut(8));
        north.add(jPanel7);

        dinhDangBang(jTable2, jScrollPane3);

        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setOpaque(false);
        center.add(jScrollPane3, BorderLayout.CENTER);
        center.add(taoThanhNut(jButton6, jButton4, jButton5), BorderLayout.SOUTH);

        jPanel3.add(north, BorderLayout.NORTH);
        jPanel3.add(center, BorderLayout.CENTER);
        jPanel3.revalidate();
        jPanel3.repaint();
    }

    private void taoLaiTrangDocGia() {
        jPanel4.removeAll();
        jPanel4.setLayout(new BorderLayout(0, 12));
        jPanel4.setBackground(new Color(245, 247, 251));
        jPanel4.setBorder(BorderFactory.createEmptyBorder(20, 22, 18, 22));

        JPanel north = new JPanel();
        north.setOpaque(false);
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(taoTieuDeTrang(jLabel23, jLabel24));
        north.add(Box.createVerticalStrut(12));

        JPanel form = taoFormGrid();
        themTruong(form, 0, 0, jLabel45, jScrollPane22);
        themTruong(form, 0, 1, jLabel43, jDateChooser1);
        themTruong(form, 0, 2, jLabel44, jDateChooser2);
        themTruong(form, 1, 0, jLabel46, jComboBox10);
        themTruong(form, 1, 1, jLabel42, jScrollPane23);
        themTruong(form, 1, 2, jLabel48, jDateChooser3);
        themTruong(form, 2, 0, jLabel47, jComboBox1);
        themTruong(form, 2, 2, jLabel49, jScrollPane20);

        north.add(form);
        north.add(Box.createVerticalStrut(8));
        north.add(jPanel8);

        dinhDangBang(jTable3, jScrollPane5);

        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setOpaque(false);
        center.add(jScrollPane5, BorderLayout.CENTER);
        center.add(taoThanhNut(jButton8, jButton10, jButton7), BorderLayout.SOUTH);

        jPanel4.add(north, BorderLayout.NORTH);
        jPanel4.add(center, BorderLayout.CENTER);
        jPanel4.revalidate();
        jPanel4.repaint();
    }
    private void taoLaiTrangTinhTrangSach() {
        jPanel22.removeAll();
        jPanel22.setLayout(new BorderLayout(0, 12));
        jPanel22.setBackground(new Color(245, 247, 251));
        jPanel22.setBorder(BorderFactory.createEmptyBorder(20, 22, 18, 22));

        JPanel north = new JPanel();
        north.setOpaque(false);
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(taoTieuDeTrang(jLabel56, jLabel57));
        north.add(Box.createVerticalStrut(12));

        JPanel form = taoFormGrid();
        themTruong(form, 0, 0, jLabel58, jComboBox7);              // Mã phiếu mượn
        themTruong(form, 0, 1, jLabel60, jDateChooser6);           // Ngày trả thực tế
        themTruong(form, 1, 0, jLabel59, jComboBox9);              // Sách
        themTruong(form, 1, 1, jLabel61, jComboBox8);              // Tình trạng trả
        themTruong(form, 2, 0, new JLabel("Nhân viên:"), cboDetailStaff);
        themTruong(form, 2, 1, jLabel62, jScrollPane25);
        north.add(form);
        north.add(Box.createVerticalStrut(8));
        north.add(jPanel25);

        dinhDangBang(jTable9, jScrollPane27);

        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setOpaque(false);
        center.add(jScrollPane27, BorderLayout.CENTER);
        center.add(taoThanhNut(jButton37, jButton36, jButton35), BorderLayout.SOUTH);

        jPanel22.add(north, BorderLayout.NORTH);
        jPanel22.add(center, BorderLayout.CENTER);
        jPanel22.revalidate();
        jPanel22.repaint();
    }
    private void taoLaiTrangMuonTra() {
        jPanel5.removeAll();
        jPanel5.setLayout(new BorderLayout(0, 12));
        jPanel5.setBackground(new Color(245, 247, 251));
        jPanel5.setBorder(BorderFactory.createEmptyBorder(20, 22, 18, 22));

        JPanel north = new JPanel();
        north.setOpaque(false);
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(taoTieuDeTrang(jLabel26, jLabel27));
        north.add(Box.createVerticalStrut(12));

        JPanel form = taoFormGrid();
        themTruong(form, 0, 0, jLabel54, jComboBox6);
        themTruong(form, 0, 1, jLabel55, jDateChooser4);
        themTruong(form, 1, 0, jLabel51, jDateChooser5);
        themTruong(form, 1, 1, jLabel53, jComboBox5);
        themTruong(form, 2, 0, new JLabel("Nhân viên:"), cboLoanStaff);

        north.add(form);
        north.add(Box.createVerticalStrut(8));
        north.add(jPanel9);

        dinhDangBang(jTable4, jScrollPane6);

        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setOpaque(false);
        center.add(jScrollPane6, BorderLayout.CENTER);
        center.add(taoThanhNut(jButton13, jButton12, jButton11), BorderLayout.SOUTH);

        jPanel5.add(north, BorderLayout.NORTH);
        jPanel5.add(center, BorderLayout.CENTER);
        jPanel5.revalidate();
        jPanel5.repaint();
    }
    private JPanel taoThanhTimKiem(String tieuDe, JTextField o, JButton nut) {
        JPanel p = new JPanel(new BorderLayout(10, 0));
        p.setBackground(new Color(239, 246, 255));
        p.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));

        JLabel l = new JLabel(tieuDe);
        l.setFont(new Font("Segoe UI", Font.BOLD, 17));

        o.setPreferredSize(new Dimension(220, 34));
        styleButton(nut, new Color(37, 99, 235), Color.WHITE);
        JPanel right = new JPanel(new BorderLayout(8, 0));
        right.setOpaque(false);
        right.add(o, BorderLayout.CENTER);
        right.add(nut, BorderLayout.EAST);

        p.add(l, BorderLayout.WEST);
        p.add(right, BorderLayout.EAST);
        return p;
    }

    private void taoTrangNhanVien() {
        jPanel23.removeAll();
        jPanel23.setLayout(new BorderLayout(0, 12));
        jPanel23.setBackground(new Color(245, 247, 251));
        jPanel23.setBorder(BorderFactory.createEmptyBorder(20, 22, 18, 22));

        // Sửa chính tả label "Đỉa chỉ"
        jLabel84.setText("Địa chỉ:");
        jLabel74.setText("Quản lý nhân viên");
        jLabel76.setText("Quản lý tài khoản nhân viên và vai trò (phân quyền).");

        // Combo
        jComboBox13.setModel(new DefaultComboBoxModel<>(new String[]{"Nam", "Nữ"}));
        jComboBox12.setModel(new DefaultComboBoxModel<>(new String[]{"Đang làm", "Đã nghỉ"}));
        jComboBox13.setSelectedIndex(-1);
        jComboBox12.setSelectedIndex(-1);
        // jComboBox14 (Vai trò): nạp từ service Vai trò sau

        jDateChooser7.setDateFormatString("dd/MM/yyyy");
        jDateChooser8.setDateFormatString("dd/MM/yyyy");

        // Form 2 cột
        JPanel form = taoFormGrid();
        themTruong(form, 0, 0, jLabel81, jScrollPane47);    // Tên nhân viên
        themTruong(form, 0, 1, jLabel82, jDateChooser8);    // Ngày sinh
        themTruong(form, 1, 0, jLabel83, jComboBox13);      // Giới tính
        themTruong(form, 1, 1, jLabel84, jScrollPane37);    // Địa chỉ
        themTruong(form, 2, 0, jLabel88, jScrollPane49);    // Phone
        themTruong(form, 2, 1, jLabel89, jScrollPane50);    // Email
        themTruong(form, 3, 0, jLabel85, jScrollPane48);    // Password
        themTruong(form, 3, 1, jLabel87, jComboBox14);      // Vai trò
        themTruong(form, 4, 0, jLabel86, jDateChooser7);    // Ngày làm
        themTruong(form, 4, 1, jLabel90, jComboBox12);      // Trạng thái

        JPanel north = new JPanel();
        north.setOpaque(false);
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(form);
        north.add(Box.createVerticalStrut(8));
        north.add(jPanel26);

        tableStaff();
        dinhDangBang(jTable10, jScrollPane24);
        jScrollPane24.setPreferredSize(new Dimension(500, 260));

        JPanel section = new JPanel(new BorderLayout(0, 10));
        section.setBackground(Color.WHITE);
        section.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        section.add(north, BorderLayout.NORTH);
        section.add(jScrollPane24, BorderLayout.CENTER);
        section.add(taoThanhNut(jButton41, jButton39, jButton33), BorderLayout.SOUTH);

        jPanel23.add(taoTieuDeTrang(jLabel74, jLabel76), BorderLayout.NORTH);
        jPanel23.add(section, BorderLayout.CENTER);
        jPanel23.revalidate();
        jPanel23.repaint();
    }
    private JPanel taoKhuVucDanhMuc(String title, JPanel searchHeader,
                                    JScrollPane tableScroll, JTable table,
                                    JLabel[] labels, JComponent[] fields,
                                    JButton add, JButton edit, JButton delete) {
        JPanel section = new JPanel(new BorderLayout(14, 8));
        section.setBackground(Color.WHITE);
        section.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)));

        searchHeader.setPreferredSize(new Dimension(0, 58));
        searchHeader.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));
        section.add(searchHeader, BorderLayout.NORTH);

        dinhDangBang(table, tableScroll);
        tableScroll.setPreferredSize(new Dimension(500, 145));

        JPanel form = taoFormGrid();
        for (int i = 0; i < labels.length; i++) {
            themTruong(form, i, 0, labels[i], fields[i]);
        }
        JPanel formArea = new JPanel(new BorderLayout(0, 8));
        formArea.setOpaque(false);
        formArea.add(form, BorderLayout.CENTER);
        formArea.add(taoThanhNut(add, edit, delete), BorderLayout.SOUTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                tableScroll, formArea);
        split.setResizeWeight(0.62);
        split.setDividerSize(6);
        split.setBorder(null);
        section.add(split, BorderLayout.CENTER);
        return section;
    }

    private void taoLaiTrangDanhMuc() {
        jPanel6.removeAll();
        jPanel6.setLayout(new BorderLayout(0, 12));
        jPanel6.setBackground(new Color(245, 247, 251));
        jPanel6.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.add(taoTieuDeTrang(jLabel32, jLabel33));

        JPanel authors = taoKhuVucDanhMuc(
                "Tác giả", jPanel19, jScrollPane15, jTable7,
                new JLabel[]{jLabel63, jLabel64, jLabel65},
                new JComponent[]{jScrollPane28, jScrollPane29, jScrollPane30},
                jButton23, jButton22, jButton21);

        JPanel categories = taoKhuVucDanhMuc(
                "Thể loại", jPanel20, jScrollPane12, jTable6,
                new JLabel[]{jLabel66},
                new JComponent[]{jScrollPane31},
                jButton27, jButton25, jButton24);

        JPanel publishers = taoKhuVucDanhMuc(
                "Nhà xuất bản", jPanel21, jScrollPane16, jTable8,
                new JLabel[]{jLabel68, jLabel69, jLabel67, jLabel70},
                new JComponent[]{jScrollPane33, jScrollPane35, jScrollPane34, jScrollPane32},
                jButton29, jButton32, jButton31);

        JPanel stack = new JPanel();
        stack.setOpaque(false);
        stack.setLayout(new BoxLayout(stack, BoxLayout.Y_AXIS));
        stack.add(authors);
        stack.add(Box.createVerticalStrut(12));
        stack.add(categories);
        stack.add(Box.createVerticalStrut(12));
        stack.add(publishers);

        JScrollPane scroll = new JScrollPane(stack,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getVerticalScrollBar().setUnitIncrement(18);

        jPanel6.add(heading, BorderLayout.NORTH);
        jPanel6.add(scroll, BorderLayout.CENTER);
        jPanel6.revalidate();
        jPanel6.repaint();
    }


    private void taoGiaoDienChinh() {
        String[] tenTrang = {"Tổng quan", "Sách", "Độc giả", "Mượn trả", "Danh mục",
                "Tình trạng sách", "Nhân viên"};
        String[] maTrang = {"overview", "books", "readers", "loans", "categories",
                "book-status", "staff"};
        String[] bieuTuong = {"", "▣", "♙", "⇄", "▤", "●", "☺"};
        JPanel[] cacTrang = {jPanel2, jPanel3, jPanel4, jPanel5, jPanel6, jPanel22, jPanel23};
        // Bỏ các trang khỏi JTabbedPane cũ để chuyển sang CardLayout.
        jTabbedPane7.removeAll();

        // Tạo lại trang tổng quan theo bố cục co giãn.
        taoLaiTrangTongQuan();

        Color mauNen = new Color(245, 247, 251);
        Color mauSidebar = new Color(23, 43, 77);
        Color mauSidebarHover = new Color(41, 75, 121);
        Color mauChu = new Color(31, 41, 55);

        JPanel khung = new JPanel(new BorderLayout());
        khung.setBackground(mauNen);

        // Sidebar.
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(mauSidebar);
        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(18, 12, 16, 12));

        JPanel phanDau = new JPanel();
        phanDau.setOpaque(false);
        phanDau.setLayout(new BoxLayout(phanDau, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("  LIBRARY");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 23));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel moTaLogo = new JLabel("  MANAGEMENT SYSTEM");
        moTaLogo.setForeground(new Color(185, 202, 226));
        moTaLogo.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        moTaLogo.setAlignmentX(Component.LEFT_ALIGNMENT);

        phanDau.add(logo);
        phanDau.add(Box.createVerticalStrut(4));
        phanDau.add(moTaLogo);
        phanDau.add(Box.createVerticalStrut(24));
        phanDau.add(taoDuongKe(new Color(62, 82, 112)));

        sidebar.add(phanDau, BorderLayout.NORTH);

        // Khu vực chuyển trang.
        JPanel danhSachMenu = new JPanel();
        danhSachMenu.setOpaque(false);
        danhSachMenu.setLayout(new BoxLayout(danhSachMenu, BoxLayout.Y_AXIS));
        danhSachMenu.setBorder(BorderFactory.createEmptyBorder(22, 0, 0, 0));

        JPanel noiDung = new JPanel(new CardLayout());
        noiDung.setBackground(mauNen);

        JButton[] cacNutMenu = new JButton[cacTrang.length];

        for (int i = 0; i < cacTrang.length; i++) {
            final int index = i;

            JButton nut = new JButton(bieuTuong[i] + "    " + tenTrang[i]);
            nut.setFont(new Font("Segoe UI", Font.BOLD, 14));
            nut.setForeground(new Color(226, 232, 240));
            nut.setBackground(mauSidebar);
            nut.setHorizontalAlignment(SwingConstants.LEFT);
            nut.setFocusPainted(false);
            nut.setBorder(BorderFactory.createEmptyBorder(13, 14, 13, 10));
            nut.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            nut.setOpaque(true);
            nut.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
            nut.setPreferredSize(new Dimension(205, 48));
            nut.setAlignmentX(Component.LEFT_ALIGNMENT);

            nut.addActionListener(e -> {
                CardLayout cardLayout = (CardLayout) noiDung.getLayout();
                cardLayout.show(noiDung, maTrang[index]);
                capNhatMenuDangChon(cacNutMenu, index, mauSidebar, mauSidebarHover);
            });

            cacNutMenu[i] = nut;
            danhSachMenu.add(nut);
            danhSachMenu.add(Box.createVerticalStrut(7));

            // Dùng trang gốc, không tạo lại bảng hoặc các listener CRUD.
            JPanel pageHost = new JPanel(new BorderLayout());
            pageHost.setBackground(mauNen);
            pageHost.add(cacTrang[i], BorderLayout.CENTER);

            JScrollPane scrollTrang = new JScrollPane(
                    pageHost,
                    JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                    JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED
            );
            scrollTrang.setBorder(BorderFactory.createEmptyBorder());
            scrollTrang.getViewport().setBackground(mauNen);
            scrollTrang.getVerticalScrollBar().setUnitIncrement(18);
            scrollTrang.getHorizontalScrollBar().setUnitIncrement(18);

            noiDung.add(scrollTrang, maTrang[i]);
        }

        sidebar.add(danhSachMenu, BorderLayout.CENTER);

        JPanel chanSidebar = new JPanel();
        chanSidebar.setOpaque(false);
        chanSidebar.setLayout(new BoxLayout(chanSidebar, BoxLayout.Y_AXIS));

        JLabel phienBan = new JLabel("Library Management");
        phienBan.setForeground(new Color(185, 202, 226));
        phienBan.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        phienBan.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel banQuyen = new JLabel("Desktop Application");
        banQuyen.setForeground(new Color(130, 153, 184));
        banQuyen.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        banQuyen.setAlignmentX(Component.LEFT_ALIGNMENT);

        chanSidebar.add(taoDuongKe(new Color(62, 82, 112)));
        chanSidebar.add(Box.createVerticalStrut(12));
        chanSidebar.add(phienBan);
        chanSidebar.add(Box.createVerticalStrut(3));
        chanSidebar.add(banQuyen);

        sidebar.add(chanSidebar, BorderLayout.SOUTH);

        khung.add(sidebar, BorderLayout.WEST);
        khung.add(noiDung, BorderLayout.CENTER);

        setContentPane(khung);
        capNhatMenuDangChon(cacNutMenu, 0, mauSidebar, mauSidebarHover);
        ((CardLayout) noiDung.getLayout()).show(noiDung, maTrang[0]);
    }

    private JComponent taoDuongKe(Color color) {
        JPanel line = new JPanel();
        line.setBackground(color);
        line.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        line.setPreferredSize(new Dimension(190, 1));
        line.setMinimumSize(new Dimension(10, 1));
        return line;
    }

    private void capNhatMenuDangChon(
            JButton[] buttons, int selected,
            Color mauMacDinh, Color mauDangChon) {

        for (int i = 0; i < buttons.length; i++) {
            boolean active = (i == selected);
            buttons[i].setBackground(active ? mauDangChon : mauMacDinh);
            buttons[i].setForeground(active ? Color.WHITE : new Color(226, 232, 240));
            buttons[i].setBorder(active
                    ? BorderFactory.createCompoundBorder(
                            BorderFactory.createMatteBorder(0, 4, 0, 0,
                                    new Color(96, 165, 250)),
                            BorderFactory.createEmptyBorder(13, 10, 13, 10))
                    : BorderFactory.createEmptyBorder(13, 14, 13, 10));
        }
    }

    /*
     * Sắp xếp lại Dashboard bằng BorderLayout/GridLayout để các thẻ
     * và bảng chiếm hết chiều rộng có thể sử dụng.
     */
    private void taoLaiTrangTongQuan() {
        Color nen = new Color(245, 247, 251);
        Color trang = Color.WHITE;
        Color chu = new Color(31, 41, 55);
        Color chuPhu = new Color(107, 114, 128);

        // Tách các component khỏi GroupLayout cũ.
        jPanel2.removeAll();
        jPanel2.setLayout(new BorderLayout(0, 20));
        jPanel2.setBackground(nen);
        jPanel2.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        // Tiêu đề và thông tin tài khoản.
        JPanel header = new JPanel(new BorderLayout(16, 8));
        header.setOpaque(false);

        JPanel titleArea = new JPanel();
        titleArea.setOpaque(false);
        titleArea.setLayout(new BoxLayout(titleArea, BoxLayout.Y_AXIS));

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 28));
        jLabel1.setForeground(chu);
        jLabel2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        jLabel2.setForeground(chuPhu);

        titleArea.add(jLabel1);
        titleArea.add(Box.createVerticalStrut(5));
        titleArea.add(jLabel2);

        JPanel userArea = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        userArea.setOpaque(false);
        jLabel19.setFont(new Font("Segoe UI", Font.BOLD, 13));
        jLabel19.setForeground(chu);
        styleButton(jButton2, new Color(220, 38, 38), trang);
        userArea.add(jLabel19);
        userArea.add(jButton2);

        header.add(titleArea, BorderLayout.WEST);
        header.add(userArea, BorderLayout.EAST);

        // Năm thẻ thống kê theo đúng thứ tự nội dung.
        JPanel cards = new JPanel(new GridLayout(1, 5, 16, 0));
        cards.setOpaque(false);

        JPanel[] cardPanels = {
                jPanel10, jPanel12, jPanel11, jPanel14, jPanel13
        };

        Color[] cardColors = {
                new Color(219, 234, 254),
                new Color(237, 233, 254),
                new Color(220, 252, 231),
                new Color(254, 226, 226),
                new Color(254, 243, 199)
        };

        for (int i = 0; i < cardPanels.length; i++) {
            JPanel card = cardPanels[i];
            card.setBackground(cardColors[i]);
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(226, 232, 240)),
                    BorderFactory.createEmptyBorder(12, 14, 12, 14)
            ));
            card.setPreferredSize(new Dimension(170, 150));
            cards.add(card);
        }

        // Làm mới khu vực bảng phiếu mượn gần nhất.
        jPanel15.removeAll();
        jPanel15.setLayout(new BorderLayout(0, 10));
        jPanel15.setBackground(trang);
        jPanel15.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)
        ));

        jPanel1.setLayout(new BorderLayout());
        jPanel1.setBackground(trang);
        jPanel1.setBorder(BorderFactory.createEmptyBorder(0, 0, 4, 0));

        jLabel18.setFont(new Font("Segoe UI", Font.BOLD, 17));
        jLabel18.setForeground(chu);
        styleButton(jButton1, new Color(37, 99, 235), trang);

        jPanel1.add(jLabel18, BorderLayout.WEST);
        jPanel1.add(jButton1, BorderLayout.EAST);

        jTable1.setFillsViewportHeight(true);
        jTable1.setRowHeight(34);
        jScrollPane1.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240)));

        jPanel15.add(jPanel1, BorderLayout.NORTH);
        jPanel15.add(jScrollPane1, BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout(0, 18));
        center.setOpaque(false);
        center.add(cards, BorderLayout.NORTH);
        center.add(jPanel15, BorderLayout.CENTER);

        jPanel2.add(header, BorderLayout.NORTH);
        jPanel2.add(center, BorderLayout.CENTER);

        jPanel2.revalidate();
        jPanel2.repaint();
    }


    public void hienthidulieu(LoanSevice loanSevice, Booksevice booksevice, ReaderSevice readerSevice){
        jLabel3.setText(String.valueOf(booksevice.countBooks()));
        jLabel9.setText(String.valueOf(readerSevice.coutreader()));
        jLabel6.setText(String.valueOf(loanSevice.coutstatusbrow()));
        jLabel15.setText(String.valueOf(loanSevice.coutstatusloan()));

        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        for(LoanDTO loan : loanSevice.findbyids()){
            model.addRow(new Object[]{
                    loan.getId(),
                    loan.getReaders(),
                    loan.getBorrowdate(),
                    loan.getDuedate(),
                    loan.getStatusname()
            });
        }
    }
    private final JComboBox<String> cboLoanStaff = new JComboBox<>();
    private final JComboBox<String> cboDetailStaff = new JComboBox<>();
    private final List<Long> idStaff = new ArrayList<>();
    private EmployeeService employeeService;
    private Long idEmployeechoose;
    private final List<String> gioitinh = new ArrayList<>();
    private final List<Integer> trangthai = java.util.Arrays.asList(1, 0);
    private Map<Long, String> roleMap = new HashMap<>();
    public void ketnoiemployee(EmployeeService employeeService, RoleService roleSevice) {
        this.employeeService = employeeService;
        combobox(jComboBox13, gioitinh, GenderReader.fromValue());
        roleMap = roleSevice.getRole();                       // Map<Long,String> – xem lưu ý bên dưới
        combobox(jComboBox14, idRole, roleMap);
        jComboBox13.setSelectedIndex(-1);
        jComboBox14.setSelectedIndex(-1);
        combobox(cboLoanStaff, idStaff, employeeService.getemployee());
        downtablestaff("");
        jTable10.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                dienFormStaffTuDong();
            }
        });
    }

    private void downtablestaff(String keyword) {
        Map<String, Object> params = new HashMap<>();
        if (!keyword.trim().isEmpty()) {
            params.put("fullname", keyword.trim());
        }
        DefaultTableModel model = (DefaultTableModel) jTable10.getModel();
        model.setRowCount(0);
        for (EmployeeDTO e : employeeService.findAll(params)) {
            int gi = gioitinh.indexOf(e.getGender());
            String tenGioiTinh = gi >= 0 ? jComboBox13.getItemAt(gi) : e.getGender();
            String tenVaiTro = roleMap.get(e.getRoleId());
            model.addRow(new Object[]{
                    e.getId(),
                    e.getFullname(),
                    e.getDataofbirth(),
                    tenGioiTinh,
                    e.getAddress(),
                    e.getPhone(),
                    e.getEmail(),
                    tenVaiTro,
                    e.getHiredate(),
                    (e.getStatus() != null && e.getStatus() == 1) ? "Đang làm" : "Đã nghỉ"
            });
        }
        realoadFormEmployee();
    }
    private void dienFormStaffTuDong() {
        int dong = jTable10.getSelectedRow();
        if (dong == -1) return;
        idEmployeechoose = (Long) jTable10.getModel()
                .getValueAt(jTable10.convertRowIndexToModel(dong), 0);

        EmployeeDTO e = employeeService.findEmployeeById(idEmployeechoose);
        jTextPane33.setText(e.getFullname());
        jTextPane26.setText(e.getAddress() == null ? "" : e.getAddress());
        jTextPane35.setText(e.getPhone() == null ? "" : e.getPhone());
        jTextPane36.setText(e.getEmail() == null ? "" : e.getEmail());
        jTextPane34.setText("");                              // không hiển thị mật khẩu
        jDateChooser8.setDate(toDate(e.getDataofbirth()));
        jDateChooser7.setDate(toDate(e.getHiredate()));
        jComboBox13.setSelectedIndex(gioitinh.indexOf(e.getGender()));
        jComboBox14.setSelectedIndex(idRole.indexOf(e.getRoleId()));
        jComboBox12.setSelectedIndex(trangthai.indexOf(e.getStatus()));
    }
    private void realoadFormEmployee() {
        idEmployeechoose = null;
        jTextPane33.setText("");
        jTextPane26.setText("");
        jTextPane35.setText("");
        jTextPane36.setText("");
        jTextPane34.setText("");
        jDateChooser7.setDate(null);
        jDateChooser8.setDate(null);
        jComboBox12.setSelectedIndex(-1);
        jComboBox13.setSelectedIndex(-1);
        jComboBox14.setSelectedIndex(-1);
        jTable10.clearSelection();
    }

    private EmployeeDTO readFormEmployee(boolean themMoi) {
        String ten = jTextPane33.getText().trim();
        String sdt = jTextPane35.getText().trim();
        String diaChi = jTextPane26.getText().trim();
        String email = jTextPane36.getText().trim();
        String matKhau = jTextPane34.getText().trim();
        if (ten.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên nhân viên.");
            jTextPane33.requestFocus();
            return null;
        }
        if (!sdt.isEmpty() && !sdt.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "Số điện thoại phải gồm đúng 10 chữ số.");
            jTextPane35.requestFocus();
            return null;
        }
        if (!email.isEmpty() && !email.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            JOptionPane.showMessageDialog(this, "Email không hợp lệ.");
            jTextPane36.requestFocus();
            return null;
        }
        if (themMoi && matKhau.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mật khẩu.");
            jTextPane34.requestFocus();
            return null;
        }
        if (jComboBox13.getSelectedIndex() < 0 || jComboBox14.getSelectedIndex() < 0
                || jComboBox12.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn giới tính, vai trò và trạng thái.");
            return null;
        }
        LocalDate ngaySinh = toLocalDate(jDateChooser8.getDate());
        LocalDate ngayLam = toLocalDate(jDateChooser7.getDate());
        if (ngaySinh != null && ngayLam != null && ngayLam.isBefore(ngaySinh)) {
            JOptionPane.showMessageDialog(this, "Ngày làm phải sau ngày sinh.");
            return null;
        }
        EmployeeDTO dto = new EmployeeDTO();
        dto.setFullname(ten);
        dto.setPhone(sdt.isEmpty() ? null : sdt);
        dto.setAddress(diaChi);
        dto.setEmail(email.isEmpty() ? null : email);
        dto.setPassword(matKhau.isEmpty() ? null : matKhau);
        dto.setDataofbirth(ngaySinh);
        dto.setHiredate(ngayLam);
        dto.setGender(gioitinh.get(jComboBox13.getSelectedIndex()));
        dto.setRoleId(idRole.get(jComboBox14.getSelectedIndex()));
        dto.setStatus(trangthai.get(jComboBox12.getSelectedIndex()));
        return dto;
    }
    private final List<Long> idRole = new ArrayList<>();
    private Booksevice bookService;
    private Long idBookChoose;
    private String booktitlecu;
    private String rolecu;
    private final List<Long> idPublisher = new ArrayList<>();
    private final List<Long> idAuthor = new ArrayList<>();
    private final List<Long> idCategory = new ArrayList<>();
    public void ketNoisach(Booksevice bookService, Publishersevice publishersevice,
                           AuthorSevice authorSevice, CategorySevice categorySevice) {
        this.bookService = bookService;
        tablebook();
        combobox(jComboBox2, idPublisher, publishersevice.getpublishers());
        combobox(jComboBox3, idAuthor, authorSevice.getauthors());
        combobox(jComboBox4, idCategory, categorySevice.getCategory());
        downtablebook("");

        jTable2.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                dienFormTuDongDangChon();
            }
        });
    }
    private void tableStaff() {
        String[] cot = {"Mã", "Tên nhân viên", "Ngày sinh", "Giới tính", "Địa chỉ",
                "Phone", "Email", "Vai trò", "Ngày làm", "Trạng thái"};
        jTable10.setModel(new DefaultTableModel(cot, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        });
        jTable10.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }
    private void tablebook() {
        String[] cot = {"Mã", "Tên Sách", "Nhà xuất bản", "Năm xuất bản", "Tác giả", "Thể loại"};
        jTable2.setModel(new DefaultTableModel(cot, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        });
        jTable2.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    }

    private void downtablebook(String keyword) {
        Map<String, Object> params = new HashMap<>();
        if (!keyword.trim().isEmpty()) {
            params.put("bookname", keyword.trim());
        }
        DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
        model.setRowCount(0);
        for (BookDTO s : bookService.findAll(params)) {
            model.addRow(new Object[]{
                    s.getId(),
                    s.getBookname(),
                    s.getPublisher(),
                    s.getPublishyear(),
                    s.getAuthor(),
                    s.getCategory()
            });
        }
        reloadform();
    }

    private <K> void combobox(JComboBox<String> combo, List<K> idList, Map<K, String> data) {
        idList.clear();
        javax.swing.DefaultComboBoxModel<String> model = new javax.swing.DefaultComboBoxModel<>();
        for (Map.Entry<K, String> entry : data.entrySet()) {
            idList.add(entry.getKey());
            model.addElement(entry.getValue());
        }
        combo.setModel(model);
    }

    private void dienFormTuDongDangChon() {
        int dong = jTable2.getSelectedRow();
        if (dong == -1) {
            return;
        }
        idBookChoose = (Long) jTable2.getModel().getValueAt(jTable2.convertRowIndexToModel(dong), 0);

        BookDTO s = bookService.findByid(idBookChoose);
        booktitlecu = s.getBooktitle();
        rolecu = s.getRole();

        jTextPane10.setText(s.getBookname());
        jTextPane11.setText(s.getPublishyear() == null ? "" : String.valueOf(s.getPublishyear()));
        jComboBox2.setSelectedItem(s.getPublisher());
        jComboBox3.setSelectedItem(s.getAuthor());
        jComboBox4.setSelectedItem(s.getCategory());
    }

    private void reloadform() {
        idBookChoose = null;
        booktitlecu = null;
        rolecu = null;
        jTextPane10.setText("");
        jTextPane11.setText("");
        jTable2.clearSelection();
    }

    private BookDTO readForm() {
        String nameBook = jTextPane10.getText().trim();
        String publisheryear = jTextPane11.getText().trim();

        if (nameBook.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên sách.");
            jTextPane10.requestFocus();
            return null;
        }
        if (!publisheryear.isEmpty() && !publisheryear.matches("\\d{4}")) {
            JOptionPane.showMessageDialog(this, "Năm xuất bản phải là 4 chữ số, ví dụ 2020.");
            jTextPane11.requestFocus();
            return null;
        }
        if (jComboBox2.getSelectedIndex() < 0 || jComboBox3.getSelectedIndex() < 0
                || jComboBox4.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn nhà xuất bản, tác giả và thể loại.");
            return null;
        }
        BookDTO dto = new BookDTO();
        dto.setBookname(nameBook);
        dto.setPublishyear(publisheryear.isEmpty() ? null : Integer.valueOf(publisheryear));
        dto.setPublisherid(idPublisher.get(jComboBox2.getSelectedIndex()));
        dto.setAuthor(String.valueOf(idAuthor.get(jComboBox3.getSelectedIndex())));
        dto.setCategory(String.valueOf(idCategory.get(jComboBox4.getSelectedIndex())));
        return dto;
    }
    private ReaderSevice readerSevice;
    private Long idReaderChoose;
    private final List<String> maGioiTinh = new ArrayList<>();
    private final List<Integer> maTrangThai = new ArrayList<>();

    public void ketnoireader(ReaderSevice readerSevice) {
        this.readerSevice = readerSevice;
        tablereader();
        combobox(jComboBox10, maGioiTinh, GenderReader.fromValue());
        combobox(jComboBox1, maTrangThai, ReaderStatus.type());
        downtablereader("");

        jTable3.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                dienFormReaderTuDong();
            }
        });
    }

    private void tablereader() {
        String[] cot = {"Mã", "Họ tên", "Ngày sinh", "Giới tính", "Địa chỉ", "SĐT",
                "Ngày đăng ký", "Ngày hết hạn", "Trạng thái"};
        jTable3.setModel(new DefaultTableModel(cot, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        });
        jTable3.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    }

    private void downtablereader(String keyword) {
        Map<String, Object> params = new HashMap<>();
        if (!keyword.trim().isEmpty()) {
            params.put("fullname", keyword.trim());
        }
        DefaultTableModel model = (DefaultTableModel) jTable3.getModel();
        model.setRowCount(0);
        for (ReaderDTO r : readerSevice.findAll(params)) {
            model.addRow(new Object[]{
                    r.getId(),
                    r.getFullname(),
                    r.getDataofbirth(),
                    r.getGendername(),        // "Nữ" thay vì mã "Nu"
                    r.getAddress(),
                    r.getPhone(),
                    r.getRegistrationdate(),
                    r.getExpirydate(),
                    r.getStatusName()
            });
        }
        realoadFormreader();
    }

    private void dienFormReaderTuDong() {
        int dong = jTable3.getSelectedRow();
        if (dong == -1) {
            return;
        }
        idReaderChoose = (Long) jTable3.getModel().getValueAt(jTable3.convertRowIndexToModel(dong), 0);

        ReaderDTO r = readerSevice.findReaderById(idReaderChoose);   // đọc từ database
        jTextPane13.setText(r.getFullname());
        jTextPane4.setText(r.getAddress());
        jTextPane5.setText(r.getPhone());
        jDateChooser1.setDate(toDate(r.getDataofbirth()));
        jDateChooser2.setDate(toDate(r.getRegistrationdate()));
        jDateChooser3.setDate(toDate(r.getExpirydate()));
        jComboBox10.setSelectedIndex(maGioiTinh.indexOf(r.getGender()));
        jComboBox1.setSelectedIndex(maTrangThai.indexOf(r.getStatus()));
    }

    private void realoadFormreader() {
        idReaderChoose = null;
        jTextPane13.setText("");
        jTextPane4.setText("");
        jTextPane5.setText("");
        jDateChooser1.setDate(null);
        jDateChooser2.setDate(null);
        jDateChooser3.setDate(null);
        jComboBox10.setSelectedIndex(-1);
        jComboBox1.setSelectedIndex(-1);
        jTable3.clearSelection();
    }

    private ReaderDTO readFormReader() {
        String fullname = jTextPane13.getText().trim();
        String address = jTextPane4.getText().trim();
        String phone = jTextPane5.getText().trim();

        if (fullname.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập họ tên độc giả.");
            jTextPane13.requestFocus();
            return null;
        }
        if (!phone.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "Số điện thoại phải gồm đúng 10 chữ số.");
            jTextPane5.requestFocus();
            return null;
        }
        if (jComboBox10.getSelectedIndex() < 0 || jComboBox1.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn giới tính và trạng thái.");
            return null;
        }
        LocalDate ngayDangKy = toLocalDate(jDateChooser2.getDate());
        LocalDate ngayHetHan = toLocalDate(jDateChooser3.getDate());
        if (ngayDangKy != null && ngayHetHan != null && ngayHetHan.isBefore(ngayDangKy)) {
            JOptionPane.showMessageDialog(this, "Ngày hết hạn phải sau ngày đăng ký.");
            return null;
        }

        ReaderDTO dto = new ReaderDTO();
        dto.setFullname(fullname);
        dto.setAddress(address);
        dto.setPhone(phone);
        dto.setDataofbirth(toLocalDate(jDateChooser1.getDate()));
        dto.setRegistrationdate(ngayDangKy);
        dto.setExpirydate(ngayHetHan);
        dto.setGender(maGioiTinh.get(jComboBox10.getSelectedIndex()));
        dto.setStatus(maTrangThai.get(jComboBox1.getSelectedIndex()));
        return dto;
    }
    private LoanSevice loanSevice;
    private Long idLoanChoose;
    private final List<Long> idreader = new ArrayList<>();
    private final List<Integer> statusid = new ArrayList<>();

    public void ketnoiloan(LoanSevice loanSevice, ReaderSevice readerSevice) {
        this.loanSevice = loanSevice;
        tableloan();
        combobox(jComboBox6, idreader, readerSevice.getreader());
        combobox(jComboBox5, statusid, Loanstatus.type());
        downtableloan("");

        jTable4.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                dienFormLoanTuDong();
            }
        });
    }

    private void tableloan() {
        String[] cot = {"Mã", "Độc giả", "Ngày mượn", "Hạn trả", "Nhân viên", "Trạng thái"};
        jTable4.setModel(new DefaultTableModel(cot, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        });
        jTable4.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void downtableloan(String keyword) {
        Map<String, Object> params = new HashMap<>();
        if (!keyword.trim().isEmpty()) params.put("readers", keyword.trim());
        DefaultTableModel model = (DefaultTableModel) jTable4.getModel();
        model.setRowCount(0);
        for (LoanDTO l : loanSevice.findAll(params)) {
            model.addRow(new Object[]{l.getId(), l.getReaders(), l.getBorrowdate(),
                    l.getDuedate(), l.getStaffname(), l.getStatusname()});
        }
        realoadFromLoan();
    }

    private void dienFormLoanTuDong() {
        int dong = jTable4.getSelectedRow();
        if (dong == -1) return;
        idLoanChoose = (Long) jTable4.getModel().getValueAt(jTable4.convertRowIndexToModel(dong), 0);
        LoanDTO l = loanSevice.findbyid(idLoanChoose);
        jComboBox6.setSelectedIndex(idreader.indexOf(l.getReaderid()));
        jComboBox5.setSelectedIndex(statusid.indexOf(l.getStatus()));
        jDateChooser4.setDate(toDate(l.getBorrowdate()));
        jDateChooser5.setDate(toDate(l.getDuedate()));
        cboLoanStaff.setSelectedIndex(idStaff.indexOf(l.getStaffid()));
    }

    private void realoadFromLoan() {
        idLoanChoose = null;
        jComboBox6.setSelectedIndex(-1);
        jComboBox5.setSelectedIndex(-1);
        jDateChooser4.setDate(null);
        jDateChooser5.setDate(null);
        jTable4.clearSelection();
    }

    private LoanDTO readFormloan() {
        if (jComboBox6.getSelectedIndex() < 0 || jComboBox5.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn độc giả và trạng thái.");
            return null;
        }
        if (cboLoanStaff.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên.");
            return null;
        }
        LocalDate ngayMuon = toLocalDate(jDateChooser4.getDate());
        LocalDate hanTra = toLocalDate(jDateChooser5.getDate());
        if (ngayMuon == null || hanTra == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn ngày mượn và hạn trả.");
            return null;
        }
        if (hanTra.isBefore(ngayMuon)) {
            JOptionPane.showMessageDialog(this, "Hạn trả phải sau ngày mượn.");
            return null;
        }
        LoanDTO dto = new LoanDTO();
        dto.setStaffid(idStaff.get(cboLoanStaff.getSelectedIndex()));
        dto.setReaderid(idreader.get(jComboBox6.getSelectedIndex()));
        dto.setBorrowdate(ngayMuon);
        dto.setDuedate(hanTra);
        dto.setStatus(statusid.get(jComboBox5.getSelectedIndex()));
        return dto;
    }
    private AuthorSevice authorSevice;
    private Long idauthorchoose;
    public void ketnoiauthor(AuthorSevice authorSevice) {
        this.authorSevice = authorSevice;
        tableauthor();
        downtableauthor("");
        jTable7.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                diemFormAuthorTuDong();
            }
        });
    }
    private void tableauthor(){
        String[] cot = {"Mã", "Tên tác giả", "Năm sinh","Quê quán"};
        jTable7.setModel(new DefaultTableModel(cot, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        });
        jTable7.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    }
    private void downtableauthor(String keyword) {
        Map<String, Object> params = new HashMap<>();
        params.put("authorname", keyword.trim());
        DefaultTableModel model = (DefaultTableModel) jTable7.getModel();
        model.setRowCount(0);
        for (AuthorDTO author : authorSevice.findAll(params)) {
            model.addRow(new Object[]{
                    author.getId(),
                    author.getAuthorname(),
                    author.getBirthyear(),
                    author.getAddress()
            });
            realoadFormAuthor();
        }
    }
    private void diemFormAuthorTuDong(){
        int dong =  jTable7.getSelectedRow();
        if(dong == -1){
            return;
        }
        idauthorchoose = (Long) jTable7.getModel().getValueAt(jTable7.convertRowIndexToModel(dong),0);

        AuthorDTO dto = authorSevice.findById(idauthorchoose);
        jTextPane17.setText(dto.getAuthorname());
        jTextPane18.setText(dto.getBirthyear() == null ? "" : dto.getBirthyear().toString());
        jTextPane19.setText(dto.getAddress());
    }
    private void realoadFormAuthor(){
        idauthorchoose = null;
        jTextPane17.setText("");
        jTextPane18.setText("");
        jTextPane19.setText("");
    }
    private AuthorDTO readFormauthor(){
        String nameauthor = jTextPane17.getText().trim();
        String address = jTextPane19.getText().trim();
        String birthyear = jTextPane18.getText().trim();
        if(nameauthor.isEmpty()){
            JOptionPane.showMessageDialog(this,"Hãy nhập tên tác giả.");
            jTextPane17.requestFocus();
            return null;
        }
        if(!birthyear.matches("\\d{4}")){
            JOptionPane.showMessageDialog(this,"Hãy nhập năm sinh 4 chữ số");
            jTextPane18.requestFocus();
            return null;
        }
        AuthorDTO dto = new AuthorDTO();
        dto.setAuthorname(nameauthor);
        dto.setBirthyear(Integer.valueOf(birthyear));
        dto.setAddress(address);
        return dto;
    };
    private Publishersevice publishersevice;
    private Long idpublisherchoose;
    public void ketnoipublisher(Publishersevice publishersevice) {
        this.publishersevice = publishersevice;
        tablepublisher();
        downTablePublisher("");
        jTable8.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                diemFormPublisherTuDong();
            }
        });
    }
    private void tablepublisher(){
        String[] cot = {"Mã", "Tên nhà xuâ bản", "Địa chỉ", "SĐT", "Email"};
        jTable8.setModel(new DefaultTableModel(cot, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        });
        jTable8.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    }
    private void downTablePublisher(String keyword) {
        Map<String, Object> params = new HashMap<>();
        params.put("publishername", keyword.trim());
        DefaultTableModel model = (DefaultTableModel) jTable8.getModel();
        model.setRowCount(0);
        for(PublishDTO dto : publishersevice.findAll(params)) {
            model.addRow(new Object[]{
                    dto.getId(),
                    dto.getPublishername(),
                    dto.getAddress(),
                    dto.getPhone(),
                    dto.getEmail(),
            });
            realoadpublisher();
        }
    }
    private void diemFormPublisherTuDong(){
        int dong =   jTable8.getSelectedRow();
        if(dong == -1){
            return;
        }
        idpublisherchoose = (Long) jTable8.getModel().getValueAt(jTable8.convertRowIndexToModel(dong),0);

        PublishDTO publishDTO = publishersevice.findbyid(idpublisherchoose);
        jTextPane22.setText(publishDTO.getPublishername());
        jTextPane24.setText(publishDTO.getAddress());
        jTextPane23.setText(publishDTO.getPhone());
        jTextPane21.setText(publishDTO.getEmail());
    }
    private void realoadpublisher(){
        idpublisherchoose = null;
        jTextPane22.setText("");
        jTextPane23.setText("");
        jTextPane24.setText("");
        jTextPane21.setText("");
    }
    private PublishDTO readFormPublisher(){
        String namepublisher = jTextPane22.getText().trim();
        String address = jTextPane24.getText().trim();
        String phone = jTextPane23.getText().trim();
        String email = jTextPane21.getText().trim();
        if(namepublisher.isEmpty()){
            JOptionPane.showMessageDialog(this,"Hãy nhập tên nhà xuất bản ");
        }
        if(phone.matches("\\d{10}")){
            JOptionPane.showMessageDialog(this,"Số điện thoại phải có 10 số ");
        }
        PublishDTO dto = new PublishDTO();
        dto.setPublishername(namepublisher);
        dto.setAddress(address);
        dto.setPhone(phone);
        dto.setEmail(email);
        return dto;
    }
    private CategorySevice categorySevice;
    private Long idcategorychoose;
    public void ketnoicategory(CategorySevice categorySevice){
        this.categorySevice = categorySevice;
        tablecategory();
        dowtablecategory("");
        jTable6.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                diemFormCategoryTuDong();
            }
        });
    }
    private void tablecategory(){
        String[] cot = {"Mã ", "Tên thể loại"};
        jTable6.setModel(new DefaultTableModel(cot, 0) {
            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        });
        jTable6.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
    }
    private void dowtablecategory(String keyword) {
        Map<String, Object> params = new HashMap<>();
        params.put("categoryname", keyword.trim());
        DefaultTableModel model = (DefaultTableModel) jTable6.getModel();
        model.setRowCount(0);
        for(CategoryDTO categoryDTO : categorySevice.fillAll(params)) {
            model.addRow(new Object[]{
                    categoryDTO.getId(),
                    categoryDTO.getCategoryname(),
            });
            realoadFormCategory();
        }

    }
    private void diemFormCategoryTuDong() {
        int dong =   jTable6.getSelectedRow();
        if(dong == -1){
            return;
        }
        idcategorychoose = (Long) jTable6.getModel().getValueAt(jTable6.convertRowIndexToModel(dong),0);

        CategoryDTO dto = categorySevice.CategoryByID(idcategorychoose);
        jTextPane20.setText(dto.getCategoryname());
    }
    private void realoadFormCategory(){
        idcategorychoose = null;
        jTextPane20.setText("");
    }
    private CategoryDTO readFormcategory(){
        String namecategory = jTextPane20.getText().trim();
        if(namecategory.isEmpty()){
            JOptionPane.showMessageDialog(this,"Hãy nhập tên thể loại");
            jTextPane20.requestFocus();
            return null;
        }
        CategoryDTO dto = new CategoryDTO();
        dto.setCategoryname(namecategory);
        return dto;
    }
    private LoanDetailSevice loanDetailSevice;
    private Long idloandetailchoose;
    private final List<String> returnid = new ArrayList<>();
    private final List<Long> loanid = new ArrayList<>();
    private final List<Long> bookid = new ArrayList<>();
    private final List<Long> idStaffDetail = new ArrayList<>();
    public void ketnoiloandetail(LoanSevice loanSevice, LoanDetailSevice loanDetailSevice,Booksevice bookService,EmployeeService employeeService) {
        this.loanDetailSevice = loanDetailSevice;
        tableloandetail();
        combobox(jComboBox7, loanid, loanSevice.getloan());
        combobox(jComboBox8, returnid, LoanDetail.type());
        combobox(jComboBox9,bookid,bookService.getbook());
        combobox(cboDetailStaff, idStaff, employeeService.getemployee());
        combobox(cboDetailStaff, idStaffDetail, employeeService.getemployee());
        downtableloandetail("");

        jTable9.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                dienFormLoandetailTuDong();
            }
        });
    }

    private void tableloandetail() {
        String[] cot = {"Mã", "Mã phiếu mượn", "Sách", "Ngày trả thực tế", "Tình trạng", "Nhân viên", "Tiền phạt"};
        jTable9.setModel(new DefaultTableModel(cot, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        });
        jTable9.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void downtableloandetail(String keyword) {
        Map<String, Object> params = new HashMap<>();
        if (!keyword.trim().isEmpty()) params.put("loanid", keyword.trim());
        DefaultTableModel model = (DefaultTableModel) jTable9.getModel();
        model.setRowCount(0);
        for (LoanDetailDTO l : loanDetailSevice.findAll(params)) {
            model.addRow(new Object[]{l.getId(), l.getLoanid(), l.getBooks(),
                    l.getActualReturnDate(), l.getReturnname(), l.getStaffname(), l.getFine()});
        }

        realoadFormLoandetail();
    }

    private void dienFormLoandetailTuDong() {
        int dong = jTable9.getSelectedRow();
        if (dong == -1) return;
        idloandetailchoose = (Long) jTable9.getModel().getValueAt(jTable9.convertRowIndexToModel(dong), 0);
        LoanDetailDTO l = loanDetailSevice.findbyid(idloandetailchoose);
        jComboBox7.setSelectedIndex(loanid.indexOf(l.getLoanid()));          // dùng ID, không dùng tên
        jComboBox9.setSelectedIndex(bookid.indexOf(l.getBookid()));          // dùng ID, không dùng tên
        jComboBox8.setSelectedIndex(returnid.indexOf(l.getReturnCondition()));
        jDateChooser6.setDate(toDate(l.getActualReturnDate()));
        cboDetailStaff.setSelectedIndex(statusid.indexOf(l.getStaffid()));
        jTextPane15.setText(l.getFine() == null ? "" : String.valueOf(l.getFine()));
        cboDetailStaff.setSelectedIndex(idStaffDetail.indexOf(l.getStaffid()));

    }

    private void realoadFormLoandetail() {
        idloandetailchoose = null;
        jComboBox7.setSelectedIndex(-1);
        jComboBox9.setSelectedIndex(-1);
        jComboBox8.setSelectedIndex(-1);
        cboDetailStaff.setSelectedIndex(-1);
        jDateChooser6.setDate(null);
        jTextPane15.setText("");
        jTable9.clearSelection();
    }

    private LoanDetailDTO readFormloanDetail() {
        if (jComboBox7.getSelectedIndex() < 0 || jComboBox9.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn phiếu mượn và sách.");
            return null;
        }
        LoanDetailDTO dto = new LoanDetailDTO();
        dto.setLoanid(loanid.get(jComboBox7.getSelectedIndex()));
        dto.setBookid(bookid.get(jComboBox9.getSelectedIndex()));
        dto.setActualReturnDate(toLocalDate(jDateChooser6.getDate()));

        int si = cboDetailStaff.getSelectedIndex();
        if (si >= 0 && si < idStaffDetail.size()) {
            dto.setStaffid(idStaffDetail.get(si));
        }

        int ri = jComboBox8.getSelectedIndex();
        if (ri >= 0 && ri < returnid.size()) {
            dto.setReturnCondition(returnid.get(ri));
        }

        String fineText = jTextPane15.getText().trim();
        if (!fineText.isEmpty()) {
            if (!fineText.matches("\\d+")) {
                JOptionPane.showMessageDialog(this, "Tiền phạt phải là số nguyên không âm.");
                jTextPane15.requestFocus();
                return null;
            }
            dto.setFine(Integer.valueOf(fineText));
        } else {
            dto.setFine(0);   // để trống thì coi như không phạt (tránh lỗi cột Fine NOT NULL)
        }
        return dto;
    }
    /** JDateChooser dùng java.util.Date, DTO dùng LocalDate -> đổi qua lại. */
    private static LocalDate toLocalDate(java.util.Date d) {
        return d == null ? null : d.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    private static java.util.Date toDate(LocalDate d) {
        return d == null ? null : java.util.Date.from(d.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jTabbedPane7 = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jLabel19 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextPane1 = new javax.swing.JTextPane();
        jButton3 = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jComboBox3 = new javax.swing.JComboBox<>();
        jLabel37 = new javax.swing.JLabel();
        jComboBox4 = new javax.swing.JComboBox<>();
        jScrollPane18 = new javax.swing.JScrollPane();
        jTextPane10 = new javax.swing.JTextPane();
        jScrollPane19 = new javax.swing.JScrollPane();
        jTextPane11 = new javax.swing.JTextPane();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jPanel4 = new javax.swing.JPanel();
        jButton7 = new javax.swing.JButton();
        jLabel23 = new javax.swing.JLabel();
        jButton8 = new javax.swing.JButton();
        jLabel24 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jLabel25 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTextPane2 = new javax.swing.JTextPane();
        jButton9 = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();
        jButton10 = new javax.swing.JButton();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        jScrollPane22 = new javax.swing.JScrollPane();
        jTextPane13 = new javax.swing.JTextPane();
        jLabel46 = new javax.swing.JLabel();
        jScrollPane23 = new javax.swing.JScrollPane();
        jTextPane4 = new javax.swing.JTextPane();
        jLabel47 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jDateChooser2 = new com.toedter.calendar.JDateChooser();
        jDateChooser3 = new com.toedter.calendar.JDateChooser();
        jScrollPane20 = new javax.swing.JScrollPane();
        jTextPane5 = new javax.swing.JTextPane();
        jLabel49 = new javax.swing.JLabel();
        jComboBox10 = new javax.swing.JComboBox<>();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane6 = new javax.swing.JScrollPane();
        jTable4 = new javax.swing.JTable();
        jButton11 = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        jLabel26 = new javax.swing.JLabel();
        jButton13 = new javax.swing.JButton();
        jLabel27 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel28 = new javax.swing.JLabel();
        jScrollPane7 = new javax.swing.JScrollPane();
        jTextPane3 = new javax.swing.JTextPane();
        jButton14 = new javax.swing.JButton();
        jDateChooser4 = new com.toedter.calendar.JDateChooser();
        jComboBox5 = new javax.swing.JComboBox<>();
        jLabel51 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        jDateChooser5 = new com.toedter.calendar.JDateChooser();
        jComboBox6 = new javax.swing.JComboBox<>();
        jPanel6 = new javax.swing.JPanel();
        jButton21 = new javax.swing.JButton();
        jScrollPane12 = new javax.swing.JScrollPane();
        jTable6 = new javax.swing.JTable();
        jButton22 = new javax.swing.JButton();
        jLabel32 = new javax.swing.JLabel();
        jButton23 = new javax.swing.JButton();
        jButton24 = new javax.swing.JButton();
        jLabel33 = new javax.swing.JLabel();
        jButton25 = new javax.swing.JButton();
        jPanel19 = new javax.swing.JPanel();
        jLabel34 = new javax.swing.JLabel();
        jScrollPane13 = new javax.swing.JScrollPane();
        jTextPane7 = new javax.swing.JTextPane();
        jButton26 = new javax.swing.JButton();
        jButton27 = new javax.swing.JButton();
        jPanel20 = new javax.swing.JPanel();
        jLabel35 = new javax.swing.JLabel();
        jScrollPane14 = new javax.swing.JScrollPane();
        jTextPane8 = new javax.swing.JTextPane();
        jButton28 = new javax.swing.JButton();
        jScrollPane15 = new javax.swing.JScrollPane();
        jTable7 = new javax.swing.JTable();
        jScrollPane16 = new javax.swing.JScrollPane();
        jTable8 = new javax.swing.JTable();
        jButton29 = new javax.swing.JButton();
        jPanel21 = new javax.swing.JPanel();
        jLabel36 = new javax.swing.JLabel();
        jScrollPane17 = new javax.swing.JScrollPane();
        jTextPane9 = new javax.swing.JTextPane();
        jButton30 = new javax.swing.JButton();
        jButton31 = new javax.swing.JButton();
        jButton32 = new javax.swing.JButton();
        jLabel63 = new javax.swing.JLabel();
        jLabel64 = new javax.swing.JLabel();
        jLabel65 = new javax.swing.JLabel();
        jScrollPane28 = new javax.swing.JScrollPane();
        jTextPane17 = new javax.swing.JTextPane();
        jScrollPane29 = new javax.swing.JScrollPane();
        jTextPane18 = new javax.swing.JTextPane();
        jScrollPane30 = new javax.swing.JScrollPane();
        jTextPane19 = new javax.swing.JTextPane();
        jScrollPane31 = new javax.swing.JScrollPane();
        jTextPane20 = new javax.swing.JTextPane();
        jLabel66 = new javax.swing.JLabel();
        jScrollPane32 = new javax.swing.JScrollPane();
        jTextPane21 = new javax.swing.JTextPane();
        jLabel67 = new javax.swing.JLabel();
        jScrollPane33 = new javax.swing.JScrollPane();
        jTextPane22 = new javax.swing.JTextPane();
        jScrollPane34 = new javax.swing.JScrollPane();
        jTextPane23 = new javax.swing.JTextPane();
        jLabel68 = new javax.swing.JLabel();
        jLabel69 = new javax.swing.JLabel();
        jLabel70 = new javax.swing.JLabel();
        jScrollPane35 = new javax.swing.JScrollPane();
        jTextPane24 = new javax.swing.JTextPane();
        jPanel22 = new javax.swing.JPanel();
        jButton35 = new javax.swing.JButton();
        jButton36 = new javax.swing.JButton();
        jButton37 = new javax.swing.JButton();
        jPanel25 = new javax.swing.JPanel();
        jLabel52 = new javax.swing.JLabel();
        jScrollPane26 = new javax.swing.JScrollPane();
        jTextPane16 = new javax.swing.JTextPane();
        jButton38 = new javax.swing.JButton();
        jScrollPane27 = new javax.swing.JScrollPane();
        jTable9 = new javax.swing.JTable();
        jLabel56 = new javax.swing.JLabel();
        jLabel57 = new javax.swing.JLabel();
        jLabel58 = new javax.swing.JLabel();
        jLabel59 = new javax.swing.JLabel();
        jComboBox7 = new javax.swing.JComboBox<>();
        jComboBox8 = new javax.swing.JComboBox<>();
        jComboBox9 = new javax.swing.JComboBox<>();
        jLabel60 = new javax.swing.JLabel();
        jLabel61 = new javax.swing.JLabel();
        jLabel62 = new javax.swing.JLabel();
        jScrollPane25 = new javax.swing.JScrollPane();
        jTextPane15 = new javax.swing.JTextPane();
        jDateChooser6 = new com.toedter.calendar.JDateChooser();


        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setText("Tổng Quát");

        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Theo dõi nhanh tình hình sách, độc giả và các phiếu mượn đang diễn ra trong thư viện.");

        jPanel10.setBackground(new java.awt.Color(153, 204, 255));
        jPanel10.setForeground(new java.awt.Color(204, 204, 204));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel3.setText("0");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Đầu Sách");

        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Trong Kho");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
                jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel10Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel3)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel5))
                                .addContainerGap(108, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
                jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel10Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel5)
                                .addContainerGap(48, Short.MAX_VALUE))
        );

        jPanel11.setBackground(new java.awt.Color(153, 204, 255));
        jPanel11.setForeground(new java.awt.Color(204, 204, 204));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel6.setText("0");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setText("Đang Mượn");

        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setText("Phiếu chưa trả");

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
                jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel11Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel6)
                                        .addComponent(jLabel7)
                                        .addComponent(jLabel8))
                                .addContainerGap(86, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
                jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel11Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel8)
                                .addContainerGap(48, Short.MAX_VALUE))
        );

        jPanel12.setBackground(new java.awt.Color(153, 204, 255));
        jPanel12.setForeground(new java.awt.Color(204, 204, 204));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel9.setText("0");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel10.setText("Độc Giả");

        jLabel11.setForeground(new java.awt.Color(102, 102, 102));
        jLabel11.setText("Đã đăng ký");

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
                jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel12Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel9)
                                        .addComponent(jLabel10)
                                        .addComponent(jLabel11))
                                .addContainerGap(121, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
                jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel12Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel10)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel11)
                                .addContainerGap(48, Short.MAX_VALUE))
        );

        jPanel13.setBackground(new java.awt.Color(153, 204, 255));
        jPanel13.setForeground(new java.awt.Color(204, 204, 204));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel12.setText("0");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel13.setText("Tiền Phạt");

        jLabel14.setForeground(new java.awt.Color(102, 102, 102));
        jLabel14.setText("VNĐ đã thu");

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
                jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel13Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel12)
                                        .addComponent(jLabel13)
                                        .addComponent(jLabel14))
                                .addContainerGap(106, Short.MAX_VALUE))
        );
        jPanel13Layout.setVerticalGroup(
                jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel13Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel14)
                                .addContainerGap(48, Short.MAX_VALUE))
        );

        jPanel14.setBackground(new java.awt.Color(153, 204, 255));
        jPanel14.setForeground(new java.awt.Color(204, 204, 204));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel15.setText("0");

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel16.setText("Quá Hạn");

        jLabel17.setForeground(new java.awt.Color(102, 102, 102));
        jLabel17.setText("Cần nhắc trả");

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
                jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel14Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel15)
                                        .addComponent(jLabel16)
                                        .addComponent(jLabel17))
                                .addContainerGap(112, Short.MAX_VALUE))
        );
        jPanel14Layout.setVerticalGroup(
                jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel14Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel15)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel16)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel17)
                                .addContainerGap(48, Short.MAX_VALUE))
        );

        jPanel15.setBackground(new java.awt.Color(153, 204, 255));

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel18.setText("Phiếu mượn gần nhất");

        jButton1.setBackground(new java.awt.Color(153, 204, 255));
        jButton1.setText("Xem thêm");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(jLabel18)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton1)
                                .addGap(23, 23, 23))
        );
        jPanel1Layout.setVerticalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 27, Short.MAX_VALUE)
                                                .addGap(2, 2, 2))
                                        .addComponent(jLabel18, javax.swing.GroupLayout.Alignment.LEADING))
                                .addGap(8, 8, 8))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null, null, null},
                        {null, null, null, null, null},
                        {null, null, null, null, null},
                        {null, null, null, null, null}
                },
                new String [] {
                        "Mã Phiếu", "Độc Giả", "Ngày Mượn", "Hạn Trả", "Trạng Thái"
                }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
                jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel15Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jScrollPane1))
                                .addContainerGap())
        );
        jPanel15Layout.setVerticalGroup(
                jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel15Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jButton2.setBackground(new java.awt.Color(153, 204, 255));
        jButton2.setText("Đăng Xuất");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jLabel19.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel19.setText("Nguyễn văn a");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
                jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel2)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                .addGroup(jPanel2Layout.createSequentialGroup()
                                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                                .addGroup(jPanel2Layout.createSequentialGroup()
                                                                        .addGap(0, 27, Short.MAX_VALUE)
                                                                        .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addGap(18, 18, 18)
                                                                        .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addGap(28, 28, 28)
                                                                        .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addGap(37, 37, 37)
                                                                        .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addGap(36, 36, 36)
                                                                        .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                .addGroup(jPanel2Layout.createSequentialGroup()
                                                                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                                .addGroup(jPanel2Layout.createSequentialGroup()
                                                                                        .addGap(6, 6, 6)
                                                                                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                                .addComponent(jLabel19))))
                                                        .addGap(24, 24, 24))
                                                .addGroup(jPanel2Layout.createSequentialGroup()
                                                        .addGap(12, 12, 12)
                                                        .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
                jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                                .addComponent(jLabel19)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                                .addComponent(jLabel2)
                                .addGap(18, 18, 18)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(78, Short.MAX_VALUE))
        );

        jTabbedPane7.addTab("Tổng quan", jPanel2);

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel20.setText("Quản lý sách");

        jLabel21.setForeground(new java.awt.Color(102, 102, 102));
        jLabel21.setText("Thông tin đầu sách, nhà xuất bản, tác giả và thể loại của từng cuốn.");

        jPanel7.setBackground(new java.awt.Color(153, 204, 255));

        jLabel22.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel22.setText("Danh sách quyển sách ");

        jScrollPane2.setViewportView(jTextPane1);

        jButton3.setText("Tìm kiếm");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
                jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel7Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel22)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 641, Short.MAX_VALUE)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton3)
                                .addGap(21, 21, 21))
        );
        jPanel7Layout.setVerticalGroup(
                jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel7Layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel22)
                                        .addGroup(jPanel7Layout.createSequentialGroup()
                                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jButton3)
                                                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(1, 1, 1)))
                                .addContainerGap(23, Short.MAX_VALUE))
        );

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null, null, null, null},
                        {null, null, null, null, null, null},
                        {null, null, null, null, null, null},
                        {null, null, null, null, null, null}
                },
                new String [] {
                        "Mã", "Tên Sách", "Nhà xuất bản", "Năm xuất bản", "Tác Giả", "Thể Loại"
                }
        ));
        jScrollPane3.setViewportView(jTable2);
        if (jTable2.getColumnModel().getColumnCount() > 0) {
            jTable2.getColumnModel().getColumn(3).setResizable(false);
            jTable2.getColumnModel().getColumn(4).setResizable(false);
            jTable2.getColumnModel().getColumn(5).setResizable(false);
        }

        jButton4.setBackground(new java.awt.Color(153, 204, 255));
        jButton4.setText("Sửa sách");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        jButton5.setBackground(new java.awt.Color(153, 204, 255));
        jButton5.setText("Xóa sách");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        jButton6.setBackground(new java.awt.Color(153, 204, 255));
        jButton6.setText("Thêm mới");
        jButton6.addActionListener(this::jButton6ActionPerformed);

        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel37.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel37.setText("Thể loại:");

        jComboBox4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jScrollPane18.setViewportView(jTextPane10);

        jScrollPane19.setViewportView(jTextPane11);

        jLabel38.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel38.setText("Tên sách:");

        jLabel39.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel39.setText("Năm xuất bản:");

        jLabel40.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel40.setText("Tác giả:");

        jLabel41.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel41.setText("Nhà xuất bản:");

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
                jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                                .addContainerGap()
                                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(jScrollPane3)
                                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jLabel21))
                                                                .addGap(0, 0, Short.MAX_VALUE))
                                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                                                .addGap(6, 6, 6)
                                                                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addGap(354, 354, 354)
                                                                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addGap(15, 15, 15))))
                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                                .addGap(71, 71, 71)
                                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel38)
                                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                                                .addComponent(jLabel41)
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jScrollPane18, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                                                .addComponent(jLabel39)
                                                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                                                                .addGap(294, 294, 294)
                                                                                .addComponent(jLabel40)
                                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                                .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                                                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                                                                                .addGap(1, 1, 1)
                                                                                                .addComponent(jScrollPane19, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                                .addGap(99, 99, 99))
                                                                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                                                .addComponent(jLabel37)))
                                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                                .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                                .addGap(0, 0, Short.MAX_VALUE)))
                                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
                jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(23, 23, 23)
                                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel21)
                                .addGap(18, 18, 18)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                .addComponent(jScrollPane18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel38, javax.swing.GroupLayout.Alignment.LEADING))
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jLabel40)
                                                .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(12, 12, 12)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel41)
                                        .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(11, 11, 11)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel39)
                                        .addComponent(jScrollPane19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jLabel37)
                                                .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(18, 18, 18)
                                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 282, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(56, Short.MAX_VALUE))
        );

        jTabbedPane7.addTab("Sách", jPanel3);

        jButton7.setBackground(new java.awt.Color(153, 204, 255));
        jButton7.setText("Xóa độc giả");
        jButton7.addActionListener(this::jButton7ActionPerformed);

        jLabel23.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel23.setText("Quản lý độc giả");

        jButton8.setBackground(new java.awt.Color(153, 204, 255));
        jButton8.setText("Thêm mới");
        jButton8.addActionListener(this::jButton8ActionPerformed);

        jLabel24.setForeground(new java.awt.Color(102, 102, 102));
        jLabel24.setText("Hồ sơ độc giả, ngày đăng ký, ngày hết hạn thẻ và trạng thái hoạt động.");

        jPanel8.setBackground(new java.awt.Color(153, 204, 255));

        jLabel25.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel25.setText("Danh sách quyển sách ");

        jScrollPane4.setViewportView(jTextPane2);

        jButton9.setText("Tìm kiếm");
        jButton9.addActionListener(this::jButton9ActionPerformed);

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
                jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel8Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel25)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 641, Short.MAX_VALUE)
                                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton9)
                                .addGap(21, 21, 21))
        );
        jPanel8Layout.setVerticalGroup(
                jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel25)
                                        .addGroup(jPanel8Layout.createSequentialGroup()
                                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jButton9)
                                                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(1, 1, 1)))
                                .addContainerGap(23, Short.MAX_VALUE))
        );

        jTable3.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null, null, null, null, null, null, null, null},
                        {null, null, null, null, null, null, null, null, null, null},
                        {null, null, null, null, null, null, null, null, null, null},
                        {null, null, null, null, null, null, null, null, null, null}
                },
                new String [] {
                        "Mã", "Họ tên", "Ngày sinh", "Địa chỉ", "Giới tính", "SĐT", "Email", "Ngày đăng ký", "Ngày hết hạn", "Trạng thái"
                }
        ));
        jScrollPane5.setViewportView(jTable3);
        if (jTable3.getColumnModel().getColumnCount() > 0) {
            jTable3.getColumnModel().getColumn(3).setResizable(false);
            jTable3.getColumnModel().getColumn(4).setResizable(false);
            jTable3.getColumnModel().getColumn(5).setResizable(false);
        }

        jButton10.setBackground(new java.awt.Color(153, 204, 255));
        jButton10.setText("Sửa độc giả");
        jButton10.addActionListener(this::jButton10ActionPerformed);

        jLabel42.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel42.setText("Địa chỉ:");

        jLabel43.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel43.setText("Ngày sinh:");

        jLabel44.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel44.setText("Ngày đăng ký:");

        jLabel45.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel45.setText("Họ tên:");

        jScrollPane22.setViewportView(jTextPane13);

        jLabel46.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel46.setText("Giới tính:");

        jScrollPane23.setViewportView(jTextPane4);

        jLabel47.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel47.setText("Trạng thái:");

        jLabel48.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel48.setText("Ngày hết hạn:");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jScrollPane20.setViewportView(jTextPane5);

        jLabel49.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel49.setText("SĐT:");

        jComboBox10.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
                jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addGap(95, 95, 95)
                                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                                .addGroup(jPanel4Layout.createSequentialGroup()
                                                                        .addComponent(jLabel46)
                                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                        .addComponent(jComboBox10, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                        .addComponent(jLabel42)
                                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                                        .addComponent(jScrollPane23, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                .addGroup(jPanel4Layout.createSequentialGroup()
                                                                        .addComponent(jLabel45)
                                                                        .addGap(18, 18, 18)
                                                                        .addComponent(jScrollPane22, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                        .addComponent(jLabel43)
                                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                        .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                                .addComponent(jLabel47)
                                                                .addGap(7, 7, 7)
                                                                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                .addGap(18, 18, 18)
                                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                                .addComponent(jLabel44)
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jLabel48)
                                                                        .addComponent(jLabel49))
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                                        .addComponent(jDateChooser3, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jScrollPane20, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                                .addGap(0, 0, Short.MAX_VALUE))
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addContainerGap()
                                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jLabel24))
                                                                .addGap(0, 760, Short.MAX_VALUE))
                                                        .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(jScrollPane5, javax.swing.GroupLayout.Alignment.TRAILING)))
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addGap(37, 37, 37)
                                                .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(326, 326, 326)
                                                .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
                jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addGap(126, 126, 126)
                                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel45)
                                                        .addComponent(jScrollPane22, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel43))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel42)
                                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                                .addComponent(jLabel48)
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                                .addComponent(jLabel49))
                                                        .addComponent(jScrollPane23, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                                        .addComponent(jLabel46)
                                                                        .addComponent(jComboBox10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                .addGap(6, 6, 6)
                                                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                                        .addComponent(jLabel47)
                                                                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addGap(23, 23, 23)
                                                .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel24)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel44)))
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addGap(158, 158, 158)
                                                .addComponent(jDateChooser3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(14, 14, 14)
                                                .addComponent(jScrollPane20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(129, Short.MAX_VALUE))
        );

        jTabbedPane7.addTab("Độc giả", jPanel4);

        jTable4.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null, null, null},
                        {null, null, null, null, null},
                        {null, null, null, null, null},
                        {null, null, null, null, null}
                },
                new String [] {
                        "Mã", "Độc Giả", "Ngày Mượn", "Hạn Trả", "Trạng Thái"
                }
        ));
        jScrollPane6.setViewportView(jTable4);
        if (jTable4.getColumnModel().getColumnCount() > 0) {
            jTable4.getColumnModel().getColumn(3).setResizable(false);
            jTable4.getColumnModel().getColumn(4).setResizable(false);
            jTable4.getColumnModel().getColumn(4).setHeaderValue("Trạng Thái");
        }

        jButton11.setBackground(new java.awt.Color(153, 204, 255));
        jButton11.setText("Xóa phiếu mượn");
        jButton11.addActionListener(this::jButton11ActionPerformed);

        jButton12.setBackground(new java.awt.Color(153, 204, 255));
        jButton12.setText("Sửa phiếu mượn");
        jButton12.addActionListener(this::jButton12ActionPerformed);

        jLabel26.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel26.setText("Mượn trả sách");

        jButton13.setBackground(new java.awt.Color(153, 204, 255));
        jButton13.setText("Thêm mới");
        jButton13.addActionListener(this::jButton13ActionPerformed);

        jLabel27.setForeground(new java.awt.Color(102, 102, 102));
        jLabel27.setText("Lập phiếu mượn, theo dõi hạn trả và theo dõi tình trạng trả sách");

        jPanel9.setBackground(new java.awt.Color(153, 204, 255));

        jLabel28.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel28.setText("Phiếu Mượn");

        jScrollPane7.setViewportView(jTextPane3);

        jButton14.setText("Tìm kiếm");
        jButton14.addActionListener(this::jButton14ActionPerformed);

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
                jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel9Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel28)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton14)
                                .addGap(21, 21, 21))
        );
        jPanel9Layout.setVerticalGroup(
                jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel9Layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel28)
                                        .addGroup(jPanel9Layout.createSequentialGroup()
                                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jButton14)
                                                        .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(1, 1, 1)))
                                .addContainerGap(23, Short.MAX_VALUE))
        );

        jComboBox5.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel51.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel51.setText("Hạn Trả:");

        jLabel53.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel53.setText("Trạng Thái:");

        jLabel54.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel54.setText("Độc Giả:");

        jLabel55.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel55.setText("Ngày Mượn:");

        jComboBox6.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
                jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel5Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel5Layout.createSequentialGroup()
                                                .addComponent(jLabel27)
                                                .addGap(0, 0, Short.MAX_VALUE))
                                        .addGroup(jPanel5Layout.createSequentialGroup()
                                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(jPanel5Layout.createSequentialGroup()
                                                                .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                .addGap(0, 863, Short.MAX_VALUE))
                                                        .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(jScrollPane6, javax.swing.GroupLayout.Alignment.TRAILING))
                                                .addContainerGap())))
                        .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(99, 99, 99)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel5Layout.createSequentialGroup()
                                                .addComponent(jLabel54)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jComboBox6, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel5Layout.createSequentialGroup()
                                                .addComponent(jLabel51)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jDateChooser5, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel5Layout.createSequentialGroup()
                                                .addComponent(jLabel53)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(jComboBox5, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel5Layout.createSequentialGroup()
                                                .addComponent(jLabel55)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jDateChooser4, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(290, 290, 290))
                        .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(jButton13, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(363, 363, 363)
                                .addComponent(jButton12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton11, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(22, 22, 22))
        );
        jPanel5Layout.setVerticalGroup(
                jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel5Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel27)
                                .addGap(18, 18, 18)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jLabel54)
                                                .addComponent(jComboBox6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel55))
                                        .addComponent(jDateChooser4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel51)
                                        .addComponent(jDateChooser5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jLabel53)
                                                .addComponent(jComboBox5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(18, 18, 18)
                                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jButton13, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jButton12, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jButton11, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(130, Short.MAX_VALUE))
        );

        jTabbedPane7.addTab("Mượn trả", jPanel5);

        jButton21.setBackground(new java.awt.Color(153, 204, 255));
        jButton21.setText("Xóa tác giả");
        jButton21.addActionListener(this::jButton21ActionPerformed);

        jTable6.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null},
                        {null, null},
                        {null, null},
                        {null, null}
                },
                new String [] {
                        "Mã", "Tên thể loại"
                }
        ));
        jScrollPane12.setViewportView(jTable6);

        jButton22.setBackground(new java.awt.Color(153, 204, 255));
        jButton22.setText("Sửa tác giả");
        jButton22.addActionListener(this::jButton22ActionPerformed);

        jLabel32.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel32.setText("Danh mục");

        jButton23.setBackground(new java.awt.Color(153, 204, 255));
        jButton23.setText("Thêm mới");
        jButton23.addActionListener(this::jButton23ActionPerformed);

        jButton24.setBackground(new java.awt.Color(153, 204, 255));
        jButton24.setText("Xóa thể loại");
        jButton24.addActionListener(this::jButton24ActionPerformed);

        jLabel33.setForeground(new java.awt.Color(102, 102, 102));
        jLabel33.setText("Quản lý tác giả, thể loại và nhà xuất bản dùng chung cho toàn bộ kho sách.");

        jButton25.setBackground(new java.awt.Color(153, 204, 255));
        jButton25.setText("Sửa thể loại");
        jButton25.addActionListener(this::jButton25ActionPerformed);

        jPanel19.setBackground(new java.awt.Color(153, 204, 255));

        jLabel34.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel34.setText("Tác Giả");

        jScrollPane13.setViewportView(jTextPane7);

        jButton26.setText("Tìm kiếm");
        jButton26.addActionListener(this::jButton26ActionPerformed);

        javax.swing.GroupLayout jPanel19Layout = new javax.swing.GroupLayout(jPanel19);
        jPanel19.setLayout(jPanel19Layout);
        jPanel19Layout.setHorizontalGroup(
                jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel19Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel34)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jScrollPane13, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton26)
                                .addGap(21, 21, 21))
        );
        jPanel19Layout.setVerticalGroup(
                jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel19Layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel34)
                                        .addGroup(jPanel19Layout.createSequentialGroup()
                                                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jButton26)
                                                        .addComponent(jScrollPane13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(1, 1, 1)))
                                .addContainerGap(23, Short.MAX_VALUE))
        );

        jButton27.setBackground(new java.awt.Color(153, 204, 255));
        jButton27.setText("Thêm mới");
        jButton27.addActionListener(this::jButton27ActionPerformed);

        jPanel20.setBackground(new java.awt.Color(153, 204, 255));

        jLabel35.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel35.setText("Thể Loại");

        jScrollPane14.setViewportView(jTextPane8);

        jButton28.setText("Tìm kiếm");
        jButton28.addActionListener(this::jButton28ActionPerformed);

        javax.swing.GroupLayout jPanel20Layout = new javax.swing.GroupLayout(jPanel20);
        jPanel20.setLayout(jPanel20Layout);
        jPanel20Layout.setHorizontalGroup(
                jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel20Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel35)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jScrollPane14, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton28)
                                .addGap(21, 21, 21))
        );
        jPanel20Layout.setVerticalGroup(
                jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel20Layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel35)
                                        .addGroup(jPanel20Layout.createSequentialGroup()
                                                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jButton28)
                                                        .addComponent(jScrollPane14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(1, 1, 1)))
                                .addContainerGap(23, Short.MAX_VALUE))
        );

        jTable7.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null},
                        {null, null, null},
                        {null, null, null},
                        {null, null, null}
                },
                new String [] {
                        "Mã", "Tên Tác Giả", "Năm Sinh"
                }
        ));
        jScrollPane15.setViewportView(jTable7);

        jTable8.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null, null},
                        {null, null, null, null},
                        {null, null, null, null},
                        {null, null, null, null}
                },
                new String [] {
                        "Mã", "Tên nhà sản xuất", "Địa chỉ", "Email"
                }
        ));
        jScrollPane16.setViewportView(jTable8);
        if (jTable8.getColumnModel().getColumnCount() > 0) {
            jTable8.getColumnModel().getColumn(3).setResizable(false);
        }

        jButton29.setBackground(new java.awt.Color(153, 204, 255));
        jButton29.setText("Thêm mới");
        jButton29.addActionListener(this::jButton29ActionPerformed);

        jPanel21.setBackground(new java.awt.Color(153, 204, 255));

        jLabel36.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel36.setText("Nhà Xuất Bản");

        jScrollPane17.setViewportView(jTextPane9);

        jButton30.setText("Tìm kiếm");
        jButton30.addActionListener(this::jButton30ActionPerformed);

        javax.swing.GroupLayout jPanel21Layout = new javax.swing.GroupLayout(jPanel21);
        jPanel21.setLayout(jPanel21Layout);
        jPanel21Layout.setHorizontalGroup(
                jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel21Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel36)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jScrollPane17, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton30)
                                .addGap(21, 21, 21))
        );
        jPanel21Layout.setVerticalGroup(
                jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel21Layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel36)
                                        .addGroup(jPanel21Layout.createSequentialGroup()
                                                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jButton30)
                                                        .addComponent(jScrollPane17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(1, 1, 1)))
                                .addContainerGap(23, Short.MAX_VALUE))
        );

        jButton31.setBackground(new java.awt.Color(153, 204, 255));
        jButton31.setText("Xóa nhà xb");
        jButton31.addActionListener(this::jButton31ActionPerformed);

        jButton32.setBackground(new java.awt.Color(153, 204, 255));
        jButton32.setText("Sửa nhà xb");
        jButton32.addActionListener(this::jButton32ActionPerformed);

        jLabel63.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel63.setText("Tên tác giả:");

        jLabel64.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel64.setText("Năm sinh:");

        jLabel65.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel65.setText("Quê quán:");

        jScrollPane28.setViewportView(jTextPane17);

        jScrollPane29.setViewportView(jTextPane18);

        jScrollPane30.setViewportView(jTextPane19);

        jScrollPane31.setViewportView(jTextPane20);

        jLabel66.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel66.setText("Tên thể loại:");

        jScrollPane32.setViewportView(jTextPane21);

        jLabel67.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel67.setText("Điện thoại:");

        jScrollPane33.setViewportView(jTextPane22);

        jScrollPane34.setViewportView(jTextPane23);

        jLabel68.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel68.setText("Tên nhà xb:");

        jLabel69.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel69.setText("Địa chỉ:");

        jLabel70.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel70.setText("Email:");

        jScrollPane35.setViewportView(jTextPane24);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
                jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel6Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                .addComponent(jLabel33)
                                                .addGap(0, 0, Short.MAX_VALUE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                                                .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addContainerGap(869, Short.MAX_VALUE))
                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jScrollPane16)
                                                        .addComponent(jPanel21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(jPanel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(jPanel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(jScrollPane12)
                                                        .addComponent(jScrollPane15))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jButton23, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jButton27, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jButton29, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                .addGap(32, 32, 32)
                                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                                                .addComponent(jButton32, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addGap(18, 18, 18)
                                                                                .addComponent(jButton31, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                                                .addComponent(jButton22)
                                                                                .addGap(30, 30, 30)
                                                                                .addComponent(jButton21, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                                                .addComponent(jButton25, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                                                .addComponent(jButton24, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jLabel65)
                                                                        .addComponent(jLabel63)
                                                                        .addComponent(jLabel64))
                                                                .addGap(35, 35, 35)
                                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jScrollPane28, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jScrollPane29, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jScrollPane30, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                                .addComponent(jLabel66)
                                                                .addGap(35, 35, 35)
                                                                .addComponent(jScrollPane31, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jLabel67)
                                                                        .addComponent(jLabel68)
                                                                        .addComponent(jLabel69)
                                                                        .addComponent(jLabel70))
                                                                .addGap(35, 35, 35)
                                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jScrollPane32, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jScrollPane33, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jScrollPane35, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jScrollPane34, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                                .addGap(24, 24, 24))))
        );
        jPanel6Layout.setVerticalGroup(
                jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel6Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel33)
                                                .addGap(18, 18, 18)
                                                .addComponent(jPanel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jScrollPane15, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jLabel63)
                                                                        .addComponent(jScrollPane28, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                .addGap(12, 12, 12)
                                                                .addComponent(jLabel64))
                                                        .addComponent(jScrollPane29, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(13, 13, 13)
                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel65)
                                                        .addComponent(jScrollPane30, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(20, 20, 20)
                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(jButton21, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jButton22, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jButton23, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jPanel20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel66)
                                                        .addComponent(jScrollPane31, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(jButton27, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jButton25, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jButton24, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                .addComponent(jPanel21, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jScrollPane16, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jLabel68)
                                                                        .addComponent(jScrollPane33, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                                .addGap(12, 12, 12)
                                                                .addComponent(jLabel69))
                                                        .addComponent(jScrollPane35, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(13, 13, 13)
                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel67)
                                                        .addComponent(jScrollPane34, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel70)
                                                        .addComponent(jScrollPane32, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(jButton29, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jButton32, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jButton31, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane7.addTab("Danh mục", jPanel6);

        jButton35.setBackground(new java.awt.Color(153, 204, 255));
        jButton35.setText("Xóa ct phiếu");
        jButton35.addActionListener(this::jButton35ActionPerformed);

        jButton36.setBackground(new java.awt.Color(153, 204, 255));
        jButton36.setText("Sửa ct phiếu");
        jButton36.addActionListener(this::jButton36ActionPerformed);

        jButton37.setBackground(new java.awt.Color(153, 204, 255));
        jButton37.setText("Thêm mới");
        jButton37.addActionListener(this::jButton37ActionPerformed);

        jPanel25.setBackground(new java.awt.Color(153, 204, 255));

        jLabel52.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel52.setText("Chi Tiết Phiếu Mượn ");

        jScrollPane26.setViewportView(jTextPane16);

        jButton38.setText("Tìm kiếm");
        jButton38.addActionListener(this::jButton38jButton20ActionPerformed);

        javax.swing.GroupLayout jPanel25Layout = new javax.swing.GroupLayout(jPanel25);
        jPanel25.setLayout(jPanel25Layout);
        jPanel25Layout.setHorizontalGroup(
                jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel25Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel52)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jScrollPane26, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton38)
                                .addGap(21, 21, 21))
        );
        jPanel25Layout.setVerticalGroup(
                jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel25Layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel52)
                                        .addGroup(jPanel25Layout.createSequentialGroup()
                                                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jButton38)
                                                        .addComponent(jScrollPane26, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(1, 1, 1)))
                                .addContainerGap(33, Short.MAX_VALUE))
        );

        jTable9.setModel(new javax.swing.table.DefaultTableModel(
                new Object [][] {
                        {null, null, null, null, null, null},
                        {null, null, null, null, null, null},
                        {null, null, null, null, null, null},
                        {null, null, null, null, null, null}
                },
                new String [] {
                        "Mã", "Mã Phiếu Mượn", "Sách", "Ngày Trả Thực Tế", "Tình Trạng Khi Trả", "Tiền Phạt"
                }
        ));
        jScrollPane27.setViewportView(jTable9);
        if (jTable9.getColumnModel().getColumnCount() > 0) {
            jTable9.getColumnModel().getColumn(3).setResizable(false);
            jTable9.getColumnModel().getColumn(4).setResizable(false);
            jTable9.getColumnModel().getColumn(4).setHeaderValue("Trạng Thái");
            jTable9.getColumnModel().getColumn(5).setResizable(false);
            jTable9.getColumnModel().getColumn(5).setHeaderValue("Tiền Phạt");
        }

        jLabel56.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel56.setText("Tình trạng sách");

        jLabel57.setForeground(new java.awt.Color(102, 102, 102));
        jLabel57.setText("Lập phiếu mượn, theo dõi hạn trả và theo dõi tình trạng trả sách");

        jLabel58.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel58.setText("Mã phiếu mượn:");

        jLabel59.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel59.setText("Sách:");

        jComboBox7.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jComboBox8.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jComboBox9.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel60.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel60.setText("Ngày trả thực tế:");

        jLabel61.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel61.setText("Tình trạng trả:");

        jLabel62.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel62.setText("Tiền phạt:");

        jScrollPane25.setViewportView(jTextPane15);

        javax.swing.GroupLayout jPanel22Layout = new javax.swing.GroupLayout(jPanel22);
        jPanel22.setLayout(jPanel22Layout);
        jPanel22Layout.setHorizontalGroup(
                jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel22Layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel22Layout.createSequentialGroup()
                                                .addGap(15, 15, 15)
                                                .addComponent(jButton37, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(jButton36, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(366, 366, 366)
                                                .addComponent(jButton35, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(39, 39, 39))
                                        .addComponent(jScrollPane27)
                                        .addComponent(jPanel25, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(jPanel22Layout.createSequentialGroup()
                                                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel57)
                                                        .addComponent(jLabel56, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGroup(jPanel22Layout.createSequentialGroup()
                                                                .addGap(95, 95, 95)
                                                                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jLabel58)
                                                                        .addComponent(jLabel59)
                                                                        .addComponent(jLabel62))
                                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                                        .addComponent(jComboBox9, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jComboBox7, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(jScrollPane25, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                                .addGap(27, 27, 27)
                                                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel60)
                                                        .addComponent(jLabel61))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jComboBox8, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jDateChooser6, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(0, 275, Short.MAX_VALUE)))
                                .addContainerGap())
        );
        jPanel22Layout.setVerticalGroup(
                jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel22Layout.createSequentialGroup()
                                .addGap(33, 33, 33)
                                .addComponent(jLabel56, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel57)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jDateChooser6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jLabel58, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jComboBox7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel60)))
                                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel22Layout.createSequentialGroup()
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(jLabel59))
                                        .addGroup(jPanel22Layout.createSequentialGroup()
                                                .addGap(10, 10, 10)
                                                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(jComboBox9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel61)
                                                        .addComponent(jComboBox8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jScrollPane25, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel62))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jPanel25, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane27, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jButton37, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jButton36, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jButton35, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(112, Short.MAX_VALUE))
        );

        jTabbedPane7.addTab("Tình trạng sách", jPanel22);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING
                ).addComponent(
                        jTabbedPane7,
                        javax.swing.GroupLayout.DEFAULT_SIZE,
                        javax.swing.GroupLayout.DEFAULT_SIZE,
                        Short.MAX_VALUE
                )
        );

// Chiều dọc
        layout.setVerticalGroup(
                layout.createParallelGroup(
                        javax.swing.GroupLayout.Alignment.LEADING
                ).addComponent(
                        jTabbedPane7,
                        javax.swing.GroupLayout.DEFAULT_SIZE,
                        javax.swing.GroupLayout.DEFAULT_SIZE,
                        Short.MAX_VALUE
                )
        );

        pack();
    }// </editor-fold>

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        downtablebook(jTextPane1.getText());
    }

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {
        if (idBookChoose == null) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một cuốn sách trong bảng để sửa.");
            return;
        }
        BookDTO dto = readForm();
        if (dto == null) {
            return;
        }
        dto.setId(idBookChoose);
        dto.setBooktitle(booktitlecu);
        dto.setRole(rolecu);
        try {
            bookService.updateBook(idBookChoose, dto);
            JOptionPane.showMessageDialog(this, "Đã cập nhật sách.");
            downtablebook(jTextPane1.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không sửa được: " + ex.getMessage());
        }
    }

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {
        if (idBookChoose == null) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một cuốn sách trong bảng để xóa.");
            return;
        }
        int chon = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa sách mã " + idBookChoose + "?", "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);
        if (chon != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            bookService.deleteBook(idBookChoose);
            JOptionPane.showMessageDialog(this, "Đã xóa sách.");
            downtablebook(jTextPane1.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Không xóa được sách này. Có thể sách đang nằm trong một phiếu mượn.\n" + ex.getMessage());
        }
    }

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {
        BookDTO dto = readForm();
        if (dto == null) {
            return;
        }
        try {
            bookService.insertBook(dto);
            JOptionPane.showMessageDialog(this, "Đã thêm sách.");
            downtablebook(jTextPane1.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không thêm được: " + ex.getMessage());
        }
    }

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {
        if (idReaderChoose == null) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một độc giả trong bảng để xóa.");
            return;
        }
        int chon = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa độc giả mã " + idReaderChoose + "?", "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);
        if (chon != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            readerSevice.deleteReader(idReaderChoose);
            JOptionPane.showMessageDialog(this, "Đã xóa độc giả.");
            downtablereader(jTextPane2.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Không xóa được độc giả này" + ex.getMessage());
        }
    }

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {
        ReaderDTO dto = readFormReader();
        if (dto == null) {
            return;
        }
        try {
            readerSevice.isnsertReader(dto);
            JOptionPane.showMessageDialog(this, "Đã thêm độc giả.");
            downtablereader(jTextPane2.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không thêm được: " + ex.getMessage());
        }
    }

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {
        downtablereader(jTextPane2.getText());
    }

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {
        if(idReaderChoose == null){
            JOptionPane.showMessageDialog(this,"Hãy chọn một độc giả để sửa");
            return;
        }
        ReaderDTO dto = readFormReader();
        if(dto == null){
            return;
        }
        dto.setId(idReaderChoose);
        try{
            readerSevice.updateReader(dto);
            JOptionPane.showMessageDialog(this, "Đã cập nhật độc giả.");
            downtablereader(jTextPane2.getText());
        }catch(Exception ex){
            JOptionPane.showMessageDialog(this,"Không sửa được");
        }
    }

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {
        if (idLoanChoose == null) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một phiếu mượn trong bảng để xóa.");
            return;
        }
        int chon = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa phiếu mượn mã " + idLoanChoose + "?", "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);
        if (chon != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            loanSevice.deleteLoan(idLoanChoose);
            JOptionPane.showMessageDialog(this, "Đã xóa phiếu mượn.");
            downtablereader(jTextPane3.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Không xóa được phiếu mượn này" + ex.getMessage());
        }
    }

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {
        if (idLoanChoose == null) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một phiếu mượn trong bảng để sửa.");
            return;
        }
        LoanDTO dto = readFormloan();
        if (dto == null) {
            return;
        }
        dto.setId(idLoanChoose);
        try {
            loanSevice.updateLoan(idLoanChoose,dto);
            JOptionPane.showMessageDialog(this, "Đã cập nhật phiếu mượn.");
            downtableloan(jTextPane3.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không sửa được: " + ex.getMessage());
        }
    }

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {
        LoanDTO dto = readFormloan();
        if (dto == null) {
            return;
        }
        try {
            loanSevice.insertLoan(dto);
            JOptionPane.showMessageDialog(this, "Đã thêm phiếu mượn.");
            downtableloan(jTextPane3.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không thêm được: " + ex.getMessage());
        }
    }

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {
        downtableloan(jTextPane3.getText());
    }

    private void jButton21ActionPerformed(java.awt.event.ActionEvent evt) {
        if (idauthorchoose == null) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một tác giả trong bảng để xóa.");
            return;
        }
        int chon = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa phiếu mượn mã " + idauthorchoose + "?", "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);
        if (chon != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            authorSevice.deleteAuthor(idauthorchoose);
            JOptionPane.showMessageDialog(this, "Đã xóa tác giả.");
            downtableauthor(jTextPane7.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Không xóa được tác giả này" + ex.getMessage());
        }
    }

    private void jButton22ActionPerformed(java.awt.event.ActionEvent evt) {
        if (idauthorchoose == null) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một tác giả trong bảng để sửa.");
            return;
        }
        AuthorDTO dto = readFormauthor();
        if (dto == null) {
            return;
        }
        dto.setId(idauthorchoose);
        try {
            authorSevice.updateAuthor(idauthorchoose,dto);
            JOptionPane.showMessageDialog(this, "Đã cập nhật tác giả.");
            downtableauthor(jTextPane7.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không sửa được: " + ex.getMessage());
        }
    }

    private void jButton23ActionPerformed(java.awt.event.ActionEvent evt) {
        AuthorDTO dto = readFormauthor();
        if (dto == null) {
            return;
        }
        try {
            authorSevice.insertAuthor(dto);
            JOptionPane.showMessageDialog(this, "Đã thêm tác giả.");
            downtableauthor(jTextPane7.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không thêm được: " + ex.getMessage());
        }
    }

    private void jButton24ActionPerformed(java.awt.event.ActionEvent evt) {
        if (idcategorychoose== null) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một thể loại trong bảng để xóa.");
            return;
        }
        int chon = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa thể loại mã " + idcategorychoose + "?", "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);
        if (chon != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            categorySevice.deleteCategory(idcategorychoose);
            JOptionPane.showMessageDialog(this, "Đã xóa thể loại.");
            dowtablecategory(jTextPane8.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Không xóa được thể loại này" + ex.getMessage());
        }
    }

    private void jButton25ActionPerformed(java.awt.event.ActionEvent evt) {
        if (idcategorychoose == null) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một thể loại trong bảng để sửa.");
            return;
        }
        CategoryDTO dto = readFormcategory();
        if (dto == null) {
            return;
        }
        dto.setId(idcategorychoose);
        try {
            categorySevice.updateCategory(
                    idcategorychoose,dto
            );
            JOptionPane.showMessageDialog(this, "Đã cập nhật thể loại.");
            dowtablecategory(jTextPane8.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không sửa được: " + ex.getMessage());
        }
    }

    private void jButton26ActionPerformed(java.awt.event.ActionEvent evt) {
        downtableauthor(jTextPane7.getText());
    }

    private void jButton27ActionPerformed(java.awt.event.ActionEvent evt) {
        CategoryDTO dto = readFormcategory();
        if (dto == null) {
            return;
        }
        try {
            categorySevice.insertCategory(dto);
            JOptionPane.showMessageDialog(this, "Đã thêm thể loại.");
            dowtablecategory(jTextPane8.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không thêm được: " + ex.getMessage());
        }
    }

    private void jButton28ActionPerformed(java.awt.event.ActionEvent evt) {

        dowtablecategory(jTextPane8.getText());
    }

    private void jButton29ActionPerformed(java.awt.event.ActionEvent evt) {
        PublishDTO dto = readFormPublisher();
        if (dto == null) {
            return;
        }
        try {
            publishersevice.insertPublisher(dto);
            JOptionPane.showMessageDialog(this, "Đã thêm nhà sản xuất.");
            downTablePublisher(jTextPane9.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không thêm được: " + ex.getMessage());
        }
    }

    private void jButton30ActionPerformed(java.awt.event.ActionEvent evt) {
        downTablePublisher(jTextPane9.getText());
    }

    private void jButton31ActionPerformed(java.awt.event.ActionEvent evt) {
        if (idpublisherchoose == null) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một nhà xuất bản trong bảng để xóa.");
            return;
        }
        int chon = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa phiếu mượn mã " + idpublisherchoose + "?", "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);
        if (chon != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            publishersevice.deletePublisher(idpublisherchoose);
            JOptionPane.showMessageDialog(this, "Đã xóa nhà xuất bản.");
            downTablePublisher(jTextPane9.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Không xóa được nhà xuất bản này" + ex.getMessage());
        }
    }

    private void jButton32ActionPerformed(java.awt.event.ActionEvent evt) {
        if (idpublisherchoose == null) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một nhà xuất bản trong bảng để sửa.");
            return;
        }
        PublishDTO dto = readFormPublisher();
        if (dto == null) {
            return;
        }
        dto.setId(idpublisherchoose);
        try {
            publishersevice.updatePublisher(idpublisherchoose,dto);
            JOptionPane.showMessageDialog(this, "Đã cập nhật nhà xuất bản.");
            downTablePublisher(jTextPane9.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không sửa được: " + ex.getMessage());
        }
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        int chon = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn đăng xuất?", "Đăng xuất",
                JOptionPane.YES_NO_OPTION);
        if (chon != JOptionPane.YES_OPTION) {
            return;
        }
        jLabel19.setText("");
        setVisible(false);
        new Login().setVisible(true);
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void jButton35ActionPerformed(java.awt.event.ActionEvent evt) {
        if (idloandetailchoose == null) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một chi tiết phiếu trong bảng để xóa.");
            return;
        }
        int chon = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa chi tiết phiếu mươn mã " + idloandetailchoose + "?", "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION);
        if (chon != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            loanDetailSevice.deleteLoanDetail(idloandetailchoose);
            JOptionPane.showMessageDialog(this, "Đã xóa chi tiết phiếu mượn.");
            downtableloandetail(jTextPane16.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Không xóa được chi tiết phiếu này" + ex.getMessage());
        }
    }

    private void jButton36ActionPerformed(java.awt.event.ActionEvent evt) {
        if (idloandetailchoose== null) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một phiếu chi tiết trong bảng để sửa.");
            return;
        }
        LoanDetailDTO dto = readFormloanDetail();
        if (dto == null) {
            return;
        }
        dto.setId(idloandetailchoose);
        try {
            loanDetailSevice.updateLoanDetail(dto);
            JOptionPane.showMessageDialog(this, "Đã cập nhật chi tiết phiếu.");
            downtableloandetail(jTextPane16.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không sửa được: " + ex.getMessage());
        }
    }

    private void jButton37ActionPerformed(java.awt.event.ActionEvent evt) {
        LoanDetailDTO dto = readFormloanDetail();
        if (dto == null) {
            return;
        }
        try {
            loanDetailSevice.insertLoanDetail(dto);
            JOptionPane.showMessageDialog(this, "Đã thêm chi tiết phiếu mượn.");
            downtableloandetail(jTextPane16.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không thêm được: " + ex.getMessage());
        }
    }

    private void jButton45ActionPerformed(java.awt.event.ActionEvent evt) {
        downtablestaff(jTextPane31.getText());
    }

    // Thêm mới
    private void jButton41ActionPerformed(java.awt.event.ActionEvent evt) {
        EmployeeDTO dto = readFormEmployee(true);
        if (dto == null) {
            return;
        }
        try {
            employeeService.insertEmployee(dto);
            JOptionPane.showMessageDialog(this, "Đã thêm nhân viên.");
            downtablestaff(jTextPane31.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không thêm được: " + ex.getMessage());
        }
    }

    // Cập nhật
    private void jButton39ActionPerformed(java.awt.event.ActionEvent evt) {
        if (idEmployeechoose == null) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một nhân viên trong bảng để sửa.");
            return;
        }
        EmployeeDTO dto = readFormEmployee(false);
        if (dto == null) {
            return;
        }
        dto.setId(idEmployeechoose);
        try {
            employeeService.updateEmployee(dto);
            JOptionPane.showMessageDialog(this, "Đã cập nhật nhân viên.");
            downtablestaff(jTextPane31.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không sửa được: " + ex.getMessage());
        }
    }
    private void jButton38jButton20ActionPerformed(java.awt.event.ActionEvent evt) {
        downtableloandetail(jTextPane16.getText());
    }
    // Xóa
    private void jButton33ActionPerformed(java.awt.event.ActionEvent evt) {
        if (idEmployeechoose == null) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một nhân viên trong bảng để xóa.");
            return;
        }
        int chon = JOptionPane.showConfirmDialog(this,
                "Bạn có chắc muốn xóa nhân viên mã " + idEmployeechoose + "?",
                "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
        if (chon != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            employeeService.deleteEmployee(idEmployeechoose);
            JOptionPane.showMessageDialog(this, "Đã xóa nhân viên.");
            downtablestaff(jTextPane31.getText());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Không xóa được nhân viên này (có thể đã lập phiếu mượn).\n" + ex.getMessage());
        }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see [http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html](http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html)
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Design().setVisible(true));
    }

    // Variables declaration - do not modify

    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton21;
    private javax.swing.JButton jButton22;
    private javax.swing.JButton jButton23;
    private javax.swing.JButton jButton24;
    private javax.swing.JButton jButton25;
    private javax.swing.JButton jButton26;
    private javax.swing.JButton jButton27;
    private javax.swing.JButton jButton28;
    private javax.swing.JButton jButton29;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton30;
    private javax.swing.JButton jButton31;
    private javax.swing.JButton jButton32;
    private javax.swing.JButton jButton33;
    private javax.swing.JButton jButton35;
    private javax.swing.JButton jButton36;
    private javax.swing.JButton jButton37;
    private javax.swing.JButton jButton38;
    private javax.swing.JButton jButton39;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton41;
    private javax.swing.JButton jButton45;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox10;
    private javax.swing.JComboBox<String> jComboBox11;
    private javax.swing.JComboBox<String> jComboBox12;
    private javax.swing.JComboBox<String> jComboBox13;
    private javax.swing.JComboBox<String> jComboBox14;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JComboBox<String> jComboBox4;
    private javax.swing.JComboBox<String> jComboBox5;
    private javax.swing.JComboBox<String> jComboBox6;
    private javax.swing.JComboBox<String> jComboBox7;
    private javax.swing.JComboBox<String> jComboBox8;
    private javax.swing.JComboBox<String> jComboBox9;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private com.toedter.calendar.JDateChooser jDateChooser2;
    private com.toedter.calendar.JDateChooser jDateChooser3;
    private com.toedter.calendar.JDateChooser jDateChooser4;
    private com.toedter.calendar.JDateChooser jDateChooser5;
    private com.toedter.calendar.JDateChooser jDateChooser6;
    private com.toedter.calendar.JDateChooser jDateChooser7;
    private com.toedter.calendar.JDateChooser jDateChooser8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel74;
    private javax.swing.JLabel jLabel76;
    private javax.swing.JLabel jLabel79;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel81;
    private javax.swing.JLabel jLabel82;
    private javax.swing.JLabel jLabel83;
    private javax.swing.JLabel jLabel84;
    private javax.swing.JLabel jLabel85;
    private javax.swing.JLabel jLabel86;
    private javax.swing.JLabel jLabel87;
    private javax.swing.JLabel jLabel88;
    private javax.swing.JLabel jLabel89;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabel90;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane13;
    private javax.swing.JScrollPane jScrollPane14;
    private javax.swing.JScrollPane jScrollPane15;
    private javax.swing.JScrollPane jScrollPane16;
    private javax.swing.JScrollPane jScrollPane17;
    private javax.swing.JScrollPane jScrollPane18;
    private javax.swing.JScrollPane jScrollPane19;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane20;
    private javax.swing.JScrollPane jScrollPane21;
    private javax.swing.JScrollPane jScrollPane22;
    private javax.swing.JScrollPane jScrollPane23;
    private javax.swing.JScrollPane jScrollPane24;
    private javax.swing.JScrollPane jScrollPane25;
    private javax.swing.JScrollPane jScrollPane26;
    private javax.swing.JScrollPane jScrollPane27;
    private javax.swing.JScrollPane jScrollPane28;
    private javax.swing.JScrollPane jScrollPane29;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane30;
    private javax.swing.JScrollPane jScrollPane31;
    private javax.swing.JScrollPane jScrollPane32;
    private javax.swing.JScrollPane jScrollPane33;
    private javax.swing.JScrollPane jScrollPane34;
    private javax.swing.JScrollPane jScrollPane35;
    private javax.swing.JScrollPane jScrollPane37;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane45;
    private javax.swing.JScrollPane jScrollPane47;
    private javax.swing.JScrollPane jScrollPane48;
    private javax.swing.JScrollPane jScrollPane49;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane50;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JTabbedPane jTabbedPane7;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable10;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JTable jTable4;
    private javax.swing.JTable jTable6;
    private javax.swing.JTable jTable7;
    private javax.swing.JTable jTable8;
    private javax.swing.JTable jTable9;
    private javax.swing.JTextPane jTextPane1;
    private javax.swing.JTextPane jTextPane10;
    private javax.swing.JTextPane jTextPane11;
    private javax.swing.JTextPane jTextPane12;
    private javax.swing.JTextPane jTextPane13;
    private javax.swing.JTextPane jTextPane15;
    private javax.swing.JTextPane jTextPane16;
    private javax.swing.JTextPane jTextPane17;
    private javax.swing.JTextPane jTextPane18;
    private javax.swing.JTextPane jTextPane19;
    private javax.swing.JTextPane jTextPane2;
    private javax.swing.JTextPane jTextPane20;
    private javax.swing.JTextPane jTextPane21;
    private javax.swing.JTextPane jTextPane22;
    private javax.swing.JTextPane jTextPane23;
    private javax.swing.JTextPane jTextPane24;
    private javax.swing.JTextPane jTextPane26;
    private javax.swing.JTextPane jTextPane3;
    private javax.swing.JTextPane jTextPane31;
    private javax.swing.JTextPane jTextPane33;
    private javax.swing.JTextPane jTextPane34;
    private javax.swing.JTextPane jTextPane35;
    private javax.swing.JTextPane jTextPane36;
    private javax.swing.JTextPane jTextPane4;
    private javax.swing.JTextPane jTextPane5;
    private javax.swing.JTextPane jTextPane6;
    private javax.swing.JTextPane jTextPane7;
    private javax.swing.JTextPane jTextPane8;
    private javax.swing.JTextPane jTextPane9;
}