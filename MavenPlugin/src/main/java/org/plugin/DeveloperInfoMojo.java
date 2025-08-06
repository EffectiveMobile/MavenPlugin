package org.plugin;

import org.apache.maven.model.Developer;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;

import java.util.List;

@Mojo(name = "show-developers", defaultPhase = LifecyclePhase.VALIDATE)
public class DeveloperInfoMojo extends AbstractMojo {

    @Parameter(defaultValue = "${project}", readonly = true)
    private MavenProject project;

    public void execute() throws MojoExecutionException {
        List<Developer> developers = project.getDevelopers();

        if (developers == null || developers.isEmpty()) {
            getLog().warn("No developers defined in the project.");
            return;
        }

        getLog().info("Project Developers:");
        for (Developer dev : developers) {
            StringBuilder developerInfo = new StringBuilder();
            developerInfo.append(" - Name: ").append(dev.getName()).append("\n");

            if (dev.getEmail() != null && !dev.getEmail().isEmpty()) {
                developerInfo.append("   Email: ").append(dev.getEmail()).append("\n");
            }

            if (dev.getId() != null && !dev.getId().isEmpty()) {
                developerInfo.append("   ID: ").append(dev.getId()).append("\n");
            }

            if (dev.getOrganization() != null && !dev.getOrganization().isEmpty()) {
                developerInfo.append("   Organization: ").append(dev.getOrganization()).append("\n");
            }

            if (dev.getRoles() != null && !dev.getRoles().isEmpty()) {
                developerInfo.append("   Roles: ").append(String.join(", ", dev.getRoles())).append("\n");
            }

            if (dev.getTimezone() != null && !dev.getTimezone().isEmpty()) {
                developerInfo.append("   Timezone: ").append(dev.getTimezone());
            }

            getLog().info(developerInfo.toString());
        }
    }
}