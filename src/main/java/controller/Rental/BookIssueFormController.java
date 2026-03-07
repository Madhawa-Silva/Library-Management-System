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
import model.Rental.Rental;
import model.TM.Book.RentalCart;
import service.ServiceFactory;
import service.custom.BookService;
import service.custom.MemberService;
import service.custom.RentalService;
import utill.ServiceType;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
    RentalService rentalService = ServiceFactory.getInstance().getServiceType(ServiceType.RENTAL);

    ArrayList<RentalCart> cartItemArrayList = new ArrayList<>();

    @FXML
    void btnAddOnAction(ActionEvent event) {

        List<RentalCart> bookList = tbleBookCart.getItems();

        try{

            if(cmbMemberId.getValue()==null){
                new Alert(Alert.AlertType.ERROR,"Select Member for book issue ").showAndWait();
                return;
            }

            int remainingLimit = rentalService.canBuyBookCount(cmbMemberId.getValue().toString() , lblMemType.getText());

            int currentCartSize = cartItemArrayList.size();

            if(currentCartSize >= remainingLimit){
                new Alert(Alert.AlertType.WARNING,"Limit Reached: The total of your currently borrowed books and items in the cart has reached your membership limit.").show();
                return;
            }

            if(cmbBookId.getValue()==null){
                new Alert(Alert.AlertType.WARNING,"Pleasae Select Book for Add").show();
                return;
            }

            if(!lblBookAvailable.getText().equals("Available")){
                new Alert(Alert.AlertType.ERROR,"This book is not available.").show();
                return;
            }

            if(bookList != null){
                for(RentalCart book : bookList){
                    if(book.getIsbn().equals(lblBookIsbn.getText())){
                        new Alert(Alert.AlertType.WARNING,"One of This book is already added.").show();
                        return;
                    }
                }
            }


            if(cmbBookId.getValue()==null){
                new Alert(Alert.AlertType.ERROR,"Select book for add to cart ").showAndWait();
                return;
            }


            BookDetail detail = bookService.getBookDetailsForIssue(cmbBookId.getValue().toString());

            if(detail != null){
                cartItemArrayList.add(new RentalCart(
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

        if (cartItemArrayList.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "please add Books to cart").show();
            return;
        }

        List<Rental> rentalList = new ArrayList<>();

        String memberId = cmbMemberId.getValue().toString();



        try {

            String currentCopyId = rentalService.generateRentalId();

            for (RentalCart bookCart : cartItemArrayList) {
                rentalList.add(new Rental(
                        currentCopyId,
                        memberId,
                        bookCart.getCopyId(),
                        LocalDate.now(),
                        bookCart.getDueDate(),
                        null,
                        "Active"
                ));

                int idNum = Integer.parseInt(currentCopyId.substring(1));
                idNum++;
                currentCopyId = String.format("R%05d", idNum);

            }

            List<RentalCart> bookList = tbleBookCart.getItems();

            boolean isSaved = rentalService.addRentalandUpdateCopies(rentalList, bookList);

            if (isSaved) {
                new Alert(Alert.AlertType.INFORMATION, "Books Issued Successfully!").showAndWait();
                cartItemArrayList.clear();
                clearMemberFields();
                clearBookFields();
                tbleBookCart.setItems(FXCollections.observableArrayList(cartItemArrayList));
            }else {
                new Alert(Alert.AlertType.ERROR, "Failed to issue books. Transaction Rolled Back.").showAndWait();
            }

        } catch(SQLException e){
            new Alert(Alert.AlertType.ERROR, "System Error" + e.getMessage()).show();
        }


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
            if(newValue != null){
                setMemberDetailesToField((String) newValue);
                clearBookFields();
                cartItemArrayList.clear();
                tbleBookCart.setItems(FXCollections.observableArrayList(cartItemArrayList));

            }

        });

        cmbBookId.getSelectionModel().selectedItemProperty().addListener((observableValue, o, newValue) -> {
            if(newValue != null){
                setBookDetailesToField((String) newValue);
            }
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


    public void clearMemberFields(){
        cmbMemberId.setValue(null);
        lblMemName.setText("");
        lblMemType.setText("");
        lblMemExpDate.setText("");
        lblMemStatus.setText("");
    }

    public void clearBookFields(){
        cmbBookId.setValue(null);
        lblBookTitle.setText("");
        lblBookIsbn.setText("");
        lblBookCondition.setText("");
        lblBookAvailable.setText("");
    }
}
