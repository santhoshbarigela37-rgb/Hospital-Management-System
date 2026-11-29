public class Patient {
    final int id; String name, illness; int age;
    Patient(int id, String name, int age, String illness) { this.id=id; this.name=name; this.age=age; this.illness=illness; }
    public String toString() { return String.format("Patient %d | %s | Age: %d | %s", id,name,age,illness); }
}
