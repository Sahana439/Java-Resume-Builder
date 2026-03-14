import java.util.*;
import java.io.*;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

class Resume {
    private PersonalDetails personal;
    private ArrayList<Education> educationList = new ArrayList<>();
    private ArrayList<String> skills = new ArrayList<>();
    private ArrayList<Experience> experienceList = new ArrayList<>();

    public void setPersonalDetails(PersonalDetails personal) {
        this.personal = personal;
    }

    public void addEducation(Education edu) {
        educationList.add(edu);
    }

    public void addSkill(String skill) {
        skills.add(skill);
    }

    public void addExperience(Experience exp) {
        experienceList.add(exp);
    }

    public String generateResumeText() {
        StringBuilder sb = new StringBuilder();

        sb.append("=== RESUME ==========\n\n");
        sb.append(personal.toString()).append("\n");

        sb.append("\n--- EDUCATION ---\n");
        for (Education e : educationList)
            sb.append(e.toString()).append("\n");

        sb.append("\n--- EXPERIENCE ---\n");
        for (Experience e : experienceList)
            sb.append(e.toString()).append("\n");

        sb.append("\n--- SKILLS ---\n");
        for (String s : skills)
            sb.append("- ").append(s).append("\n");

        return sb.toString();
    }

    public void displayResume() {
        System.out.println(generateResumeText());
    }

    public void saveToTextFile() {
        try {
            FileWriter writer = new FileWriter("Resume.txt");
            writer.write(generateResumeText());
            writer.close();
            System.out.println("Resume saved to Resume.txt");
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }
    public void generatePDF() {
    try {
        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream("Resume.pdf"));

        document.open();
        document.add(new Paragraph(generateResumeText()));
        document.close();

        System.out.println("PDF Generated Successfully!");
    } catch (Exception e) {
        System.out.println("Error generating PDF: " + e);
    }
}
}