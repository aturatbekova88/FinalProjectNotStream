package serviceImpl;

import dao.HospitalDao;
import dao.daoImpl.HospitalDaoImpl;
import models.Hospital;
import models.Patient;
import service.HospitalService;

import java.util.List;
import java.util.Map;

public class HospitalServiceImpl implements HospitalService {

    HospitalDao hospitalDao = new HospitalDaoImpl();

    @Override
    public String addHospital(Hospital hospital) {
        if (hospital == null) {
            return "Данные hospital равны null!";
        }
        try {
            if (hospital.getHospitalName() == null || hospital.getHospitalName().isBlank()) {
                return "Название hospital не должно быть null!";
            }
            if (hospital.getAddress() == null || hospital.getAddress().isBlank()) {
                return "Адрес hospital не должен быть null!";
            }
            hospitalDao.addHospital(hospital);
            return "Успешно добавлен!";
        } catch (Exception e) {
            System.out.println("Ошибка, " + e.getMessage());
            return "Не удалось добавить hospital!";
        }
    }

    @Override
    public Hospital findHospitalById(Long id) {
        if (id == null || id <= 0) {
            System.out.println("Id не должен быть null или же меньше 0!");
            return null;
        }
        try {
            Hospital hospital = hospitalDao.findHospitalById(id);
            if (hospital == null) {
                System.out.println("Hospital не найден!");
            }
            return hospital;
        } catch (Exception e) {
            System.out.println("Ошибка, " + e.getMessage());
            return null;
        }
    }

    @Override
    public List<Hospital> getAllHospital() {
        try {
            List<Hospital> hospitals = hospitalDao.getAllHospital();
            if (hospitals == null || hospitals.isEmpty()) {
                System.out.println("Hospitals равны null!");
                return List.of();
            }
            return hospitals;
        } catch (Exception e) {
            System.out.println("Ошибка, " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        if (id == null || id <= 0) {
            System.out.println("Id не должен быть null или же меньше 0!");
            return List.of();
        }
        try {
            List<Patient> patients = hospitalDao.getAllPatientFromHospital(id);
            if (patients == null || patients.isEmpty()) {
                System.out.println("В этом hospital null patients!");
                return List.of();
            }
            return patients;
        } catch (Exception e) {
            System.out.println("Ошибка, " + e.getMessage());
            return List.of();
        }
    }

    @Override
    public String deleteHospitalById(Long id) {
        if (id == null || id <= 0) {
            return "Id не должен быть null или же меньше 0!";
        }
        try {
            hospitalDao.deleteHospitalById(id);
            return "Успешно удален!";
        } catch (Exception e) {
            return "Ошибка, " + e.getMessage();
        }
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        if (address == null || address.isBlank()) {
            System.out.println("Адрес не должен равнятся null!");
            return Map.of();
        }
        try {
            Map<String, Hospital> map = hospitalDao.getAllHospitalByAddress(address);
            if (map == null || map.isEmpty()) {
                System.out.println("По этому адресу hospitals null!");
                return Map.of();
            }
            return map;
        } catch (Exception e) {
            System.out.println("Ошибка, " + e.getMessage());
            return Map.of();
        }
    }
}
