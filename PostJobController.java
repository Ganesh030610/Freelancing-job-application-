package controlers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;

import database.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

public class PostJobController {

    @FXML private TextField titleField;
    @FXML private TextArea descField;
    @FXML private TextField postedByField;

    @FXML
    private void onPost(ActionEvent e) {
        try (Connection con = DBConnect.getConnection()) {
            String q = "INSERT INTO jobs(title, description, postedBy) VALUES(?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setString(1, titleField.getText());
            ps.setString(2, descField.getText());
            ps.setString(3, postedByField.getText());
            ps.executeUpdate();

            new Alert(Alert.AlertType.INFORMATION, "Job Posted Successfully!").show();
            titleField.clear(); descField.clear(); postedByField.clear();
        } catch (Exception ex) {
            ex.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error Posting Job").show();
        }
    }

    @FXML
    private void onBack(ActionEvent e) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/views/Home.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
    }
}
