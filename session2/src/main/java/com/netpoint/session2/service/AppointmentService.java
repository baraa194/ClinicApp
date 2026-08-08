package com.netpoint.session2.service;

import com.netpoint.session2.DTO.AppointmentRequestDTO;
import com.netpoint.session2.DTO.AppointmentResponseDTO;
import com.netpoint.session2.Enum.AppointmentStatus;
import com.netpoint.session2.Enum.DayOfWeek;
import com.netpoint.session2.Exceptions.AppointmentConflictException;
import com.netpoint.session2.Mapper.AppointmentMapper;
import com.netpoint.session2.model.Appointment;
import com.netpoint.session2.model.Doctor;
import com.netpoint.session2.model.DoctorSchedule;
import com.netpoint.session2.model.Patient;
import com.netpoint.session2.repository.AppointmentRepo;
import com.netpoint.session2.repository.DoctorRepo;
import com.netpoint.session2.repository.DoctorScheduleRepo;
import com.netpoint.session2.repository.PatientRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepo repo;
    @Autowired
    private DoctorRepo doctorRepo;
    @Autowired
    private PatientRepo patientRepo;
    @Autowired
    private AppointmentRepo appointmentRepo;
    @Autowired
    private AppointmentMapper appointmentMapper;
    @Autowired
    private DoctorScheduleRepo schedulerepo;

    public AppointmentResponseDTO saveAppointment(AppointmentRequestDTO appointmentRequestDTO) {
        // check if slot already exsist
        boolean isExist=repo.existsByDoctorIdAndAppointmentTimeAndAppointmentDate(
                appointmentRequestDTO.getDoctorId(),
                appointmentRequestDTO.getAppointmentTime(),
                appointmentRequestDTO.getAppointmentDate()

        );

        Patient patient=patientRepo.findById(appointmentRequestDTO.getPatientId())
                .orElseThrow(()->new RuntimeException("Patient Not Found"));
        Doctor doctor=doctorRepo.findById(appointmentRequestDTO.getDoctorId())
                .orElseThrow(()->new RuntimeException("Doctor Not Found"));

        if(isExist){
            throw new AppointmentConflictException("Appointment Already Exists");
        }
       Appointment appointment = new Appointment();
       appointment.setAppointmentDate(appointmentRequestDTO.getAppointmentDate());
       appointment.setAppointmentTime(appointmentRequestDTO.getAppointmentTime());
      appointment.setDoctor(doctor);
       appointment.setPatient(patient);
       appointment.setCreatedAt(LocalDate.now());
      appointment.setStatus(AppointmentStatus.PENDING);

        Appointment savedAppointment=repo.save(appointmentMapper.toEntity(appointmentRequestDTO));
      AppointmentResponseDTO appointmentResponseDTO=new AppointmentResponseDTO();
      appointmentResponseDTO.setAppointmentDate(savedAppointment.getAppointmentDate());
       appointmentResponseDTO.setAppointmentTime(savedAppointment.getAppointmentTime());
       appointmentResponseDTO.setDoctorId(savedAppointment.getDoctor().getId());
       appointmentResponseDTO.setPatientId(savedAppointment.getPatient().getId());
       appointmentResponseDTO.setStatus(savedAppointment.getStatus());
      appointmentResponseDTO.setCreatedAt(savedAppointment.getCreatedAt());


        return appointmentResponseDTO;

    }


    public List<AppointmentResponseDTO> getAllAppointmentsForPatient(int patientId) {


        List<Appointment> appointments=repo.findByPatientId(patientId)
                .orElseThrow(()->new RuntimeException("Patient Not Found"));

       return appointments.
               stream().map(appointment -> {
                   AppointmentResponseDTO appointmentResponseDTO=new AppointmentResponseDTO();
                   appointmentResponseDTO.setAppointmentDate(appointment.getAppointmentDate());
                   appointmentResponseDTO.setAppointmentTime(appointment.getAppointmentTime());         appointmentResponseDTO.setDoctorId(appointment.getDoctor().getId());
                    appointmentResponseDTO.setPatientId(appointment.getPatient().getId());
                   appointmentResponseDTO.setStatus(appointment.getStatus());
                   appointmentResponseDTO.setCreatedAt(appointment.getCreatedAt());
        return appointmentResponseDTO;
    }).toList();



    }

    public List<AppointmentResponseDTO> findAppointmentByDoctorId(Long doctorId) {

        List<Appointment> appointments=repo.findByDoctorId(doctorId)
                .orElseThrow(()->new RuntimeException("Doctor Not Found"));

        return appointments.
                stream().map(appointment -> {
                    AppointmentResponseDTO appointmentResponseDTO=new AppointmentResponseDTO();
                    appointmentResponseDTO.setAppointmentDate(appointment.getAppointmentDate());
                    appointmentResponseDTO.setAppointmentTime(appointment.getAppointmentTime());         appointmentResponseDTO.setDoctorId(appointment.getDoctor().getId());
                    appointmentResponseDTO.setPatientId(appointment.getPatient().getId());
                    appointmentResponseDTO.setStatus(appointment.getStatus());
                    appointmentResponseDTO.setCreatedAt(appointment.getCreatedAt());
                    return appointmentResponseDTO;
                }).toList();

    }

    // get available slots for doctor
    public List<LocalTime> getAvailableSlots(Long doctorId,LocalDate date)
    {

        // extract day from date
       // DayOfWeek dayOfWeek= date.getDayOfWeek();
        com.netpoint.session2.Enum.DayOfWeek day= DayOfWeek.valueOf(date.getDayOfWeek().name());

        //get doctor schedule
        DoctorSchedule schedule=schedulerepo.findByDoctorIdAndDayOfWeek(doctorId,day);

        List<LocalTime> slots=new ArrayList<>();
        LocalTime current=schedule.getStartTime();
        LocalTime end=schedule.getEndTime();
        while(current.isBefore(end))
        {
            slots.add(current);
            current=current.plusMinutes(30);
        }

        //not available --<exist appointments

        List<Appointment> bookedAppointments= repo.findByDoctorIdAndAppointmentDate(doctorId,date)
                .orElseThrow(()->new RuntimeException("no appointments"));
        List<LocalTime> bookedSlots= bookedAppointments.stream()
                .map(appointment -> appointment.getAppointmentTime().toLocalTime())
                .toList();

        // 9,9:30,10,10:30
        // slots appointment --> 9:30,10
        //filter--> available
        return slots.stream()
                .filter(slot -> !bookedSlots.contains(slot))
                .filter(slot -> !date.equals(LocalDate.now()) || slot.isAfter(LocalTime.now()))
                .collect(Collectors.toList());



    }



    public List<AppointmentResponseDTO> findAppointmentsForToday()
    {
        LocalDate today=LocalDate.now();

        return repo.findByAppointmentDate(today)
                .stream().map(appointmentMapper::toDTO)
                .toList();
    }








}
