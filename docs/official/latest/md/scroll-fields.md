# Scroll fields

> 来源：https://m3.material.io/scroll-fields
> 官方更新时间：2026-11-17T22:33:51.821Z
> 快照：latest

## Overview

- Two different modes of input: scroll and input

- Three recommended sizes: small (1-2 digits), medium (3 digits), and large (4 digits)

- Can be finite or an infinitely looping list

- Can be combined to select different measurements and include multiple values

![6 variations of the scroll field at varying widths.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugk3gzq-01.png?alt=media)

Availability & resources

M3 Expressive update

The scroll field was introduced in the expressive update. More on M3 Expressive

## Specs

Tokens & specs

Select a component variant below to see its elements, attributes, tokens, and their values. Learn more about design tokens

Anatomy

![Diagram identifying the 6 elements of a scroll field.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwbncawf-01-3P.png?alt=media)

Color

Color values are implemented through design tokens. For design, this means working with color values that correspond with tokens. For implementation, a color value will be a token that references a value. Learn more about design tokens

![Side-by-side light and dark diagrams indicating the 6 different color elements o](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwbnddfl-02-3P.png?alt=media)

States

![Side-by-side light and dark diagram showing the 8 interactive states of scroll f](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwbneeji-03-3P.png?alt=media)

Measurements

Scroll fields hug the contents by default, down to a minimum width and height per size. In larger windows, the fields can fill the container instead, or have a custom fixed size.

![Diagram of width and height measurements for scroll fields, by number of digits.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwbnf8lc-04-3P.png?alt=media)

High contrast

High contrast mode is an accessibility feature that aims to maximize legibility by using a limited color palette, like black and white. Learn more about high contrast

![Two fields, one with scroll and one with direct input, using high-contrast mode.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmwbng1dh-05-3P.png?alt=media)

## Guidelines

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugsv6yd-GM3%20-%20Scroll%20Fields%20-%20Guidelines%2001%20-%20IA%20-%20v01.mp4?alt=media

Usage

Scroll fields are an expressive way to select from a list of options. They're best used for numbers, but can be customized to many different use cases.

![Fitness app with scroll fields used to set desired heart rate.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugl9lil-02.png?alt=media)

Scroll fields can be used for time selection, as well as other units of measurement like distance, weight, or temperature.

![UI displaying scroll fields setting temperature.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmuglgf16-03.png?alt=media)

Use scroll fields alongside other controls, like button groups, to set more specific filters or add greater choice.
If using scroll fields to choose time, use a time picker instead.

![Bottom sheet with an alarm using scroll fields for time, along with button group](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugln1yz-04.png?alt=media)

Multiple scroll fields can be placed side by side. If each scroll field is tracking a different value, clearly label each field.

![A timer with three scroll fields aligned to hours, minutes, and seconds.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmuglwygr-06.png?alt=media)

Support keyboard input
For accessibility, scroll fields should have an option to swap to text input for keyboard users. Place this button near the scroll field.
In scroll time pickers, this button is built-in.

![Fitness app displaying a field for calories through scroll, with a keyboard icon](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmuglrn65-05.png?alt=media)

Anatomy

The scroll field has different parts that can be customized.

![Diagram of scroll field listing container, inactive value, and active value.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugm0z3u-07.png?alt=media)

![Diagram of scroll field elements with an active value and a container using a hi](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugm2pcw-08.png?alt=media)

Behavior

Scrolling
To scroll between values in a field, swipe the field, or tap the inactive value above or below to navigate to it.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugsxvyc-GM3%20-%20Scroll%20Fields%20-%20Guidelines%2009%20-%20IA%20-%20v01.mp4?alt=media

Motion
Scrolled items snap to always be vertically centered. The active value is darker with an increased font size.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugt1cdm-GM3%20-%20Scroll%20Field%20-%20Guidelines%2010%20-%20IA%20-%20v01.mp4?alt=media

Input behavior
When text input is selected, the numeric or standard keyboard can be used to select values.
For strings, the selection should auto-complete based on the initial character entered.
Any errors should appear below the scroll fields, and should highlight the incorrect value.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugt5bp2-GM3%20-%20Scroll%20Field%20-%20Guidelines%2011%20-%20IA%20-%20v01.mp4?alt=media

Sizing

Material recommends only using up to four digits in scroll fields. However, more digits can still be added as needed. There are three size options with their own minimum widths:
- Small (1-2 digits): 100dp

- Medium (3 digits): 144dp

- Large (4 digits): 186dp

![Three different sizes of scroll fields: small with 2 digits, medium with 3 digit](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugmu4uu-12.png?alt=media)

Avoid very long lists in scroll fields, such as consecutive numbers with five or more digits. Values should be quick to scroll to.
To avoid excessive scrolling time, add intervals between values, or use a different component for precise entry, like a text field.

![A banking app set to transfer money with the dollar amount running to five digit](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugmypl9-13-dont.png?alt=media)

Placement

Inline is preferred
Whenever possible, place scroll fields inline with content. When scroll fields are inline, people can easily see surrounding content.

![Camera app showing values for aperture and shutter speed above a scroll field to](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugn8qe3-14.png?alt=media)

Non-modal dialog
When scroll fields can’t be placed inline, use a popup container like a non-modal dialog.

![An option to select a “custom amount” produces 2 scroll fields as a non-modal di](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugpm1gf-15.png?alt=media)

Modal dialog
Modal dialogs should be used rarely, when the UI is too cluttered for a non-modal dialog.

![A modal listing temperature settings through two scroll fields.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugpp75h-16-caution.png?alt=media)

Adaptive design

On larger screens, consider increasing scroll field height and width to more comfortably fill the containers they’re placed within.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugtau30-GM3%20-%20Scroll%20Field%20-%20Guidelines%2017%20-%20IA%20-%20v01.mp4?alt=media

Customizations

Scroll fields can be customized to have a fixed size, or to adapt in size depending on the space they’re placed in. To preserve usability:
- Visually crop inactive values to indicate that more values are available by scrolling

- Corner radius shouldn't be less than 16dp

![Custom widths for a scroll field.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugpyfqy-18.png?alt=media)

## Accessibility

Use cases

People should be able to use assistive technology to: 
- Select or enter values and units of measurement

- Enter measurement selection manually using input fields

Interaction & style

Include both swipe & text input options
Any scroll field needs a way to also input text with a keyboard, like a toggle button next to the scroll fields, or a separate text field.
Material's scroll time picker has a built-in button that toggles to an input time picker. Consider using a similar pattern.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmuguspn0-GM3%20-%20Scroll%20Field%20-%20Guidelines%2011%20-%20IA%20-%20v01.mp4?alt=media

Targets
Targets for inactive values need to maintain a minimum height of 48dp, which stretches outside the container by default.

![Diagram showing scroll field’s tap targets.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmugql74i-02.png?alt=media)

Keyboard navigation

Keys
Actions

Tab
Focus lands on scroll field

Space or Enter
Activates the scroll field

Up / Down
Selects option above or below in scroll field’s list
