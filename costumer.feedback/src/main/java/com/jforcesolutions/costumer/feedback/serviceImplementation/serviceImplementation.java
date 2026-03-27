package com.jforcesolutions.costumer.feedback.serviceImplementation;

import com.jforcesolutions.costumer.feedback.datatransferobject.feedbackDto;
import com.jforcesolutions.costumer.feedback.datatransferobject.loginDto;
import com.jforcesolutions.costumer.feedback.datatransferobject.registrationDto;
import com.jforcesolutions.costumer.feedback.entity.entity;
import com.jforcesolutions.costumer.feedback.repository.repository;
import com.jforcesolutions.costumer.feedback.services.services;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class serviceImplementation implements services {

    @Autowired
    private repository jforcerepository;


    @Override
    public entity registrationPage(Integer id, registrationDto regDto, loginDto logDto, HttpServletRequest request) {
        String username = regDto.getUserName();
        String email = regDto.getEmail();
        String password = regDto.getPassword();
        String confirmPassword = regDto.getConfirmPassword();


        if(username == null || email == null || password == null || confirmPassword == null) {
            throw new NullPointerException("username or email or password or confirm password cannot be null");
        }

        if(!password.equals(confirmPassword)) {
            throw new NullPointerException("password or confirm password should be same");
        }


        entity responseRegisterationPage = new entity();
        responseRegisterationPage.setUserName(username);
        responseRegisterationPage.setEmail(email);
        responseRegisterationPage.setPassword(password);
        responseRegisterationPage.setConfirmPassword(confirmPassword);
        entity savedregisterationPage = jforcerepository.save(responseRegisterationPage);
        return savedregisterationPage;

    }

    @Override
    public entity loginPage(Integer id, loginDto loginDto, HttpServletRequest request) {
        String  username = loginDto.getUserName();
        String password = loginDto.getPassword();

        if (username == null || !username.equals(username)){
            throw new NullPointerException("Invalid username or password");
        }
        if (password == null || !password.equals(password)){
            throw new NullPointerException("Invalid username or password");
        }
        entity responseLoginPage = new entity();
        responseLoginPage.setUserName(username);
        responseLoginPage.setPassword(password);

        entity savedloginPage = jforcerepository.save(responseLoginPage);
        return savedloginPage;
    }

    @Override
    public entity addFeedback(Integer id, feedbackDto fbDto, HttpServletRequest request) {
        Integer ID = fbDto.getId();
        String userName = fbDto.getUsername();
        String addedFeedbackMessage = fbDto.getFeedbackMessage();


      if(addedFeedbackMessage == null) {
      throw new NullPointerException("message cannot be null");
      }

      entity addFeedbackPage = new entity();
      addFeedbackPage.setUserName(userName);
      addFeedbackPage.setFeedbackMessage(addedFeedbackMessage);
      entity savedaddedfeedbackPage = jforcerepository.save(addFeedbackPage);

      return savedaddedfeedbackPage;
    }

    @Override
    public entity editFeedback(Integer id, feedbackDto fbDto, HttpServletRequest request) {
        Integer ID = fbDto.getId();
        String userName = fbDto.getUsername();
        String existingFeedbackMessage = fbDto.getFeedbackMessage();

        if (existingFeedbackMessage == null) {
            throw new NullPointerException("message cannot be null");
        }
        entity editedFeedbackPage = new entity();
        editedFeedbackPage.setUserName(userName);
        editedFeedbackPage.setFeedbackMessage(existingFeedbackMessage);
        entity savededitedfeedbackPage = jforcerepository.save(editedFeedbackPage);
        return savededitedfeedbackPage;


    }

    @Override
    public entity deleteFeedback(Integer id, feedbackDto fbDto, HttpServletRequest request) {

        Optional<entity> deletedfeedbackPage = jforcerepository.findById(id);

        if(deletedfeedbackPage.isEmpty()) {
            throw new IllegalArgumentException("Feedback not found");
        }

        entity deletedfeedbackPageEntity = deletedfeedbackPage.get();
        jforcerepository.delete(deletedfeedbackPageEntity);
        return deletedfeedbackPageEntity;
    }

    @Override
    public List<entity> viewFeedback(HttpServletRequest request) {
        return jforcerepository.findAll();
    }
}
