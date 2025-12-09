package service;

import models.Doctor;

import java.util.List;

public interface DoctorService extends GenericService<Doctor>{

    Doctor findDoctorById(Long hospitalId, Long id);

    // Department‘ти id менен табып, анан Doctor‘лорду листтеги айдилери менен табып анан ошол
    // табылган Department'ге табылган Doctor'лорду кошуп коюнунуз
    String assignDoctorToDepartment(Long hospitalId, Long departmentId, List<Long> doctorsId);
    List<Doctor> getAllDoctorsByHospitalId(Long id);
    List<Doctor> getAllDoctorsByDepartmentId(Long hospitalId, Long id);
}
