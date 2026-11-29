import java.util.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
public class HospitalManagement {
    private final ArrayList<Patient> patients = new ArrayList<>();
    private final ArrayList<Doctor> doctors = new ArrayList<>();
    private final HashMap<Integer,Patient> patientIndex = new HashMap<>();
    private final HashMap<Integer,Doctor> doctorIndex = new HashMap<>();
    private final HashSet<Integer> patientIds = new HashSet<>(), doctorIds = new HashSet<>();
    private final Queue<Integer> waiting = new LinkedList<>();
    private final Map<Integer,Appointment> appointments = new LinkedHashMap<>();
    private final List<Billing> bills = new ArrayList<>();
    private int nextAppointment=1, nextBill=1;
    private void require(boolean condition,String message) { if(!condition) throw new IllegalArgumentException(message); }
    private void validatePatient(String name,int age,String illness) { require(!name.isBlank() && !illness.isBlank() && age>=0 && age<=130,"Invalid patient details."); }
    public void addPatient(int id,String name,int age,String illness) {
        validatePatient(name,age,illness); require(id>0 && !patientIds.contains(id),"Invalid or duplicate patient ID.");
        Patient p=new Patient(id,name,age,illness); patients.add(p); patientIndex.put(id,p); patientIds.add(id);
    }
    public Patient patient(int id) { Patient p=patientIndex.get(id); require(p!=null,"Patient not found."); return p; }
    public void updatePatient(int id,String name,int age,String illness) { Patient p=patient(id); validatePatient(name,age,illness); p.name=name; p.age=age; p.illness=illness; }
    public void deletePatient(int id) { Patient p=patient(id); require(appointments.values().stream().noneMatch(a->a.patientId==id) && bills.stream().noneMatch(b->b.patientId==id),"Cannot delete patient with appointments or bills."); waiting.remove(id); patients.remove(p); patientIndex.remove(id); patientIds.remove(id); }
    public void addDoctor(int id,String name,String specialization) { require(id>0 && !doctorIds.contains(id) && !name.isBlank() && !specialization.isBlank(),"Invalid doctor details or duplicate ID."); Doctor d=new Doctor(id,name,specialization); doctors.add(d); doctorIndex.put(id,d); doctorIds.add(id); }
    public void deleteDoctor(int id) { require(doctorIndex.containsKey(id),"Doctor not found."); require(appointments.values().stream().noneMatch(a->a.doctorId==id),"Doctor has appointments."); doctors.remove(doctorIndex.remove(id)); doctorIds.remove(id); }
    public Appointment book(int p,int d,LocalDateTime time) { patient(p); require(doctorIndex.containsKey(d),"Doctor not found."); require(time.isAfter(LocalDateTime.now()),"Choose a future time."); require(appointments.values().stream().noneMatch(a->a.time.equals(time)&&(a.doctorId==d||a.patientId==p)),"Appointment slot already booked."); Appointment a=new Appointment(nextAppointment++,p,d,time); appointments.put(a.id,a); return a; }
    public void cancel(int id) { require(appointments.remove(id)!=null,"Appointment not found."); }
    public void enqueue(int id) { patient(id); require(!waiting.contains(id),"Patient already waiting."); waiting.offer(id); }
    public Patient consult() { require(!waiting.isEmpty(),"Queue is empty."); return patient(waiting.poll()); }
    public Billing bill(int id,BigDecimal c,BigDecimal m,BigDecimal t) { patient(id); require(c.signum()>=0&&m.signum()>=0&&t.signum()>=0,"Amounts cannot be negative."); Billing b=new Billing(nextBill++,id,c,m,t); bills.add(b); return b; }
    private void display(Collection<?> items) { if(items.isEmpty()) System.out.println("No records."); else items.forEach(System.out::println); }
    public void showPatients() { ArrayList<Patient> sorted=new ArrayList<>(patients); sorted.sort(Comparator.comparing(p->p.name,String.CASE_INSENSITIVE_ORDER)); display(sorted); }
    public void showDoctors() { display(doctors); }
    public void showAppointments() { display(appointments.values()); }
    public void showQueue() { display(waiting); }
    public void showBills() { display(bills); }
    public void dashboard() { System.out.printf("Patients: %d | Doctors: %d | Appointments: %d | Waiting: %d | Bills: %d%n",patients.size(),doctors.size(),appointments.size(),waiting.size(),bills.size()); System.out.println("Total billed: INR "+bills.stream().map(Billing::total).reduce(BigDecimal.ZERO,BigDecimal::add)); }
}
