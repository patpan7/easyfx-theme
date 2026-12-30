package dev.easyfx.theme;

import atlantafx.base.theme.PrimerDark;
import atlantafx.base.theme.PrimerLight;
import javafx.application.Application;
import javafx.scene.Scene;

import java.net.URL;
import java.util.Objects;

/** Applies the shared EasyFX theme and one application's brand palette to a scene. */
public final class ThemeStylesheets {
    private static final String BASE = "/dev/easyfx/theme/theme-base.css";
    private static final String LIGHT = "/dev/easyfx/theme/theme-light.css";
    private static final String DARK = "/dev/easyfx/theme/theme-dark.css";

    private ThemeStylesheets() {}

    public enum Mode { LIGHT, DARK }

    /**
     * Applies AtlantaFX controls, shared component styles, and the consuming app's brand CSS.
     * The brand stylesheet is required and should define the -fx-brand-* color tokens.
     */
    public static void apply(Scene scene, Mode mode, URL brandStylesheet) {
        Objects.requireNonNull(scene, "scene");
        Objects.requireNonNull(mode, "mode");
        Objects.requireNonNull(brandStylesheet, "brandStylesheet");

        Application.setUserAgentStylesheet(mode == Mode.DARK
                ? new PrimerDark().getUserAgentStylesheet()
                : new PrimerLight().getUserAgentStylesheet());

        String baseUrl = resourceUrl(BASE);
        String lightUrl = resourceUrl(LIGHT);
        String darkUrl = resourceUrl(DARK);
        String brandUrl = brandStylesheet.toExternalForm();
        scene.getStylesheets().removeIf(url -> url.equals(baseUrl)
                || url.equals(lightUrl)
                || url.equals(darkUrl)
                || url.equals(brandUrl));

        scene.getStylesheets().add(mode == Mode.DARK ? darkUrl : lightUrl);
        scene.getStylesheets().add(brandUrl);
        scene.getStylesheets().add(baseUrl);

        String activeClass = mode == Mode.DARK ? "theme-dark" : "theme-light";
        String inactiveClass = mode == Mode.DARK ? "theme-light" : "theme-dark";
        scene.getRoot().getStyleClass().remove(inactiveClass);
        if (!scene.getRoot().getStyleClass().contains(activeClass)) {
            scene.getRoot().getStyleClass().add(activeClass);
        }
    }

    private static String resourceUrl(String path) {
        return Objects.requireNonNull(ThemeStylesheets.class.getResource(path),
                "Missing EasyFX stylesheet: " + path).toExternalForm();
    }
}
