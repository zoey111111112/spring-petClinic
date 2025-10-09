package org.springframework.samples.petclinic.controller;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.domain.Owner;
import org.springframework.samples.petclinic.service.OwnersService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;


import java.util.List;

@RestController
@RequestMapping("/api")
public class OwnerController {

	@Autowired
	private OwnersService ownersService;

	@GetMapping("/owners/findList")
	public IPage<Owner> findList(String lastName) {
		IPage<Owner> result =  ownersService.findByLastNameStartingWith(lastName,1,10);
		return result;
	}

	@GetMapping("/owners/{ownerId}")
	public Owner showOwner(@PathVariable("ownerId") int ownerId) {
		Owner owner = this.ownersService.getOwnerDetails(ownerId);
		if(ObjectUtil.isNull(owner)){
			throw new IllegalArgumentException(
				"Owner not found with id: " + ownerId + ". Please ensure the ID is correct ");
		}
		return owner;
	}

	@PutMapping("/owners/{ownerId}")
	public void updateOwner(@PathVariable("ownerId") int ownerId,@RequestBody Owner owner) {
		if (ownerId != owner.getId()) {
			throw new IllegalArgumentException("Owner ID in path and body do not match");
		}
		ownersService.save(owner);
	}

	@PostMapping("/owners/new")
	public void addOwner(@RequestBody Owner owner) {
		ownersService.save(owner);
	}
}
