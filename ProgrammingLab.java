class ProgrammingLab extends LabCourse {

    String language;
    int numberOfPCs;

    ProgrammingLab(String courseCode, String courseTitle,
                   String language, int numberOfPCs) {
        super(courseCode, courseTitle);
        this.language = language;
        this.numberOfPCs = numberOfPCs;
    }

    @Override
    public void display(){
        super.display();
        System.out.println("Language: " + language);
        System.out.println("Number of PCs: " + numberOfPCs);
    }

    @Override
    public String toString(){
        return String.format("%s", super.toString());
    }
}
