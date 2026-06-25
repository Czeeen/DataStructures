import java.util.Objects;

public class DataPoint {
    public int id;
    public Double value;

    public DataPoint (int id, Double value) {
        this.id = id;
        this.value = value;
    }

    @Override
    public String toString() {
        return "DataPoint{ id:" + id + " value:" + value + " }";
    }

    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if(o == null || this.getClass() != o.getClass()){
            return false;
        }

        DataPoint point = (DataPoint) o;
        return this.id == point.id && Objects.equals(this.value, point.value);
    }

    @Override
    public int hashCode(){
        return Objects.hash(id, value);
    }

    public static void main(String[] args){
        DataPoint p1 = new DataPoint(1, 23.43);
        DataPoint p2 = new DataPoint(1, 23.43);
        System.out.println(p1.toString());
        System.out.println(p1.hashCode());
        System.out.println(p2.toString());
        System.out.println(p2.hashCode());
        System.out.println("Сравнение через == (ссылки): " + (p1 == p2));
        System.out.println("Сравнение через equals (содержимое): "  + p1.equals(p2));
    }
}
