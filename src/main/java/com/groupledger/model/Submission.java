package com.groupledger.model;

import java.sql.Timestamp;
public class Submission {
    private final int id, taskId, studentId;
    private final String taskName, studentName, description, evidenceLink;
    private final Timestamp submittedAt;

    public Submission(int id, int taskId, String taskName, int studentId, String studentName,
                      String description, String evidenceLink, Timestamp submittedAt) {
           this.id = id; 
           this.taskId = taskId; 
           this.taskName = taskName;
           this.studentId = studentId; 
           this.studentName = studentName;
           this.description = description; 
           this.evidenceLink = evidenceLink;
           this.submittedAt = submittedAt;
    }
    public int getId() {
         return id; 
        }
    public int getTaskId() { 
        return taskId; 
    }
    public String getTaskName() { 
        return taskName; 
    }
    public int getStudentId() { 
        return studentId; 
    }
    public String getStudentName() { 
        return studentName; 
    }
    public String getDescription() { 
        return description; 
    }
    public String getEvidenceLink() { 
        return evidenceLink; 
    }
    public Timestamp getSubmittedAt() { 
        return submittedAt; 
    }

}
