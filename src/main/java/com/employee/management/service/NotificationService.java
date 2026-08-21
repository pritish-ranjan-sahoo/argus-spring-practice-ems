package com.employee.management.service;

public interface NotificationService {

    public void sendEmail(String to, String subject, String body);
}
