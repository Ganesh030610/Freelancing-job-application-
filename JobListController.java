package controlers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;

import database.DBConnect;
import models.Job;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.*;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

public class JobListController {

    @FXML private TableView<Job> jobTable;
    @FXML private TableColumn<Job, String> titleCol;
    @FXML private TableColumn<Job, String> descCol;
    @FXML private TableColumn<Job, String> postedByCol;

    @FXML private TextField applicantField;

    @FXML
    public void initialize() {
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        postedByCol.setCellValueFactory(new PropertyValueFactory<>("postedBy"));
        loadJobs();
    }

    private void loadJobs() {
        try (Connection con = DBConnect.getConnection()) {
            String q = "SELECT * FROM jobs";
            ResultSet rs = con.createStatement().executeQuery(q);

            ObservableList<Job> list = FXCollections.observableArrayList();
            while (rs.next()) {
                list.add(new Job(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getString("postedBy")
                ));
            }
            jobTable.setItems(list);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void onApply(ActionEvent e) {
        Job job = jobTable.getSelectionModel().getSelectedItem();
        if (job == null) {
            new Alert(Alert.AlertType.WARNING, "Select a Job First").show();
            return;
        }
        if (applicantField.getText().trim().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Enter your name").show();
            return;
        }

        try (Connection con = DBConnect.getConnection()) {
            String q = "INSERT INTO applications(jobId, applicantName) VALUES(?, ?)";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, job.getId());
            ps.setString(2, applicantField.getText().trim());
            ps.executeUpdate();

            new Alert(Alert.AlertType.INFORMATION, "Applied Successfully!").show();
            applicantField.clear();
        } catch (Exception ex) {
            ex.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Error Applying").show();
        }
    }

    @FXML
    private void onBack(ActionEvent e) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/views/Home.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
    }
}
