package com.onetarget.studyplatform;

import com.onetarget.studyplatform.repository.*;
import com.onetarget.studyplatform.service.StudyService;
import com.onetarget.studyplatform.service.StudyServiceImpl;
import com.onetarget.studyplatform.service.TestService;
import com.onetarget.studyplatform.service.TestServiceImpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static void printProgressBar(double percentage){
        int barlenth = 20;
        int filled = (int) (percentage / 100 * barlenth);
        System.out.print("[");
        for (int i = 0; i < barlenth; i++){
            if (i < filled){
                System.out.print("=");
            }
            else {
                System.out.print(" ");
            }
        }
        System.out.printf("] %.1f%%%n", percentage);
    }

    public static void main(String[] args) {
        TopicRepository topicRepository = new JdbcTopicRepository();
        StudySessionRepository sessionRepository = new JdbcStudySessionRepository();
        TestRepository testRepository = new JdbcTestRepository();
        StudyService service = new StudyServiceImpl(topicRepository, sessionRepository);
        TestService testService = new TestServiceImpl(testRepository);

        System.out.println(testService.getAllTests());

    }

}