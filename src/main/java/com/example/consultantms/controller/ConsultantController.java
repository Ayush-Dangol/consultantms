
package com.example.consultantms.controller;

import com.example.consultantms.entity.Consultant;
import com.example.consultantms.service.ConsultantService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class ConsultantController {

    private final ConsultantService consultantService;

    @Autowired
    public ConsultantController(ConsultantService consultantService) {
        this.consultantService = consultantService;
    }

    @ModelAttribute
    public void addGlobalAttributes(Model model) {
        model.addAttribute("newConsultant", new Consultant());
        model.addAttribute("openModal", false);
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        addDashboardStats(model);
        model.addAttribute("topConsultants", consultantService.getTopExperienced());
        return "dashboard";
    }

    @GetMapping("/consultants")
    public String list(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "name") String sortBy,
            Model model) {

        Pageable pageable = PageRequest.of(page, 5, Sort.by(sortBy).ascending());
        Page<Consultant> result = consultantService.search(keyword, pageable);

        model.addAttribute("consultants", result.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", result.getTotalPages());
        model.addAttribute("keyword", keyword);
        model.addAttribute("sortBy", sortBy);
        return "consultants/list";
    }

    @PostMapping("/consultants/add")
    public String addSubmit(@Valid @ModelAttribute("newConsultant") Consultant newConsultant,
                             BindingResult result,
                             @RequestParam(defaultValue = "dashboard") String returnTo,
                             Model model) {
        if (result.hasErrors()) {
            model.addAttribute("openModal", true);

            if ("consultants".equals(returnTo)) {
                Pageable pageable = PageRequest.of(0, 5, Sort.by("name").ascending());
                Page<Consultant> resultPage = consultantService.search(null, pageable);
                model.addAttribute("consultants", resultPage.getContent());
                model.addAttribute("currentPage", 0);
                model.addAttribute("totalPages", resultPage.getTotalPages());
                model.addAttribute("keyword", (String) null);
                model.addAttribute("sortBy", "name");
                return "consultants/list";
            }

            addDashboardStats(model);
            return "dashboard";
        }
        consultantService.save(newConsultant);
        return "redirect:/" + returnTo;
    }

    @GetMapping("/consultants/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, HttpServletRequest request) {
        String referer = request.getHeader("Referer");
        model.addAttribute("consultant", consultantService.getById(id));
        model.addAttribute("redirectUrl", referer);
        return "consultants/edit";
    }

    @PostMapping("/consultants/edit/{id}")
    public String editSubmit(@PathVariable Long id,
                              @Valid @ModelAttribute("consultant") Consultant consultant,
                              BindingResult result,
                              @RequestParam(required = false) String redirectUrl) {
        if (result.hasErrors()) {
            return "consultants/edit";
        }
        consultant.setId(id);
        consultantService.save(consultant);

        if (redirectUrl != null && !redirectUrl.isEmpty()) {
        // Extract just the path/query part to keep it clean, or use it directly
        return "redirect:" + redirectUrl.replace("http://localhost:8080", ""); 
    }

        return "redirect:/consultants";
    }

    @GetMapping("/consultants/delete/{id}")
    public String delete(@PathVariable Long id,
      @RequestParam(defaultValue = "consultants") String returnTo) {
    consultantService.delete(id);
    return "redirect:/" + returnTo;
}

    private void addDashboardStats(Model model) {
        model.addAttribute("totalConsultants", consultantService.getTotalCount());
        model.addAttribute("activeConsultants", consultantService.getActiveCount());
        model.addAttribute("inactiveConsultants", consultantService.getInactiveCount());
    }
}