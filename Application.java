package models;

public class Application {
    private String jobTitle;
    private String applicantName;

    public Application(String jobTitle,String applicantName){
        this.jobTitle=jobTitle; this.applicantName=applicantName;
    }
    public String getJobTitle(){return jobTitle;}
    public String getApplicantName(){return applicantName;}
}
