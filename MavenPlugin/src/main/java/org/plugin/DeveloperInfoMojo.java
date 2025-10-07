package org.plugin;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;
import org.apache.maven.model.Developer;

import java.util.List;

@Mojo(name = "info")
public class DeveloperInfoMojo extends AbstractMojo {


    @Parameter(defaultValue = "${project}", required = true, readonly = true)
    private MavenProject project;

    public void execute() {

        List<Developer> developers = project.getDevelopers();

        if (developers == null || developers.isEmpty()) {
            getLog().info("No developers found in the project POM.");
            return;
        }

        getLog().info("=== PROJECT DEVELOPERS ===");

        for (int i = 0; i < developers.size(); i++) {
            Developer developer = developers.get(i);
            printDeveloperInfo(developer, i + 1);
        }
        
        getLog().info("Total developers: " + developers.size());
    }

    private void printDeveloperInfo(Developer developer, int number) {
        getLog().info("Developer #" + number + ":");

        getLog().info("  Name: " + getSafeValue(developer.getName()));
        getLog().info("  ID: " + getSafeValue(developer.getId()));
        getLog().info("  Email: " + getSafeValue(developer.getEmail()));

        if (developer.getOrganization() != null) {
            getLog().info("  Organization: " + developer.getOrganization());
        }
        
        if (developer.getOrganizationUrl() != null) {
            getLog().info("  Organization URL: " + developer.getOrganizationUrl());
        }
        
        if (developer.getRoles() != null && !developer.getRoles().isEmpty()) {
            getLog().info("  Roles: " + String.join(", ", developer.getRoles()));
        }
        
        if (developer.getTimezone() != null) {
            getLog().info("  Timezone: " + developer.getTimezone());
        }
        
        getLog().info("");
    }

    private String getSafeValue(String value) {
        return value != null ? value : "Not specified";
    }
}