package org.plugin;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;

import java.util.List;

@Mojo(name = "developer-info")
public class DeveloperInfoMojo extends AbstractMojo {

    @Parameter(defaultValue = "${project}", readonly = true, required = true)
    private MavenProject mavenProject;

    @Override
    public void execute() throws MojoExecutionException, MojoFailureException {
        getLog().info("Developer Information");
        mavenProject.getDevelopers().forEach(developer -> {
            getLog().info("ID: " + developer.getId());
            getLog().info("Name: " + developer.getName());
            getLog().info("Email: " + developer.getEmail());
            getLog().info("Roles: " + String.join(", ", developer.getRoles()));
        });
    }