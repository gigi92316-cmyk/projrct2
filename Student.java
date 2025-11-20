package project2;

import java.util.ArrayList;

public abstract class Student implements Evaluatable {
    protected String name;
    protected ArrayList<Integer> marks;

    public Student(String name) {
        this.name = name;
        this.marks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<Integer> getMarks() {
        return marks;
    }

    public void addMark(int m) {
        marks.add(m);
    }

    public void setMark(int index, int value) {
        marks.set(index, value);
    }

    public abstract String getType();
}
