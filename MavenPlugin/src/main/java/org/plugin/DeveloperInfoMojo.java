package org.plugin;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;

import java.util.Collections;
import java.util.List;

@Mojo(name = "developer-info", defaultPhase = LifecyclePhase.VALIDATE)
public class DeveloperInfoMojo extends AbstractMojo {

    @Parameter(defaultValue = "${project}", readonly = true, required = true)
    private MavenProject mavenProject;

    @Override
    public void execute() throws MojoExecutionException, MojoFailureException {
        getLog().info("Developer Information");

        List<Developer> developers = mavenProject.getDevelopers();
        if (developers == null) {
            developers = Collections.emptyList();
        }

        developers.forEach(developer -> {
            String devId = developer.getId();
            if (devId == null || devId.trim().isEmpty()) {
                devId = "Unknown";
            }
            getLog().info("ID: " + devId);

            String name = developer.getName();
            if (name == null || name.trim().isEmpty()) {
                name = "Anonymous Developer";
            }
            getLog().info("Name: " + name);

            String email = developer.getEmail();
            if (email == null || email.trim().isEmpty()) {
                email = "no-email@unknown.com";
            }
            getLog().info("Email: " + email);

            List<String> roles = developer.getRoles();
            if (roles == null || roles.isEmpty()) {
                roles = Collections.singletonList("default-role");
            }
            getLog().info("Roles: " + String.join(", ", roles));
        });

        if (developers.isEmpty()) {
            getLog().info("No developers found in the project.");
        }
    }
}