package in.learning.AOPdemo.service;

public class LoggingImpl {

    public static void statTime(String className, String methodName){
        System.out.println("Executing " + className + "." + methodName);
        System.out.println( "Time : " + System.currentTimeMillis());
    }

    public static void endingTime(String className, String methodName){
        System.out.println("Calling-Off " + className + "." + methodName);
        System.out.println("Time : " + System.currentTimeMillis());
    }

}
