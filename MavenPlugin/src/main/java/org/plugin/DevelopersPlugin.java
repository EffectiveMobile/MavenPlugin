package org.plugin;

import org.apache.maven.model.Developer;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;

import java.util.List;


@Mojo(name = "developers-view")
public class DevelopersPlugin extends AbstractMojo {

    @Parameter(defaultValue = "${project}", required = true, readonly = true)
    MavenProject project;

    @Override
    public void execute() throws MojoExecutionException, MojoFailureException {
        List<Developer> developers = project.getDevelopers();

        if(developers.isEmpty()){
            getLog().info("No developers found!");
        }

        for(Developer developer : developers){
            getLog().info("Developer: ");
            getLog().info("Name: " + developer.getName());
            getLog().info("ID: " + developer.getId());
            getLog().info("Email: " + developer.getEmail());
            getLog().info("URL: " + developer.getUrl());
            getLog().info("Organization: " + developer.getOrganization());
            getLog().info("OrganizationUel: " + developer.getOrganizationUrl());
            getLog().info("Roles: " + String.join(", ", developer.getRoles()));
            getLog().info("TimeZone: " + developer.getTimezone());
            getLog().info("");

        }

    }
}
