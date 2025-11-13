package data;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import models.Job;
import models.User;
import models.Application;

public class DataStore {

    private static DataStore instance = null;

    private ObservableList<Job> jobs = FXCollections.observableArrayList();
    private ObservableList<User> users = FXCollections.observableArrayList();
    private ObservableList<Application> applications = FXCollections.observableArrayList();

    private DataStore() {
        // No sample data here (database used instead)
    }

    public static DataStore getInstance() {
        if (instance == null) instance = new DataStore();
        return instance;
    }

    public ObservableList<Job> getJobs() { return jobs; }
    public ObservableList<User> getUsers() { return users; }
    public ObservableList<Application> getApplications() { return applications; }

    public void addJob(Job job) { jobs.add(job); }
    public void addUser(User user) { users.add(user); }
    public void addApplication(Application app) { applications.add(app); }
}
