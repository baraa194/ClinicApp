package com.netpoint.session2.repository;

import com.netpoint.session2.Enum.DayOfWeek;
import com.netpoint.session2.model.DoctorSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorScheduleRepo extends JpaRepository<DoctorSchedule,Long> {

    List<DoctorSchedule> findByDoctorId(Long doctorId);
    DoctorSchedule findByDoctorIdAndDayOfWeek(Long doctorId, DayOfWeek dayOfWeek);
}
