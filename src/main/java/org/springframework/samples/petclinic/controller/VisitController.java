package org.springframework.samples.petclinic.controller;

import cn.hutool.core.util.ObjectUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.domain.Owner;
import org.springframework.samples.petclinic.domain.Pet;
import org.springframework.samples.petclinic.domain.Visit;
import org.springframework.samples.petclinic.service.OwnersService;
import org.springframework.samples.petclinic.service.PetsService;
import org.springframework.samples.petclinic.service.TypesService;
import org.springframework.samples.petclinic.service.VisitsService;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class VisitController {


	@Autowired
	private VisitsService visitsService;

	@Autowired
	private PetsService petsService;


	@PostMapping("/pets/{petId}/visits")
	public void addVisit(@PathVariable int petId, @RequestBody Visit visit) {
		visit.setPetId(petId);
		visitsService.save(visit);
	}
}
