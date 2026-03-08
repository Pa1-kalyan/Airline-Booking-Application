package com.pavan.PavanAirline.repo;

import com.pavan.PavanAirline.entities.EmailNotification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailNotificationRepo extends JpaRepository<EmailNotification, Long> {
}
