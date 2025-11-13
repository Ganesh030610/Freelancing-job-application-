package controlers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

public class HomeController {

    private void switchTo(String fxml, ActionEvent e) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/views/" + fxml));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    @FXML private void onRegister(ActionEvent e) throws Exception { switchTo("Register.fxml", e); }
    @FXML private void onPostJob(ActionEvent e) throws Exception { switchTo("PostJob.fxml", e); }
    @FXML private void onViewJobs(ActionEvent e) throws Exception { switchTo("JobList.fxml", e); }
    @FXML private void onViewApplications(ActionEvent e) throws Exception { switchTo("Applications.fxml", e); }
    @FXML private void onExit(ActionEvent e) { System.exit(0); }
}
