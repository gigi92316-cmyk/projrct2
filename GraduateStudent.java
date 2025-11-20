package project2;

public class GraduateStudent extends Student {

    public GraduateStudent(String name) {
        super(name);
    }

    @Override
    public boolean isPassed() {
        if (marks.isEmpty()) return false;

        double avg = marks.stream().mapToInt(i -> i).average().orElse(0);
        return avg >= 80;
    }

    @Override
    public String getType() {
        return "Graduate";
    }
}
