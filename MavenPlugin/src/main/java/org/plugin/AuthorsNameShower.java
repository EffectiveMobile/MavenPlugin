package org.plugin;

import org.apache.maven.model.Developer;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;

import java.util.List;

/**
 * Плагин для вывода информации о разработчиках из pom.xml.
 */
@Mojo(name = "print-developers", defaultPhase = LifecyclePhase.COMPILE)
public class AuthorsNameShower extends AbstractMojo {

    @Parameter(defaultValue = "${project}", readonly = true, required = true)
    private MavenProject project;

    @Override
    public void execute() throws MojoExecutionException {
        getLog().info("=== Информация о разработчиках ===");

        List<Developer> developers = project.getDevelopers();
        if (developers == null || developers.isEmpty()) {
            getLog().info("Разработчики не указаны в pom.xml");
            return;
        }

        for (org.apache.maven.model.Developer developer : developers) {
            getLog().info("ID: " + (developer.getId() != null ? developer.getId() : "Не указан"));
            getLog().info("Имя: " + (developer.getName() != null ? developer.getName() : "Не указано"));
            getLog().info("Email: " + (developer.getEmail() != null ? developer.getEmail() : "Не указан"));
            getLog().info("Роли: " + (developer.getRoles() != null && !developer.getRoles().isEmpty() ? developer.getRoles() : "Не указаны"));
            getLog().info("-------------------");
        }
    }
}