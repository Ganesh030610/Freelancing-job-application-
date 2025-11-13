package controlers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

import database.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterController {

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private ChoiceBox<String> roleChoice;

    @FXML
    public void initialize() {
        roleChoice.getItems().addAll("Client", "Freelancer");
        roleChoice.setValue("Freelancer");
    }

    @FXML
    private void onRegister(ActionEvent e) {
        try (Connection con = DBConnect.getConnection()) {
            String q = "INSERT INTO users(name, email, role) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, nameField.getText());
            ps.setString(2, emailField.getText());
            ps.setString(3, roleChoice.getValue());
            ps.executeUpdate();

            new Alert(Alert.AlertType.INFORMATION, "User Registered Successfully!").show();
            nameField.clear(); emailField.clear();
        } catch (Exception ex) {
            ex.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error Saving User").show();
        }
    }

    @FXML
    private void onBack(ActionEvent e) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/views/Home.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
    }
}
