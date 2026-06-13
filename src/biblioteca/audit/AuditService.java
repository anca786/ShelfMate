package biblioteca.audit;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AuditService {
    private static AuditService instance;
    private static final String FILE_PATH = "audit.csv";
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private AuditService() {
        try {
            FileWriter fw = new FileWriter(FILE_PATH, false);
            fw.write("nume_actiune,timestamp\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Eroare la creare fisier audit: " + e.getMessage());
        }
    }

    public static AuditService getInstance() {
        if (instance == null) {
            instance = new AuditService();
        }
        return instance;
    }

    public void logAction(String numeActiune) {
        try {
            FileWriter fw = new FileWriter(FILE_PATH, true);
            fw.write(numeActiune + "," + LocalDateTime.now().format(formatter) + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Eroare la scriere audit: " + e.getMessage());
        }
    }
}