package com.portfolio.app.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.portfolio.app.model.Profile;
import com.portfolio.app.model.Profile.Project;

/**
 * PortfolioController handles HTTP GET requests for the portfolio web pages.
 *
 * Annotated with @Controller so Spring MVC identifies this class as a
 * request handler.  Each method maps a URL path to a Thymeleaf template
 * and populates the model with data to render.
 */
@Controller
public class PortfolioController {

    /**
     * Handles GET / and GET /index.
     * Builds a Profile object and passes it to the "index" Thymeleaf template.
     *
     * @param model Spring's Model – carries data to the view
     * @return name of the Thymeleaf template (index.html)
     */
    @GetMapping({"/", "/index"})
    public String home(Model model) {

        // ── Skills list ──────────────────────────────────────────────────────
        List<String> skills = List.of(
                "Java", "Spring Boot", "Thymeleaf",
                "HTML5", "CSS3", "JavaScript",
                "REST APIs", "MySQL", "Git", "christiano"
        );

        // ── Portfolio projects ───────────────────────────────────────────────
        List<Project> projects = List.of(
                new Project(
                        "E-Commerce Platform",
                        "Full-stack online store with cart, checkout, and admin panel.",
                        "Spring Boot · MySQL · Thymeleaf",
                        "🛒"
                ),
                new Project(
                        "Task Manager App",
                        "Productivity app with drag-and-drop boards and real-time updates.",
                        "Java · REST API · JavaScript",
                        "📋"
                ),
                new Project(
                        "Weather Dashboard",
                        "Fetches live weather data and displays animated forecasts.",
                        "Spring Boot · OpenWeatherAPI · CSS",
                        "🌤️"
                ),
                new Project(
                        "Weather Dashboard",
                        "Fetches live weather data and displays animated forecasts.",
                        "Spring Boot · OpenWeatherAPI · CSS",
                        "🌤️"
                )
        );

        // ── Nav links ────────────────────────────────────────────────────────
        List<String> navLinks = List.of("Home", "About", "Skills", "Portfolio", "Contact");

        // ── Build Profile model ──────────────────────────────────────────────
        Profile profile = new Profile(
                "Jea",
                "otw jadi AI",
                "Crafting elegant web experiences with clean code and creative vision.",
                "/images/avatar-placeholder.svg",
                "alexa@example.com",
                "Jakarta, Indonesia",
                skills,
                projects,
                navLinks
        );

        // Add profile and its computed summary to the Thymeleaf model
        model.addAttribute("profile", profile);
        model.addAttribute("summary", profile.getSummary());

        return "index";   // maps to src/main/resources/templates/index.html
    }
}
