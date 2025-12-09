package serviceImpl;

import dao.DoctorDao;
import dao.daoImpl.DoctorDaoImpl;
import models.Doctor;
import service.DoctorService;

import java.util.List;

public class DoctorServiceImpl implements DoctorService {

    DoctorDao doctorDao = new DoctorDaoImpl();

    @Override
    public Doctor findDoctorById(Long hospitalId, Long id) {
        if (hospitalId == null || hospitalId <= 0) {
            throw new IllegalArgumentException("Id не должен быть null или же меньше 0!");
        }
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Id не должен быть null или же меньше 0!");
        }
        try {
            Doctor doctor = doctorDao.findDoctorById(hospitalId, id);
            if (doctor == null) {
                System.out.println("Doctor не найден!");
            }
            return doctor;
        } catch (Exception e) {
            System.out.println("Ошибка, " + e.getMessage());
            return null;
        }
    }

    @Override
    public String assignDoctorToDepartment(Long hospitalId, Long departmentId, List<Long> doctorsId) {
        if (hospitalId == null || hospitalId <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        if (departmentId == null || departmentId <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        if (doctorsId == null || doctorsId.isEmpty()) {
            return "Список doctors null!";
        }
        try {
            doctorDao.assignDoctorToDepartment(hospitalId, departmentId, doctorsId);
            return "Успешно назначен!";
        } catch (Exception e) {
            return "Ошибка, " + e.getMessage();
        }
    }

    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        if (id == null || id <= 0) {
            System.out.println("Id не должен быть null или же меньше 0!");
            return List.of();
        }
        try {
            List<Doctor> doctors = doctorDao.getAllDoctorsByHospitalId(id);
            if (doctors == null || doctors.isEmpty()) {
                System.out.println("В этом hospital null doctors!");
                return List.of();
            }
            return doctors;
        } catch (Exception e) {
            System.out.println("Ошибка, " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long hospitalId, Long id) {
        if (hospitalId == null || hospitalId <= 0) {
            System.out.println("Id не должен быть null или же меньше 0!");
            return List.of();
        }
        if (id == null || id <= 0) {
            System.out.println("Id не должен быть null или же меньше 0!");
            return List.of();
        }
        try {
            List<Doctor> doctors = doctorDao.getAllDoctorsByDepartmentId(hospitalId, id);
            if (doctors == null || doctors.isEmpty()) {
                System.out.println("В этом department null doctors!");
                return List.of();
            }
            return doctors;
        } catch (Exception e) {
            System.out.println("Ошибка,  " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public String add(Long hospitalId, Doctor doctor) {
        if (hospitalId == null || hospitalId <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        if (doctor == null) {
            return "Данные doctor равны null!";
        }

        try {
            doctorDao.add(hospitalId, doctor);
            return "Успешно добавлен!";
        } catch (Exception e) {
            return "Ошибка, " + e.getMessage();
        }
    }

    @Override
    public String removeById(Long hospitalId, Long id) {
        if (hospitalId == null || hospitalId <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        if (id == null || id <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        try {
            doctorDao.removeById(hospitalId, id);
            return "Успешно удален!";
        } catch (Exception e) {
            return "Ошибка, " + e.getMessage();
        }
    }

    @Override
    public String updateById(Long hospitalId, Long id, Doctor doctor) {
        if (hospitalId == null || hospitalId <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        if (id == null || id <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        if (doctor == null) {
            return "Данные doctor равны null!";
        }
        try {
            doctorDao.updateById(hospitalId, id, doctor);
            return "Успешно обновлен!";
        } catch (Exception e) {
            return "Ошибка, " + e.getMessage();
        }
    }
}
