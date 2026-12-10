# Chips

> 来源：https://m3.material.io/chips
> 官方更新时间：2026-12-08T07:00:14.685Z
> 快照：latest

## Overview

- Use chips to allow user input or to filter information

- Two expressive variants: filter and input

- Four baseline variants: filter, input, assist, and suggestion

- Elevation configuration can be used to provide more visual separation

![2 expressive chip variants, filter and input, in 2 UIs.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwjkd608-01.png?alt=media)

Availability & resources

M3 Expressive update

The expressive update changed the shape and color of filter and input chips, and recommends migrating assist and suggestion chips to buttons. More on M3 Expressive

star
Note:
Expressive is known as vibrant in Compose code.

Aug 2026
Variants
- Updated filter chips and input chips with expressive styles

- People chips are fully rounded in selected and unselected states

- Assist chips and suggestion chips are recommended to become XS buttons, with square and outlined or elevated styling

Expressive styles:
- Unselected corner radii is 12dp

- Selected state is fully rounded

- For filter, assist, and suggestion: Icon color uses on surface variant instead of primary 

- For assist and suggestion: Label text uses on surface variant instead of on surface

![Chart showing assist and suggestion chips becoming buttons. Input and filter chi](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwbxpcaz-03.png?alt=media)

Previous updates

Stroke color softened to improve hierarchy
Aug 2024
Updated stroke color from outline to outline variant.

![A chip with a clear outline is now a chip with a subtle outline.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmd752esp-02.png?alt=media)

Differences from M2 to M3 baseline

- Color: New color mappings and compatibility with dynamic color

- Shape: Rounded rectangle

- Variants: Action chips have been separated into assist chips and suggestion chips. Choice chips are now a subset of filter chips.

![M2 chip variants.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fm8se5ler-05.png?alt=media)

![M3 chip variants.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fm8se6c0w-06.png?alt=media)

People chips
People chips are the smallest representation of a person that contains rich info and actions.

![People chip with round avatar and fully rounded corners.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwby1h9t-08.png?alt=media)

## Specs

Variants

Filter chips and input chips have new colors and shapes in the expressive update. Assist and suggestion chips are no longer recommended, and should be replaced with extra-small buttons.

![2 expressive chip variants: filter and input.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuy3eee-01-3P.png?alt=media)

Baseline variants: Filter, suggestion, assist, & input chips
Baseline chips are still available to use, but don’t have the latest color update and corner shapes. Jump to baseline chips specs

![4 baseline chip variants: assist, filter, input, and suggestion.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuy5mkm-02-3P.png?alt=media)

Variant
M3
M3 Expressive

Input chip
Available
Available

Filter chips
Available
Available

Assist chips
Available
Not recommended.
Use XS button

Suggestion chips
Available
Not recommended.
Use XS button

Configurations

Filter chip: elevated or outlined

![Elevated configurations for an expressive filter chip, offering slight contrast ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuz2pdd-03-3P.png?alt=media)

Input chip: default or avatar
The avatar configuration rounds corners and adds a leading image. Use this configuration for people chips.

![Unselected and selected states for an expressive input chip’s default and avatar](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuz3yxt-03-3P.png?alt=media)

Category
Configuration
M3
M3 Expressive

Style
Elevated, outlined
Available
Available

Input chip shape
Default, avatar
Available
Available

Tokens & specs
Select a component variant below to see its elements, attributes, tokens, and values. More on design tokens

Anatomy

Filter & input chip

![Expressive filter and input chip diagram numbering 4 elements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuz51m8-04-3P.png?alt=media)

Color
Color values are implemented through design tokens. For design, this means working with color values that correspond with tokens. For implementation, a color value will be a token that references a value. Learn more about design tokens

Filter & input chip

![Diagram for expressive filter and input chips numbering 5 color elements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuz5x4y-05-3P.png?alt=media)

States
States are visual representations used to communicate the status of a component or interactive element. Learn more about interaction states

Filter chip

![24 expressive filter chips showing combinations of elevated, non-elevated, selec](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuz6qfu-06-3P.png?alt=media)

Input chip

![33 expressive input chips illustrating combinations of styles, selection and non](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuz7qb3-07-3P.png?alt=media)

Measurements

Filter chip measurements

![3 expressive filter chips with measurements for leading, trailing, and no icon.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuz8m1m-08-3P.png?alt=media)

Input chip measurements
People chips are fully rounded in both selected and unselected states.

![2 expressive input chips with measurements: 1 with a trailing icon only; 1 with ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuz9iri-09-3P.png?alt=media)

Multi-action component
Filter and input chips can have multiple actions. Each action's tap target needs to be at least 48x48dp.
For a filter chip:
- Tapping the left target selects the chip

- Tapping the right target reveals more filter options in a menu

![Diagram showing left and right tap targets for a filter chip.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuzaxco-10-3P.png?alt=media)

For an input chip:
- Tapping the left target selects the chip and prepares it to be edited or moved

- Tapping the right target, with a Remove icon, deletes the chip

![Diagram showing left and right tap targets for an input chip.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuzbdq7-11.png?alt=media)

Baseline chips

Assist and suggestion chips are only available in baseline. They’re no longer recommended in M3 Expressive; use extra-small buttons instead.

Tokens & specs
Select a component variant below to see its elements, attributes, tokens, and values.

Configurations

Elevated or outlined

![Elevated configurations for baseline filter chip variants, offering slight contr](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuzcsdu-12-3P.png?alt=media)

Input chip: default or avatar

![Unselected and selected states for baseline input chips’ default and avatar conf](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuzd8sb-12-3P.png?alt=media)

Anatomy

Suggestion & assist chips
Suggestion and assist chips have the same anatomy in expressive and baseline.

![Baseline assist and suggestion chip diagram numbering 3 elements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuzdn21-12-3P.png?alt=media)

Color
Color values are implemented through design tokens. For design, this means working with color values that correspond with tokens. For implementation, a color value will be a token that references a value. Learn more about design tokens

Filter chip

![Baseline filter chip diagram numbering 6 color elements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuzfjen-13-3P.png?alt=media)

Input chip

![Baseline input chip diagram numbering 7 color elements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuzfy29-14-3P.png?alt=media)

Assist chip

![Baseline assist chip diagram numbering 4 color elements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuzgcds-15-3P.png?alt=media)

Suggestion chip

![Baseline suggestion chip diagram numbering 3 color elements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuzgs39-16-3P.png?alt=media)

States
States are visual representations used to communicate the status of a component or interactive element. Learn more about interaction states

Assist chip

![36 baseline assist chips illustrating combinations of styles, selection and non-](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuzi7lc-17-3P.png?alt=media)

Suggestion chip

![24 baseline suggestion chips illustrating combinations of styles across 6 intera](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuzixh6-18-3P.png?alt=media)

State specs are in the token module above

Measurements

Filter chip

![Baseline filter chip measurements, including leading, trailing, and both leading](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuzk9y6-19-3P.png?alt=media)

Attribute
Baseline
M3 Expressive

Padding between elements
8dp
4dp

Left/right padding with icon
8dp
4dp

Corner radius
8dp
12dp

Input chip

![Baseline input chip, in both default and avatar configurations.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuzkndh-20-3P.png?alt=media)

Attribute
Baseline
M3 Expressive

Right padding for avatar
8dp
4dp

Space between elements
8dp
4dp

Corner radius
8dp (people chips fully rounded)
12dp

Assist chip

![3 baseline assist chips with measurements shown for variants with and without a ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuzl1t3-21-3P.png?alt=media)

Attribute
Value

Height
32dp

Shape
8dp corner radius

Icon size
18dp

Vertical label text alignment
Center-aligned

Horizontal label text alignment
Start-aligned

Left/right padding
16dp

Left/right padding with icon
8dp

Padding between elements
8dp

Suggestion chip

![2 baseline suggestion chips with measurements shown for variants with and withou](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwuzllsk-22-3P.png?alt=media)

Attribute
Value

Container height
32dp

Container shape
8dp corner radius

Icon size
18dp

Vertical label text alignment
Center-aligned

Horizontal label text alignment
Start-aligned

Left/right padding without icon
16dp

Left/right padding with icon
8dp

Padding between elements
8dp

## Guidelines

![A UI using expressive filter chips to sort restaurants and an email compose UI u](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwd69ie5-01.png?alt=media)

Usage

Chips help people enter information, make selections, or filter content. Use them to help people accomplish their current task faster and easier.
Use buttons for primary choices, like starting or ending tasks. Use chips for secondary choices, like refining results or offering additional options.

![4 filter chips filtering notes by personal, work, health, and learning.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwd6bwch-02.png?alt=media)

Choosing a chip
Choose a chip based on its purpose and author:
- For actions, use an assist chip

- To filter results, use a filter chip

- For content generated by a product, use a suggestion chip

- For content generated by a person, use an input chip

![2 expressive chip variants: filter and input.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwd6fauh-03.png?alt=media)

Filter chips
Filter chips use tags or descriptive words to filter content. They can be a good alternative to button groups, multi-select button groups, or checkboxes when viewing a list or search results.
A leading checkmark icon can be added to the starting edge of the chip to clarify selection.
Write filter chips with nouns that describe the category to include in the results. Avoid negative phrases like Exclude images.

![4 filter chips labeled “Docs,” “Slides,” “Sheets,” and “Images” with “Slides” an](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwd6mz78-04.png?alt=media)

Tap a chip to select it. Multiple chips can be selected or unselected.

![6 filter chips representing apartment amenities in a real estate app. 3 selected](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwjxqgcw-05.png?alt=media)

![2 amenities chips and 2 neighborhoods are selected, with chips produced based on](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwd6u457-06.png?alt=media)

Avoid mixing chip set behaviors. All chip sets on a page should be either single-select or multi-select.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdold95-GM3%20-%20Chips%20-%20Guidelines%2036%20-%20v01%20(1).mp4?alt=media

When combined with a menu, the filter chip opens a list of a limited set of selectable options.
Note: Full support for Wiz, with a clear button affordance, is in progress.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwd6zw7m-GM3%20-%20Chips%20-%20Guidelines%2039%20-%20v01.mp4?alt=media

Filter chips can be used with other components, such as search fields and sheets.

![4 filter chips below a search field.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwd7blr3-09.png?alt=media)

![Filter chips used as tags in a side sheet on a file application.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwd7f2bv-10.png?alt=media)

Filter chips should be used to present multiple options.

![Single filter chip option of “Apartment” beneath the header “Category.”](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwd859yj-11_don't.png?alt=media)

Input chips
Input chips are usually paired with text fields or search. Text input by a user should be converted into input chips.

![Contacts as 2 input chips in a draft event invite.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwd8nb6k-12.png?alt=media)

Input chips should be editable when selected.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwddatbi-GM3%20-%20Chips%20-%20Guidelines%2047%20-%20v1.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwddiaxr-GM3%20-%20Chips%20-%20Guidelines%2049%20-%20v1.mp4?alt=media

A single field can contain multiple input chips. These chips can be reordered or moved into other fields. This makes it easy to add, rearrange, and remove contacts.

![2 input chips in the “To” field of an email draft.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwde5fxu-15.png?alt=media)

![1 input chip moved from the “To” field to the “CC” field of an email draft.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwde6hjs-16.png?alt=media)

Input chips can expand to show more information or options. A container transform transition pattern is used to reveal additional content.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdetqfc-GM3%20-%20Chips%20-%20Guidelines%2054%20-%201P%20-%20v1.mp4?alt=media

Input chips can work as custom filter chips.

![Input chips for “Bread,” “Lettuce,” and “Cheese” are used to filter.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdp6zkh-18.png?alt=media)

Chips vs. buttons in expressive
For expressive, replace all assist and suggestion chips with XS buttons. They have a single action, which is easily replaced by a button. More information on baseline
Input and filter chips should still be used in expressive. They are both multi-action, with functionality that can’t be replaced by buttons.

![Assist and suggestion chips becomes XS buttons.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdf11uc-19.png?alt=media)

Trailing icon
On input chips, the trailing icon is required and must be used to remove the chip. 
On filter chips, it's optional, and can be used either to open a menu or remove the chip.
Trailing icons must have a 48x48dp target that doesn't interfere with the chip's primary action (select, edit, drag). 
The minimum width for multi-action chips is 88dp. This allows the two touch targets to remain accessible while providing adequate spacing for other chips.

![A chip with 88dp min width has 2 touch targets of 48x48dp. ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdf3sxp-20.png?alt=media)

Leading icon or image (optional)
Chips can contain a leading icon, logo, or circular image. Leading circular images are larger than leading icons, at 24dp rather than 18dp. Use a system icon to help identify a chip's category.

![2 input chips, one with a leading circular avatar and the other with a leading i](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdf62pu-21.png?alt=media)

Shadows & elevation
Chip containers can use an elevated configuration if placed on top of an image or dynamic background.
If placed directly on the page, use the outlined configuration instead.

![3 elevated filter chips above image of tents.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdf7w0d-22.png?alt=media)

![4 elevated chips above blank background.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdfc47l-23_don't.png?alt=media)

![Elevated chip in pressed state.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdfd04z-24_don't.png?alt=media)

Label text
Keep labels short. Since chips often scroll horizontally, labels should be 20 characters or fewer to avoid fatigue. 
Skip conventional grammar rules, such as articles (find “the” fastest route), to save space.

![Filter chip in maps app labeled “Fastest route.”](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdff5fb-25_do.png?alt=media)

![Filter chip in maps app labeled “Find the fastest route.”](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdffq0m-26_don't.png?alt=media)

Placement

Keep an 8dp gap between chips, and maintain 48x48dp target sizes.

![Diagram of margins between a set of chips.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdfifl8-27.png?alt=media)

Chips should be used in a set. If space is tight, the set can scroll horizontally, otherwise chips should overflow to the next line. Chips should truncate when the full label can't fit on screen.
Chips can be integrated with other components, like input chips in a text or search field.

![4 input chips wrapping to 2 rows.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdfjuom-28.png?alt=media)

![3 input chips horizontally scrolling.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdfkuuu-29.png?alt=media)

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwjwb3gu-GM3%20-%20Chips%20-%20Guidelines%2064%20-%20v01%20(1).mp4?alt=media

RTL languages
The trailing icon is always aligned to the end side of the container. It’s placed:
- On the right for left-to-right (LTR) languages, such as English

- On the left for right-to-left (RTL) languages, such as Farsi

![UI in Farsi with right-aligned text and trailing icons on left.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwjwef8y-31.png?alt=media)

Assist chips (baseline)

Assist chips represent smart or automated actions that can span multiple apps, such as opening a calendar event from the home screen. Assist chips function as though the person asked an assistant to complete the action. They should appear dynamically and contextually in a UI.
In expressive, replace assist chips with XS buttons. As they are single-action, they can’t be toggled, and have no selection state.

![2 assist chips labeled “Add to my itinerary” and “12 mins from hotel” on map scr](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdfqfdo-32.png?alt=media)

![2 assist chips labeled “Event location” and “Chat” on phone lock screen.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdftkl7-33.png?alt=media)

![Assist chip transformed into time picker with radio buttons.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdfu7d5-33.png?alt=media)

Assist chips can trigger an action or show progress and confirmation.
Write assist chips like buttons: start with a verb. Adjust text dynamically if the state changes, like Save to Saved.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdfwhoo-GM3%20-%20Chips%20-%20Guidelines%2027%20-%20v1.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdfx0oe-GM3%20-%20Chips%20-%20Guidelines%2029%20-%20v1.mp4?alt=media

Assist chips are displayed after primary content, such as below a card or persistently at the bottom of a screen.

![3 assist chips labeled “Turn on lights,” “Set alarm,” and "Close blinds" on "Wel](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdfz3f2-37.png?alt=media)

Suggestion chips (baseline)

Suggestion chips help narrow a person’s intent by presenting dynamically-generated suggestions, such as possible responses or search filters.
Write suggestion chips as nouns or short phrases, depending on context. Avoid exceeding 20 characters when possible.
In expressive, replace suggestion chips with XS buttons. As they are single-action, they can’t be toggled, and have no selection state.

![3 suggestion chips offering ID options in a photo-recognition app.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdg4zh2-38.png?alt=media)

![3 suggestion chips with automated reply options in a chat app.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdg62lp-39.png?alt=media)

![2 visible suggestion chips with search options “What song is this?” and “What ar](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdg6iw8-40.png?alt=media)

## Accessibility

Use cases

People should be able to do the following with assistive technology:
- Use a chip to perform an action

- Navigate to a chip 

- Activate a chip

Interaction & style

The chip label needs at least 3:1 contrast with the background.

![UI with chip label that passes 3:1 contrast.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdg9b9w-01.png?alt=media)

Reflow methods
When there are too many chips to fit on one row, provide a way to display them all at once and avoid scrolling.  
Reflow method: Use a button as a leading element to reflow the horizontal set. This should shift down the content below and make room for all chips to show.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fm9a4c1yw-GM3_Chips_Guidelines_07_IA_v01.mp4?alt=media

Menu method: Create a leading button to preview all chip categories in a menu. Use this option to avoid shifting the position of the content below.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fm9a4cs1u-GM3_Chips_Guidelines_08_IA_v01.mp4?alt=media

Avoid applying density by default
Don't apply density to chips by default — this lowers their targets below the standard 48x48 CSS pixels. Instead, provide a way to choose a higher density, like selecting a denser layout or changing the theme.
To ensure that this density setting can be easily reverted when it's active, keep all the targets to change it at minimum 48x48 CSS pixels each.

Keyboard navigation

Keys
Actions

Tab
Moves focus to an enabled chip or chip set

Space or Enter
Activates, selects, or deselects the focused chip

Backspace or Delete
Removes currently focused input chip

Arrows
Moves focus between chips

Labeling elements

The accessibility label for a chip is the chip's label text. Additional actions, like Remove, are labeled separately.
Chips should use a Button role, with the exception of single-select chips, which should use a Radio button role.

![Accessibility label for a chip is the same as the label text: “Hard.”](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx6lsef2-04.png?alt=media)

Selection
Space or Enter toggles selection on the focused chip.
- Single-select chip sets: Only one chip can be selected at a time. Selecting another chip from the set deselects the current one.

- Multi-select chip sets: Multiple chips can be selected at once from the group. They must be focused, and selected, one at a time.

![A multi-select chip for “Slides” has an accessibility label of “Slides” and role](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx6lstu4-05.png?alt=media)

Input chip remove action
There are two ways to remove an input chip:
- Focus and select the trailing close chip.

- Press the Delete key to remove the entire chip.

![A focused remove action within a chip.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwdgmea9-06.png?alt=media)

Showing chip interactivity
Material requires that chips use a secondary indicator to show that they are interactive in context, allowing users with low vision and cognitive disabilities to see them. 

Use one of the following methods: 
- Add a label before the chip group suggesting interaction, such as Select type

![Label saying “Select type” above a series of chips, with “Extra soft” selected.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmn7orxd0-09.png?alt=media)

- Provide interactive page context, such as Filter results, indicating chips can be selected to narrow results

![Page context saying “Filter results” above chips listing different categories.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmn7p0i6r-10.png?alt=media)

- Use the outline color role, instead of outline variant, to ensure a minimum 3:1 contrast

- Include an interactive chip label, such as Turn on lights, or leading icon

![Chips using darker outline to enhance contrast.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmn7ot1xs-11.png?alt=media)

![A chip labeled “Turn on lights” with a leading icon related to lights.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmn7p0649-11%20(1).png?alt=media)
