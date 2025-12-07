package com.example.SBoot_Movie_Crud.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.SBoot_Movie_Crud.Entity.Movie;
import com.example.SBoot_Movie_Crud.Repository.MovieRepository;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class MyController {
    
    @Autowired
     MovieRepository repository;
    
    @GetMapping("/")
    public String loadMain(ModelMap map) {
        List<Movie> movies = repository.findAll();
        if (!movies.isEmpty()) {
            map.put("movies", movies);
        }
        return "Main.html";  
    }
    
    @GetMapping("/add")
    public String loadAdd(Model model) {
        model.addAttribute("movie", new Movie());  
        return "Add.html";
    }
    
    @PostMapping("/add")
    public String add(@ModelAttribute Movie movie, RedirectAttributes attributes) {
        repository.save(movie);
        attributes.addFlashAttribute("message", "Movie records saved successfully!!!");
        return "redirect:/";
    }
    
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes attributes) {
        repository.deleteById(id);
        attributes.addFlashAttribute("message", "Movie records deleted successfully!!!");
        return "redirect:/";
    }
    
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, ModelMap map) {
        Movie movie = repository.findById(id).orElseThrow();  // Ensure this handles non-existent IDs eventually
        map.put("movie", movie);
        return "Edit.html";
    }
    
    @PostMapping("/edit")
    public String updateMovie(@ModelAttribute Movie movie, RedirectAttributes attributes) {
        repository.save(movie);
        attributes.addFlashAttribute("message", "Movie records updated successfully!!!");
        return "redirect:/";
    }
}
