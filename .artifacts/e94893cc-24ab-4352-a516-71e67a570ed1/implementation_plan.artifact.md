# Implementation Plan - Enhanced Student Profile (Bhutanese Context)

This plan outlines the updates to the Student Profile app, including dropdowns for Departments and Programs, a functional phone field, and overall UI enhancements tailored for the Bhutanese student context.

## User Review Required

> [!IMPORTANT]
> The Department and Program fields will be converted from free-text `EditText` to `AutoCompleteTextView` dropdowns. This restricts user input to the predefined list provided. If students from other departments need to use this, we may need to add an "Other" option.

## Proposed Changes

### [Resource Layer]

#### [MODIFY] [strings.xml](file:///D:/StudentProfile/app/src/main/res/values/strings.xml)
- Add string arrays for Departments and their respective Programs.
- Update labels and hints for a professional look.
- Update phone hint to reflect Bhutanese mobile numbers (+975 17/77).

#### [MODIFY] [colors.xml](file:///D:/StudentProfile/app/src/main/res/values/colors.xml)
- Add complementary professional colors.
- Define specific colors for "Success" and "Information" states.

---

### [UI Layer]

#### [MODIFY] [activity_main.xml](file:///D:/StudentProfile/app/src/main/res/layout/activity_main.xml)
- Upgrade field containers to `com.google.android.material.textfield.TextInputLayout` for a modern Material Design look with floating labels and icons.
- Replace Department and Program `EditText` with `AutoCompleteTextView` (Material Dropdown style).
- Enhance the Phone Number field with a prefix (+975) and better icon.
- Improve the Profile Picture Picker UI with a circular clipping or better border.
- Add Material Icons (using standard Android drawables for now or adding new ones if needed).

---

### [Logic Layer]

#### [MODIFY] [MainActivity.kt](file:///D:/StudentProfile/app/src/main/java/com/example/studentprofile/MainActivity.kt)
- Initialize `ArrayAdapter` for the Department dropdown.
- Implement a listener on the Department dropdown to dynamically update the Program dropdown options.
- Update `toggleFormFields` and `clearFormFields` to handle the new `TextInputLayout` and `AutoCompleteTextView` components.
- Add basic validation for the Bhutanese phone number (8 digits after prefix).

## Verification Plan

### Manual Verification
1.  **Dropdown Logic:** Select a Department and verify that only relevant Programs are shown in the next dropdown.
2.  **Edit Mode:** Toggle Edit mode and ensure all fields (including dropdowns) enable/disable correctly with appropriate visual feedback.
3.  **UI Check:** Verify the layout on different screen sizes to ensure the `TextInputLayout` elements are responsive.
4.  **Save/Clear:** Ensure the Save button validates input and the Clear button resets all fields (including clearing dropdown selections).
