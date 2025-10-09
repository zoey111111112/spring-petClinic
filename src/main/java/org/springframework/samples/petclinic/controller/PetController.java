package org.springframework.samples.petclinic.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.domain.Pet;
import org.springframework.samples.petclinic.domain.PetType;
import org.springframework.samples.petclinic.service.OwnersService;
import org.springframework.samples.petclinic.service.PetsService;
import org.springframework.samples.petclinic.service.TypesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PetController {

	@Autowired
	private OwnersService ownersService;

	@Autowired
	private TypesService typesService;

	@Autowired
	private PetsService petsService;

	@GetMapping("/pets/types")
	public List<PetType> populatePetTypes() {
		return typesService.findAllPetTypes();
	}

	@GetMapping("/pets/{petId}")
	public Pet findPet(@PathVariable("petId") int petId) {
		return petsService.findById(petId);
	}

	@PutMapping("/pets/{petId}")
	public void updatePet(@PathVariable("petId") int petId, @RequestBody Pet pet) {
		if (petId != pet.getId()) {
			throw new IllegalArgumentException("Pet ID in path and body do not match");
		}
		petsService.update(pet);
	}

	@PostMapping("/pets/new")
	public void addPet(@RequestBody Pet pet) {
		petsService.save(pet);
	}
}
