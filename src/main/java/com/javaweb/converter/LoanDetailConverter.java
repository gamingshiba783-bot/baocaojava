package com.javaweb.converter;

import com.javaweb.enums.LoanDetail;
import com.javaweb.model.LoanDetailDTO;
import com.javaweb.repository.LoanDetailRepository;
import com.javaweb.repository.entity.*;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LoanDetailConverter {
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private LoanDetailRepository loanDetailRepository;
    public LoanDetailDTO toloandetail(LoandetailEntity loandetailEntity) {
        LoanDetailDTO loanDetailDTO = modelMapper.map(loandetailEntity, LoanDetailDTO.class);
        loanDetailDTO.setId(loandetailEntity.getId());
        loanDetailDTO.setBookid(loandetailEntity.getBook().getId());
        loanDetailDTO.setLoanid(loandetailEntity.getLoan().getId());
        loanDetailDTO.setBooks(loandetailEntity.getBook().getBookname());
        loanDetailDTO.setActualReturnDate(loandetailEntity.getActualReturnDate());
        loanDetailDTO.setReturnCondition(loandetailEntity.getReturnCondition());
        loanDetailDTO.setFine(loandetailEntity.getFine());
        String code = loandetailEntity.getReturnCondition();
        if (code != null && !code.isEmpty()) {
            loanDetailDTO.setReturnCondition(code);
            loanDetailDTO.setReturnname(LoanDetail.valueOf(code).getNameReturnCondition());
        }
        if (loandetailEntity.getReturnedBy() != null) {
            loanDetailDTO.setStaffid(loandetailEntity.getReturnedBy().getId());
            loanDetailDTO.setStaffname(loandetailEntity.getReturnedBy().getFullname());
        }
        return loanDetailDTO;
    }
    public LoandetailEntity insertdetail(LoanDetailDTO loanDetailDTO) {
        LoandetailEntity loandetailEntity = new LoandetailEntity();
        loandetailEntity.setId(loanDetailDTO.getId());
        loandetailEntity.setActualReturnDate(loanDetailDTO.getActualReturnDate());
        loandetailEntity.setReturnCondition(loanDetailDTO.getReturnCondition());
        loandetailEntity.setFine(loanDetailDTO.getFine());

        BookEntity book = new BookEntity();
        book.setId(loanDetailDTO.getBookid());
        loandetailEntity.setBook(book);

        LoanEntity loan = new LoanEntity();
        loan.setId(loanDetailDTO.getLoanid());
        loandetailEntity.setLoan(loan);

        if (loanDetailDTO.getStaffid() != null) {
            EmployeeEntity emp = new EmployeeEntity();
            emp.setId(loanDetailDTO.getStaffid());
            loandetailEntity.setReturnedBy(emp);
        }
        return loandetailEntity;
    }
    public LoandetailEntity updatedetail(LoanDetailDTO loanDetailDTO) {
        LoandetailEntity loandetailEntity = loanDetailRepository.findById(loanDetailDTO.getId()).get();
        loandetailEntity.setActualReturnDate(loanDetailDTO.getActualReturnDate());
        loandetailEntity.setReturnCondition(loanDetailDTO.getReturnCondition());
        loandetailEntity.setFine(loanDetailDTO.getFine());
        BookEntity book = new BookEntity();
        book.setId(loanDetailDTO.getBookid());
        loandetailEntity.setBook(book);
        LoanEntity loan = new LoanEntity();
        loan.setId(loanDetailDTO.getLoanid());
        loandetailEntity.setLoan(loan);
        if (loanDetailDTO.getStaffid() != null) {
            EmployeeEntity emp = new EmployeeEntity();
            emp.setId(loanDetailDTO.getStaffid());
            loandetailEntity.setReturnedBy(emp);
        } else {
            loandetailEntity.setReturnedBy(null);
        }
        return loandetailEntity;
    }
}