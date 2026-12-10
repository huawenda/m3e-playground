# Text fields

> 来源：https://m3.material.io/text-fields
> 官方更新时间：2026-12-09T22:04:36.295Z
> 快照：latest

## Overview

- Text fields commonly appear in forms and dialogs

- Two variants: filled and outlined

- The text field’s state (empty, populated, error) should be visible at a glance

- Keep labels and error messages brief and actionable

![Expressive, filled text fields in connected and standard arrangements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvtgaxtq-01.png?alt=media)

Availability & resources

M3 Expressive update

The expressive update changed the color, layout, and shape of filled and outlined text fields, and removed the active indicator. More on M3 Expressive

June 2026
Variants and naming:
- Updated filled text field and outlined text field with expressive styles

Expressive styles:
- Removed active indicator

- Updated to fully-round shape from square shape

- Moved label on outlined text field to match filled text field placement

- Label text changed from primary to on surface variant. Filled surface container changed from container to surface container.

![Expressive filled and outlined text fields.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvtgkypo-02.png?alt=media)

Differences from M2 to M3 baseline

- Color: New color mappings and compatibility with dynamic color

![A filled and outlined text field with M3 color mappings.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvtgqdfn-03.png?alt=media)

## Specs

Variants

Filled and outlined text fields have an expressive style with rounded corners, updated colors, and a compact design.

![Empty and populated filled and outlined expressive text fields.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmxf4qfgh-01-3P.png?alt=media)

Baseline variants

Baseline filled and outlined text field variants are still available to use, but don’t have the latest visual style and shape. See baseline text field specs

![Baseline variants for filled and outlined text fields.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwxl6ot8-02-3P.png?alt=media)

Variant
M3
 M3 Expressive

Filled text field
Available
Available

Outlined text field
Available
Available

Tokens & specs
Select a component variant below to see its elements, attributes, tokens, and their values. Learn about design tokens

Anatomy

![Diagram labeling the 10 parts of a filled expressive text field’s anatomy.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwxl73xf-03-3P.png?alt=media)

![Diagram labeling the 10 parts of an outlined expressive text field’s anatomy.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwxl7efm-04-3P.png?alt=media)

Optional anatomy & layout

![7 different arrangements of optional anatomy and layouts for empty and populated](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwxl8szc-05-3P.png?alt=media)

Color

Color values are implemented through design tokens. For design, this means working with color values that correspond with tokens. For implementation, a color value will be a token that references a value. Learn more about design tokens

![Diagrams of empty and populated expressive text fields, filled and outlined vari](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmxf4seow-06-3P.png?alt=media)

States

States are visual representations used to communicate the status of a component or interactive element. Learn more about interaction states

Filled text field

![Empty and populated expressive, filled text fields showing enabled, focused, hov](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmxgbznt8-07-3P.png?alt=media)

Outlined text field

![Empty and populated expressive, outlined text fields, showing enabled, focused, ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmxgbeb2d-08-3P%20(1).png?alt=media)

Measurements

![2 diagrams showing layout values and padding for filled and outlined expressive ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmxf4yoea-09-3P.png?alt=media)

Customizing text fields

Grouping together related fields can be achieved by adjusting text field corner radius and reducing spacing between text fields.

![2 diagrams showing corner radii and spacing for standard and connected layouts f](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwxlbp4o-10-3P.png?alt=media)

Baseline text fields

Baseline text fields provide Material's core functionality. Use expressive text fields for an updated visual style and shape. Learn more about expressive text fields

Tokens & specs
Select a token set to view in the table's menu. Baseline time picker token sets are organized into filled and outlined sets. Learn more about design tokens

Anatomy

![Diagram labeling the 9 parts of a baseline filled text field’s anatomy.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmxeuqkyr-11-3P.png?alt=media)

![Diagram labeling the 9 parts of a baseline outlined text field’s anatomy.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmxeus7p4-12-3P.png?alt=media)

Color
Color values are implemented through design tokens. For design, this means working with color values that correspond with tokens. For implementation, a color value will be a token that references a value. Learn more about design tokens

![Diagrams of empty and populated baseline text fields, filled and outlined varian](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwxldkes-13-3P.png?alt=media)

States
States are visual representations used to communicate the status of a component or interactive element. Learn more about interaction states

Filled text field

![Empty and populated baseline, filled text fields showing enabled, focused, hover](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmxgc8t3m-14-3P.png?alt=media)

Outlined text field

![Empty and populated baseline, outlined text fields, showing enabled, focused, ho](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmxgc8ivm-15-3P.png?alt=media)

Measurements
Compared to expressive, filled and outline variants have different text heights and padding measurements for the text field and supporting text.

![2 diagrams showing layout values and padding for filled and outlined baseline te](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwxlfdr7-16-3P.png?alt=media)

Attribute
Baseline variants
Expressive variants

Left and right padding inside text field
12dp
16dp

Supporting text inset padding 
12dp
16dp

Supporting text and character counter top padding
4dp
2dp

Supporting text height
16dp
12dp

Corner radius
4dp
16dp

## Guidelines

![2 UIs showing forms with expressive filled text fields in connected and standard](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvujxlqf-01.png?alt=media)

Usage

Use a text field for entering text into a UI, such as contact or payment information.

Ideal text field width will vary depending on window size. They should only span full-width on compact windows. Use multiple panes on large and extra-large windows to shorten the fields.

![Mobile UI of contact form with several text fields. ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvujzpn0-02.png?alt=media)

Filled has a container fill. Outlined has no container fill.

Filled text fields should be used by default. Only use outlined text fields when filled text fields have low contrast.

Use only one kind of text field variant per form.

![Side by side view of a populated and unpopulated filled text field. ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvuk27qf-03.png?alt=media)

![Side by side view of a populated and unpopulated outlined text field.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvuk30xg-04.png?alt=media)

![Filled text field with insufficient contrast with container.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwlcwnih-05_dont.png?alt=media)

![Outlined text field that gives correct contrast with container.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwlcxkds-06_dont.png?alt=media)

![Filled text fields with one outlined text field on the same form.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvukj4ub-07_dont.png?alt=media)

Layout

A text field can display input text in different layouts:
- Single-line text scrolls horizontally as text reaches the edge. Don't use when a long response is needed.

- Multi-line text grows vertically as text is entered. Use to keep initial layouts compact while adapting to changing size.

- Fixed-height text maintains an expanded vertical length. On web, use instead of multi-line fields to encourage longer responses.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwbcilzf-GM3%20-%20Text%20fields%20-%20Guidelines%2019%20-%20v1%20(1).mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwbciz64-GM3%20-%20Text%20fields%20-%20Guidelines%2020%20-%20v1.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwbcj9mg-GM3%20-%20Text%20fields%20-%20Guidelines%2021%20-%20v1.mp4?alt=media

Space for text between standard fields
Spacing between standard text fields should be consistent and balanced. The minimum space of 20dp allows for error messages and supporting text without shifting surrounding content.

![Standard text fields with 20dp spacing between each field.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvukrq5x-11.png?alt=media)

Label text
Text fields need label text to inform people what information is requested. Don’t truncate label text or wrap it to multiple lines.

Label text should:
- Always be visible

- Align with the input text

- Be short and clear

- Sit vertically centered

- Move to the top of the container when focused or filled

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwbckf3s-GM3%20-%20Text%20fields%20-%20Guidelines%2013%20-%20v1.mp4?alt=media

![Text field label text that’s too long to fully display inside the text field con](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvuli8q2-13_dont.png?alt=media)

![Text field with very long label text split into 2 lines.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvuljl3g-14_dont.png?alt=media)

Indicating required text fields

All required fields must be clearly identified. This can be accomplished by:
- A note explaining all fields are required or optional

- "Required" or “Optional” as supporting text

- Adding an asterisk to required fields, and an explanation of the asterisk, ideally in the same color

![Mobile UI of a contact form showing supporting text below the text field, indica](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvuloarg-15.png?alt=media)

![A text field listing apartment or suite as required through use of supporting te](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvulpe60-16.png?alt=media)

Prefix & suffix text

Use prefix and suffix text to show entry limits and what kind of information is required. Input text can be right aligned when using a suffix.

![Text field with a currency prefix before the input text. ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvultvey-17.png?alt=media)

![Text field with a suffix after the input text indicating a maximum input of 100.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvulup06-18.png?alt=media)

![Text field with a suffix after the input text indicating an email address.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvulvoot-19.png?alt=media)

Supporting text & counters
Supporting text should ideally be one line, but can wrap to multiple lines. It should always be visible.

Use character or word counters when text fields have length limits.

![A text field with supporting text on the leading edge and a character counter al](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvulz603-20.png?alt=media)

Read-only fields
Read-only text fields display pre-filled text that can’t be edited.

Use supporting text to mark as read-only.

![Read-only filled text field.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvum6ghu-21.png?alt=media)

Error text
Replace supporting text with error text when a text field is invalid. This maintains layout height without pushing content down.

When adding error text:
- If only one error is possible, error text should describe how to fix it

- If multiple errors are possible in the same field, error text should describe how to fix the most likely error

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwbclree-GM3%20-%20Text%20fields%20-%20Guidelines%2026%20-%20v1.mp4?alt=media

![Mobile UI of a sign up form with an invalid text field entry. The regular suppor](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvunfk3x-23_dont.png?alt=media)

![Mobile UI of a sign up form with an invalid text field entry. The error message ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvungpa4-24_caution.png?alt=media)

Error icon
Use an error icon when showing an error state. This provides an additional indicator.

![Filled text field with error message and trailing error icon.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvunl78v-25.png?alt=media)

Icons & images

Icons, buttons, and images can be added to text fields. Common use cases:
- Icon button
Text fields can have nested icon buttons for actions like date pickers or microphone input. Make sure the button and text field both meet minimum tap targets. 

- Success and error icons 

- Clear text
A clear icon button is part of the text field by default. 

- Start voice input
A microphone icon indicates voice input is available.  

- Dropdown arrow for a menu
A dropdown arrow indicates that a text field has a nested selection menu. 

- Image
An image can help contextualize the required input, such as a credit card type. Images must be 24dp in height, allowing for optimal top and bottom padding within the field.

![Side by side view of text fields with different icons and images as leading and ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvunrb1d-26.png?alt=media)

Adaptive design

Large screen layouts
Text fields shouldn’t span the full width of expanded, large, or extra-large breakpoints, as it impacts readability. 

Instead, consider using columns, multi-pane layouts, or containers to limit the maximum width of the text field.

![Large breakpoint with text fields spanning the complete width of the screen.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvuo0uqk-27-dont.png?alt=media)

![Compact UI for creating a new album with text fields spanning the entire width.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvuo52mk-28_do.png?alt=media)

![Larger breakpoint showing text fields bordered by image to contain width.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvuo6fuy-29_do.png?alt=media)

RTL languages
All elements of the text field, including text entry and icon placement, should be reversed in right-to-left (RTL) languages.

Only reverse icon symbols according to the bidirectionality & RTL guidelines.

![A RTL text field with icon and supporting text flipped in position.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvuo9g06-30.png?alt=media)

Connected text fields

Text fields can be customized to group a small number of related text fields together, making content easier to digest.
Note: This behavior is not built into the component itself. It must be set for each use.

![2 UIs showing sign-in and account creation forms using connected text fields to ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvuodieu-31.png?alt=media)

Only group three text fields or fewer. If more fields are needed, use drop down fields for additional options.

![3 connected text fields with related information.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvuonqk1-32_do.png?alt=media)

![A contact form with 5 connected text fields.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvuooqun-33_dont.png?alt=media)

Don’t group error text for multiple connected fields
Error text on connected fields should appear below the impacted text field, pushing down the next connected field.
Once the error is resolved, the text fields should reconnect.

![Connected text fields with error text pushing apart two rows of fields.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvuotlxe-34.png?alt=media)

Connected text fields only have one line of error text
Error text on connected text fields must be one line only.  
If the error text looks like it may wrap to a second line, use standard text fields instead.

![Error text on a connected field incorrectly wraps to a second line.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvuowe98-35-dont.png?alt=media)

## Accessibility

Use cases

People should be able to use assistive technology to:
- Navigate to and activate a text field

- Input information into a text field

- Receive and understand supporting text and error messages

- Navigate to and select interactive icons

Interaction & style

An active state is shown by:
- Cursor and cancel icon appearing

- Label moving upward

![2 filled text fields both empty and populated, with label position, cancel icon,](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvyto9gy-01.png?alt=media)

Label and input text must provide at least 4:5:1 contrast with the background and container color. Icons must provide at least 3:1 contrast.

![A filled text field with label text that passes the minimum contrast of 4:5:1 fo](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvytzmr7-02_do.png?alt=media)

![A filled text field with label text that fails the minimum contrast of 4:5:1 for](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvyu0sah-03_dont.png?alt=media)

Keyboard navigation

Keys
Actions

Tab
Focus lands on leading icon button, if present, then text field. Skips focus if disabled.

Labeling elements

The accessibility label for a text field is the same as the text field label text. The role is Input field.

![The text field and accessibility label are both “email,” with “input field” as r](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvyu47id-04.png?alt=media)

Icons & buttons
Icon button labels should explain the action, like Show password, or Hide password.
When an icon isn’t a button, label the status or intent, like Error.

![The trailing icon’s accessibility label is “show password.” The role is “button.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvyuancy-05.png?alt=media)

Supporting text
Supporting text should be included as helper text description, like the aria-describedby field on web.
As a fallback, the main label can contain both label text and supporting text.

![A text field’s accessibility label reads has “contact email,” for label, “input ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvyu9xfi-06.png?alt=media)

Errors
When there’s an error, the role is Alert, and supporting text is replaced by an error message.

![The text field accessibility label is: UI text “Enter a 5-digit zip code.” The r](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvyum5l4-07.png?alt=media)

Counters
The character counter's accessibility label tells people how many characters they can enter into the text field.

![A character counter's accessibility label reads: “Character count, 148 of 200 ch](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvyuodoh-08.png?alt=media)

Asterisks in required fields
Asterisks can be used to mark required fields.  
When using an asterisk in the label text, include it in the accessibility label.

![Accessibility label reads: “Username.” The role is “input field.”](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvyur89y-09.png?alt=media)
