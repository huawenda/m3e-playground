# Switch

> 来源：https://m3.material.io/switch
> 官方更新时间：2026-07-17T07:03:01.922Z
> 快照：latest

## Overview

- Use switches (not radio buttons) if the items in a list can be independently controlled

- Switches are the best way to let people adjust settings

- Make sure the switch’s selection (on or off) is visible at a glance

![A switch in two states, off and on.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwa9bnl5-1.png?alt=media)

Availability & resources

Differences from M2

- Accessibility: Visual presentation is more accessible

- Color: New color mappings meet Material's non-text-contrast requirements in addition to compatibility with dynamic color

- Icons: Ability to have an optional icon within the switch handle

- Layout: Track is taller and wider

![M2 switches in off and on states.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg65z0ro-02.png?alt=media)

![M3 switch shown toggled off and toggled on. When switched on, it has a checkmark](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg65zp7b-03.png?alt=media)

## Specs

![3 elements of a switch.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg66415n-01-3P.png?alt=media)

Tokens & specs

Browse the component elements, attributes, tokens, and their values. Learn more about design tokens

Color
Color values are implemented through design tokens. For design, this means working with color values that correspond with tokens. For implementation, a color value will be a token that references a value. Learn more about design tokens

![6 color roles of a switch in light and dark themes.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg66ckmz-02-3P.png?alt=media)

Adjacent text label color
Use the color role on surface for adjacent text labels. This remains the same even if interacting with the label or component.

![The large body text adjacent to switches uses "on surface" color and the body te](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg66fz7u-03-3P.png?alt=media)

States
States are visual representations used to communicate the status of a component or interactive element. Learn more about interaction states

![5 states of a switch shown in light and dark themes.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg66iwsh-04-3P.png?alt=media)

State specs are in the token module above

Measurements

![Measurements of switches without icons.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg66jzjg-05-3P.png?alt=media)

![Measurements of pressed switches without icons.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg66kbil-06-3P.png?alt=media)

![Measurements of switches with icons.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg66mxl5-07-3P.png?alt=media)

![Measurements of pressed switches with icons.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg66nbzr-08-3P.png?alt=media)

Element
Attribute
Value

Track
Height
32dp

Width
52dp

Outline width
2dp

Shape
md.sys.shape.corner.full

Handle
Height (unselected)
16dp

Height - with icon
24dp

Height (selected)
24dp

Height (pressed)
28dp

Width (unselected)
16dp

Width - with icon
24dp

Width (selected)
24dp

Width (pressed)
28dp

Shape
md.sys.shape.corner.full

State layer
Size
40dp

Shape
md.sys.shape.corner.full

Target
Size
48dp

Icon
Size (selected)
16dp

Icon
Size (unselected)
16dp

Configurations

- Without icons
- Icon on selected switch
- Icon on selected and unselected switch

![3 example switches with and without icons in on and off states. ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg66of2m-09-3P.png?alt=media)

## Guidelines

![A switch in 2 states, off and on.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7sxhp8-01.png?alt=media)

Usage

Switches are best used to adjust settings and other standalone options. 
They make a binary selection:
- On and off

- True and false

The effects of a switch should start immediately, without needing to save.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwa9phy3-GM3-Components-Switch-1-v01.mp4?alt=media

Use switches to:
- Toggle a single item on or off
- Immediately activate or deactivate something

![Switch used in notification settings to turn on and off the "play over notificat](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7txet6-03.png?alt=media)

Switches should be used instead of radio buttons if each item in a set can be independently controlled.

![Radio buttons used to select Wi-Fi or Bluetooth in the Settings app on a mobile ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7tz5pr-04.png?alt=media)

Switches control binary options, not opposing ones. A binary option represents a single selection that's either on or off.
Opposing options are when only one option in a set can be selected at a time, like a list or map view. Use a connected button group instead.

![A connected button group with options of List View and Map View.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7uio91-05%20-%20do.png?alt=media)

![A switch with non-binary options of List View and Map View.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7ukia8-06%20-%20dont.png?alt=media)

Alternate selection controls
Checkboxes, radio buttons, and switches are the three main kinds of selection controls. They help people make choices, like selecting options or turning settings on and off.
Use checkboxes to select multiple related options in a list.
Use radio buttons to select a single option in a list.
Use switches to select standalone or more verbose options in a list, like settings.

![2 checkboxes, 1 unchecked and 1 checked.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7ul4t0-07.png?alt=media)

![2 radio buttons, 1 in an enabled state, 1 in a disabled state.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7ulhxp-08.png?alt=media)

![Mobile screen with checkboxes to select list items and call to action button to ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7ustxv-09_Do.png?alt=media)

![Mobile screen with checkboxes to select list items and call to action switch to ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7ut60g-10_Don't.png?alt=media)

![Radio buttons used to select a language for a mobile app.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7uvzmf-11_do.png?alt=media)

![Mobile screen with switches to select list items and call to action button to up](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7vc3q1-12_don't.png?alt=media)

Anatomy

![3 elements of a switch. ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7vge0i-13.png?alt=media)

Icon (optional)
The switch handle can contain an optional icon.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwabkmev-GM3-Components-Switch-2-v01.mp4?alt=media

Icons can be used to visually emphasize the switch’s selection. The icon’s meaning should be clear and unambiguous to help the people understand whether switch is on or off.

![2 switches, the unselected state icon is an X, and the selected state is a check](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7vjfr0-15_Do.png?alt=media)

![A switch’s unselected handle icon is a moon and the selected state icon is a pen](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7vpyog-16_Don't.png?alt=media)

Label text
Switches should always be paired with an inline label describing what the switch controls when selected.

![Switch label text: 1. Permission manager, App has access to your data. 2. Camera](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7vyj3y-17_do.png?alt=media)

![On a mobile screen’s privacy settings, 2 switches have “On” label text and check](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7vz4xm-18_don't.png?alt=media)

Placement

Switches are often arranged in stacked layouts.

![Screen showing labels and stacked switches in varying on/off modes.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg7xvplw-19_placement.png?alt=media)

Behavior

A switch is successfully toggled when the handle slides to the other side of the track after an interaction.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwabqhfg-GM3-Components-Switch-3-v01.mp4?alt=media

When a person toggles a switch, its handle size changes and the corresponding action takes effect immediately.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwabqzdx-GM3-Components-Switch-4-v01.mp4?alt=media

## Accessibility

Use cases
People should be able to do the following with assistive technology:
- Navigate to a switch with a keyboard or switch input

- Toggle the switch on and off

- Get appropriate feedback based on input type documented under Interaction & style

Interaction & style

The switch handle increases in size to indicate interactivity for both touch and cursor control interactions.
Touch
When tapped or dragged, the handle size grows, providing interaction feedback.
Cursor
When hovered (in both on and off states), the hover area grows, providing a visual cue that the handle is interactive. When clicked, the handle size grows.

![The switch handle increases in size when tapped and dragged.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg68ycaw-01.png?alt=media)

![The cursor changes from an arrow to a hand pointer when hovering over and clicki](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg68z1uk-02.png?alt=media)

Avoid applying density by default
Don't apply density to switches by default — this lowers their targets below our best practice of 48x48 CSS pixels. Instead, give people a way to choose a higher density, like selecting a denser layout or changing the theme.
To ensure that this density setting can easily be reverted when it's active, keep all targets to change it at a minimum 48x48 CSS pixels each.

Initial focus

Initial focus lands directly on the switch’s handle, since it’s the primary interactive element of the component.

![The focus is on the switch handle, which is toggled on.
](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg692flh-03.png?alt=media)

![Space or Enter is used to toggle the switch off.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg692zv4-04.png?alt=media)

Keyboard navigation

KeysActions
TabFocus lands on the switch handle
Space or EnterToggles the handle on and off

Labeling elements

The accessibility label for a switch uses the adjacent label text if implemented correctly. 
Assistive tech such as a screen reader will read the UI text followed by the component’s role.

![“Dark theme” is the switch’s adjacent label text and the accessibility label.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg695w5m-05.png?alt=media)

When the visible UI text is ambiguous, accessibility labels need to be more descriptive. For example, a switch visibly labelled Photo album would benefit from additional information to clarify the switch’s function.
Consider making the adjacent label text more descriptive when possible. This reduces the need for different accessibility text.

![The accessibility label for the switch is “Photo album access” though the label ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmg698bn2-06.png?alt=media)
