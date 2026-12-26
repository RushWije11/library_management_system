package controllers;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.control.PasswordField;


public class LoginPageController {

    public TextField txtUsername;
    public Button btnLogin;


    @FXML
    private HBox titleBar;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private TextField txtPasswordVisible;
    @FXML
    private CheckBox chkShowPassword;


    private double offsetX;
    private double offsetY;

    private Stage getStage() {
        return (Stage) titleBar.getScene().getWindow();
    }

    @FXML
    void titleBarPressed(MouseEvent event) {
        offsetX = event.getSceneX();
        offsetY = event.getSceneY();
    }

    @FXML
    void titleBarDragged(MouseEvent event) {
        getStage().setX(event.getScreenX() - offsetX);
        getStage().setY(event.getScreenY() - offsetY);
    }

    @FXML
    void btnMinimizeOnAction(ActionEvent event) {
        getStage().setIconified(true);
    }

    @FXML
    void btnCloseOnAction(ActionEvent event) {
        getStage().close();
    }
    public void initialize() {

        txtPasswordVisible.textProperty().bindBidirectional(txtPassword.textProperty());


        txtPasswordVisible.visibleProperty().bind(chkShowPassword.selectedProperty());
        txtPassword.visibleProperty().bind(chkShowPassword.selectedProperty().not());
    }
    public void forgotPasswordOnAction(ActionEvent actionEvent) {
        new Alert(Alert.AlertType.INFORMATION, "Please contact the admin").show();
    }

     Stage dashboardStage = new Stage();

    public void btnloginOnAction(ActionEvent actionEvent)  {
        if(txtUsername.getText().equals("admin") && txtPassword.getText().equals("admin123")){
            try {
                dashboardStage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/View/dashboard.fxml"))));
            }catch (IOException e) {
                throw new RuntimeException(e);
            }

            dashboardStage.show();
            getStage().close();
        }
        else{
            new Alert(Alert.AlertType.INFORMATION, "Please enter the username and password").show();
        }
    }
}
