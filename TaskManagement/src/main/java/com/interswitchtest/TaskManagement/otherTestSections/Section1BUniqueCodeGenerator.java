package com.interswitchtest.TaskManagement.otherTestSections;

import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

@Service
public class Section1BUniqueCodeGenerator {
    private final Set<String> codes = new HashSet<>();
    private final Random random = new Random();

    public String generateCode(){
        String code;
        do {
            code = randomCode();
        }  while (!codes.add(code));
            return  code;

    }

    private String randomCode(){
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String digits = "1234567890";
        String alphaNum = "abcdefghijklmnopqrstuvwxyz0123456789";

        String A = letters.charAt(random.nextInt(26)) + " " + letters.charAt(random.nextInt(26));
        String B = digits.charAt(random.nextInt(10)) + " " + digits.charAt(random.nextInt(10));
        String C = "" + alphaNum.charAt(random.nextInt(36)) + alphaNum.charAt(random.nextInt(36));

        return  A + B + C;
    }

    public Set<String> getAllCodes(){
        return Collections.unmodifiableSet(codes);
    }

    public Boolean validateCodeFormat(String code){
        return code.matches("[A-Z]{2}-\\d{2}-[a-z0-9]{4}$");
    }
}
