package dao.daoImpl;

import base.Database;
import base.GenId;
import dao.DoctorDao;
import models.Department;
import models.Doctor;
import models.Hospital;

import java.util.List;

public class DoctorDaoImpl implements DoctorDao {

    @Override
    public String add(Long hospitalId, Doctor doctor) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId().equals(hospitalId)) {
                Long newId = GenId.getDoctorId(hospitalId);
                doctor.setId(newId);
                hospital.getDoctors().add(doctor);
            }
        }
        return "Успешно добавлен!";
    }

    @Override
    public void removeById(Long hospitalId, Long id) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId().equals(hospitalId)) {
                hospital.getDoctors().removeIf(doctor -> doctor.getId().equals(id));
            }
        }
    }

    @Override
    public String updateById(Long hospitalId, Long id, Doctor newdoctor) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId().equals(hospitalId)) {
                for (Doctor doctor : hospital.getDoctors()) {
                    if (doctor.getId().equals(id)) {
                        doctor.setExperienceYear(newdoctor.getExperienceYear());
                        doctor.setFirstName(doctor.getFirstName());
                        doctor.setLastName(doctor.getLastName());
                        doctor.setGender(doctor.getGender());
                    }
                }
            }
        }
        return "Успешно обнавлен!";
    }

    @Override
    public Doctor findDoctorById(Long hospitalId, Long id) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId().equals(hospitalId)) {
                for (Doctor doctor : hospital.getDoctors()) {
                    if (doctor.getId().equals(id)) {
                        return doctor;
                    }
                }
            }
        }
        return null;
    }

    @Override
    public String assignDoctorToDepartment(Long hospitalId, Long departmentId, List<Long> doctorsId) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId().equals(hospitalId)) {
                for (Department department : hospital.getDepartments()) {
                    if (department.getId().equals(departmentId)) {
                        for (Doctor doctor : hospital.getDoctors()) {
                            for (Long doctorId : doctorsId) {
                                if (doctor.getId().equals(doctorId)) {
                                    department.getDoctors().add(doctor);
                                }
                            }
                        }
                    }
                }
            }
        }
        return "Doctor успешно назначен в Department!";
    }

    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId().equals(id)) {
                return hospital.getDoctors();
            }
        }
        return null;
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long hospitalId, Long id) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId().equals(hospitalId)) {
                for (Department department : hospital.getDepartments()) {
                    if (department.getId().equals(id)) {
                        return department.getDoctors();
                    }
                }
            }
        }
        return null;
    }



}
