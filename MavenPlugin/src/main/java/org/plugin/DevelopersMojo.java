package org.plugin;

import org.apache.maven.model.Developer;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.stream.Collectors;

@Mojo(name = "show-developers", defaultPhase = LifecyclePhase.VALIDATE, threadSafe = true)
public class DevelopersMojo extends AbstractMojo {

    @Parameter(defaultValue = "${project}", readonly = true, required = true)
    private MavenProject project;

    @Override
    public void execute() throws MojoExecutionException {
        List<Developer> developers = project.getDevelopers();

        if (developers == null || developers.isEmpty()) {
            getLog().warn("No developers specified in <developers> section.");
            return;
        }

        getLog().info("Developers information:")
        ;
        for (Developer dev : developers) {
            getLog().info("------------------------------");
            logField("id", dev.getId());
            logField("name", dev.getName());
            logField("email", dev.getEmail());
            logField("url", dev.getUrl());
            logField("organization", dev.getOrganization());
            logField("organizationUrl", dev.getOrganizationUrl());

            logRoles(dev.getRoles());
            logProperties(dev.getProperties());

            logField("timezone", dev.getTimezone());
        }
        getLog().info("------------------------------");
    }

    private void logField(String label, String value) {
        if (value != null && !value.isBlank()) {
            getLog().info(label + ": " + value);
        }
    }

    private void logRoles(List<String> roles) {
        if (roles == null || roles.isEmpty()) {
            return;
        }
        logField("roles", String.join(", ", roles));
    }

    private void logProperties(Properties props) {
        if (props == null || props.isEmpty()) {
            return;
        }
        String propertiesString = props.entrySet().stream()
                .map(e -> e.getKey() + "=" + e.getValue())
                .collect(Collectors.joining(", "));
        logField("properties", propertiesString);
    }

}


