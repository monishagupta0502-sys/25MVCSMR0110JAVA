package week5;

class worker{
    int id;
    String name;

    public worker(int id,String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "worker{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class ToStringExample {
    public static void main(String[] args) {
        worker obj = new worker(888,"Anjana");
    }
}
