# Progress Steps for UI Refactor

1. **Planning Phase**: Analyzed existing screen architectures, layout classes in `com.sushistream`, and available assets in `/resources`. Wrote the initial Implementation Plan.
2. **Setup**: Confirmed requirements with user (both `LoginPanel.java` and `AdminLoginPanel.java` need refactoring).
3. **Execution**:
    - **LoginPanel**: Refactored to extend `paintComponent` to draw `BACKGROUND_EASY_1`. Changed form opaque settings to false so the background shows. Swapped plain JButtons for icon-drawn ones using `DOOR_BUTTON_3` for user login and `BACK_BUTTON_3` for back, via `ButtonPainter.paintButton`.
    - **AdminLoginPanel**: Replicated the `LoginPanel` structure for consistency, utilizing the same background image and GUI mechanics, while preserving the admin screen navigation and logic verbatim.
    - **CreateNewAccountPanel**: Redesigned layout to structurally match `AdminLoginPanel` according to the wireframes. Added dynamic message placement. Intercepted new account creation to validate against existing usernames (showing a red error message if taken). Ensured the successful payload securely encapsulates and writes back down to the internal Gson persistent file (`accounts.json`), printing a green success message alongside automatically reset input fields. 
4. **Testing**: Compiled classes and ensured no layout breakages occurred within Java components.
