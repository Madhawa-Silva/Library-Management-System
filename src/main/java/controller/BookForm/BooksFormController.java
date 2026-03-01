package controller.BookForm;

import com.jfoenix.controls.JFXButton;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import model.Book;
import model.TM.BookTM;
import service.ServiceFactory;
import service.custom.BookService;
import utill.ServiceType;

import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;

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
            BookTableController.refreshTable();

        }else {
            new Alert(Alert.AlertType.WARNING,"Member Not Added.").show();
        }



    }

    @FXML
    void btnClearFormOnAction(ActionEvent event) {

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





}
