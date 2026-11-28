package hei.school;

/**
 * Sends an SMS. The grading code only depends on this interface:
 * to change the SMS provider, add another implementation (and remove LogSmsSender).
 */
public interface SmsSender {

    void send(String phone, String message);
}
