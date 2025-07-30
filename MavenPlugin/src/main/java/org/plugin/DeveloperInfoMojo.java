package org.plugin;

import org.apache.maven.model.Developer;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;

import java.util.List;

@Mojo(name = "show-developers")
public class DeveloperInfoMojo extends AbstractMojo {

    @Parameter(defaultValue = "${project}", readonly = true)
    private MavenProject project;

    public void execute() throws MojoExecutionException {
        List<Developer> developers = project.getDevelopers();

        if (developers == null || developers.isEmpty()) {
            getLog().info("No developers defined in the project.");
            return;
        }

        getLog().info("Project Developers:");
        for (Developer dev : developers) {
            getLog().info(" - Name: " + dev.getName());
            getLog().info("   Email: " + dev.getEmail());
            getLog().info("   ID: " + dev.getId());
            getLog().info("   Organization: " + dev.getOrganization());
        }
    }
}