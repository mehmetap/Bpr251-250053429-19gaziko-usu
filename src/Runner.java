public class Runner implements Comparable<Runner> {
    private int bibNumber;
    private String name;
    private String city;
    private int finishSeconds;

    public Runner(int bibNumber, String name, String city, int finishSeconds) {
        this.bibNumber = bibNumber;
        this.name = name;
        this.city = city;
        this.finishSeconds = finishSeconds;
    }

    public int getBibNumber() {
        return bibNumber;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public int getFinishSeconds() {
        return finishSeconds;
    }

    @Override
    public int compareTo(Runner other) {
        return Integer.compare(finishSeconds, other.finishSeconds);
    }

    @Override
    public String toString() {
        int hours = finishSeconds / 3600;
        int minutes = finishSeconds % 3600 / 60;
        int seconds = finishSeconds % 60;
        return "#" + bibNumber + " " + name + " (" + city + ") "
                + String.format("%d:%02d:%02d", hours, minutes, seconds);
    }
}