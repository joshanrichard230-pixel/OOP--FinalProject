package service;

import repository.BookRep;
import repository.MemberRep;
import repository.LoanRep;

public class LibraryFacade {
    public final BookService bookService;
    public final MemberService memberService;
    public final LoanService loanService;

    public LibraryFacade(BookRep br, MemberRep mr, LoanRep lr) {
        this.bookService = new BookService(br);
        this.memberService = new MemberService(mr);
        this.loanService = new LoanService(lr);
    }
}


