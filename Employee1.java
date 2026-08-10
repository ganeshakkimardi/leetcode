package practise.leetCode;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class Employee1 {
    int id;
    String name;

    Employee1(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Employee1)) return false;

        Employee1 other = (Employee1) obj;
        return id == other.id && Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}

class main {
    public static void main(String[] args) {

        Map<Employee1, String> map = new HashMap<>();

        Employee1 e1 = new Employee1(101, "Ganesh");
        Employee1 e2 = new Employee1(101, "Ganesh");

        map.put(e1, "Java Developer");

        System.out.println(map.get(e2)); // Java Developer
    }
}
