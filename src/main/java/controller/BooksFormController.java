package controller;

import com.jfoenix.controls.JFXButton;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.Book;
import model.BookCopies;
import model.Member;
import model.TM.BookTM;
import model.TM.memberTM;
import service.ServiceFactory;
import service.custom.BookService;
import utill.ServiceType;

import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;
import java.util.List;

public class BooksFormController {

    public TextField txtSearch;
    BookService serviceType = ServiceFactory.getInstance().getServiceType(ServiceType.BOOK);

    @FXML
    private JFXButton btnAdd;

    @FXML
    private JFXButton btnClearForm;

    @FXML
    private ComboBox cmbCategory;

    @FXML
    private ComboBox cmbCondition;

    @FXML
    private TableColumn colAuthor;

    @FXML
    private TableColumn colCategory;

    @FXML
    private TableColumn colCopies;

    @FXML
    private TableColumn colISBN;

    @FXML
    private TableColumn colPublisher;

    @FXML
    private TableColumn colTitle;

    @FXML
    private TableView tblbooks;

    @FXML
    private TextField txtAuthor;

    @FXML
    private TextField txtISBN;

    @FXML
    private Spinner spinNoCopies;

    @FXML
    private TextField txtPublisher;

    @FXML
    private TextField txtTitle;

    @FXML
    void btnAddOnAction(ActionEvent event) {
        String isbn = txtISBN.getText();
        String title = txtTitle.getText();
        String author = txtAuthor.getText();
        String category = cmbCategory.getValue().toString();
        String publisher = txtPublisher.getText();

        int copies = (Integer) spinNoCopies.getValue();;
        String condition = cmbCondition.getValue().toString();

        Book book = new Book(isbn, title, author, category, publisher);

        boolean isSaved = serviceType.addBook(book,copies,condition);

        if (isSaved){
            Alert alert = new Alert(Alert.AlertType.INFORMATION,"Book Added");
            Stage stage = (Stage) txtISBN.getScene().getWindow();
            alert.initOwner(stage);
            alert.show();
            loadTable();
        }else {
            new Alert(Alert.AlertType.WARNING,"Member Not Added.").show();
        }



    }

    @FXML
    void btnClearFormOnAction(ActionEvent event) {

    }

    public void loadTable(){

        List<BookTM> all = serviceType.getAllTM();

        tblbooks.setItems(FXCollections.observableArrayList(all));
    }

    public void initialize(){

        SpinnerValueFactory<Integer> valueFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0);
        spinNoCopies.setValueFactory(valueFactory);

        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colISBN.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colPublisher.setCellValueFactory(new PropertyValueFactory<>("publisher"));
        colCopies.setCellValueFactory(new PropertyValueFactory<>("bookCount"));


        loadTable();

        searchTable();

        cmbCategory.setItems(FXCollections.observableArrayList(Arrays.asList("Fiction " , "Literature" , "Drama" , "Poetry" , "History" , "Religious" , "Cultural" , "Short" , "Stories" , "Education " )));
        cmbCondition.setItems(FXCollections.observableArrayList(Arrays.asList("New" ,"Good" , "Damaged")));

        tblbooks.getSelectionModel().selectedItemProperty().addListener((observableValue, oldValue, newValue) ->{
            System.out.println(observableValue);
            System.out.println(oldValue);
            System.out.println(newValue);


        });

    }

    public void searchTable(){

        ObservableList<BookTM> bookList = FXCollections.observableArrayList(serviceType.getAllTM());

        FilteredList<BookTM> filteredData = new FilteredList<>(bookList, b -> true);

        txtSearch.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(book -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String lowerCaseFilter = newValue.toLowerCase();

                if (book.getTitle().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (book.getIsbn().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                }
                return false;
            });
        });

        SortedList<BookTM> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(tblbooks.comparatorProperty());

        tblbooks.setItems(sortedData);
    }

    public void txtSearchOnAction(ActionEvent actionEvent) {
        searchTable();
    }

}
