package legalcase.feedback;

public class Feedback {
	
	    private String feedbackId;
	    private String userName;
	    private String caseId;
	    private String message;
	    private String date;

	    public Feedback(String feedbackId, String userName, String caseId, String message, String date) {
	        this.feedbackId = feedbackId;
	        this.userName = userName;
	        this.caseId = caseId;
	        this.message = message;
	        this.date = date;
	    }

	    public String getFeedbackId() {
	        return feedbackId;
	    }

	    public String getUserName() {
	        return userName;
	    }

	    public String getCaseId() {
	        return caseId;
	    }

	    public String getMessage() {
	        return message;
	    }

	    public String getDate() {
	        return date;
	    }

	    public void displayFeedback() {
	        System.out.println("Feedback ID: " + feedbackId);
	        System.out.println("User Name: " + userName);
	        System.out.println("Case ID: " + caseId);
	        System.out.println("Message: " + message);
	        System.out.println("Date: " + date);
	        System.out.println("----------------------------");
	    }
	}