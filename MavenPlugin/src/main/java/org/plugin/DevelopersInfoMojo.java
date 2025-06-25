package org.plugin;

import org.apache.maven.model.Developer;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;

import java.util.List;
import java.util.stream.Collectors;

@Mojo(name = "developers-info", defaultPhase = LifecyclePhase.COMPILE)
public class DevelopersInfoMojo extends AbstractMojo {
    private static final String DEVELOPERS_INFO = """
            Developer:
                id: %s
                name: %s
                email: %s
                url: %s
                organization: %s
                organizationUrl: %s
                roles: %s
                timezone: %s
                picUrl: %s
            """;

    @Parameter(defaultValue = "${project}", required = true, readonly = true)
    MavenProject mavenProject;

    @Override
    public void execute() throws MojoExecutionException, MojoFailureException {
        List<Developer> developers = mavenProject.getDevelopers();
        if (developers == null || developers.isEmpty()) {
            getLog().info("No developers found.");
            return;
        }

        String developersInfo = developers.stream()
                .map(DevelopersInfoMojo::generateDeveloperInfo)
                .collect(Collectors.joining("\n", "Developers info:\n", ""));
        getLog().info(developersInfo);
    }

    private static String generateDeveloperInfo(Developer developer) {
        return String.format(DEVELOPERS_INFO,
                             developer.getId(),
                             developer.getName(),
                             developer.getEmail(),
                             developer.getUrl(),
                             developer.getOrganization(),
                             developer.getOrganizationUrl(),
                             String.join(", ", developer.getRoles()),
                             developer.getTimezone(),
                             developer.getProperties().getProperty("picUrl"));
    }
}
