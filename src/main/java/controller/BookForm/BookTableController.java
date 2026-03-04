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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import model.TM.Book.BookTM;
import service.ServiceFactory;
import service.custom.BookService;
import utill.ServiceType;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;

public class BookTableController {

    public AnchorPane rootPane;
    @FXML
    private JFXButton btnUpdate;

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
    private TextField txtSearch;


    BookService serviceType = ServiceFactory.getInstance().getServiceType(ServiceType.BOOK);

    private static BookTableController instance;

    @FXML
    public void btnUpdateOnAction(ActionEvent actionEvent) {
        URL resource = this.getClass().getResource("/view/books_form_searchUpdatePane.fxml");

        assert resource != null;

        try {
            Parent parent = FXMLLoader.load(resource);

            rootPane.getChildren().clear();
            rootPane.getChildren().add(parent);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void searchTable() throws SQLException {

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
        try {
            searchTable();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void loadTable(){

        List<BookTM> all = null;
        try {
            all = serviceType.getAllTM();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        tblbooks.setItems(FXCollections.observableArrayList(all));
    }

    public void initialize(){

        instance = this;

        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colISBN.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colPublisher.setCellValueFactory(new PropertyValueFactory<>("publisher"));
        colCopies.setCellValueFactory(new PropertyValueFactory<>("bookCount"));


        loadTable();

        try {
            searchTable();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        tblbooks.getSelectionModel().selectedItemProperty().addListener((observableValue, oldValue, newValue) ->{
            System.out.println(observableValue);
            System.out.println(oldValue);
            System.out.println(newValue);


        });

    }

    public static void refreshTable() {
        if (instance != null) {
            instance.loadTable();
        }
    }

}
