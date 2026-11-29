import java.math.BigDecimal;
public class Billing {
    final int id, patientId; final BigDecimal consultation, medicine, tests;
    Billing(int id,int patientId,BigDecimal consultation,BigDecimal medicine,BigDecimal tests) { this.id=id; this.patientId=patientId; this.consultation=consultation; this.medicine=medicine; this.tests=tests; }
    public BigDecimal total() { return consultation.add(medicine).add(tests); }
    public String toString() { return "Bill "+id+" | Patient "+patientId+" | Consultation: INR "+consultation+" | Medicine: INR "+medicine+" | Tests: INR "+tests+" | Total: INR "+total(); }
}
