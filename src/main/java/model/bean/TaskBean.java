package model.bean;

public class TaskBean {
    private int id;
    private String inputFile;
    private String outputFile;
    private String status;
    private String message;

    public TaskBean(){}

    // GET / SET
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getInputFile() { return inputFile; }
    public void setInputFile(String inputFile) { this.inputFile = inputFile; }

    public String getOutputFile() { return outputFile; }
    public void setOutputFile(String outputFile) { this.outputFile = outputFile; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
