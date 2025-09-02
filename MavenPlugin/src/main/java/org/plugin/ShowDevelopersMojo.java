package org.plugin;

import org.apache.maven.execution.MavenSession;
import org.apache.maven.model.Developer;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;

import java.util.List;
import java.util.Objects;

/**
 * mvn org.plugin:developer-info-maven-plugin:1.0.0-SNAPSHOT:show-developers
 */
@Mojo(name = "show-developers", threadSafe = true)
public class ShowDevelopersMojo extends AbstractMojo {

    // Maven сам "впрыснет" текущий проект, из него читаем <developers>
    @Parameter(defaultValue = "${project}", readonly = true, required = true)
    private MavenProject project;

    // Сессия Maven (на будущее; сейчас не обязательно)
    @Parameter(defaultValue = "${session}", readonly = true, required = true)
    private MavenSession session;

    @Override
    public void execute() throws MojoExecutionException {
        List<Developer> devs = project.getDevelopers();

        if (devs == null || devs.isEmpty()) {
            getLog().warn("В POM не найден тег <developers>. Нечего выводить.");
            return;
        }

        getLog().info("=== Developers из " + project.getArtifactId() + " ===");
        for (Developer d : devs) {
            String id = nvl(d.getId());
            String name = nvl(d.getName());
            String email = nvl(d.getEmail());
            String org = nvl(d.getOrganization());
            String roles = (d.getRoles() == null || d.getRoles().isEmpty())
                    ? ""
                    : String.join(", ", d.getRoles());

            getLog().info(String.format(
                    "- %s%s%s%s",
                    !name.isBlank() ? name : id,
                    !email.isBlank() ? " <" + email + ">" : "",
                    !org.isBlank() ? " | org: " + org : "",
                    !roles.isBlank() ? " | roles: " + roles : ""
            ));
        }
    }

    private static String nvl(String s) {
        return Objects.toString(s, "").trim();
    }
}
