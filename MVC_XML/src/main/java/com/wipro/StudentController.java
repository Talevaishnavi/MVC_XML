package com.wipro;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class StudentController {

    @GetMapping("/student")
    public String showForm() {

        return "First";
    }

    @PostMapping("/addStudent")
    public ModelAndView submitForm(Student student) {

        ModelAndView mv = new ModelAndView();

        mv.addObject("student", student);

        
        String name = student.getName();
        String email= student.getEmail();
        
        
        if (name.length() < 3 || !name.matches("[a-zA-Z ]+")) {

            mv.addObject("msg",
                    "Name is not correct. Only characters allowed and minimum 3 letters.");

            mv.setViewName("error");

            return mv;
        }

        // Email validation
        else if (!email.contains("@") || !email.contains(".")) {

            mv.addObject("msg",
                    "Email is not correct.");

            mv.setViewName("error");

            return mv;
        }

        
        //here if else any problem in the data 
        //set error page and we need to put else we have to check mail is valid or not like that and for the name also only charcter and it sholud be greater then two and we have to send msg mail not correct or name not correct like this 
        mv.setViewName("success");

        return mv;
    }
}