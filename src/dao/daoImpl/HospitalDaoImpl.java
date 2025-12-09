package dao.daoImpl;

import base.Database;
import dao.HospitalDao;
import models.Hospital;
import models.Patient;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class HospitalDaoImpl implements HospitalDao {

    @Override
    public String addHospital(Hospital hospital) {
        Database.hospitals.add(hospital);
        return "Успешно добавлен!";
    }

    @Override
    public Hospital findHospitalById(Long id) {
        for (Hospital hospital : Database.hospitals){
            if (hospital.getId().equals(id)){
                return hospital;
            }
        }
        return null;
    }

    @Override
    public List<Hospital> getAllHospital() {
        return Database.hospitals;
    }

    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        Hospital hospital = findHospitalById(id);
        return hospital.getPatients();
    }

    @Override
    public String deleteHospitalById(Long id) {
        Database.hospitals.removeIf(hospital -> hospital.getId().equals(id));
        return "Успешно удален!";
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        Map<String, Hospital> map = new LinkedHashMap<>();
        for (Hospital hospital : Database.hospitals){
            if (hospital.getAddress().equalsIgnoreCase(address)){
                map.put(address,hospital);
            }
        }
        return map;
    }
}
