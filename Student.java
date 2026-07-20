public class Student {
    String name;
    String course;
    int year;

    Student(String name, String course, int year){
        this.name =name;
        this.course =course;
        this.year=year;
    }

    void introduce(){
        System.out.println("Hi, I'm " + name + ",studying " + course + ", year" + year);
    }
}
