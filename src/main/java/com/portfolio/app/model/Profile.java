package com.portfolio.app.model;

import java.util.List;

/**
 * Profile model class representing a developer's portfolio profile.
 *
 * Demonstrates OOP principles:
 *   - Encapsulation: all fields are private with public getters/setters
 *   - Constructor: initializes the object with all required data
 *   - Custom method: getSummary() computes a formatted description
 */
public class Profile {

    // ── Private fields (encapsulation) ──────────────────────────────────────
    private String name;
    private String title;
    private String tagline;
    private String avatarUrl;
    private String email;
    private String location;
    private List<String> skills;
    private List<Project> projects;
    private List<String> navLinks;

    // ── Constructor ──────────────────────────────────────────────────────────
    /**
     * Full constructor to initialize a Profile object.
     *
     * @param name      Full name of the developer
     * @param title     Professional title (e.g. "Frontend Developer")
     * @param tagline   Short descriptive tagline
     * @param avatarUrl Path to the profile avatar image
     * @param email     Contact email address
     * @param location  City / country
     * @param skills    List of technical skills
     * @param projects  List of portfolio projects
     * @param navLinks  Navigation link labels
     */
    public Profile(String name, String title, String tagline,
                   String avatarUrl, String email, String location,
                   List<String> skills, List<Project> projects,
                   List<String> navLinks) {
        this.name      = name;
        this.title     = title;
        this.tagline   = tagline;
        this.avatarUrl = avatarUrl;
        this.email     = email;
        this.location  = location;
        this.skills    = skills;
        this.projects  = projects;
        this.navLinks  = navLinks;
    }

    // ── Custom method ────────────────────────────────────────────────────────
    /**
     * Returns a single-sentence summary combining the name and title.
     * Demonstrates a custom method beyond plain getters/setters.
     *
     * @return formatted summary string
     */
    public String getSummary() {
        return name + " is a " + title + " based in " + location + ".";
    }

    /**
     * Returns the total number of skills listed in this profile.
     *
     * @return skill count
     */
    public int getSkillCount() {
        return skills != null ? skills.size() : 0;
    }

    // ── Getters ──────────────────────────────────────────────────────────────
    public String getName()      { return name; }
    public String getTitle()     { return title; }
    public String getTagline()   { return tagline; }
    public String getAvatarUrl() { return avatarUrl; }
    public String getEmail()     { return email; }
    public String getLocation()  { return location; }
    public List<String>  getSkills()   { return skills; }
    public List<Project> getProjects() { return projects; }
    public List<String>  getNavLinks() { return navLinks; }

    // ── Setters ──────────────────────────────────────────────────────────────
    public void setName(String name)           { this.name = name; }
    public void setTitle(String title)         { this.title = title; }
    public void setTagline(String tagline)     { this.tagline = tagline; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
    public void setEmail(String email)         { this.email = email; }
    public void setLocation(String location)   { this.location = location; }
    public void setSkills(List<String> skills)     { this.skills = skills; }
    public void setProjects(List<Project> projects){ this.projects = projects; }
    public void setNavLinks(List<String> navLinks) { this.navLinks = navLinks; }


    // ── Inner class: Project ─────────────────────────────────────────────────
    /**
     * Nested static class representing a single portfolio project.
     * Encapsulates project data used in the Projects section.
     */
    public static class Project {

        private String title;
        private String description;
        private String tech;
        private String icon;

        public Project(String title, String description, String tech, String icon) {
            this.title       = title;
            this.description = description;
            this.tech        = tech;
            this.icon        = icon;
        }

        /** Returns a badge-ready tech stack label. */
        public String getTechBadge() {
            return "[" + tech + "]";
        }

        public String getTitle()       { return title; }
        public String getDescription() { return description; }
        public String getTech()        { return tech; }
        public String getIcon()        { return icon; }

        public void setTitle(String title)             { this.title = title; }
        public void setDescription(String description) { this.description = description; }
        public void setTech(String tech)               { this.tech = tech; }
        public void setIcon(String icon)               { this.icon = icon; }
    }
}
