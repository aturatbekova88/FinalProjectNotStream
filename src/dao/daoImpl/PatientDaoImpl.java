package dao.daoImpl;

import base.Database;
import base.GenId;
import dao.PatientDao;
import models.Hospital;
import models.Patient;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PatientDaoImpl implements PatientDao {

    @Override
    public String add(Long hospitalId, Patient patient) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId().equals(hospitalId)) {
                Long newId = GenId.getPatientId(hospitalId);
                patient.setId(newId);
                hospital.getPatients().add(patient);
            }
        }
        return "Успешно обнавлен!";
    }

    @Override
    public void removeById(Long hospitalId, Long id) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId().equals(hospitalId)) {
                hospital.getPatients().removeIf(patient -> patient.getId().equals(id));
            }
        }
    }

    @Override
    public String updateById(Long hospitalId, Long id, Patient patient) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId().equals(hospitalId)) {
                for (Patient patient1 : hospital.getPatients()) {
                    if (patient1.getId().equals(id)) {
                        patient1.setAge(patient.getAge());
                        patient1.setFirstName(patient.getFirstName());
                        patient1.setLastName(patient.getLastName());
                    }
                }
            }
        }
        return "Успешно обнавлен!";
    }


    @Override
    public String addPatientsToHospital(Long id, List<Patient> patients) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId().equals(id)) {
                for (Patient patient : patients) {
                    Long newId = GenId.getPatientId(id);
                    patient.setId(newId);
                    hospital.getPatients().add(patient);
                }
            }
        }
        return "Успешно добавлен!";
    }

    @Override
    public Patient getPatientById(Long hospitalId, Long id) {
        for (Hospital hospital : Database.hospitals){
            if (hospital.getId().equals(hospitalId)){
                for (Patient patient : hospital.getPatients()){
                    if (patient.getId().equals(id)){
                        return patient;
                    }
                }
            }
        }
        return null;
    }

    @Override
    public Map<Integer, Patient> getPatientByAge(Long hospitalId, Integer age) {
        Map<Integer, Patient> map = new LinkedHashMap<>();
        for (Hospital hospital : Database.hospitals){
            if (hospital.getId().equals(hospitalId)){
                for (Patient patient : hospital.getPatients()){
                    if (patient.getAge() == age){
                        map.put(age,patient);
                    }
                }
            }
        }
        return null;
    }

    @Override
    public List<Patient> sortPatientsByAge(Long hospitalId, String ascOrDesc) {
        if (ascOrDesc.equalsIgnoreCase("asc")){
            for (Hospital hospital : Database.hospitals){
                if (hospital.getId().equals(hospitalId)){
                    hospital.getPatients().sort(Comparator.comparing(Patient::getAge));
                }
            }
        }
        if (ascOrDesc.equalsIgnoreCase("desc")){
            for (Hospital hospital : Database.hospitals){
                if (hospital.getId().equals(hospitalId)){
                    hospital.getPatients().sort(Comparator.comparing(Patient::getAge).reversed());
                }
            }
        }
        return null;
    }
}
