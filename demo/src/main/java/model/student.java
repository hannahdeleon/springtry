package model;

public class student {
    private String name, course;

    public String getName(){
        return name;
    }

    public String getCourse(){
        return course;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setCourse(String course){
        this.course = course;
    }

    @Override
    public String toString(){
        return "Student [name=" + name + ", course=" + course + "]";
    }
}

