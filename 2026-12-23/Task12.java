@FunctionalInterface
interface EvidenceOperation {
    void processEvidence(Evidence evidence);
}

@FunctionalInterface
interface ForensicAnalysis extends EvidenceOperation {
}

class Evidence {
    private final int evidenceId;
    private final String evidenceName;
    private final String evidenceType;
    private final String collectedFrom;
    //constructor
    Evidence(int evidenceId, String evidenceName, String evidenceType, String collectedFrom) {
        if (evidenceId <= 0 || evidenceName == null || evidenceName.isBlank() || evidenceType == null || evidenceType.isBlank() || collectedFrom == null || collectedFrom.isBlank()) {
            throw new IllegalArgumentException("Invalid Forensic Details!");
        }
        this.evidenceId = evidenceId;
        this.evidenceName = evidenceName;
        this.evidenceType = evidenceType;
        this.collectedFrom = collectedFrom;
    }

    void displayEvidenceDetails() {
        System.out.println("Evidence ID    : " + evidenceId);
        System.out.println("Evidence Name  : " + evidenceName);
        System.out.println("Evidence Type  : " + evidenceType);
        System.out.println("Collected From : " + collectedFrom);
    }
}

class ForensicLab {
    private final String labName;
    ForensicLab(String labName) {
        if (labName == null || labName.isBlank()) {
            throw new IllegalArgumentException("Lab name cannot be empty.");
        }




        this.labName = labName;
    }

    void analyzeEvidence(Evidence evidence) {
        if (evidence == null) {
            System.out.println("Invalid evidence record!");
            return;
        }
        System.out.println("\nAnalyzing Evidence...");
        System.out.println("Forensic Lab: " + labName);
        evidence.displayEvidenceDetails();
        System.out.println("Evidence analysis completed successfully!");
    }
}

class DigitalForensicSystem {

    public static void main(String[] args) {
        System.out.println("===== DIGITAL FORENSIC EVIDENCE SYSTEM =====");

        Evidence laptop = new Evidence(101, "Suspect Laptop", "Digital Device", "Crime Scene A");
        Evidence hardDrive = new Evidence(102, "External Hard Drive", "Storage Media", "Suspect Residence");
        Evidence transactionReport = new Evidence(103, "Transaction Report", "Document", "Cybercrime Unit");
        ForensicLab forensicLab = new ForensicLab("Cyber Forensic Analysis Lab");

        // Using inherited functional interface with method reference
        ForensicAnalysis forensicAnalysis = forensicLab::analyzeEvidence;

        forensicAnalysis.processEvidence(laptop);

        forensicAnalysis.processEvidence(hardDrive);

        forensicAnalysis.processEvidence(transactionReport);

        System.out.println("\nForensic evidence processing completed.");
    }
}
