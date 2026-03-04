package controller.BookForm;

import com.jfoenix.controls.JFXButton;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import model.Books.Book;
import service.ServiceFactory;
import service.custom.BookService;
import utill.ServiceType;
import utill.ValidationUtil;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.Arrays;

public class BooksFormController {


    public AnchorPane rootpane;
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

        if (txtISBN.getText().isEmpty() || txtTitle.getText().isEmpty() || txtAuthor.getText().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please enter all required information!").show();
            return;
        }

        if (ValidationUtil.isEmpty(txtISBN, "ISBN")) return;
        if (ValidationUtil.isEmpty(txtTitle, "Book Title")) return;
        if (ValidationUtil.isEmpty(txtAuthor, "Author")) return;
        if (ValidationUtil.isEmpty(txtPublisher, "Publisher")) return;
        if (ValidationUtil.isNotSelected(cmbCategory, "Category")) return;
        if (ValidationUtil.isNotSelected(cmbCondition, "Condition")) return;
        if (ValidationUtil.isEmpty(spinNoCopies, "No of Copies")) return;

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to add this book?", ButtonType.YES, ButtonType.NO);
        confirm.showAndWait();

        if (confirm.getResult() != ButtonType.YES) return;

        try {
            String isbn = txtISBN.getText();
            String title = txtTitle.getText();
            String author = txtAuthor.getText();
            String category = cmbCategory.getValue().toString();
            String publisher = txtPublisher.getText();
            int copies = (Integer) spinNoCopies.getValue();
            String condition = cmbCondition.getValue().toString();

            Book book = new Book(isbn, title, author, category, publisher);

            boolean isSaved = serviceType.addBookAndCopies(book, copies, condition);

            if (isSaved) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Book Added");
                Stage stage = (Stage) txtISBN.getScene().getWindow();
                alert.initOwner(stage);
                alert.show();
                BookTableController.refreshTable();
                clearFiels();
            }else {
            new Alert(Alert.AlertType.WARNING, "Book Not Added!").show();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @FXML
    void btnClearFormOnAction(ActionEvent event) {

        clearFiels();
    }


    public void initialize(){

        rootPaneLoad();

        SpinnerValueFactory<Integer> valueFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0);
        spinNoCopies.setValueFactory(valueFactory);


        cmbCategory.setItems(FXCollections.observableArrayList(Arrays.asList("Fiction " , "Literature" , "Drama" , "Poetry" , "History" , "Religious" , "Cultural" , "Short" , "Stories" , "Education " )));
        cmbCondition.setItems(FXCollections.observableArrayList(Arrays.asList("New" ,"Good" , "Damaged")));



    }

    public void rootPaneLoad() {

        URL resource = this.getClass().getResource("/view/books_form_table.fxml");

        assert resource != null;

        try {
            Parent parent = FXMLLoader.load(resource);

            rootpane.getChildren().clear();
            rootpane.getChildren().add(parent);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public void clearFiels(){
        txtISBN.setText("");
        txtTitle.setText("");
        txtAuthor.setText("");
        txtPublisher.setText("");
        spinNoCopies.getValueFactory().setValue(0);
        cmbCategory.getSelectionModel().clearSelection();
        cmbCondition.getSelectionModel().clearSelection();

    }



}
