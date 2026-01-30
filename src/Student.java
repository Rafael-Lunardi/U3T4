import java.lang.foreign.StructLayout;

public class Student {
    private String name;
    private int gradeLevel;
    private String school;

    public Student(String n, int gl, String s){
        name = n;
        gradeLevel = gl;
        school = s;
    }

    public Student(String n, int gl){
        name = n;
        gradeLevel = gl;
        if(gradeLevel > 1){school = "elementary school";}
        if(gradeLevel > 5){school = "middle school";}
        if(gradeLevel > 8){school = "high school";}
        if(gradeLevel > 12 || gradeLevel < 1){school = "unknown";}





    }

    public String studentInfo() {
        return name + " is in grade " + gradeLevel + " and goes to " + school;
    }
}

