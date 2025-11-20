package project2;

public class UndergraduateStudent extends Student {

    public UndergraduateStudent(String name) {
        super(name);
    }

    @Override
    public boolean isPassed() {
        if (marks.isEmpty()) return false;

        double avg = marks.stream().mapToInt(i -> i).average().orElse(0);
        return avg >= 60;
    }

    @Override
    public String getType() {
        return "Undergraduate";
    }
}
