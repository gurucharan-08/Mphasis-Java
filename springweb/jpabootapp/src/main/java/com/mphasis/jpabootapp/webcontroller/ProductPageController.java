package com.mphasis.jpabootapp.webcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mphasis.jpabootapp.DTO.ProductDTO;
import com.mphasis.jpabootapp.model.ProductModel;
import com.mphasis.jpabootapp.service.ProductService;

@Controller
public class ProductPageController {
	@Autowired
	private ProductService productService;

	@GetMapping("/homepage")
	public String homepage() {
		return "homepage";
	}
	@GetMapping("/productlistpage")
	public String productpage(Model model) {
		model.addAttribute("products", productService.getAllProduct());
		return "productlistpage";
	}

	@GetMapping("/productaddpage")
	public String productaddpage(Model model) {
		model.addAttribute("product", new ProductDTO());
		return "productaddpage";
	}

	@PostMapping("/addproduct")
	public String submitForm(@ModelAttribute("product") ProductDTO productDTO,Model model) {
		productService.Save(new ProductModel(productDTO.getCode(), productDTO.getName(), productDTO.getPrice()));
		return productpage(model);
	}
	




@GetMapping("/delproduct")
public String deleteProduct(@RequestParam("code") String code, Model model) {
    ProductModel pm = productService.getByCode(code);
    System.out.println(code);
    if (pm != null) {
        productService.Delete(code);
    }
    model.addAttribute("products", productService.getAllProduct());
    return "productlistpage";
}


	
	
	
	
	 
}