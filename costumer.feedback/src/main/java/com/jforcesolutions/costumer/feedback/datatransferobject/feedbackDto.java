
package com.jforcesolutions.costumer.feedback.datatransferobject;



public class feedbackDto {
    private Integer id;
    private String userName;
    private String feedbackMessage;
    private String existingFeedback;
    private String createdAt;

    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}

    public String getUsername() {return userName;}
    public void setUsername(String username) {this.userName = username;}

    public String getFeedbackMessage() {return feedbackMessage;}
    public void setFeedbackMessage(String feedbackMessage) {this.feedbackMessage = feedbackMessage;}

    public String getExistingFeedback() {return existingFeedback;}
    public void setExistingFeedback(String existingFeedback) {this.existingFeedback = existingFeedback;}

    public String getCreatedAt() {return createdAt;}
    public void setCreatedAt(String createdAt) {this.createdAt = createdAt;}

}
