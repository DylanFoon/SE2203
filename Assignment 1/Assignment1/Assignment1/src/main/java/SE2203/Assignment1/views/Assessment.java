package SE2203.Assignment1.views;

public class Assessment {
    private String name;
    private String type;
    private Double weight;
    private Boolean marked;
    private Double mark;

    public Assessment(String name, String type, Double weight, Boolean marked, Double mark) {
        this.name = name;
        this.type = type;
        this.weight = weight;
        this.marked = marked;
        this.mark = mark;
    }

    public Assessment() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {

    }
    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Boolean getMarked() {
        return marked;
    }

    public void setMarked(Boolean marked) {
        this.marked = marked;
    }

    public Double getMark() {
        return mark;
    }

    public void setMark(Double mark) {
        this.mark = mark;
    }


}
