package com.jforcesolutions.costumer.feedback.entity;

import jakarta.persistence.*;
@Table(name = "customer_feedback")
@Entity

public class entity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "userName")
    private String userName;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "confirm_password")
    private String confirmPassword;

    @Column(name = "feedback_message")
    private String feedbackMessage;

    @Column(name = "existing_feedback")
    private String existingFeedback;

    @Column(name="created_at")
    private String createdAt;


    public entity() {
        super();
        // TODO Auto-generated constructor stub
    }

    public entity(Integer id,
                  String userName,
                  String email,
                  String password,
                  String confirmPassword,
                  String feedbackMessage,
                  String existingFeedback,
                  String createdAt)
    {
        this.id = id;
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.confirmPassword = confirmPassword;
        this.feedbackMessage = feedbackMessage;
        this.existingFeedback = existingFeedback;
        this.createdAt = createdAt;
    }

    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}

    public String getUserName() {return userName;}
    public void setUserName(String userName) {this.userName = userName;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}

    public String getConfirmPassword() {return confirmPassword;}
    public void setConfirmPassword(String confirmPassword) {this.confirmPassword = confirmPassword;}

    public String getFeedbackMessage() {return feedbackMessage;}
    public void setFeedbackMessage(String feedbackMessage) {this.feedbackMessage = feedbackMessage;}

    public String getExistingFeedback() {return existingFeedback;}
    public void setExistingFeedback(String existingFeedback) {this.existingFeedback = existingFeedback;}

    public String getCreatedAt() {return createdAt;}
    public void setCreatedAt(String createdAt) {this.createdAt = createdAt;}

}
