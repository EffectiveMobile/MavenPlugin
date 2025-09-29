package org.plugin;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;
import org.apache.maven.model.Developer;

import java.util.List;

@Mojo(name = "show-developers")
public class DevelopersInfoMojo extends AbstractMojo {

    @Parameter(defaultValue = "${project}", readonly = true, required = true)
    private MavenProject project;

    @Override
    public void execute() throws MojoExecutionException {
        List<Developer> developers = project.getDevelopers();

        if (developers == null || developers.isEmpty()) {
            getLog().info("No developers defined in pom.xml");
            return;
        }

        getLog().info("=== Developers Info ===");
        for (Developer dev : developers) {
            getLog().info("ID: " + dev.getId());
            getLog().info("Name: " + dev.getName());
            getLog().info("Email: " + dev.getEmail());
            getLog().info("Organization: " + dev.getOrganization());
            getLog().info("-----------------------");
        }
    }
}
