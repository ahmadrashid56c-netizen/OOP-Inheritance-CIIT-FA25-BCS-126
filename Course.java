public class Course {
    String courseCode;
    String courseTitle;

    Course(String courseCode, String courseTitle){
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
    }

    public void startCourse(){
        System.out.println(courseTitle + " has started.");
    }

    public void endCourse(){
        System.out.println(courseTitle + " has ended.");
    }

    public void display(){
        System.out.println("Course Code: " + courseCode);
        System.out.println("Course Title: " + courseTitle);
    }

    @Override
    public String toString(){
        return String.format("%s %s", courseCode, courseTitle);
    }
}

