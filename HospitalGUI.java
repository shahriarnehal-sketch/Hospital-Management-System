import javax.swing.*;
import java.awt.*;

public class HospitalGUI extends JFrame {
    private HospitalService service;
    private JTextArea displayArea;

    public HospitalGUI(HospitalService service) {
        this.service = service;

        setTitle("Hospital Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        displayArea = new JTextArea();
        displayArea.setEditable(false);

        JButton addSampleButton = new JButton("Add Sample Data");
        JButton showButton = new JButton("Show Records");

        JPanel panel = new JPanel();
        panel.add(addSampleButton);
        panel.add(showButton);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        addSampleButton.addActionListener(e -> addSampleData());
        showButton.addActionListener(e -> showData());

        setVisible(true);
    }

    private void addSampleData() {
        Patient p1 = new Patient(1, "John Doe", 30, "Fever");
        Patient p2 = new Patient(2, "Alice Smith", 25, "Cough");

        Doctor d1 = new Doctor(101, "Dr. Brown", "Cardiologist");
        Doctor d2 = new Doctor(102, "Dr. Wilson", "Dermatologist");

        service.addPatient(p1);
        service.addPatient(p2);

        service.addDoctor(d1);
        service.addDoctor(d2);

        Appointment a1 = new Appointment(p1, d1, "10-May-2026");
        Appointment a2 = new Appointment(p2, d2, "12-May-2026");

        service.addAppointment(a1);
        service.addAppointment(a2);

        JOptionPane.showMessageDialog(this, "Sample Data Added Successfully!");
    }

    private void showData() {
        displayArea.setText("");

        displayArea.append("===== Patients =====\n");
        for (Patient patient : service.getPatients()) {
            displayArea.append(patient.toString() + "\n");
        }

        displayArea.append("\n===== Doctors =====\n");
        for (Doctor doctor : service.getDoctors()) {
            displayArea.append(doctor.toString() + "\n");
        }

        displayArea.append("\n===== Appointments =====\n");
        for (Appointment appointment : service.getAppointments()) {
            displayArea.append(appointment.toString() + "\n");
        }
    }
}
