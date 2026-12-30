# EasyFX Theme repository instructions

- Keep the theme small and suitable for JavaFX desktop applications.
- Treat `theme-light.css` and `theme-dark.css` as shared semantic tokens, `theme-base.css` as reusable components, and `docs/templates/brand.css` as the per-application brand override.
- Shared component rules must consume semantic lookups. Keep app-specific brand colors out of the shared component stylesheet.
- Keep the usage contract and the reusable agent prompt in sync with public API changes.
- Prefer FXML for demo layouts and avoid inline styles.
- Run `mvn test` and `mvn package` before reporting a release as verified.
