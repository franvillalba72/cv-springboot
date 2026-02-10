package es.franvillalbaweb.tu_cv_spring_boot.tuCV.service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import es.franvillalbaweb.tu_cv_spring_boot.tuCV.model.CvData;
import es.franvillalbaweb.tu_cv_spring_boot.tuCV.model.Education;
import es.franvillalbaweb.tu_cv_spring_boot.tuCV.model.Experience;
import es.franvillalbaweb.tu_cv_spring_boot.tuCV.model.PersonalDetails;
import es.franvillalbaweb.tu_cv_spring_boot.tuCV.model.Skill;

@Service
public class CvInicializationServiceImpl implements CvInicializationService {

    @Override
    public CvData initializeCvData() {
        CvData cvData = new CvData();
        PersonalDetails personalDetails = new PersonalDetails();
        personalDetails.setFirstName("Francisco");
        personalDetails.setLastName("Villalba García");
        personalDetails.setEmail("franvillalba@me.com");
        personalDetails.setPhone("669624889");
        personalDetails.setAddress("Calle Falsa 123");
        personalDetails.setCity("Murcia");
        personalDetails.setProvince("Murcia");
        personalDetails.setPostalCode("30001");
        personalDetails
                .setProfessionalProfile("Desarrollador Full Stack con experiencia en Java, Spring Boot y React.");
        cvData.setPersonalDetails(personalDetails);

        Education education = new Education();
        education.setInstitution("Universidad de Murcia");
        education.setDegree("Grado en Ingeniería Informática");
        education.setPeriod("2010 - 2014");
        education.setDescription("Estudios universitarios en informática.");
        cvData.setEducations(Collections.singletonList(education)); // Crea una lista inmutable con un solo elemento

        Experience experience = new Experience();
        experience.setJobTitle("Desarrollador Full Stack");
        experience.setCompany("Empresa Ejemplo");
        experience.setPeriod("2014 - 2018");
        experience.setDescription("Desarrollo de aplicaciones web.");
        cvData.setExperiences(List.of(experience)); // Crea una lista inmutable con uno o varios elementos

        Skill skill1 = new Skill();
        skill1.setName("Java");
        skill1.setLevel("Avanzado");
        Skill skill2 = new Skill();
        skill2.setName("Spring Boot");
        skill2.setLevel("Avanzado");
        Skill skill3 = new Skill();
        skill3.setName("React");
        skill3.setLevel("Avanzado");
        cvData.setSkills(Arrays.asList(skill1, skill2, skill3)); // Otra manera de crear una lista que no es inmutable
                                                                 // con uno o varios elementos

        return cvData;
    }
}
