package com.jforcesolutions.costumer.feedback.controller;
import com.jforcesolutions.costumer.feedback.datatransferobject.feedbackDto;
import com.jforcesolutions.costumer.feedback.datatransferobject.loginDto;
import com.jforcesolutions.costumer.feedback.datatransferobject.registrationDto;
import com.jforcesolutions.costumer.feedback.entity.entity;
import com.jforcesolutions.costumer.feedback.services.services;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value= "/feedback")
public class controller {

@Autowired
private services feedbackServices;


@PostMapping("/registrationPage")
    public ResponseEntity<?> registrationPage(@RequestBody Integer id, registrationDto regDto, loginDto logDto, HttpServletRequest request){
    try{
        entity savedregistrationPage = feedbackServices.registrationPage(id,regDto, logDto,request);
        return ResponseEntity.ok().body(savedregistrationPage);
    }catch(IllegalArgumentException e){
        e.printStackTrace();
        return ResponseEntity.badRequest().body(e.getMessage());
    }catch(Exception e){
        e.printStackTrace();
        return ResponseEntity.internalServerError().body("Something went wrong while registrating your feedback");
    }
  }

  @PostMapping("/loginPage")
  public ResponseEntity<?> loginPage(@RequestBody Integer id, loginDto loginDto, HttpServletRequest request){
    try{
        entity saveLoginPage = feedbackServices.loginPage(id,loginDto,request);
        return ResponseEntity.ok().body(saveLoginPage);
    }catch(IllegalArgumentException e){
        e.printStackTrace();
        return ResponseEntity.badRequest().body(e.getMessage());
    }catch (Exception e){
        e.printStackTrace();
        return ResponseEntity.internalServerError().body("Something went wrong while login");
    }
  }

  @PostMapping("/addfeedback")
  public ResponseEntity<?> addfeedback(@RequestBody Integer id, feedbackDto feedbackDto, HttpServletRequest request){
    try{
        entity saveaddedfeedback = feedbackServices.addFeedback(id, feedbackDto, request);
        return ResponseEntity.ok().body(saveaddedfeedback);
    }catch(IllegalArgumentException e){
        e.printStackTrace();
        return ResponseEntity.badRequest().body(e.getMessage());
    }catch (Exception e){
        e.printStackTrace();
        return ResponseEntity.internalServerError().body("Something went wrong while adding feedback");
    }
  }

@PutMapping("/editFeedback")
    public ResponseEntity<?> editFeedback(@RequestBody Integer id, feedbackDto fbDto, HttpServletRequest request){
    try{
        entity saveEditedfeedback = feedbackServices.editFeedback(id, fbDto, request);
        return ResponseEntity.ok().body(saveEditedfeedback);
    }catch(IllegalArgumentException e){
        e.printStackTrace();
        return ResponseEntity.badRequest().body(e.getMessage());
    }catch (Exception e){
        e.printStackTrace();
        return ResponseEntity.internalServerError().body("Something went wrong while editing feedback");
    }
  }

@GetMapping("/viewFeedback")
    public ResponseEntity<?> viewFeedback(@RequestParam HttpServletRequest request){
    try{
     List<entity> viewFeedback = feedbackServices.viewFeedback(request);
     return ResponseEntity.ok(viewFeedback);
    }catch(IllegalArgumentException e){
        e.printStackTrace();
        return ResponseEntity.badRequest().body(e.getMessage());
    }catch (Exception e){
        e.printStackTrace();
        return ResponseEntity.badRequest().body("Something went wrong while viewing feedback");
    }
}

@DeleteMapping("/deleteFeedback")
    public ResponseEntity<?> deleteFeedback(@RequestParam Integer id,feedbackDto fbDto, HttpServletRequest request){
    try{
        feedbackServices.deleteFeedback(id,fbDto,request);
        return ResponseEntity.ok().body("Feedback deleted");
    }catch(IllegalArgumentException e){
        e.printStackTrace();
        return ResponseEntity.badRequest().body(e.getMessage());
    }catch (Exception e){
        e.printStackTrace();
        return ResponseEntity.badRequest().body("Something went wrong while deleting feedback");
    }
}


}
