class Demo {
    public static void main(String[] args) {

        Course c = new Course("CS101", "Introduction to CS");
        LabCourse l = new LabCourse("CS102", "Physic Lab");
        ProgrammingLab p = new ProgrammingLab("CS103", "Java Programming Lab", "Java",  30);

        // Course
        c.startCourse();
        c.display();
        c.endCourse();
        System.out.println(c);
        System.out.println();

        // LabCourse
        l.startCourse();
        l.display();
        l.endCourse();
        System.out.println(l);
        System.out.println();

        // ProgrammingLab
        p.startCourse();
        p.display();
        p.endCourse();
        System.out.println(p);
    }
}
