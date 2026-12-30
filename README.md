# EasyFX Theme

A small, reusable JavaFX theme foundation based on AtlantaFX. It provides shared light and dark semantic tokens, common application component styles, and one per-application brand stylesheet.

## Project-specific color

Copy [`docs/templates/brand.css`](docs/templates/brand.css) into the consuming app's resources, for example `src/main/resources/com/example/app/brand.css`. Change its `-fx-brand-*` values to set that app's accent color. Keep the shared component styles and semantic tokens unchanged.

The palette has a light and dark block so text and accent surfaces can keep suitable contrast. The shared CSS reads these tokens for primary buttons, active navigation, and focus rings.

## Apply the theme

Add the library as a Maven dependency and require its module in a modular JavaFX application.

```xml
<dependency>
    <groupId>com.github.patpan7</groupId>
    <artifactId>easyfx-theme</artifactId>
    <version>0.1.1</version>
</dependency>
```

Add JitPack as a repository in the consuming `pom.xml`.

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>
```

In `module-info.java` add `requires dev.easyfx.theme;`. Then apply the theme after creating a scene.

```java
URL brand = Objects.requireNonNull(getClass().getResource("/com/example/app/brand.css"));
ThemeStylesheets.apply(scene, ThemeStylesheets.Mode.LIGHT, brand);
```

Use `ThemeStylesheets.Mode.DARK` for dark mode. Apply the same call to each new scene or dialog scene. A theme mode preference belongs to the consuming application.

## Component classes

The initial shared class set includes `app-shell`, `app-header`, `app-sidebar`, `nav-button`, `nav-item-active`, `page-container`, `page-header`, `page-title`, `card`, `content-card`, `form-surface`, `btn-primary`, `btn-secondary`, `btn-danger`, `filter-bar`, `form-actions`, `status-badge`, `status-success`, `status-warning`, `status-danger`, `text-muted`, `text-secondary`, `numeric-cell`, `density-compact`, and `density-comfortable`.

The semantic CSS lookups include `-fx-bg-app`, `-fx-bg-surface`, `-fx-bg-subtle`, `-fx-text-primary`, `-fx-text-secondary`, `-fx-text-muted`, `-fx-border-base`, `-fx-accent`, `-fx-accent-hover`, `-fx-accent-soft`, `-fx-accent-fg`, and status colors. Prefer these tokens over literal colors in app-specific CSS.

## Agent prompt

Use [`docs/agent-prompt.md`](docs/agent-prompt.md) when asking a coding agent to implement a screen. It gives the agent the project inspection, FXML, styling, accessibility, and verification rules in one reusable prompt.

## Releases

Tag a release such as `0.1.1` and create the matching GitHub release. JitPack builds the Maven artifact from the tag. Consuming applications can update by changing the dependency version.

## Local checks

```shell
mvn test package
```
