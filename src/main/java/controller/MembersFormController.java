package controller;

import com.jfoenix.controls.JFXButton;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.Member;
import model.TM.memberTM;
import service.ServiceFactory;
import service.custom.MemberService;
import utill.ServiceType;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MembersFormController {

    public JFXButton btnDelete;
    @FXML
    private JFXButton btnAdd;

    @FXML
    private JFXButton btnClearForm;

    @FXML
    private ComboBox cmbMemStatus;

    @FXML
    private ComboBox cmbMemType;

    @FXML
    private TableColumn colExpDate;

    @FXML
    private TableColumn colMemId;

    @FXML
    private TableColumn colMemName;

    @FXML
    private TableColumn colMemStatus;

    @FXML
    private TableColumn colMemType;

    @FXML
    private TableColumn collRegDate;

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
    private TableView tableMemDetails;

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

    MemberService serviceType = ServiceFactory.getInstance().getServiceType(ServiceType.MEMBER);

    @FXML
    void btnAddOnAction(ActionEvent event) {
        String memberId = txtMemberId.getText();
        String name = txtFullName.getText();
        LocalDate dob = dateDob.getValue();
        String address = txtaddress.getText();
        int phone = Integer.parseInt(txtTelephone.getText());
        String memType = cmbMemType.getValue().toString();
        LocalDate regDate = dateRegisDate.getValue();
        LocalDate expDate = dateExpDate.getValue();
        String memStatus = cmbMemStatus.getValue().toString();

        Member member = new Member(memberId , name , dob , address , phone , memType , regDate , expDate , memStatus);

        if(serviceType.addMember(member)){
            Alert alert = new Alert(Alert.AlertType.INFORMATION,"Customer Added");
            Stage stage = (Stage) txtAge.getScene().getWindow();
            alert.initOwner(stage);
            alert.show();
            loadTable();
            clearFields();
            txtMemberId.setText(serviceType.generateMemberId());
        }else {
            new Alert(Alert.AlertType.WARNING,"Member Not Added.").show();
        }



    }

    @FXML
    void btnClearFormOnAction(ActionEvent event) {
        clearFields();
        txtMemberId.setText(serviceType.generateMemberId());

    }

    @FXML
    void txtSearchByIdOnAction(ActionEvent event) {
        Member member = serviceType.searchMemberById(txtSearchById.getText());

        lblName.setText(member.getName());
        lblAge.setText(String.valueOf(serviceType.getAge(member.getDob()))+" Years");
        lblTelephone.setText("+94 "+String.valueOf(member.getTelephone()));
        lblAddress.setText(member.getAddress());

        ArrayList<memberTM> memberTMArrayList = new ArrayList<>();

        memberTMArrayList.add(new memberTM(
                member.getMemberId(),
                member.getName(),
                member.getRegDate(),
                member.getExpDate(),
                member.getMemType(),
                member.getMemStatus()
        ));


        tableMemDetails.setItems(FXCollections.observableArrayList(memberTMArrayList));

    }

    private void loadTable() {

        List<Member> all = serviceType.getAll();

        ArrayList<memberTM> memberTMArrayList = new ArrayList<>();
        all.forEach(member ->{
            memberTMArrayList.add(new memberTM(
                    member.getMemberId(),
                    member.getName(),
                    member.getRegDate(),
                    member.getExpDate(),
                    member.getMemType(),
                    member.getMemStatus()
            ));
        });

        tableMemDetails.setItems(FXCollections.observableArrayList(memberTMArrayList));
    }

    public void initialize(){

        txtAge.setEditable(false);
        txtMemberId.setEditable(false);
        txtMemberId.setText(serviceType.generateMemberId());

        colMemId.setCellValueFactory(new PropertyValueFactory<>("memberId"));
        colMemName.setCellValueFactory(new PropertyValueFactory<>("name"));
        collRegDate.setCellValueFactory(new PropertyValueFactory<>("regDate"));
        colExpDate.setCellValueFactory(new PropertyValueFactory<>("expDate"));
        colMemType.setCellValueFactory(new PropertyValueFactory<>("memType"));
        colMemStatus.setCellValueFactory(new PropertyValueFactory<>("memStatus"));


        loadTable();

        cmbMemType.setItems(FXCollections.observableArrayList(Arrays.asList("Premium " , "Standard" , "Teacher" , "Student")));
        cmbMemStatus.setItems(FXCollections.observableArrayList(Arrays.asList("Active  " ,"Inactive " , "Suspended ")));

        tableMemDetails.getSelectionModel().selectedItemProperty().addListener((observableValue, oldValue, newValue) ->{
            System.out.println(observableValue);
            System.out.println(oldValue);
            System.out.println(newValue);

            Member member = serviceType.searchMemberById(((memberTM)newValue).getMemberId());
            txtSearchById.setText(member.getMemberId());
            lblName.setText(member.getName());
            lblAge.setText(String.valueOf(serviceType.getAge(member.getDob()))+" Years");
            lblTelephone.setText(String.valueOf("+94 "+member.getTelephone()));
            lblAddress.setText(member.getAddress());

        });

        dateDob.valueProperty().addListener((observableValue, oldValue, newValue) ->{
            if(newValue!=null){
                LocalDate currentDate = LocalDate.now();
                int years = Period.between(newValue, currentDate).getYears();
                txtAge.setText(String.valueOf(years));
            }
        } );
    }

    public void clearFields(){
        txtMemberId.setText("");
        txtFullName.setText("");
        dateDob.setValue(null);
        txtAge.setText("");
        txtaddress.setText("");
        txtTelephone.setText("");
        cmbMemType.getSelectionModel().clearSelection();
        dateRegisDate.setValue(null);
        dateExpDate.setValue(null);
        cmbMemStatus.getSelectionModel().clearSelection();
    }

    public void clearSearchFields(){
        txtSearchById.setText("");
        lblName.setText("Name");
        lblAge.setText("Age");
        lblTelephone.setText("Tel");
        lblAddress.setText("Address");
    }

    public void btnDeleteOnAction(ActionEvent actionEvent) {
        if(serviceType.deleteMember(txtSearchById.getText())){
            Alert alert = new Alert(Alert.AlertType.INFORMATION,"Member Deleted");
            Stage stage = (Stage) txtAge.getScene().getWindow();
            alert.initOwner(stage);
            alert.show();
            loadTable();
            clearSearchFields();
        }else {
            new Alert(Alert.AlertType.WARNING,"Member Not Deleted").show();
        }
    }

}
