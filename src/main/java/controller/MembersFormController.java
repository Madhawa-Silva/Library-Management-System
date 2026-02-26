package controller;

import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class MembersFormController {

    @FXML
    private JFXButton btnAdd;

    @FXML
    private JFXButton btnClearForm;

    @FXML
    private ComboBox<?> cmbMemStatus;

    @FXML
    private ComboBox<?> cmbMemType;

    @FXML
    private TableColumn<?, ?> colExpDate;

    @FXML
    private TableColumn<?, ?> colMemId;

    @FXML
    private TableColumn<?, ?> colMemName;

    @FXML
    private TableColumn<?, ?> colMemStatus;

    @FXML
    private TableColumn<?, ?> colMemType;

    @FXML
    private TableColumn<?, ?> collRegDate;

    @FXML
    private DatePicker dateDob;

    @FXML
    private DatePicker dateExpDate;

    @FXML
    private DatePicker dateRegisDate;

    @FXML
    private Label lblAddress;

    @FXML
    private Label lblAge;

    @FXML
    private Label lblName;

    @FXML
    private Label lblTelephone;

    @FXML
    private TableView<?> tableMemDetails;

    @FXML
    private TextField txtAge;

    @FXML
    private TextField txtFullName;

    @FXML
    private TextField txtMemberId;

    @FXML
    private TextField txtSearchById;

    @FXML
    private TextField txtTelephone;

    @FXML
    private TextField txtaddress;

    @FXML
    void btnAddOnAction(ActionEvent event) {

    }

    @FXML
    void btnClearFormOnAction(ActionEvent event) {

    }

    @FXML
    void txtSearchByIdOnAction(ActionEvent event) {

    }

}
