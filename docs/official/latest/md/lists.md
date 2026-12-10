# Lists

> 来源：https://m3.material.io/lists
> 官方更新时间：2026-12-08T13:06:26.595Z
> 快照：latest

## Overview

- Use lists to help people find a specific item and act on it

- Order list items in logical ways, like alphabetical or numerical

- Keep items short and easy to scan

- Show icons, text, and actions in a consistent format

- Choose between standard and segmented styles

![1 list contains 3 items, each with a label text, supporting text, and trailing t](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmi8nxjh0-01.png?alt=media)

Availability & resources

M3 Expressive update

Lists have a new segmented visual style, improved selection treatment, and support for slots. More on M3 Expressive

December 2025 
Variants:
- Added expressive list
- Recommended for new designs

- List (baseline) is still available

New visual styles:
- Standard or segmented

- Highlighted selection states

- Flexible slots

Supported platforms:
- Android Views (MDC-Android)

- Jetpack Compose

![2 party planning lists with 2 completed list items each. In 1 list, the selected](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmi8pwbjv-02.png?alt=media)

Differences from M2 to M3 baseline

- Color: New color mappings and compatibility with dynamic color

- Layout: Padding and spacing rules are updated to be more consistent

- Height: The tallest element within a list item determines the list item’s height - either 56dp, 72dp, or 88dp

- Alignment:
- In most cases, elements in a list item are middle-aligned

- If a list is 88dp or larger, or contains three or more lines of text, elements are top-aligned

![3 variants of lists in M2.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmi8q1tdh-03.png?alt=media)

![3 variants of lists in M3 baseline.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmi8q2xsp-04.png?alt=media)

## Specs

Variants

Expressive lists
Use the expressive list variant for more flexible styling, highlighted selection states, and customizable slots.

![2 expressive lists: a photos list on a tablet, and a song list on mobile.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmio97lfj-01-3P.png?alt=media)

Baseline lists
Baseline lists are still available to use, but don’t have the latest visual style, selection treatment, and slot functionality.

On web, expressive lists are built on top of baseline lists.
See baseline list specs

![3 baseline list items with square corners.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmio98r05-02-3P-VQA.png?alt=media)

Variants
M3
M3 Expressive

Lists (expressive)
--
Available

Lists (baseline)
Available
Not recommended.  
Use expressive lists instead.

Configurations

Styles
The standard and segmented styles are a visual choice, and don’t affect a list’s behavior.

![A standard list and segmented list in dark mode.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmio99zjp-03-3P.png?alt=media)

List selection
A list can have only one selection mode at a time. For example, a single-action list can change to a multi-select list, but can’t be both at once.

![A single-action list with 4 items and no additional actions.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmio9bca0-04-3P-singleaction.png?alt=media)

![A list with 4 items. Each item has 2 trailing icons for additional actions.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmio9ecsb-05-3P-multiaction.png?alt=media)

![A list with radio buttons and 1 item selected.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwvawfm1-06-3P-singleselect.png?alt=media)

![A list with checkboxes and 2 items selected.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwvax86r-07-3P-multiselect.png?alt=media)

List interactions

Lists can:
- Expand and collapse

- Swipe to reveal*

More on list interaction accessibility

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmshrflwe-GM3%20-%20Expressive%20-%20Specs%2008%20-%203P%20-%20v01%20(2).mp4?alt=media

![A list item is swiped, and reveals 3 more actions.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmshrgh4t-09-key02-3P.png?alt=media)

Category
Configuration
M3
M3 Expressive

Styles
Standard
Available
Available

Segmented
--
Available

Selection modes
Single-action, multi-action,
single-select, multi-select
Available
Available

Interactions
Expand, swipe*
Available
Available

* Swipe-to-reveal interactions are only available on Android Views

Tokens & specs
Use the table's menu to select a token set. The common set combines baseline tokens with new expressive shapes and sizes. The expand set has tokens for the expand interaction. Learn about design tokens

Anatomy

![Diagram with 10 elements that can be included in lists.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmioasn71-11-3P-VQA.png?alt=media)

Flexibility & slots
The M3 Design Kit includes lists with custom slots for designing flexible item layouts. Think of a custom list as a container with three different slots: leading, content, and trailing. Each slot can hold a different element.
Slot accessibility
Slots are not accessible by default. Consider the following:
- Elements must follow the rules, structure, and interaction patterns for lists

- Use standard list item padding

- Target size must be at least 48x48dp

- Don't add interactive elements that make the list item difficult to navigate, especially for people using screen readers

More on required accessibility guidelines

![A diagram with leading, content, and trailing slots.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmioecnyy-12-3P.png?alt=media)

warning
Caution:
Slots require custom code implementation that you must create and maintain

The leading and trailing slot positions must be a smaller width than the content section.
1. Leading slots can contain:
- Elements: Avatar, checkbox, icon, image, radio button, switch, or video thumbnail

- Customizations: Badge* or larger image

2. Content slots must be the largest-width slot and can contain:
- Default content: Label text, supporting text

- Optional add-ons: Badge*, icon, in-line label, or more text elements

- Avoid long lines of text to preserve readability

3. Trailing slots can contain:
- Elements: Checkbox, icon, icon button, radio button, or switch

- Trailing text

* Adding badges isn't supported on web

![Slot diagram showing slot placement in the middle of the list.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwvabv5p-13-3P-VQA.png?alt=media)

Selection lists
For selection lists, use only one selection interaction per list item.

![A selected list item with a checkmark in the leading slot.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmioehno9-14-do-3P.png?alt=media)

![A selected list item with both a checkmark in the leading slot and a bookmark in](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmioek6y5-15-dont-3P.png?alt=media)

Color

Color values are implemented through design tokens. For designers, this means working with color values that correspond with tokens. In implementation, a color value will be a token that references a value. Learn more about design tokens

![10 list element color roles in light mode and dark mode.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmion9qya-16-3P.png?alt=media)

States

States are visual representations used to communicate the status of a component or an interactive element. Learn more about interaction states

More on list focus

Default list items

![6 default list states in light and dark mode.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmionai1i-17-3P.png?alt=media)

Selected list items

![6 selected list states in light and dark mode.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmioncezo-18-3P.png?alt=media)

Measurements

![Size and padding measurements for list items.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmiondj5y-19-3P.png?alt=media)

Shape morphing
When a list item is selected, the corner shape changes to highlight the active item:
- Unselected corner radius: 4dp inner, 16dp outer

- Selected corner radius: 16dp

![A 3-item list. The middle item is unselected, with a 4dp corner radius.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmsghyywm-20-3P.png?alt=media)

![A 3-item list. The middle item is selected, with a 16dp corner radius.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmsgi2yv8-21-3P.png?alt=media)

List (baseline)

The baseline list variant is available and continues to work in existing products. However, the expressive list variant is recommended for new designs.

Tokens & specs
Baseline list tokens are in the common token set. Note: This set also includes several expressive tokens.

Color
Color values are implemented through design tokens. For designers, this means working with color values that correspond with tokens. In implementation, a color value will be a token that references a value. Learn more about design tokens

![9 baseline list element color roles in light and dark mode.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmiq3n8p4-20-3P.png?alt=media)

States
States are visual representations used to communicate the status of a component or interactive element.

![6 baseline list states in light and dark mode.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmiq3rr3p-21-3P.png?alt=media)

Layout
One-line lists

![Alignment, padding, and size specifications for baseline list items with 1 line ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx3s45pm-22-3P%20%C2%B7%20fixed%20padding.png?alt=media)

![Measurements for a 3-item list with 1 line each.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmiogaa9o-23-3P.png?alt=media)

Two-line lists

![Alignment, padding, and size specifications for baseline list items with 2 lines](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmiogazt3-24-3P.png?alt=media)

![Measurements for a 3-item list with 2 lines each.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmiogcld0-25-3P.png?alt=media)

Three-line lists

![Alignment, padding, and size specifications for baseline list items with 3 lines](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmiogdayj-26-3P.png?alt=media)

![Measurements for a 3-item list with 3 lines each.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmiogduex-27-3P.png?alt=media)

AttributeValue
Label alignment
Center

Label alignment when height is 88dp or taller
Top

Label left padding
16dp

Leading element alignment (vertical)
Center

Leading element alignment (vertical) when height is 88dp or taller
Top

Leading element left padding
16dp

Leading icon alignment (vertical)
Top

Leading icon top padding
8dp

Leading icon top padding when height is 88dp or taller
12dp

Trailing element alignment (vertical)
Center

Trailing element alignment (vertical) when height is 88dp or taller
Top

Trailing element left padding
16dp

Trailing element right padding
24dp

Padding above/below divider
0dp

Targets
48dp

Divider full-width
100%

Divider inset left padding
16dp

Divider inset right padding
24dp

Configurations

Leading avatar

![1, 2, and 3-line list items with and without a leading avatar and trailing check](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmioh5e7e-28-3P.png?alt=media)

Leading image or thumbnail

![1, 2, and 3-line list items with and without a leading image and trailing checkb](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmioh5246-29-3P.png?alt=media)

Leading video

![1, 2, and 3-line list items with and without a leading video and trailing checkb](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmioh4nys-30-3P.png?alt=media)

Leading icon

![1, 2, and 3-line list items with and without a leading icon and trailing checkbo](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmioh3zha-31-3P.png?alt=media)

Text-only

![1, 2, and 3-line text only list items with and without a trailing checkbox, in d](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmioh3lil-32-3P.png?alt=media)

Leading checkbox

![1, 2, and 3-line list items with and without a leading checkbox and trailing tex](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmioh2vwf-33-3P.png?alt=media)

Leading radio button

![1, 2, and 3-line list items with and without a leading radio button and trailing](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmioh2gxb-34-3P.png?alt=media)

Trailing switch

![1, 2, and 3-line list items with and without a leading icon and trailing switch,](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmioh0mgk-35-3P.png?alt=media)

## Guidelines

![3 list items show different layout options, with varying sizes of elements in th](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiewlynz-01.png?alt=media)

Usage

Lists are vertical groups of text, icons, images, and other elements, optimized for reading comprehension.

List items can contain multiple actions at once, like selection, icon buttons, overflow menus, and more.

![3 list items with avatars using different expressive shapes.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiewcuoc-02.png?alt=media)

Use lists for communicating or selecting discrete items, such as choosing from a set of colors.

![A list of colors with Periwinkle selected.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiewi9tz-03.png?alt=media)

A list should be easy to scan. Any element can be used to anchor and align list item content.
Place supporting visuals and primary text in the same position in each list item.
Don’t vary the position of elements within a list.

![4 versions of the same list highlighting avatar and text alignment.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiewmxat-04.png?alt=media)

List items can adapt to different lengths of text:
Label text only 
A list item can contain a single line of label text. If the text doesn’t fit on one line, it can wrap or be truncated.
Label text with supporting text 
A list item can include supporting text below the label text. Both the label and supporting text can wrap or be truncated.

![3 lists show items with label text only, label text with 1-line of supporting te](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiewpdzm-05.png?alt=media)

Anatomy

![List diagram with 10 elements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiewsyte-06.png?alt=media)

Container
List containers hold all list items and their elements. List item size is determined by the tallest element within the list item. See layout measurements  
When a list item features an image, consider customizing the container color to use a content-based color scheme. This should be applied to either the enabled state or for an interaction.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiewwh4p-GM3%20-%20Expressive%20-%20Guidelines%2007%20-%20v02.mp4?alt=media

Label & supporting text
Keep label text brief.   

To ensure list items are scannable:
- Limit supporting text to one to three lines

- Truncate supporting text, depending on screen size

See adaptive guidance

![A list item with a leading image, concise label text “Art events”, and 2 lines o](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiex0v5m-08.png?alt=media)

Icons
Leading icon
A leading icon should provide a quick visual cue that relates to the item's label text, helping people scan the list.
Trailing icon 
A trailing icon shows an item's status, like locked or pinned. It isn't interactive.
To add a trailing action, use an icon button instead. Use selection controls to let people select an item or turn a setting on or off.

![A list of items with leading and trailing icons on a mobile device.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwv61rbb-9.png?alt=media)

Leading media
List items can contain a leading avatar, image, or video. Anchor visuals to the leading edge of the list to improve scannability.
Leading video thumbnails can open a video player or even play within the list.

![A list of plants with images at leading edge.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiexhs7r-10.png?alt=media)

![A list of plants with an image in the middle of the row makes it difficult to al](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiexip9k-11.png?alt=media)

Avatars
List items can include images in circular or expressive shapes to represent a person or entity.
Use square or rectangular images for other content, such as products or videos.

![List of contacts with avatars with a circular, expressive crop to indicate a per](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiexkoay-12.png?alt=media)

Primary & secondary action areas
Use size and color to draw attention to the most important aspect of the list item, usually the primary action area or key content.

More on multi-action lists

![A folder icon in the primary action area takes up the full height of the list it](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwv7rea2-13.png?alt=media)

![A list item has an avatar in the more distinguishing content position on the lef](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwv7sa2t-14.png?alt=media)

Trailing text
Trailing text can provide additional meta-information about a list item, such as a price, count, or other details.

![The date “Nov 17” as trailing text in a concert ticket list item.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiextt91-15.png?alt=media)

Selection controls
Selection controls display list item actions. Position controls at the leading or trailing end of a list item:
- Use checkboxes to select multiple items

- Use switches to toggle settings on or off

- Use radio buttons to select a single item

![3 lists with different selection controls.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiexzfsy-16.png?alt=media)

Gaps & dividers
Gaps or dividers can separate lists into items and groups:
- Use gaps for contained lists. Gaps leverage expressive shape and containment tactics.

- Limit dividers to uncontained or complex lists, only when a stronger visual separation is necessary.

![Filled list items in an inbox separated by gaps.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiezuscb-17_do.png?alt=media)

![An uncontained list with city names separated by dividers.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiezvi6d-18caution.png?alt=media)

Adaptive design

Line length
In fluid layouts, avoid excessively long lines of text when expanding containers and text-heavy components. This often means changing margins and typography properties as the container scales.

![4 list items with 2-line supporting text have adjusted margins to preserve reada](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiezxs4c-19_do.png?alt=media)

Adapt the width of the list container based on a line’s length, or by switching to a multi-column layout.

![List items in a 2-column layout, with each item showing text preview.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiezzrzc-20_do.png?alt=media)

The ideal line length for text is typically between 40 to 60 characters, but large-screen devices can accommodate up to 120 characters per line. If a line of text is close to 120 characters in length, consider increasing the line height to improve readability .

![List items with elongated line length.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif01yxf-21_dont.png?alt=media)

A list with a compact breakpoint can become part of a two-column layout at an expanded breakpoint, adjusting the amount of information shown in each list item.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif043uk-GM3%20-%20Expressive%20-%20Guidelines%2022%20-%20v02.mp4?alt=media

Adapt list elements & layout
Lists can change their layout to adapt to different breakpoints. This affects the size and placement of content.
For example, a list at a compact breakpoint can adjust margins, spacing, or density to better fit an expanded window.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif0dffm-GM3%20-%20Expressive%20-%20Guidelines%2023%20-%20v02.mp4?alt=media

Swap components
Lists are just a compact composition of images, text, and actions. Other components, like cards and carousels, use the same elements but take up more space.   
At larger breakpoints, consider swapping a list to a component with a similar purpose to take advantage of available space.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif0fb1t-GM3%20-%20Expressive%20-%20Guidelines%2024%20-%20v02.mp4?alt=media

Compact breakpoints
Lists should extend edge-to-edge in compact windows. Selecting a list item should open a page with the details.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif0hg20-GM3%20-%20Expressive%20-%20Guidelines%2025%20-%20v01.mp4?alt=media

Medium & expanded breakpoints
Medium and expanded breakpoints, such as tablet and desktop screens, can display primary and secondary content in the same view.
For example, a list and the detailed information can appear side-by-side.

![A larger screen displays list items and a detailed expansion of one item on the ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif0jzwl-26.png?alt=media)

At a larger breakpoint, a list may transform into a carousel.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif0mtl7-GM3%20-%20Expressive%20-%20Guidelines%2027%20-%20v02.mp4?alt=media

Lists can also show more or less content as they scale up and down in size.
For example, a list item can reveal more content when the component expands.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif0onle-GM3%20-%20Expressive%20-%20Guidelines%2028%20-%20v02.mp4?alt=media

Behavior

List selection modes
The selected state applies to the entire list item. For example, when an item with a checkbox is selected, both the list item and the checkbox show a selected state.

Single-select
Lists can feature a single-selection component such as a radio button.
Single-select list items:
- Don’t support multi-actions

- Can’t have secondary nested actions

- Shouldn’t use checkboxes

![A 3-item list with radio buttons, with 1 item selected.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmielqxgm-29.png?alt=media)

Multi-select
Multi-select lists allow for multiple list items to be toggled on.
Multi-select list items:
- Pair well with checkboxes and switches

- Can’t have secondary nested actions

- Shouldn’t use radio buttons

![A 3-item list with checkboxes and 2 items selected.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmielw5u4-30.png?alt=media)

Single-action
In a single-action list, the entire list item performs one action, such as navigating to a new page.
Single-action list items:
- Can’t have secondary nested actions

- Can’t be toggled into a persistent selected state

![A 3-item list where each item is a single tappable area.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmielzpxu-31.png?alt=media)

Multi-action
Multi-action lists can support multiple nested actions within a list item.
The primary action should take up the majority of the space in the leading and content positions.
Place secondary actions, like a bookmark or menu, in the trailing position.

Limit trailing actions to two or three.
More on multi-action accessibility

![A 3-item song list where each item has 2 trailing icon buttons: a bookmark and o](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiem2107-32.png?alt=media)

Non-interactive
Non-interactive lists can organize information in a scannable way. They don’t perform any actions and can’t be selected.

![A 3-item non-interactive list showing a historic timeline of space travel.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiem457u-33.png?alt=media)

List interactions

Expand & collapse
List items containing other list items can expand and collapse in a folder-like manner, to reveal or hide content. 
Tapping a list item expands it vertically across the entire screen using a container transform transition pattern.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmiem9cox-GM3%20-%20Expressive%20-%20Guidelines%2034%20-%20v02.mp4?alt=media

Swipe
On Android, list items can reveal buttons on swipe. Use a mix of button styles for visual interest and hierarchy.  
The primary action must be the final end-aligned option. A full swipe triggers this action, clearing the list item and all other actions off-screen. 
Swipeable list items should include alternative ways to access hidden actions, such as a more icon.
More on swipe accessibility

![List of recipes with “Fresh baked breads” swiped to reveal a archive icon.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmshq8qm6-35-key03.png?alt=media)

## Accessibility

Use cases

People should be able to do the following with assistive technology:
- Navigate to a list item 

- Select a list item

Indicate selection with more than color

To make selected items clear for everyone, don't rely on color as the only visual cue.   
Use an additional indicator that an item is selected such as:
- Radio buttons or checkboxes

- Leading or trailing icons

- A visual style not related to color, like underlined text

![A selected list item with a colored background, and a check as the leading icon.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif14iza-01.png?alt=media)

Interaction & style

Touch
When a person taps on a list item, a touch ripple appears, indicating interaction feedback.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif1hthv-GM3%20-%20Expressive%20-%20Accessibility%2002%20-%20v01.mp4?alt=media

Cursor
When hovered, the hover state provides a visual cue that a list item is interactive.

![A list with the second item visually altered while hovered over, with a cursor a](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif1lpwx-03.png?alt=media)

![Selected list item with cursor, colored fill, and checked box.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif1n85t-04.png?alt=media)

Keyboard & switch
When a person tabs to a single-action list, a focus indicator appears, providing a visual cue that the first list item is now focused and action can be taken.
When a person interacts with the focused list item via Space or Enter, the action is performed.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif1rzoz-GM3%20-%20Expressive%20-%20Accessibility%2005%20-%20v01%20with%20Keyboards.mp4?alt=media

Swipe
List items that can be swiped should include alternative ways to access hidden actions, such as a more icon.   

Swipe alternatives can be:
- Single tap

- Double tap

- Long press

- Other single-point interactions

![A list item has a “more” button selected to reveal additional actions.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmshqfb4p-07-key04.png?alt=media)

Focus

Single-action lists
The first element in a list should always receive focus, unless the list has a selected element. In that case, focus should go to the selected list item instead.

After an element is focused, a person should be able to navigate within the list using arrow keys.

![The first list item is automatically focused.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif1yik5-08.png?alt=media)

![A second list item focused using an arrow key.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif1z0du-09.png?alt=media)

All list items must be able to be activated using the Space or Enter key.  

More on single-action lists

![List item with focus indicator and filled checkbox, selected using the Space or ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif21ldt-10.png?alt=media)

Multi-action lists
Multi-action list items contain a primary action and at least one secondary action.  

The list item as a whole isn't selectable; only the individual actions are.
 A person should be able to use a keyboard to:
- Tab to the list item, which focuses the first element

- Move between between all focusable elements in the list using the arrow keys

- Activate a focused element using Space or Enter   

More on multi-action lists

![The first element in a multi-action list is focused automatically.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmi8um9bl-11-VQA.png?alt=media)

![The list action, a bookmark, is focused using the Down or Right arrow.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmi8uomf0-12-VQA.png?alt=media)

![A trailing bookmark icon is focused in the second list item.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmi8uwmgu-13-VQA.png?alt=media)

![Label text and supporting text of the second list item is in focus using the Up ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmi8v0dqs-14-VQA.png?alt=media)

![The Space or Enter key activates an overflow menu on a list item.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmi8v14y1-15-VQA.png?alt=media)

Keyboard navigation

Keys
Actions

Tab
To move focus to the first list item, last list item, or outside of the list component

Down and right arrow keys
Moves to the next element in the list; if the focused element is the last in the list, it wraps back to the top of the list

Up and left arrow keys
Moves to the previous element in the list; if the focused element is the first in the list, it wraps back to the bottom of the list

Space or Enter
To select a list item not yet selected

Labeling elements

Accessibility labels are used with assistive devices like screen readers.
The accessibility label for a list item is typically the same as the label text and supporting text.
Some labels, roles, and states are dependent on platform.

![List item selected to show label of “Bread, sourdough or wheat”.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif3ecf9-16.png?alt=media)

Platform-specific labels

Single-select lists
Trait
Web
Android Views (MDC-Android)
Jetpack Compose

Aria label
Container label: Should describe selection type
List item: Should match the visible label text 
List item: Should match the visible label text 
List item: Should match the visible label text 

Role
Container: List box  List item: Option
List item: Radio button
List item: Radio button

State
Selected or Not-selected
Checked or Not-checked
Checked or Not-checked

Multi-select lists
Trait
Web
Android Views (MDC-Android)
Jetpack Compose

Aria label
Container label: Should describe selection type
List item: Should match the visible label text 
List item: Should match the visible label text
List item: Should match the visible label text 

Role
Container: List box  List item: Option
List item: Checkbox
List item: Checkbox

State
Selected or Not-selected
Checked or Not-checked
Checked or Not-checked

On web, a list container’s accessibility label describes the type of selection that can be made, and the role is List box.

![A list container is selected, showing a label of “Select either bread, pita, or ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmi8wfvkj-17.png?alt=media)

On Jetpack Compose, the role applies to the list item as a whole.
If a list isn't selectable, the label text is read out without a role.

![A selected list item shows a label of “Bread, sourdough, or wheat” and role of “](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmi8wgxsf-18.png?alt=media)

On Android Views (MDC-Android), components contained within the list should be labeled according to that component’s specific guidelines:
- Checkbox

- Radio button

![Checkbox of a selected list item shows label of “Bread, sourdough or wheat” and ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmif3mprn-19.png?alt=media)
