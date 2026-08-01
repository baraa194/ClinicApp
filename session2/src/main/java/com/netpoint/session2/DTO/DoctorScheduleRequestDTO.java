package com.netpoint.session2.DTO;

import com.netpoint.session2.Enum.DayOfWeek;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DoctorScheduleRequestDTO {
    private Long doctorId;


    private DayOfWeek dayOfWeek;


    private LocalTime startTime;


    private LocalTime endTime;
}
