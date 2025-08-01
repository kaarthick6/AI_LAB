package com.kaarthick.projects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class RomaniaGraphController {

    @Autowired
    private RomaniaGraphService graphService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("cities", graphService.getAllCities());
        return "index";
    }

    @PostMapping("/process")
    public String process(
            @RequestParam("option") String option,
            @RequestParam("rootCity") Optional<String> rootCity,
            @RequestParam("sourceCity") Optional<String> sourceCity,
            @RequestParam("destinationCity") Optional<String> destinationCity,
            Model model) {

        List<String> result = new ArrayList<>();
        Map<String, Object> shortestPath = new HashMap<>();

        switch (option) {
            case "bfs":
                result = graphService.bfs(rootCity.orElse(""));
                break;
            case "dfs":
                result = graphService.dfs(rootCity.orElse(""));
                break;
            case "dijkstra":
                shortestPath = graphService.dijkstra(sourceCity.orElse(""), destinationCity.orElse(""));
                break;
        }

        model.addAttribute("option", option);
        model.addAttribute("result", result);
        model.addAttribute("path", shortestPath.get("path"));
        model.addAttribute("cost", shortestPath.get("cost"));
        return "result";
    }
}
