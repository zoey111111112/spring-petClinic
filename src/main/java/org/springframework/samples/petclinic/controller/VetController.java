package org.springframework.samples.petclinic.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.service.VetsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.samples.petclinic.domain.Vet;

import java.util.List;

@Controller
public class VetController {

	@Autowired
	private VetsService vetsService;


	@GetMapping("/vets.html")
	public String showVetList(@RequestParam(defaultValue = "1") int page, Model model) {
		// Here we are returning an object of type 'Vet' rather than a collection of Vet
		// objects so it is simpler for Object-Xml mapping
		Page<Vet> paginated = findPaginated(page);
		return addPaginationModel(page, paginated, model);
	}

	private String addPaginationModel(int page, Page<Vet> paginated, Model model) {
		List<Vet> listVets = paginated.getRecords();
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", paginated.getPages());
		model.addAttribute("totalItems", paginated.getTotal());
		model.addAttribute("listVets", listVets);
		return "vets/vetList";
	}

	private Page<Vet> findPaginated(int page) {
		int pageSize = 5;
		Page<Vet> paginated = new Page<>(page, pageSize);
		return vetsService.page(paginated, null);
	}

	@GetMapping({ "/vets" })
	public @ResponseBody List<Vet> showResourcesVetList() {
		// Here we are returning an object of type 'Vet' rather than a collection of Vet
		// objects so it is simpler for JSon/Object mapping
		return vetsService.list();
	}
}
