package service.custom.impl;

import model.Book;
import model.BookCopies;
import model.TM.BookTM;
import model.TM.BookUpdateTM;
import repository.RepositoryFactory;
import repository.custom.BookRepository;
import service.custom.BookService;
import utill.RepositoryType;

import java.util.ArrayList;
import java.util.List;

public class BookServiceImpl implements BookService {

    BookRepository bookRepository = RepositoryFactory.getInstance().getRepositoryType(RepositoryType.BOOK);


    @Override
    public boolean addBook(Book book , int qty , String condition) {
        List<BookCopies> copiesList = new ArrayList<>();

        String currentId = generateBookCopyId();

        for (int i = 0; i < qty; i++) {

            copiesList.add(new BookCopies(currentId, book.getIsbn(), condition, "Available"));

            int id = Integer.parseInt(currentId.substring(3));
            currentId = String.format("BK-%04d", ++id);
        }

        return bookRepository.saveBookWithCopies(book, copiesList);
    }


    @Override
    public boolean deleteBook(String isbn) {
        return false;
    }

    @Override
    public Book searchBookById(String id) {
        return null;
    }

    @Override
    public List<Book> getAll() {
        return List.of();
    }

    @Override
    public List<BookTM> getAllTM() {
        return bookRepository.getTableData();
    }

    @Override
    public String generateBookCopyId() {
        String lastBookId = bookRepository.getLastBookCopyId();

        if(lastBookId == null || lastBookId.isEmpty()){
            return "BK-0001";
        }

        int id = Integer.parseInt(lastBookId.substring(3));
        id++;

        String newMemberId = String.format("BK-%04d",id);
        return  newMemberId;
    }

    @Override
    public List<BookUpdateTM> getAllUpdateTM() {
        return bookRepository.getUpdateTableData();
    }


}
