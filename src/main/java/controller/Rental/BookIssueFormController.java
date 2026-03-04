package controller.Rental;

import com.jfoenix.controls.JFXButton;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;
import model.Books.BookDetail;
import model.Member;
import model.TM.Book.BookCart;
import service.ServiceFactory;
import service.custom.BookService;
import service.custom.MemberService;
import utill.ServiceType;

import java.net.URL;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

public class BookIssueFormController {

    public Label lblDate;
    public Label lblTime;
    public ComboBox cmbMemberId;
    public ComboBox cmbBookId;
    @FXML
    private Label lblBookAvailable;

    @FXML
    private JFXButton btnAdd;

    @FXML
    private JFXButton btnIssue;

    @FXML
    private TableColumn colBookAuthor;

    @FXML
    private TableColumn colBookCategory;

    @FXML
    private TableColumn colBookId;

    @FXML
    private TableColumn colBookIsbn;

    @FXML
    private TableColumn colBookTitle;

    @FXML
    private TableColumn colDueDate;

    @FXML
    private Label lblBookCondition;

    @FXML
    private Label lblBookIsbn;

    @FXML
    private Label lblBookTitle;

    @FXML
    private Label lblMemName;

    @FXML
    private Label lblMemStatus;

    @FXML
    private Label lblMemType;

    @FXML
    private Label lblMemExpDate;

    @FXML
    private AnchorPane rootPane;

    @FXML
    private TableView tbleBookCart;



    MemberService memService = ServiceFactory.getInstance().getServiceType(ServiceType.MEMBER);
    BookService bookService = ServiceFactory.getInstance().getServiceType(ServiceType.BOOK);

    ArrayList<BookCart> cartItemArrayList = new ArrayList<>();

    @FXML
    void btnAddOnAction(ActionEvent event) {

        if(cmbMemberId.getValue()==null){
            new Alert(Alert.AlertType.ERROR,"Select Member for book issue ").showAndWait();
            return;
        }

        if(cmbBookId.getValue()==null){
            new Alert(Alert.AlertType.ERROR,"Select book for add to cart ").showAndWait();
            return;
        }

        try {
            BookDetail detail = bookService.getBookDetailsForIssue(cmbBookId.getValue().toString());

            if(detail != null){
                cartItemArrayList.add(new BookCart(
                        detail.getCopyId(),
                        detail.getTitle(),
                        detail.getCategory(),
                        detail.getAuthor(),
                        detail.getIsbn(),
                        LocalDate.now().plusDays(14)
                ));
            }

            tbleBookCart.setItems(FXCollections.observableArrayList(cartItemArrayList));

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @FXML
    void btnIssueOnAction(ActionEvent event) {

    }


    private void loadDateAndTime(){
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy - MM - dd");
        lblDate.setText(sdf.format(date));

        Timeline timeline = new Timeline(new KeyFrame(Duration.ZERO , e->{
            LocalTime now = LocalTime.now();
            lblTime.setText(now.getHour()+" : "+now.getMinute()+(" : ")+now.getSecond());
        }),
                new KeyFrame(Duration.seconds(1))
        );

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

    }

    public void initialize() {

        colBookId.setCellValueFactory(new PropertyValueFactory<>("copyId"));
        colBookTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colBookCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colBookAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
        colBookIsbn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colDueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));


        loadDateAndTime();
        loadBookId();
        loadMemberID();

        cmbMemberId.getSelectionModel().selectedItemProperty().addListener((observableValue, o, newValue) -> {
            setMemberDetailesToField((String) newValue);
            cartItemArrayList.clear();
            tbleBookCart.setItems(FXCollections.observableArrayList(cartItemArrayList));
        });

        cmbBookId.getSelectionModel().selectedItemProperty().addListener((observableValue, o, newValue) -> {
            setBookDetailesToField((String) newValue);
        });
    }

    public void setMemberDetailesToField(String memId){
        try {
            Member member = memService.searchMemberById(cmbMemberId.getValue().toString());

            lblMemName.setText(member.getName());
            lblMemType.setText(member.getMemType());
            lblMemExpDate.setText(String.valueOf(member.getExpDate()));
            lblMemStatus.setText(member.getMemStatus());


        } catch (SQLException e) {
            throw new RuntimeException(e);

        }

    }

    public void setBookDetailesToField(String bookId){

        BookDetail book = null;
        try {
            book = bookService.getBookDetailsForIssue(cmbBookId.getValue().toString());

            lblBookTitle.setText(book.getTitle());
            lblBookIsbn.setText(book.getIsbn());
            lblBookCondition.setText(book.getCondition());
            lblBookAvailable.setText(book.getAvailable());



        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    private void loadMemberID(){
        List<String> allCustomerID = null;
        try {
            allCustomerID = memService.getAllCustomerId();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        cmbMemberId.setItems(FXCollections.observableArrayList(allCustomerID));

    }

    private void loadBookId() {
        List<String> allItemCodes = bookService.getAllBookId();

        cmbBookId.setItems(FXCollections.observableArrayList(allItemCodes));

    }


}
