package controlers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import database.DBConnect;
import models.Application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

public class ApplicationsController {

    @FXML private TableView<Application> appTable;
    @FXML private TableColumn<Application, String> jobTitleCol;
    @FXML private TableColumn<Application, String> applicantCol;

    @FXML
    public void initialize() {
        jobTitleCol.setCellValueFactory(new PropertyValueFactory<>("jobTitle"));
        applicantCol.setCellValueFactory(new PropertyValueFactory<>("applicantName"));
        loadApplications();
    }

    private void loadApplications() {
        try (Connection con = DBConnect.getConnection()) {
            String q = "SELECT j.title AS title, a.applicantName AS applicant FROM applications a JOIN jobs j ON a.jobId = j.id";
            ResultSet rs = con.createStatement().executeQuery(q);

            ObservableList<Application> list = FXCollections.observableArrayList();
            while (rs.next()) {
                list.add(new Application(
                    rs.getString("title"),
                    rs.getString("applicant")
                ));
            }
            appTable.setItems(list);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void onBack(ActionEvent e) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/views/Home.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
    }
}
