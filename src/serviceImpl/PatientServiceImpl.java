package serviceImpl;

import dao.PatientDao;
import dao.daoImpl.PatientDaoImpl;
import models.Patient;
import service.PatientService;

import java.util.List;
import java.util.Map;

public class PatientServiceImpl implements PatientService {

    PatientDao patientDao = new PatientDaoImpl();

    @Override
    public String addPatientsToHospital(Long id, List<Patient> patients) {
        if (id == null || id <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        if (patients == null || patients.isEmpty()) {
            return "Список patients равно null!";
        }
        try {
            patientDao.addPatientsToHospital(id, patients);
            return "Успешно добавлен!";
        } catch (Exception e) {
            return "Ошибка, " + e.getMessage();
        }
    }

    @Override
    public Patient getPatientById(Long hospitalId, Long id) {
        if (hospitalId == null || hospitalId <= 0) {
            System.out.println("Id не должен быть null или же меньше 0!");
            return null;
        }
        if (id == null || id <= 0) {
            System.out.println("Id не должен быть null или же меньше 0!");
            return null;
        }
        try {
            Patient patient = patientDao.getPatientById(hospitalId, id);
            if (patient == null) {
                System.out.println("Patient не найден, равно null!");
            }
            return patient;
        } catch (Exception e) {
            System.out.println("Ошибка, " + e.getMessage());
            return null;
        }
    }

    @Override
    public Map<Integer, Patient> getPatientByAge(Long hospitalId, Integer age) {
        if (hospitalId == null || hospitalId <= 0) {
            System.out.println("Id не должен быть null или же меньше 0!");
            return Map.of();
        }
        if (age == null || age < 0) {
            System.out.println("Возраст не может быть отрицательным или null!");
            return Map.of();
        }
        try {
            Map<Integer, Patient> result = patientDao.getPatientByAge(hospitalId, age);
            if (result == null || result.isEmpty()) {
                System.out.println("Patient с таким возрастом не найден!");
                return Map.of();
            }
            return result;
        } catch (Exception e) {
            System.out.println("Ошибка, " + e.getMessage());
            return Map.of();
        }
    }

    @Override
    public List<Patient> sortPatientsByAge(Long hospitalId, String ascOrDesc) {
        if (hospitalId == null || hospitalId <= 0) {
            System.out.println("Id не должен быть null или же меньше 0!");
            return List.of();
        }
        if (ascOrDesc == null || ascOrDesc.isBlank()) {
            System.out.println("Не указан тип сортировки asc/desc!");
            return List.of();
        }
        ascOrDesc = ascOrDesc.toLowerCase();
        if (!ascOrDesc.equals("asc") && !ascOrDesc.equals("desc")) {
            System.out.println("Тип сортировки должен быть asc/desc!");
            return List.of();
        }
        try {
            List<Patient> sorted = patientDao.sortPatientsByAge(hospitalId, ascOrDesc);
            if (sorted == null || sorted.isEmpty()) {
                System.out.println("Patients null!");
                return List.of();
            }
            return sorted;
        } catch (Exception e) {
            System.out.println("Ошибка,  " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public String add(Long hospitalId, Patient patient) {
        if (hospitalId == null || hospitalId <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        if (patient == null) {
            return "Данные doctor равны null!";
        }
        try {
            patientDao.add(hospitalId, patient);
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
            patientDao.removeById(hospitalId, id);
            return "Успешно удален!";
        } catch (Exception e) {
            return "Ошибка, " + e.getMessage();
        }
    }

    @Override
    public String updateById(Long hospitalId, Long id, Patient patient) {
        if (hospitalId == null || hospitalId <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        if (id == null || id <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        if (patient == null) {
            return "Данные doctor равны null!";
        }
        try {
            patientDao.updateById(hospitalId, id, patient);
            return "Успешно обновлен!";
        } catch (Exception e) {
            return "Ошибка, " + e.getMessage();
        }
    }
}
