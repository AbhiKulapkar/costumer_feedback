package com.jforcesolutions.costumer.feedback.services;

import com.jforcesolutions.costumer.feedback.datatransferobject.feedbackDto;
import com.jforcesolutions.costumer.feedback.datatransferobject.loginDto;
import com.jforcesolutions.costumer.feedback.datatransferobject.registrationDto;
import jakarta.servlet.http.HttpServletRequest;
import com.jforcesolutions.costumer.feedback.entity.entity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface services {

    entity registrationPage(Integer id, registrationDto regDto, loginDto logDto,HttpServletRequest request);
    entity loginPage(Integer id, loginDto loginDto, HttpServletRequest request);
    entity addFeedback(Integer id,feedbackDto fbDto, HttpServletRequest request);
    entity editFeedback(Integer id, feedbackDto fbDto,HttpServletRequest request);
    entity deleteFeedback(Integer id, feedbackDto fbDto,HttpServletRequest request);
    List<entity> viewFeedback(HttpServletRequest request);
}
