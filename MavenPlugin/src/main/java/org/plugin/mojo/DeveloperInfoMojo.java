package org.plugin.mojo;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.plugin.model.Developer;

import java.util.List;

@Mojo(name = "list-developers", defaultPhase = LifecyclePhase.NONE)
public class DeveloperInfoMojo extends AbstractMojo {

  @Parameter
  private List<Developer> developers;

  @Override
  public void execute() throws MojoExecutionException, MojoFailureException {
    if (developers == null || developers.isEmpty()) {
      getLog().info("Список разработчиков пуст.");
    } else {
      for (Developer developer : developers) {
        getLog().info("Имя: " + developer.getName());
        getLog().info("Почта: " + developer.getEmail());
        getLog().info("Роль: " + developer.getRole());
        getLog().info("----------------------------");
      }
    }
  }
}
