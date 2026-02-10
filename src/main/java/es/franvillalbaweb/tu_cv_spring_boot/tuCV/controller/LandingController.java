package es.franvillalbaweb.tu_cv_spring_boot.tuCV.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import es.franvillalbaweb.tu_cv_spring_boot.tuCV.model.CvData;
import es.franvillalbaweb.tu_cv_spring_boot.tuCV.service.CvInicializationService;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class LandingController {

    private final CvInicializationService cvInicializationService;

    @GetMapping("/")
    public String showIndex() {
        return "index";
    }

    @GetMapping("/cv-form")
    public String showFormCV(Model model) {
        CvData cvData = cvInicializationService.initializeCvData();
        model.addAttribute("cvData", cvData);

        return "cv-form";
    }

    @PostMapping("/generate-cv")
    // @ModelAttribute: Es para indicar que el objeto cvData viene de un formulario
    // para obtener los datos del formulario
    public String generateCv(@ModelAttribute CvData cvData, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("cvData", cvData);
        return "redirect:/cv-display";
    }

    @GetMapping("/cv-display")
    // @ModelAttribute: Aquí obtenemos el objeto cvData que viene de la sesión. El
    // objeto fue añadido en el método generateCv con addFlashAttribute
    public String showCvDisplay(@ModelAttribute("cvData") CvData cvData, Model model) {
        if (cvData.getPersonalDetails() == null) {
            return "redirect:/cv-form";
        }
        model.addAttribute("cvData", cvData);
        return "index";
    }

}
