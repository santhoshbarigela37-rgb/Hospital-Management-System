public class Doctor {
    final int id; final String name, specialization;
    Doctor(int id,String name,String specialization) { this.id=id; this.name=name; this.specialization=specialization; }
    public String toString() { return "Doctor "+id+" | "+name+" | "+specialization; }
}
