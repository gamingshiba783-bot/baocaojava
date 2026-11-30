package com.javaweb;

import com.javaweb.design.Design;
import com.javaweb.design.Login;
import com.javaweb.service.*;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class DesktopApp {
    public static void main(String[] args) {
        // Khởi động Spring, headless(false) để được phép mở cửa sổ
        ConfigurableApplicationContext ctx = new SpringApplicationBuilder(Application.class)
                .headless(false)
                .run(args);

        // Lấy các service có sẵn trong project
        LoanSevice loanSevice = ctx.getBean(LoanSevice.class);
        Booksevice booksevice = ctx.getBean(Booksevice.class);
        ReaderSevice readerSevice = ctx.getBean(ReaderSevice.class);
        Publishersevice publishersevice = ctx.getBean(Publishersevice.class);
        AuthorSevice authorSevice = ctx.getBean(AuthorSevice.class);
        CategorySevice categorySevice = ctx.getBean(CategorySevice.class);
        LoanDetailSevice loanDetailSevice = ctx.getBean(LoanDetailSevice.class);
        RoleService roleService = ctx.getBean(RoleService.class);

        SwingUtilities.invokeLater(() -> {
            // Giao diện Nimbus giống lúc xem trong NetBeans
            try {
                for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                    if ("Nimbus".equals(info.getName())) {
                        UIManager.setLookAndFeel(info.getClassName());
                        break;
                    }
                }
            } catch (Exception ignored) {
            }

            Design form = new Design();
            EmployeeService employeeService = ctx.getBean(EmployeeService.class);
            form.hienthidulieu(loanSevice, booksevice, readerSevice);
            form.ketNoisach(booksevice, ctx.getBean(Publishersevice.class),
                    ctx.getBean(AuthorSevice.class), ctx.getBean(CategorySevice.class));
            form.ketnoireader(readerSevice);
            form.ketnoiloan(loanSevice,readerSevice);
            form.ketnoiauthor(authorSevice);
            form.ketnoicategory(categorySevice);
            form.ketnoipublisher(publishersevice);
            form.ketnoiloandetail(loanSevice,loanDetailSevice,booksevice,employeeService);
            form.ketnoiemployee(employeeService, roleService);
            form.setLocationRelativeTo(null);
            new Login().setVisible(true);
        });
    }
}
