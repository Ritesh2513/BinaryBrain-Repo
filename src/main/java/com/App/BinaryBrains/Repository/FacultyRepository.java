package com.App.BinaryBrains.Repository;

import com.App.BinaryBrains.Entity.Faculty;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacultyRepository extends JpaRepository<Faculty,Long> {
}
