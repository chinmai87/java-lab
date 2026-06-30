class Hospital {
    private static String hospitalName = "City Care Superspeciality Hospital";
    private static String emergencyHotline = "+1-800-999-EHRX";

    static class Doctor {
        private int doctorId;
        private String doctorName;
        private String specialization;

        public Doctor(int doctorId, String doctorName, String specialization) {
            this.doctorId = doctorId;
            this.doctorName = doctorName;
            this.specialization = specialization;
        }

        public void displayDoctorDetails() {
            System.out.println("===== Medical Staff Profile =====");
            System.out.println("Doctor ID: DOC" + doctorId);
            System.out.println("Name: Dr. " + doctorName);
            System.out.println("Specialization: " + specialization);

            System.out.println("Facility: " + hospitalName);
            System.out.println("Emergency Call Line: " + emergencyHotline);
            System.out.println("=================================\n");
        }
    }
}

public class prg12 {
    public static void main(String[] args) {
        Hospital.Doctor doc1 = new Hospital.Doctor(301, "Ananya Verma", "Cardiologist");
        Hospital.Doctor doc2 = new Hospital.Doctor(302, "David Miller", "Neurologist");

        doc1.displayDoctorDetails();
        doc2.displayDoctorDetails();
    }
}