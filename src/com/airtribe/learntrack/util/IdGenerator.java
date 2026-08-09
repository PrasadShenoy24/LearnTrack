package com.airtribe.learntrack.util;

public class IdGenerator {
    private static Double studentIDCounter = Double.valueOf(161101);
    private static int courseIDCounter = 101;
    public static String getNextStudentId(){
        return "ST" + (studentIDCounter++);
    }
    public static String getNextCourseId(){
        return "C" + (courseIDCounter++);
    }
}
