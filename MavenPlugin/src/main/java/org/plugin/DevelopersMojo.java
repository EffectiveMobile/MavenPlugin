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
            if (dev.getRoles() != null && !dev.getRoles().isEmpty()) {
                String roles = String.join(", ", dev.getRoles());
                logField("roles", roles);
            }
            logField("timezone", dev.getTimezone());

            Properties props = dev.getProperties();
            if (props != null && !props.isEmpty()) {
                Set<Map.Entry<Object, Object>> entries = props.entrySet();
                String propertiesString = entries.stream()
                        .map(e -> e.getKey() + "=" + e.getValue())
                        .collect(Collectors.joining(", "));
                logField("properties", propertiesString);
            }
        }
        getLog().info("------------------------------");
    }

    private void logField(String label, String value) {
        if (value != null && !value.isBlank()) {
            getLog().info(label + ": " + value);
        }
    }
}


