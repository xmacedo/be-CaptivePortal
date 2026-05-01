package com.futurosuave.captiveportal.repository;

import com.futurosuave.captiveportal.model.GuestAccessLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestAccessLogRepository extends JpaRepository<GuestAccessLog, Long> {
}
