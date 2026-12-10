# Elevation

> 来源：https://m3.material.io/elevation
> 官方更新时间：2026-12-01T21:08:10.231Z
> 快照：latest

Elevation is the distance between two surfaces on the z-axis

## Overview

- Elevation is applied to all surfaces and components
- Tokens codify the distance on the z-axis to ensure components appear consistently relative to each other
- Tokens have no shadows or color; each platform determines the specific shadows and values to use at each elevation level
- Elevation can be shown as tonal surface colors or shadows
- Avoid changing the default elevation of Material 3 components
- Stick to using a small amount of elevation levels

Elevation is measured as the distance between components along the z-axis in density-independent pixels (dps).

![1 diagram shows a light purple square and a darker purple square. A second one s](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx54rmau-01.png?alt=media)

Availability & resources

Resource
Status

Design
Design Kit (Figma)
Available

Implementation
Flutter
Available

Jetpack Compose
Available

MDC - Android
Available

MWC - Web
Available

Differences from M2

- Shadows: Instead of applying shadows by default to all levels, use shadows only when required to create additional protection against a background or to encourage interaction
- Color: New color mappings and compatibility with dynamic color
- Levels: Elevation is now described in terms of levels

![Diagram of 2 concentric squares. The inner square is at 12dp and has a larger sh](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx56613f-02.png?alt=media)

![Diagram of 2 concentric squares without shadows. Instead, the inner square is at](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx566b2w-03.png?alt=media)

All surfaces & components have elevation values

Surfaces at different elevations do the following:
- Allow surfaces to move in front of and behind other surfaces, such as content scrolling behind app bars

- Reflect spatial relationships, such as how a FAB's shadow indicates it's separate from a card collection

- Focus attention on the highest elevation, such as a dialog temporarily appearing in front of other surfaces

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwykjf69-GM3-Styles-Elevation-Overview-1-v01.mp4?alt=media

Resting elevation (default)

All components have a default resting elevation. Avoid changing the default elevation of Material components.

![A floating action button with a shadow.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwykcxkh-5.png?alt=media)

Changing elevation

Components should change elevation in response to system events or user interaction, like hovering. This elevation change should be consistent across all similar elements.
For example, hovering a FAB temporarily increases the elevation by 1 level, from level 3 to level 4. All Material buttons increase elevation by 1 level when hovered.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwykkk4p-GM3-Styles-Elevation-Overview-2-v01.mp4?alt=media

## Applying elevation

Material 3’s elevation system is deliberately limited to just a handful of levels. This creative constraint means you need to make thoughtful decisions about your UI’s elevation story.

![Diagram showing the 5 elevation levels and their respective dp values.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx54xj31-1.png?alt=media)

Depicting elevation

Elevation can be depicted using shadows or other visual cues, such as surface fills with a tone difference or scrims.

To successfully depict elevation, a surface must show:
- Surface edges, contrasting the surface from its surroundings
- Overlap with other surfaces, either at rest or in motion
- Distance from other surfaces

![3 images. The first shows a  violet square overlapping a white square. The secon](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx54zfbv-2.png?alt=media)

Tonal difference

Tonal difference between surfaces helps to express the tactile quality of Material surfaces. It shows where one surface ends and another begins by separating different parts of a UI into identifiable components. For example, the edges of an app bar show that it's separate from a list, communicating to a person that the list scrolls independently of the app bar.
By default, Material 3's surfaces use tonal difference to indicate separation. Other methods can be used to indicate edges, such as:
- Giving surfaces a drop shadow

- Placing a scrim behind a surface

![Elevation, scrim, and tonal differences used to indicate separation.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmkdnbs00-3.png?alt=media)

For interactive components, edges must create sufficient contrast between surfaces (by meeting or exceeding accessible contrast ratios) for them to be seen as separate from one another.

![FAB separated from the surface beneath it using a shadow.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmkdohtwk-4_do.png?alt=media)

![FAB without shadows, insufficiently separated from the surface beneath it.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmkdoi8yi-5_dont.png?alt=media)

Surface color roles & elevation

You can pick from a range of surface and surface container color roles. These roles are not tied to elevation, and provide flexibility for defining containment areas.

Any overlapping containment areas or components should have different color roles in order to visually communicate separation.

More on surface color roles

![Diagram of email home screen with "1" indicating the list item background color ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmkdoj7cu-6.png?alt=media)

Shadows

Shadows can express the degree of elevation between surfaces in ways that other techniques can't.
Both a shadow’s size and amount of softness or diffusion express the degree of distance between two surfaces. For example, a surface with a shadow that's small and sharp indicates a surface’s close proximity to the surface behind it. Larger, softer shadows express more distance.

![Podcast app with each show displayed as a card separated from the background usi](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx55axgg-7.png?alt=media)

![Podcast app with each show displayed as a card separated from the background usi](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx55b275-8.png?alt=media)

When it comes to applying shadows, less is more. The fewer levels in your UI, the more power they have to direct attention and action.

When to use visible shadows

Protect elements
When a background is patterned or visually busy, the hairline style might not provide sufficient protection. In these cases, use elevation to separate and emphasize elements such as cards, chips, or buttons.

![Buttons with shadows separating them from a background image.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmkdol9kk-9.png?alt=media)

Encourage interaction
Elements can temporarily lift on focus, selection, or another kind of interaction, like swipe. A raised element can also lower when a higher element appears.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwynmywr-GM3-Styles-Elevation-Applying_Elevation-1-v01.mp4?alt=media

Scrims

A scrim can bring focus to specific elements by increasing the visual contrast of a large layered surface. Use the scrim beneath elements like modals and expanded navigation menus.
Scrims use the scrim color role at an opacity of 32%.

![Large screen news app with a navigation rail separated from the body content by ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx55dzip-11.png?alt=media)

## Tokens

Tokens

Elevation levels can be implemented with tokens. Surface tint color is deprecated. Use elevation level tokens (0–5) instead. Learn more about design tokens

Component elevation

Most components have a default elevation. Component elevation is only used to determine where the component sits in relation to other components, including when hovered or focused, which usually raises elevation by one level. Elevation has no shadow or value of its own by default.

Resting level
Component
dp height

5
(not assigned as resting level)
12dp

4
(not assigned as resting level)
8dp

3
Date pickers
Dialogs (modal)
Extended FAB
FAB
FAB menu (close button)
Search
Time pickers
6dp

2
App bar (scrolled)
Menu
Navigation bar
Rich tooltip
Toolbar
3dp

1
Banner
Bottom sheet (modal)
Button (elevated)
Card (elevated)
Chips (elevated)
Navigation drawer (modal)
Side sheet (modal)
1dp

0
App bar (not scrolled)
Buttons (filled, tonal, outlined)
Button groups
Cards (filled, outlined)
Carousel
Chips
Dialog (full-screen)
Extended FAB (in navigation rail)
FAB (in navigation rail)
FAB menu (list items)
Icon buttons
List
Navigation rail
Segmented button
Side sheet (docked)
Slider
Split button
Tabs
0dp
