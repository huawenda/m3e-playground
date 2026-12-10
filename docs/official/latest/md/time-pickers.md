# Time pickers

> 来源：https://m3.material.io/time-pickers
> 官方更新时间：2026-11-23T18:47:41.448Z
> 快照：latest

## Overview

- Time pickers can be placed on a page, embedded directly within lists and sheets, or presented as modals

- Use scroll pickers inline, dial pickers in a modal, and have an option to swap these to input pickers for text input

- Can adapt to 12-hour and 24-hour time, horizontal or vertical orientations

- Only use for selecting hours and minutes

- Make sure time can easily be selected on a mobile device

![A scroll time picker, with the ability to select day of the week, next to a 12-h](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugz32pr-01.png?alt=media)

Availability & resources

M3 Expressive update

The expressive update added the scroll time picker variant, updated shapes, and updated color styling to all variants. More on M3 Expressive

star
Note:
In Jetpack Compose, the Expressive styling is called "vibrant"

Oct 2026
Variants and naming
- Added scroll time picker

- Updated input time picker and dial time picker with expressive styles

Expressive styles
- Higher contrast on hour and minute fields, and dial selector

- Expressive button shape, color, and behavior for AM and PM buttons

- Removed select time label

![Expressive variants for time picker: scroll, input, and dial.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwbza46v-03-2x.png?alt=media)

Differences from M2 to M3 baseline

- Color: New color mappings and compatibility with dynamic color

![Time picker’s old color mappings. The selected hour of 7 and AM text is purple, ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwacyuhf-04.png?alt=media)

![Time picker's new color mappings. The selected hour of 7 and AM text is black, w](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwad1i2r-05.png?alt=media)

## Specs

Expressive variants
Scroll time picker was added in the expressive update. Input and dial time pickers have updated visuals.

![Three expressive variants: scroll, input, and dial time pickers.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwadk1zg-01-3P.png?alt=media)

Baseline variants

Baseline variants for input time picker and dial time picker are no longer recommended. Jump to baseline time picker specs

![Baseline versions of input and dial time picker.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwado8sn-02-3P.png?alt=media)

Variant
M3
M3 Expressive

Scroll time picker
--
Available

Input time picker
Available
Available

Dial time picker
Available
Available

Configurations

Behavior: Inline or modal
Expressive scroll and input time pickers can be placed inline with page content. Baseline input time pickers are only available as modal.

Scroll time picker

![Inline and modal scroll time pickers. Modal has text buttons for OK and Cancel.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwdrrp2g-03-3P.png?alt=media)

Input time picker

![Inline and modal input time pickers. Modal has text buttons for OK and Cancel.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwdrs50m-04-3P.png?alt=media)

Dial orientation: horizontal or vertical

![Comparing vertical and horizontal dial time pickers.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwdrsgtr-05-3P.png?alt=media)

Time length: 12-hour or 24-hour
24-hour time pickers don’t have the AM or PM buttons, so are have a smaller width when modal. Dial time pickers have an outer dial for 0 to 11, and an inner dial for 12 to 23.

Scroll time picker

![2 24-hour scroll time pickers with vertical and horizontal layouts.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwaect5w-06-3P.png?alt=media)

Dial time picker

![2 24-hour dial time pickers with vertical and horizontal layouts.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwaedllu-07-3P.png?alt=media)

Input time picker

![12-hour and 24-hour input time pickers.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwaehvr9-08-3P.png?alt=media)

Category
Configuration
M3
M3 Expressive

Behavior
Inline
Available (input only)
Available (input & scroll only)

Modal
Available
Available

Time length
12-hour, 24-hour
Available
Available

Dial orientation
Horizontal, vertical
Available
Available

Tokens & specs
Select a component variant below to see its elements, attributes, tokens, and their values. Learn more about design tokens

Anatomy

Scroll time picker

![Diagram identifying the 4 elements of a scroll time picker.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwag29x4-09-3P.png?alt=media)

Input & dial time picker

![Diagram identifying the 13 elements of a dial and input time picker.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwag63s1-10-3P.png?alt=media)

Color
Color values are implemented through design tokens. For design, this means working with color values that correspond with tokens. For implementation, a color value will be a token that references a value. Learn more about design tokens

Scroll time picker color

![Side-by-side light and dark diagrams identifying the 9 different color elements ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwagarlr-11-3P.png?alt=media)

Dial & input time picker color

![Side-by-side light and dark themed diagrams identifying the 13 different color e](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwagfk1v-12-3P.png?alt=media)

States

![Digram showing the 4 interactive states of a time picker, in both light theme an](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwah3fls-13-3P.png?alt=media)

![Digram showing the 3 interactive states of a time picker’s clock dials, in both ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwah4qb5-14-3P.png?alt=media)

Measurements

Inline time picker (input & scroll)

![Diagram of scroll time picker measurements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwahxsq8-15-3P.png?alt=media)

Modal time picker (input & scroll)

![Diagram of input time picker measurements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwai24qa-16-3P.png?alt=media)

Dial time picker (vertical)

![Diagram of vertical dial time picker measurements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwaidlwl-17-3P.png?alt=media)

Dial time picker (horizontal)

![Diagram of horizontal dial time picker measurements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwaieqex-18-3P.png?alt=media)

Baseline

Tokens & specs

Select a token set to view in the table's menu. Baseline time picker token sets are organized into dial and input sets. Learn more about design tokens

Configurations

Vertical and horizontal orientation for dial time picker is the same for expressive and baseline.

24-hour dial time picker

![2 24-hour baseline time picker dials with vertical and horizontal layouts.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwaloe9n-27-3P.png?alt=media)

12-hour and 24-hour input time pickers

![Compare 12-hour and 24-hour baseline time picker inputs.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwalw0bp-28-3P.png?alt=media)

Anatomy

Input time picker

![Diagram identifying the 10 elements of a baseline input time picker.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwam5qzc-19-3P.png?alt=media)

Dial time picker

![Diagram identifying the 14 elements of a baseline dial time picker.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwam724l-20-3P.png?alt=media)

Color

Color values are implemented through design tokens. For design, this means working with color values that correspond with tokens. For implementation, a color value will be a token that references a value. Learn more about design tokens

Input time picker color

![Side-by-side light and dark diagrams indicating the 13 different color elements ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwam8wa5-22-3P.png?alt=media)

Dial time picker color

![Side-by-side light and dark diagrams identifying the 17 different color elements](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwamacq4-21-3P.png?alt=media)

States

![Digram showing the 4 interactive states of a time picker, in both light theme an](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwamogug-23-3P.png?alt=media)

States specs can be found in the token module above

Measurements

Input time picker

![Diagram of time picker input measurements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwampvhe-26-3P.png?alt=media)

Element
Attribute
Value

Container
Width
Dynamic

Height
Dynamic

Headline alignment
Left

Top/bottom padding
24dp

Left/right padding
24dp

Time input field container
Width
96dp

Height
72dp

Period selector container
Width
52dp

Height
72dp

Dial time picker (vertical)

![Diagram of baseline vertical dial time picker measurements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwamriue-24-3P.png?alt=media)

Element
Attribute
Value

Container
Width
Dynamic

Height
Dynamic

Headline alignment
Left

Top/bottom padding
24dp

Left/right padding
24dp

Time selector container
Width
96dp

Width (24h vertical)
114dp

Height
80dp

Period selector container
Width (vertical layout)
52dp

Height (vertical layout)
80dp

Width (horizontal layout)
216dp

Height (horizontal layout)
38dp

Clock dial container
Size
256dp

Clock dial selector handle
Size
48dp

Clock dial selector center
Size
8dp

Clock dial selector track
Width
2dp

Dial time picker (horizontal)

![Diagram of baseline horizontal dial time picker measurements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwamtacw-25-3P.png?alt=media)

Element
Attribute
Value

Container
Width
Dynamic

Height
Dynamic

Headline alignment
Left

Top/bottom padding
24dp

Left/right padding
24dp

Time selector container
Width
96dp

Width (24h vertical)
114dp

Height
80dp

Period selector container
Width (vertical layout)
52dp

Height (vertical layout)
80dp

Width (horizontal layout)
216dp

Height (horizontal layout)
38dp

Clock dial container
Size
256dp

Clock dial selector handle
Size
48dp

Clock dial selector center
Size
8dp

Clock dial selector track
Width
2dp

## Guidelines

![Full-scale presentation of three time picker variants: scroll, input, and dial.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmurj5247-01.png?alt=media)

Usage

Time pickers are used to enter a specific time value, usually hours and minutes. They can be placed inline with other content, on surfaces like bottom sheets, side sheets, menus, or in modal dialogs. Whenever possible, place time pickers inline so surrounding content remains visible.
Time pickers can be used for a wide range of use cases, like:
- Setting an alarm

- Scheduling a meeting

- Choosing a time range

There are three time pickers: scroll, input, and dial.

![Scroll time picker setting an alert with an option for recurring alert and addit](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukwm4vp-02.png?alt=media)

Scroll time picker
The scroll time picker is a compact way to select time. It’s best placed inline with other content, but can also be used on surfaces like a sheet, menu, or modal dialog.
Use scroll time pickers instead of dial pickers when you want people to see surrounding content.
Scroll time pickers can toggle to input time pickers.

![Scroll time picker for a 12-hour clock, with AM/PM selector visible.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukwr3dh-03-VQA.png?alt=media)

Input time picker
The input time picker uses keyboard entry to input time. Similar to scroll time picker, it can be used inline or modal, on any kind of surface.
Both the dial and scroll time pickers are built to toggle to input time pickers to ensure accessible time entry.

![Input time picker for a 12-hour clock with the hour field active and highlighted](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukwux7f-04.png?alt=media)

Dial time picker
Dial time pickers are the most engaging way to select time, but they take up the most space, and are only available in modal dialogs, not inline.
Avoid using dial time pickers for granular time selection, such as milliseconds for a stopwatch application.
Dial time pickers can toggle to input time pickers.

![Dial time picker for a 12-hour clock with hour 7 selected.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukx1dy5-05.png?alt=media)

Toggling to input selector
The input selector can be toggled from either the dial or scroll selector using the keyboard icon button.
Toggle back to dial picker with a clock icon. Toggle back to scroll picker with a swipe icon.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukx8qrj-Gm3%20-%20Time%20Pickers%20-%20Guidelines%2006%20-IA%20-v01.mp4?alt=media

24-hour time selection

The time picker should auto-adjust to 24-hour time settings, removing the AM and PM buttons, and adding the inner dial. For dial picker, time moves from 0-11 on the outer dial, switches to 12-23 on the inner dial, and returns to 00 on the outer dial for the 24th hour.

![Time picker with scroll input, with the hour field set to 18 and the minute fiel](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukxgdhf-07.png?alt=media)

![Time picker with dial input selecting hour 20. Hours 0–11 use an outer dial, whi](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukxhknr-08.png?alt=media)

Alternate time selection components

Only use time pickers when any time can be chosen, down to the minute. If people only need to choose from preset times or intervals, consider using a simpler, smaller component like a button group, menu, or combo box.

![Button groups listing multiple reservation times, with some missing.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukxojjq-09-do.png?alt=media)

![A calendar app showing multiple times for a meeting, in 15-minute increments.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukxqalv-10-do.png?alt=media)

Customization

Text & containers
Typography can be customized for more expressive time selection experiences, such as stretching, narrowing, and rounding the text.
When using narrower and larger typography, use taller scroll field heights so the surrounding options are at least half-visible.

![Scroll time picker with large, bold, and narrow numerals.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukxv7vt-11.png?alt=media)

Color
When customizing color, make sure both active and inactive values maintain the required contrast ratio with the scroll field background.

![Scroll time picker with custom colors applied.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukxzmuq-12.png?alt=media)

Container (modal)
When in a modal dialog, the time picker container should always be visible, appearing above other screen elements in front of a scrim.
The container usually isn’t needed when inline with other content.

![2 input time pickers, with and without containers.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmuky2avc-13.png?alt=media)

Input toggle button
An icon button must be present to toggle from a dial or scroll time picker to an input time picker.
If not using the built-in toggle, make sure a toggle is placed nearby.

![Cropped portion of dial selector without keyboard icon, removing path to input s](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmuky4v6z-14-dont.png?alt=media)

Placement

Inline
Whenever possible, place time pickers inline with content, rather than as a modal dialog. This makes it much easier for people to reference other content on the page when making their decision.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukygx94-Gm3%20-%20Time%20Pickers%20-%20Guidelines%2016%20-IA%20-v02.mp4?alt=media

Menus
On touch devices, when time pickers can't be placed inline, consider using a scroll time picker in a menu.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukyl4kd-GM3%20-%20Time%20Pickers%20-%20Guidelines%2017%20-%20IA%20-%20v01.mp4?alt=media

Modals
Time pickers can be in modal dialogs above a scrim. However, modals should be used rarely, when the UI is too cluttered for more components.
Dial time pickers are only available in modals.

![A modal showing input time picker above a UI filled with fields for event detail](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukyo1bf-17.png?alt=media)

Adaptive design

Scroll and input time pickers can resize to fit the container they’re placed in. Each field should resize evenly.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukyuab1-GM3%20-%20Time%20Picker%20-%20Guidelines%2018%20-%20IA%20-%20v02.mp4?alt=media

Dial time pickers should swap orientation or variant depending on the breakpoint and available vertical space. Avoid adding scrolling to dial time pickers.
For example:
- At larger breakpoints with more space, swap from the vertical to horizontal dial time picker

- When vertical space is reduced, like rotating a phone, swap to the landscape dial picker to avoid scrolling or cutting off the dial

- When vertical space is very limited, or the interface is zoomed in, swap from dial to a scroll or input time picker

![A dial time picker in vertical configuration, which is too tall for mobile in la](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmukyxufn-19_dont.png?alt=media)

Behavior

Scroll time pickers
Swipe the scroll fields to select a time value. Values snap into place when released.
Tap the inactive value above or below to navigate to it.
The keyboard icon swaps the component to an input time picker.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmul1fz56-GM3%20-%20Time%20Picker%20-%20Guidelines%2019%20-%20IA%20-%20v01.mp4?alt=media

Dial time pickers
When the dial time picker is opened, the hour field is selected by default. Once hour is selected by dial, the minutes field will activate to then select minutes by dial.
Selecting either field will reactivate the corresponding dial to select another option.
The keyboard icon swaps the component to an input time picker.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmul1ikkm-GMe-%20Time%20Pickers%20-%20Guidelines%2021%20-%20IA%20-v02.mp4?alt=media

Input time picker
Select a text field to activate the keyboard entry and input a time value.
Errors should appear below the time picker, and highlight the invalid field with an error color scheme.

![Input time picker with swiping icon to access scroll selector.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmul1msdq-22-VQA.png?alt=media)

Modals & motion
When appearing in a modal, time pickers use appearing and disappearing transitions similar to dialogs.
The OK button confirms the selection and closes the modal. The Cancel button, and interacting on the scrim, dismisses the changes and closes the modal.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmul1scnh-GM3-%20Time%20Pickers%20-%20Guidelines%2023%20-%20IA-%20v02.mp4?alt=media

## Accessibility

Use cases

People should be able to use assistive technology to: 
- Select or enter hours, minutes, seconds, or milliseconds

- Choose between 12-hour or 24-hour clock format

- Enter time selection directly using input fields

Interaction & style

Material requires time pickers to allow direct time entry through text input in addition to the scroll and dial selector. This toggle is built into the component by default.
Allowing text input makes it easier for those using keyboard inputs rather than touch screens.

![Time picker with active manual text input for hours.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmul2bxcw-01.png?alt=media)

Targets
Targets for a scroll field’s inactive values need to be at least 48dp high.
The tap targets for the AM/PM button and input toggle need to be at least 48x48dp.

![Diagram showing scroll fields' target sizes.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmul2f323-02.png?alt=media)

Targets for each dial item need to be at least 48x48dp.

![Dial time picker selector specs, selecting hour 7.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmul2ijk3-03.png?alt=media)

Keyboard navigation

Keys
Actions

Tab
Focus lands on (non-disabled) time slot, and moves to the next element

Shift + Tab
Focus moves to the previous element

Arrow keys
Focus moves between hours or minutes, once hour or minute field is selected. 
When AM/PM radio group is focused, selection moves between AM and PM.
Up / down moves to previous / next option in scroll field.

Space or Enter

Activates the (non-disabled) time slot or button.
Allows direct entry of numbers in input.
Confirms hour and minute for dial, input, and scroll.

Labeling elements

The hour and minute fields have different roles depending on the type of time picker.

![Accessibility tag on a dial time picker's hour field lists “Toggle” for the elem](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwds4viy-04.png?alt=media)

![Accessibility tag on an input time picker's hour field lists “Text input” for ro](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwds50lv-05.png?alt=media)

![Accessibility tag on a scroll time picker's hour  field lists “Rotor” for elemen](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwds55qr-06.png?alt=media)

The AM/PM buttons use a radio group role, as only one can be selected at a time.

![Accessibility tag on the AM button lists “Label: AM, Role: Button.”](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwds2ksd-07.png?alt=media)

Each hour on the dial input is listed out of 12 for a 12-hour dial. Minutes are listed out of 60. Examples:
- “Hour 7 of 12”

- “Hour 23”

- “Minute 24 of 60”

![Accessibility tag on the time picker's dial selector lists "Hour 7 of 12.”](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmul346rr-08.png?alt=media)

Element
Accessibility label
Role (Wiz and Jetpack Compose)
Role (Android Views)

Hour input
Hour
Text input
Text input

Hour scroll
Hour
Rotor (element)
Rotor (element)

Hour dial
Hour
Toggle (element)
Toggle (element)

Minute input
Minute
Text input
Text input

Minute dial
Minute
Rotor (element)
Rotor (element)

Minute toggle
Minute
Toggle (element)
Toggle (element)

AM/PM selection
AM
 PM
Radio group
Radio group

Picker toggle button
Toggle input picker
Toggle dial picker
Toggle scroll picker
Button
Button

Cancel button
Cancel
Button
Button

OK button
OK
Button
Button

Clock dial time selection
12-hour: Hour {Value} of 12
24-hour: Hour {Value}
Minutes: Minute {Value} of 60
Button
Button

Navigation

Initial focus
Initial focus lands on the hour field.

![Dial time picker with hour in focus.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmwds3l1s-09.png?alt=media)

Dial navigation
Tab to move through the hour, minute, and AM/PM options. Use arrow keys to toggle between AM and PM, and Enter to select.
Enter on the hour or minute field will allow selection of specific numbers. Once focus moves to the dial, it begins on minute 0 or hour 12. Right or Down will move through hours or minutes clockwise. Left or Up will move counter-clockwise.
Selecting Enter will confirm hour or minute.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmul49fpq-GMe-%20Time%20Pickers%20-%20Accessibility%2010%20-%20IA%20-%20V01.mp4?alt=media
