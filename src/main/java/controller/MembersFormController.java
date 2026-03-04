package controller;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import model.Member;
import model.TM.MemberTM;
import service.ServiceFactory;
import service.custom.MemberService;
import utill.ServiceType;
import utill.ValidationUtil;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MembersFormController {

    public JFXButton btnDelete;
    public JFXTextField txtSearchName;
    public DatePicker dateSearchDob;
    public JFXTextField txtSearchtel;
    public JFXTextField txtSearchAddress;
    public JFXButton btnUpdate;
    public AnchorPane rootPane;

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

        if (txtFullName.getText().isEmpty() || dateDob.getValue()==null || txtaddress.getText().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please enter all required information!").show();
            return;
        }

        if(ValidationUtil.isEmpty(txtFullName, "Full Name")) return;
        if(ValidationUtil.isNotSelected(dateDob, "Date of Birth")) return;
        if(ValidationUtil.isEmpty(txtaddress, "Address")) return;
        if(!ValidationUtil.isValidPhone(txtTelephone)) return;
        if(ValidationUtil.isNotSelected(cmbMemType, "Member Type")) return;
        if(ValidationUtil.isNotSelected(dateRegisDate, "Registration Date")) return;
        if(ValidationUtil.isNotSelected(dateExpDate, "Expiry Date")) return;
        if(ValidationUtil.isNotSelected(cmbMemStatus, "Member Status")) return;

        try {
            String memberId = txtMemberId.getText();
            String name = txtFullName.getText();
            LocalDate dob = dateDob.getValue();
            String address = txtaddress.getText();
            int phone = Integer.parseInt(txtTelephone.getText().trim());
            String memType = cmbMemType.getValue().toString();
            LocalDate regDate = dateRegisDate.getValue();
            LocalDate expDate = dateExpDate.getValue();
            String memStatus = cmbMemStatus.getValue().toString();

            Member member = new Member(memberId , name , dob , address , phone , memType , regDate , expDate , memStatus);


            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to add this member?", ButtonType.YES, ButtonType.NO);
            confirm.showAndWait();

            if (confirm.getResult() == ButtonType.YES) {
                if(serviceType.addMember(member)){
                    Alert alert = new Alert(Alert.AlertType.INFORMATION,"Member Added");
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

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"System Error :" + e.getMessage()).show();
        }


    }

    @FXML
    void btnClearFormOnAction(ActionEvent event) {
        clearFields();
        try {
            txtMemberId.setText(serviceType.generateMemberId());
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"System Error :" + e.getMessage()).show();
        }

    }

    @FXML
    void txtSearchByIdOnAction(ActionEvent event) {
        Member member = null;
        try {
            member = serviceType.searchMemberById(txtSearchById.getText());


            txtSearchName.setText(member.getName());
            dateSearchDob.setValue(member.getDob());
            txtSearchtel.setText("0"+String.valueOf(member.getTelephone()));
            txtSearchAddress.setText(member.getAddress());

            ArrayList<MemberTM> memberTMArrayList = new ArrayList<>();

            memberTMArrayList.add(new MemberTM(
                    member.getMemberId(),
                    member.getName(),
                    member.getRegDate(),
                    member.getExpDate(),
                    member.getMemType(),
                    member.getMemStatus()
            ));


            tableMemDetails.setItems(FXCollections.observableArrayList(memberTMArrayList));

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"System Error :" + e.getMessage()).show();
        }

    }

    private void loadTable() {

        List<Member> all = null;
        try {
            all = serviceType.getAll();

            ArrayList<MemberTM> memberTMArrayList = new ArrayList<>();
            all.forEach(member ->{
                memberTMArrayList.add(new MemberTM(
                        member.getMemberId(),
                        member.getName(),
                        member.getRegDate(),
                        member.getExpDate(),
                        member.getMemType(),
                        member.getMemStatus()
                ));
            });

            tableMemDetails.setItems(FXCollections.observableArrayList(memberTMArrayList));

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"System Error :" + e.getMessage()).show();
        }
    }

    public void initialize(){
        try {
            txtAge.setEditable(false);
            txtMemberId.setEditable(false);

            txtMemberId.setText(serviceType.generateMemberId());


            colMemId.setCellValueFactory(new PropertyValueFactory<>("memberId"));
            colMemName.setCellValueFactory(new PropertyValueFactory<>("name"));
            collRegDate.setCellValueFactory(new PropertyValueFactory<>("regDate"));
            colExpDate.setCellValueFactory(new PropertyValueFactory<>("expDate"));
            colMemType.setCellValueFactory(new PropertyValueFactory<>("memType"));
            colMemStatus.setCellValueFactory(new PropertyValueFactory<>("memStatus"));




            txtSearchById.textProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue == null || newValue.trim().isEmpty()) {
                    loadTable();
                    clearFields();
                }
            });

            cmbMemType.setItems(FXCollections.observableArrayList(Arrays.asList("Premium" , "Standard" , "Teacher" , "Student")));
            cmbMemStatus.setItems(FXCollections.observableArrayList(Arrays.asList("Active" ,"Inactive" , "Suspended")));

            tableMemDetails.getSelectionModel().selectedItemProperty().addListener((observableValue, oldValue, newValue) ->{
                System.out.println(observableValue);
                System.out.println(oldValue);
                System.out.println(newValue);

                if(newValue!=null){

                    Member member = null;
                    try {
                        member = serviceType.searchMemberById(((MemberTM)newValue).getMemberId());
                    } catch (Exception e) {
                        e.printStackTrace();
                        new Alert(Alert.AlertType.ERROR,"System Error :" + e.getMessage()).show();
                    }

                    if(member!=null){
                        txtSearchById.setText(member.getMemberId());
                        txtSearchName.setText(member.getName());
                        dateSearchDob.setValue(member.getDob());
                        txtSearchtel.setText("0"+String.valueOf(member.getTelephone()));
                        txtSearchAddress.setText(member.getAddress());
                    }

                }
            });


            dateDob.valueProperty().addListener((observableValue, oldValue, newValue) ->{
                if(newValue!=null){
                    LocalDate currentDate = LocalDate.now();
                    int years = Period.between(newValue, currentDate).getYears();
                    txtAge.setText(String.valueOf(years));
                }
            } );


            colMemType.setCellFactory(column -> new TableCell<MemberTM, String>() {
                private final ComboBox<String> comboBox = new ComboBox<>(
                        FXCollections.observableArrayList("Premium", "Standard", "Teacher", "Student")
                );

                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);

                    if (empty || item == null) {
                        setGraphic(null);
                    } else {

                        comboBox.setOnAction(null);

                        comboBox.setValue(item);

                        comboBox.setOnAction(event -> {
                            MemberTM currentMember = (MemberTM) getTableRow().getItem();
                            currentMember.setMemType(comboBox.getValue());
                            System.out.println("New mem type : " + currentMember.getMemType());
                        });

                        setGraphic(comboBox);
                    }
                }
            });

            colMemStatus.setCellFactory(column -> new TableCell<MemberTM, String>() {
                private final ComboBox<String> comboBox = new ComboBox<>(
                        FXCollections.observableArrayList("Active", "Inactive", "Suspended")
                );

                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);

                    if (empty) {
                        setGraphic(null);
                    } else {

                        comboBox.setOnAction(null);
                        comboBox.setValue(item);

                        comboBox.setOnAction(event -> {
                            MemberTM currentMember = (MemberTM) getTableRow().getItem();
                            currentMember.setMemStatus(comboBox.getValue());
                            System.out.println("New Status: " + currentMember.getMemStatus());
                        });

                        setGraphic(comboBox);
                    }
                }
            });

            collRegDate.setCellFactory(column -> new TableCell<MemberTM , LocalDate>(){
                private final DatePicker datePicker = new DatePicker();

                @Override
                protected void updateItem(LocalDate item , boolean empty){
                    super.updateItem(item , empty);

                    if(empty || item == null){
                        setGraphic(null);
                    }else{
                        datePicker.setOnAction(null);

                        datePicker.setValue(item);

                        datePicker.setOnAction(event -> {
                            MemberTM currentMember = (MemberTM) getTableRow().getItem();
                            currentMember.setRegDate(datePicker.getValue());
                            System.out.println("New reg Date set for: " + currentMember.getRegDate());
                        });

                        setGraphic(datePicker);
                    }
                }
            });

            colExpDate.setCellFactory(column -> new TableCell<MemberTM , LocalDate>(){
                private final DatePicker datePicker = new DatePicker();

                @Override
                protected void updateItem(LocalDate item , boolean empty){
                    super.updateItem(item , empty);

                    if(empty || item == null){
                        setGraphic(null);
                    }else{
                        datePicker.setOnAction(null);

                        datePicker.setValue(item);

                        datePicker.setOnAction(event -> {
                            MemberTM currentMember = (MemberTM) getTableRow().getItem();
                            currentMember.setExpDate(datePicker.getValue());
                            System.out.println("New Expiry Date set for: " + currentMember.getExpDate());
                        });

                        setGraphic(datePicker);
                    }
                }
            });

            loadTable();

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"System Error :" + e.getMessage()).show();
        }
    }

    public void clearFields(){
        txtFullName.setText("");
        dateDob.setValue(null);
        txtAge.setText("");
        txtaddress.setText("");
        txtTelephone.setText("");
        dateRegisDate.setValue(null);
        dateExpDate.setValue(null);
        cmbMemType.setValue(null);
        cmbMemStatus.setValue(null);

    }

    public void clearSearchFields(){
        txtSearchById.setText("");

        txtSearchName.setText("");
        txtSearchName.setPromptText("Name");

        dateSearchDob.setValue(null);
        dateSearchDob.setPromptText("DOB");

        txtSearchtel.setText("");
        txtSearchtel.setPromptText("Telephone");

        txtSearchAddress.setText("");
        txtSearchAddress.setPromptText("Address");
    }

    public void btnDeleteOnAction(ActionEvent actionEvent) {

        String id = txtSearchById.getText();

        if (id == null || id.trim().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please select the member you want to remove!").show();
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to remove this member?", ButtonType.YES, ButtonType.NO);
        confirm.showAndWait();

        if (confirm.getResult() == ButtonType.YES) {
            try {
                if (serviceType.deleteMember(id)) {
                    new Alert(Alert.AlertType.INFORMATION, "Member Deleted").show();
                    loadTable();
                    clearSearchFields();
                } else {
                    new Alert(Alert.AlertType.WARNING, "Member Not Deleted").show();
                }
            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR,"System Error :" + e.getMessage()).show();
            }
        }
    }

    public void btnUpdateOnAction(ActionEvent actionEvent) {
        MemberTM selectedTM = (MemberTM) tableMemDetails.getSelectionModel().getSelectedItem();

        if (selectedTM == null) {
            new Alert(Alert.AlertType.WARNING, "Please Select Member").show();
            return;
        }

        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION, "Are You sure You want Update Member", ButtonType.YES, ButtonType.NO);
        confirmAlert.showAndWait();

        if (confirmAlert.getResult() == ButtonType.YES) {
            try {
                String id = selectedTM.getMemberId();
                String name = txtSearchName.getText();
                LocalDate dob = dateSearchDob.getValue();
                String address = txtSearchAddress.getText();

                int phone = Integer.parseInt(txtSearchtel.getText());

                String memType = selectedTM.getMemType();
                String memStatus = selectedTM.getMemStatus();
                LocalDate regDate = selectedTM.getRegDate();
                LocalDate expDate = selectedTM.getExpDate();

                Member updatedMember = new Member(id, name, dob, address, phone, memType, regDate, expDate, memStatus);

                if (serviceType.update(updatedMember)) {
                    new Alert(Alert.AlertType.INFORMATION, "Update Sucsessfully").show();
                    loadTable();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Update Failed").show();
                }

            } catch (NumberFormatException e) {
                new Alert(Alert.AlertType.ERROR, "Wrong Phone Number").show();
            } catch (Exception e) {
                new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
            }
        }
    }
}
