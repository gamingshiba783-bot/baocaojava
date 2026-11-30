package com.javaweb.builder;

import java.time.LocalDate;

public class LoanDetailSearchBuilder {
    private Long id;
    private LocalDate actualReturnDate;
    private String returnCondition;
    private Long loanid;
    private Integer fine;
    private LoanDetailSearchBuilder (Builder builder){
        this.id=builder.id;
        this.actualReturnDate=builder.actualReturnDate;
        this.returnCondition=builder.returnCondition;
        this.loanid=builder.loanid;
        this.fine = builder.fine;
    }

    public Long getLoanid() {
        return loanid;
    }

    public Integer getFine() {
        return fine;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getActualReturnDate() {
        return actualReturnDate;
    }

    public String getReturnCondition() {
        return returnCondition;
    }
    public static class Builder{
        private Long id;
        private LocalDate actualReturnDate;
        private String returnCondition;
        private Long loanid;
        private Integer fine;

        public Builder setFine(Integer fine) {
            this.fine=fine;
            return this;
        }

        public  Builder setId(Long id) {
            this.id = id;
            return this;
        }

        public Builder setLoanid(Long loanid) {
            this.loanid = loanid;
            return this;
        }

        public Builder setActualReturnDate(LocalDate actualReturnDate) {
            this.actualReturnDate = actualReturnDate;
            return this;
        }

        public Builder setReturnCondition(String returnCondition) {
            this.returnCondition = returnCondition;
            return this;
        }
        public LoanDetailSearchBuilder build(){
            return new LoanDetailSearchBuilder(this);
        }
    }
}
