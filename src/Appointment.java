import java.time.LocalDateTime;
public class Appointment {
    final int id, patientId, doctorId; final LocalDateTime time;
    Appointment(int id,int patientId,int doctorId,LocalDateTime time) { this.id=id; this.patientId=patientId; this.doctorId=doctorId; this.time=time; }
    public String toString() { return "Appointment "+id+" | Patient "+patientId+" | Doctor "+doctorId+" | "+time; }
}
