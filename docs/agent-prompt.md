# Prompt for implementing a JavaFX view with EasyFX Theme

Copy this prompt into the coding agent together with the view request.

```text
Implement the requested JavaFX screen using EasyFX Theme.

Before editing, inspect this project's AGENTS.md, existing FXML views, controllers, module-info.java, and theme setup. If EasyFX Theme is not configured, add its Maven dependency and JitPack repository using a release version explicitly provided by the project owner. Add `requires dev.easyfx.theme;` when the application is modular. Copy `docs/templates/brand.css` from the EasyFX Theme repository into the app's resources and change only that app's brand tokens. Do not copy the shared theme CSS into the application.

Use FXML for the view layout. Keep controllers focused on UI coordination and preserve existing business logic, navigation, persistence, and validation. Do not use inline styles in FXML or setStyle() in Java. Apply `ThemeStylesheets.apply(scene, mode, brandStylesheetUrl)` to each scene. Use the existing page, card, button, filter-bar, table, and status classes where they fit. Add a new app-specific style only when needed and base its colors on semantic tokens.

Keep the screen consistent with the shared spacing, typography, focus states, and light/dark themes. Make the layout work at the project's normal window sizes, preserve keyboard navigation, and provide clear empty, loading, and error states when relevant. Confirm destructive actions before they run.

After the changes, run the project's available Maven tests and build. Report the files changed, checks run, and any issue you could not verify.
```
