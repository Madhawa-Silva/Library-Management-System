package controller;

import com.jfoenix.controls.JFXButton;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.net.URL;

public class DashboardController {

    public AnchorPane rootPane;
    public JFXButton btnBookIssue;
    @FXML
    private JFXButton btnBooks;

    @FXML
    private JFXButton btnMembers;

    @FXML
    private JFXButton btnRentals;


    @FXML
    void btnMembersOnAction(ActionEvent event) {

        URL resource = this.getClass().getResource("/view/members_form.fxml");

        assert resource != null;

        try {
            Parent parent = FXMLLoader.load(resource);

            rootPane.getChildren().clear();
            rootPane.getChildren().add(parent);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @FXML
    void btnBooksOnAction(ActionEvent event) {

        URL resource = this.getClass().getResource("/view/books_form.fxml");

        assert resource != null;

        try {
            Parent parent = FXMLLoader.load(resource);

            rootPane.getChildren().clear();
            rootPane.getChildren().add(parent);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


    public void btnBookIssueOnAction(ActionEvent actionEvent) {
        URL resource = this.getClass().getResource("/view/book_issue_form.fxml");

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
