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
    public static final String NOT_SPECIFIED = "Not specified";
    public static final String PROPERTY_PIC_URL = "picUrl";
    public static final String NO_DEVELOPERS_FOUND = "No developers found.";

    @Parameter(defaultValue = "${project}", required = true, readonly = true)
    MavenProject mavenProject;

    @Override
    public void execute() throws MojoExecutionException, MojoFailureException {
        List<Developer> developers = mavenProject.getDevelopers();
        if (developers == null || developers.isEmpty()) {
            getLog().warn(NO_DEVELOPERS_FOUND);
            return;
        }

        String developersInfo = developers.stream()
                .map(DevelopersInfoMojo::generateDeveloperInfo)
                .collect(Collectors.joining("\n", "Developers info:\n", ""));
        getLog().info(developersInfo);
    }

    private static String generateDeveloperInfo(Developer developer) {
        return String.format(DEVELOPERS_INFO,
                             developer.getId() != null ? developer.getId() : NOT_SPECIFIED,
                             developer.getName() != null ? developer.getName() : NOT_SPECIFIED,
                             developer.getEmail() != null ? developer.getEmail() : NOT_SPECIFIED,
                             developer.getUrl() != null ? developer.getUrl() : NOT_SPECIFIED,
                             developer.getOrganization() != null ? developer.getOrganization() : NOT_SPECIFIED,
                             developer.getOrganizationUrl() != null ? developer.getOrganizationUrl() : NOT_SPECIFIED,
                             developer.getRoles() != null ? String.join(", ", developer.getRoles()) : NOT_SPECIFIED,
                             developer.getTimezone() != null ? developer.getTimezone() : "",
                             developer.getProperties() != null && developer.getProperties().getProperty(PROPERTY_PIC_URL) != null
                                     ? developer.getProperties().getProperty(PROPERTY_PIC_URL)
                                     : NOT_SPECIFIED
                            );
    }
}
