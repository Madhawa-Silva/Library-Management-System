package controller.BookForm;

import com.jfoenix.controls.JFXButton;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import model.TM.BookTM;
import model.TM.BookUpdateTM;
import org.controlsfx.control.textfield.TextFields;
import service.ServiceFactory;
import service.custom.BookService;
import utill.ServiceType;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SearchUpdateBookController {

    public ImageView iconBack;
    public AnchorPane rootPane;
    public JFXButton btnBack;
    @FXML
    private TableColumn colCondition;

    @FXML
    private JFXButton btnDelete;

    @FXML
    private JFXButton btnUpdate;

    @FXML
    private ComboBox cmbCategory;

    @FXML
    private TableColumn colBookTitle;

    @FXML
    private TableColumn colCopyId;

    @FXML
    private TableColumn colIsbn;

    @FXML
    private TableView tblbookUpdate;

    @FXML
    private TextField txtAuthor;

    @FXML
    private TextField txtBookTitle;

    @FXML
    private TextField txtIsbn;

    @FXML
    private Spinner spinNoCopies;

    @FXML
    private TextField txtPublisher;

    @FXML
    private TextField txtSearch;


    @FXML
    void btnDeleteOnAction(ActionEvent event) {

    }

    @FXML
    void btnUpdateOnaction(ActionEvent event) {

    }

    @FXML
    void txtSearchOnaction(ActionEvent event) {


    }

    BookService serviceType = ServiceFactory.getInstance().getServiceType(ServiceType.BOOK);

    public void initialize() {

        SpinnerValueFactory<Integer> valueFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0);
        spinNoCopies.setValueFactory(valueFactory);


        colBookTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colIsbn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colCopyId.setCellValueFactory(new PropertyValueFactory<>("copyId"));
        colCondition.setCellValueFactory(new PropertyValueFactory<>("condition"));


        loadTable();

        txtSearch.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null || newValue.trim().isEmpty()) {
                loadTable();
                clearTextFields();
            }
        });

        setupAutoCompletion();


        cmbCategory.setItems(FXCollections.observableArrayList(Arrays.asList("Fiction ", "Literature", "Drama", "Poetry", "History", "Religious", "Cultural", "Short", "Stories", "Education ")));

        tblbookUpdate.getSelectionModel().selectedItemProperty().addListener((observableValue, oldValue, newValue) -> {
            System.out.println(observableValue);
            System.out.println(oldValue);
            System.out.println(newValue);


        });


        colCondition.setCellFactory(column -> new TableCell<BookUpdateTM, String>() {
            private final ComboBox<String> comboBox = new ComboBox<>(
                    FXCollections.observableArrayList("New", "Good", "Damaged", "Lost")
            );

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setGraphic(null);
                } else {
                    // දැනට පවතින අගය ComboBox එකේ පෙන්වන්න
                    comboBox.setValue(item);

                    // ComboBox එකේ අගය වෙනස් කළොත් TM එකේ අගයත් වෙනස් කරන්න
                    comboBox.setOnAction(event -> {
                        BookUpdateTM currentBook = getTableView().getItems().get(getIndex());
                        currentBook.setCondition(comboBox.getValue());
                    });

                    setGraphic(comboBox);
                }
            }
        });

    }

    public void setupAutoCompletion() {

        List<BookTM> allBooksTitle = serviceType.getAllTM();
        List<BookUpdateTM> allBooks = serviceType.getAllUpdateTM();
        List<String> bookTitles = new ArrayList<>();

        for (BookTM book : allBooksTitle) {
            bookTitles.add(book.getTitle());
        }

        Collections.sort(bookTitles);

        var binding = TextFields.bindAutoCompletion(txtSearch, bookTitles);

        binding.setOnAutoCompleted(event -> {
            String selectedTitle = event.getCompletion();

            String selectedIsbn = "";
            for (BookUpdateTM book : allBooks) {
                if (book.getTitle().equals(selectedTitle)) {
                    selectedIsbn = book.getIsbn();
                    txtBookTitle.setText(book.getTitle());
                    txtIsbn.setText(book.getIsbn());
                    txtAuthor.setText(book.getAuthor());
                    txtPublisher.setText(book.getPublisher());
                    cmbCategory.setValue(book.getCategory());
                    spinNoCopies.getValueFactory().setValue(book.getNoOfCopies());
                    break;
                }
            }
            if (!selectedIsbn.isEmpty()) {
                loadCopiesToTable(selectedIsbn);
            }
        });
    }

    private void loadCopiesToTable(String isbn) {
        List<BookUpdateTM> all = serviceType.getAllUpdateTM();
        List<BookUpdateTM> filteredList = new ArrayList<>();

        for (BookUpdateTM books : all) {
            if (books.getIsbn().equals(isbn)) {
                filteredList.add(books);
            }
        }
        tblbookUpdate.setItems(FXCollections.observableArrayList(filteredList));
    }

    public void loadTable() {
        List<BookUpdateTM> all = serviceType.getAllUpdateTM();

        tblbookUpdate.setItems(FXCollections.observableArrayList(all));

    }

    public void clearTextFields() {
        txtBookTitle.setText("");
        txtIsbn.setText("");
        txtAuthor.setText("");
        txtPublisher.setText("");
        spinNoCopies.getValueFactory().setValue(0);
        cmbCategory.getSelectionModel().clearSelection();
        cmbCategory.setValue(null);
        cmbCategory.setPromptText("Select Category");
    }


    public void btnbackOnaction(ActionEvent actionEvent) {
        URL resource = this.getClass().getResource("/view/books_form_table.fxml");

        assert resource != null;

        try {
            Parent parent = FXMLLoader.load(resource);

            rootPane.getChildren().clear();
            rootPane.getChildren().add(parent);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}