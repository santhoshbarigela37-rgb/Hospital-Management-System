import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class Main {
    static final Scanner in=new Scanner(System.in);
    static String read(String prompt) { System.out.print(prompt); return in.nextLine().trim(); }
    static int number(String prompt) { return Integer.parseInt(read(prompt)); }
    static BigDecimal money(String prompt) { return new BigDecimal(read(prompt)).setScale(2,java.math.RoundingMode.UNNECESSARY); }
    public static void main(String[] args) {
        HospitalManagement h=new HospitalManagement();
        while(true) {
            System.out.println("\n=== HOSPITAL MANAGEMENT SYSTEM ===\n1. Register patient\n2. Search patient\n3. Update patient\n4. Delete patient\n5. List patients\n6. Add doctor\n7. List doctors\n8. Delete doctor\n9. Book appointment\n10. Cancel appointment\n11. List appointments\n12. Join waiting queue\n13. Consult next patient\n14. Show waiting queue\n15. Generate bill\n16. List bills\n17. Dashboard\n0. Exit");
            try {
                switch(number("Choice: ")) {
                    case 1: h.addPatient(number("ID: "),read("Name: "),number("Age: "),read("Illness: ")); break;
                    case 2: System.out.println(h.patient(number("Patient ID: "))); break;
                    case 3: h.updatePatient(number("ID: "),read("New name: "),number("Age: "),read("Illness: ")); break;
                    case 4: h.deletePatient(number("Patient ID: ")); break;
                    case 5: h.showPatients(); break;
                    case 6: h.addDoctor(number("ID: "),read("Name: "),read("Specialization: ")); break;
                    case 7: h.showDoctors(); break;
                    case 8: h.deleteDoctor(number("Doctor ID: ")); break;
                    case 9: System.out.println(h.book(number("Patient ID: "),number("Doctor ID: "),LocalDateTime.parse(read("Date/time (yyyy-MM-dd HH:mm): "),DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm").withResolverStyle(java.time.format.ResolverStyle.STRICT)))); break;
                    case 10: h.cancel(number("Appointment ID: ")); break;
                    case 11: h.showAppointments(); break;
                    case 12: h.enqueue(number("Patient ID: ")); break;
                    case 13: System.out.println("Consulting: "+h.consult()); break;
                    case 14: h.showQueue(); break;
                    case 15: System.out.println(h.bill(number("Patient ID: "),money("Consultation fee: "),money("Medicine fee: "),money("Test fee: "))); break;
                    case 16: h.showBills(); break;
                    case 17: h.dashboard(); break;
                    case 0: System.out.println("Goodbye!"); return;
                    default: System.out.println("Invalid choice."); continue;
                }
                System.out.println("Operation completed.");
            } catch(java.util.NoSuchElementException e) { return; }
              catch(IllegalArgumentException | java.time.DateTimeException | ArithmeticException e) { System.out.println("Error: "+e.getMessage()); }
        }
    }
}
