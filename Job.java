package models;

public class Job {
    private int id;
    private String title;
    private String description;
    private String postedBy;

    public Job(int id,String title,String description,String postedBy){
        this.id=id; this.title=title; this.description=description; this.postedBy=postedBy;
    }
    public int getId(){return id;}
    public String getTitle(){return title;}
    public String getDescription(){return description;}
    public String getPostedBy(){return postedBy;}
}
