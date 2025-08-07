package com.ServiceIMPL;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springdoc.core.converters.models.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.DTO.RequestCategory;
import com.DTO.ResponseCategory;
import com.Entity.Category;
import com.Exception.CategoryNotFoundException;
import com.Repository.CategoryRepo;
import com.Service.CategoryService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CategoryServiceIMPL implements CategoryService {

	@Autowired
	private CategoryRepo cr;

	@Override
	public ResponseCategory registerCategoryINService(RequestCategory requestCategory) {


		if (cr.existsByCategoryName(requestCategory.getCategoryName())) {
			System.out.println("already Exist");
		}

		Category categ = new Category();

		ModelMapper model1 = new ModelMapper();
		Category catg1 = model1.map(requestCategory, Category.class);

		Category category2 = cr.save(catg1);

		System.out.println(category2);

		ModelMapper model2 = new ModelMapper();
		ResponseCategory responseCategory = model2.map(category2, ResponseCategory.class);


		return responseCategory;
	}

	@Override
	public List<ResponseCategory> getAllCategory(int page) {
		
		int size=5;
		PageRequest p = PageRequest.of(page, size);
		List<Category> list = cr.findAll(p).getContent();

		ModelMapper model1 = new ModelMapper();

		List<ResponseCategory> lresponse = new ArrayList<ResponseCategory>();
		for (Category n : list) {
			ResponseCategory mapped = model1.map(n, ResponseCategory.class);
			lresponse.add(mapped);
		}
		System.out.println(lresponse);
		return lresponse;
	}

	@Override
	public ResponseCategory getSingleCateogry(long id) {
		Category categ = cr.findById(id)
				.orElseThrow(() -> new CategoryNotFoundException("Category is not found with this given ID"));

		ModelMapper model2 = new ModelMapper();
		ResponseCategory responseCategory = model2.map(categ, ResponseCategory.class);

		return responseCategory;
	}

	@Override
	public ResponseCategory updateCategoryInService(long id, RequestCategory requestCategory) {

		Category categ = cr.findById(id)
				.orElseThrow(() -> new CategoryNotFoundException("Category is not found with this given ID"));

		categ.setCategoryName(requestCategory.getCategoryName());

		Category categ2 = cr.save(categ);

		ModelMapper model2 = new ModelMapper();
		ResponseCategory responseCategory = model2.map(categ2, ResponseCategory.class);

		return responseCategory;
	}

	@Override
	public String deleteCategory(long id) {
		Category categ = cr.findById(id)
				.orElseThrow(() -> new CategoryNotFoundException("Category is not found with this given ID"));

		cr.delete(categ);

		return "Category Deleted";
	}
}
