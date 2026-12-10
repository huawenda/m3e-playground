# Design for desktop

> 来源：https://m3.material.io/desktop
> 官方更新时间：2026-11-16T07:30:09.666Z
> 快照：latest

Create desktop experiences with adaptive layouts and multiple inputs

## Overview

- People can use any Android app in a desktop environment by opening it on a Chromebook or Googlebook, docking a tablet to a folio, or connecting a phone to an external monitor

- Design apps so they’re easy to use on desktop, rather than feeling like a stretched mobile app

- Take advantage of the expanded space and longer viewing distances, and consider denser layouts that show more information at once

- Use adaptive components and layouts so apps scale smoothly across breakpoints

- Support external devices for efficient navigation across every input type, including mice, trackpads, and physical keyboards

Availability & resources

Type
Resource
Status

Design
M3 Design Kit (Figma)
Available

Android design guidelines
Available

Material layout guidelines
Available

Implementation
Android large screen dev docs
Available

Jetpack Compose
Available

Android media query API
Available

Design principles

Adaptive from the start
Adapting an app to the desktop experience shouldn’t be an afterthought. Design an app's layout and information hierarchy in a flexible and modular way, so it can seamlessly adapt from mobile to a larger screen.
More on adaptive design

![4 devices: tablet, mobile, laptop, and desktop.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvpre9e5-01_VQA.png?alt=media)

More screen, more done
Use the expanded window to show more information in a denser layout. Don’t simply scale elements to fill empty space.

More on desktop layouts

![Desktop document editor showing full-page text beside an open comments side pane](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvprefje-02_VQA.png?alt=media)

Refine the motion
Desktop transitions can be faster with small elements and short distances because the screen is unobstructed. When moving large elements across long distances, slow down or simplify transitions to prevent visual overwhelm.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvjpxskt-GM3%20-%20Desktop%20-%20Overview%20-%20Refine%20motion%20-%20IA%20-%20v06.mp4?alt=media

Multitasking at the core
People expect to work on more than one thing at a time on desktop. While the multi-window OS supports working across apps, allow people to multitask within an app too.

![Overlapping desktop windows showing a multi-pane email app and a video playing i](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvpremlj-04%20-%20static_VQA.png?alt=media)

Balance efficiency with simplicity
While mobile design focuses on simplicity, people expect to accomplish more in fewer steps on desktop.
Balance shorter task flows with clear layouts to avoid overwhelming people with information.

![Desktop photo app with a collapsed navigation rail,  organized multi-column imag](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvpretu4-05_VQA.png?alt=media)

All input types are equally important
People frequently switch between touch, pointer, and physical keyboard inputs while on desktop. Support pointer and keyboard interactions to ensure efficient navigation across every input type.

More on desktop interactions

![3 inputs: hands using touch on a screen, typing on a physical keyboard, and cont](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvprf1h8-06_VQA.png?alt=media)

## Layout

Adaptive desktop layouts

Desktop apps typically open at medium or large breakpoints and can expand to extra-large. The quality bar is higher because of the larger window sizes and people’s expectation for greater information density. Make sure the app makes good use of the expanded space.

Use these guidelines to scale a mobile app to a desktop layout.

Use adaptive pane layouts
Consider using multi-column or multi-pane layouts for medium, large, and extra-large breakpoints to show more content at once.
If keeping a single pane on desktop, cap and center the content width to avoid looking like a stretched phone UI.
More on pane layouts

![A mobile app shown on desktop is capped and centered on the screen.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvprmd1n-01.png?alt=media)

Consider navigation & usability
Start with Material canonical layouts to automatically adapt mobile layouts to fill the available space on desktop. These make app navigation simple and predictable:
- Feed: For long scrolling pages of content

- List-detail: For selecting and opening an item, like chat or email

- Supporting pane: For showing additional tools or supporting information

More canonical layout examples

![A desktop app has an expanded navigation rail and a supporting pane with a list ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvprmjek-02.png?alt=media)

Adapt components
Material components can adapt their layout across breakpoints to optimize space and support mouse and keyboard inputs.
For example, at medium and larger breakpoints, changing the navigation bar to a navigation rail gives more vertical space to the content.
More on adapting components for desktop

![A clock timer mobile UI has a navigation bar which switches to a navigation rail](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvprmpsb-03_VQA.png?alt=media)

## Components

Adapt components for desktop experiences
Components like navigation rails, menus, side sheets, dialogs, and carousels are optimized for larger screens and desktop inputs.

Don’t overstretch components
While full-width buttons and text fields work well on mobile, they can feel imprecise on large screens. On desktop, maintain default component widths and padding, and don’t stretch these components to fill the pane.

Use navigation rails
If a mobile app uses a navigation bar, switch to a navigation rail at medium breakpoints and above.   
At extra-large breakpoints, consider expanding the navigation rail by default to improve label readability.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvjtxssk-GM3_Expressive_Nav-Rail_Guidelines_27_IA_V07.mp4?alt=media

Replace bottom sheets
On mobile, bottom sheets are easy to reach, and their attachment to the device edge and scrim creates an immersive view.
However, on desktop, bottom sheets often require excessive cursor travel and can obstruct primary content. For an improved desktop experience, consider replacing bottom sheets with:
- Context menus

- Side sheets

- Dialogs

If using a bottom sheet on desktop, it must be detached from the bottom edge of the window.

![Mobile map UI with a bottom sheet anchored to the bottom edge with 6 actions.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvjtyb09-03.png?alt=media)

Context menus
Use right-click context menus when replacing bottom sheets triggered by press-and-hold or overflow actions on mobile.

![Satellite map on desktop with a context menu with 5 actions next to a pointer cu](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvl2iup2-04.png?alt=media)

Side sheets
Use a side sheet with no scrim to show complex tools or configuration panels on desktop without obstructing the main content.

![Satellite map on desktop with a side sheet with 6 location options.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvl2j87m-05.png?alt=media)

Dialogs
Use a dialog when replacing modal bottom sheets that require a decision, since attention on desktop is focused higher on the screen.

![Satellite map on desktop with a centered dialog displaying pin coordinates and 2](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvl2jobv-06.png?alt=media)

Ensure carousels work with desktop inputs
For better cursor and keyboard interaction control, carousels can display direct targets for navigation when hovered. 

Only hero carousels have built-in next and previous actions. If adding these buttons to other carousels, they should appear when the carousel is hovered or focused. 

Consider adding a Show all button near the carousel to give people a persistent way to view all items.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvju3y1g-GM3-%20Desktop%20-%20Components%20-%20Carousel%20-%20IA%20-%20V02.mp4?alt=media

Hero and full-screen carousels can also include pagination dots for quicker navigation.

![Photo carousel on desktop with a hero-centered item and dot pagination showing 5](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvju2q8t-08.png?alt=media)

Scrolling carousels on desktop
People can use a mouse wheel to scroll vertical hero carousels, or hold Shift to scroll horizontal carousels. On touchpad, people can scroll using a two-finger swipe. A single-pointer alternative is also required.

## Interaction

Support desktop interactions & inputs
People navigate desktop apps using touch, pointer devices, and physical keyboards. To make sure interactions like drag and drop, zoom, and refresh work across inputs:
- Provide single-click controls

- Support keyboard shortcuts

- Show clear hover and focus states

Drag & drop
Drag and drop allows people to quickly move or copy files, text, cards, list items, or input chips.

Provide clear visual feedback
Use Material states to give clear feedback throughout a drag-and-drop interaction:
- When dragging starts, apply the dragged state and elevation to create depth and focus

- Make the dragged item translucent so drop targets are visible beneath it

- Highlight valid drop targets with a border or insertion point when an item hovers above them

All drag-and-drop actions should include a single-click alternative, like a + icon button that opens a menu to upload an image without dragging.

![Laptop with photo and chat apps open. A hand cursor drags a semi-transparent pho](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvps4r9t-01_VQA.png?alt=media)

Show clear error states
Display a prohibitive cursor symbol when hovering over invalid drop targets. 
If an item is dropped where the action can't be completed, it should return to its original location or visually dissolve.

![A cursor with a red blocked badge drags a photo tile over a read-only pane in a ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvps8nfj-02.png?alt=media)

Make pointer dragging instant
Pointer dragging should be instantaneous, unlike touch interactions that often require a long press.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvjutkyl-GM3%20-%20Desktop%20-%20Interaction%20-%20Pointer%20efficientcy%20-%20IA%20-v05.mp4?alt=media

Zooming & panning
Support zooming and panning across pointer, keyboard, and touch inputs so people can efficiently navigate large-scale content.

Provide multiple ways to zoom
On desktop, people should be able to zoom with keyboard shortcuts, scroll actions, and touch gestures:
- Zoom-first content: Scroll to zoom in and out on a map

- Pan-first content: Hold Control or Cmd while scrolling a canvas

- Single-pointer control: Include dedicated + and - icon buttons

- Touchpads: Support a two-finger pinch-to-zoom gesture

![Satellite map window with a location card, and trailing zoom + and - icon button](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvps8wx6-04.png?alt=media)

Adapt panning interactions
For zoom-first content, people should be able to pan by clicking and dragging with a mouse or touchpad once zoomed in.
For pan-first content, people should be able to pan by:
- Scrolling vertically, or holding Shift and scrolling horizontally

- Swiping with two fingers on a touchpad

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvjv5650-GM3%20-%20Desktop%20-%20Interaction%20-%20Panning%20-%20IA%20-v02.mp4?alt=media

Secondary actions
To save screen space and reduce visual complexity on desktop, consider hiding secondary actions and revealing them only when necessary.

Use context menus
A context menu helps people maintain focus in the main window during element-specific tasks, like copy and paste.
Context menus should open with a secondary click, a long press, or an overflow icon button.

![Satellite map window showing a floating menu of 6 actions beside the pointer and](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvps9gug-06.png?alt=media)

Reveal actions on hover
Secondary actions can also appear when a cursor or stylus hovers over an area. 
Don’t use hover as the only way to access these actions.

![On a satellite map, a hand cursor hovers over Tremorgio Lake to reveal a locatio](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvps9nla-07.png?alt=media)

Making multiple selections
Multi-select helps people complete bulk actions.

On desktop, people can use the following pointer and keyboard interactions to select multiple items:
- Select one-by-one: Control + click. or Cmd + click (Mac)

- Select a range: Shift + click

- Select a group: Click + drag

- Select all: Control + A, or Cmd + A (Mac)

![Desktop journal app with 3 items selected. ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvps9ueq-08.png?alt=media)

Refreshing
When designing a refresh action, make sure to consider all input types.

On desktop, people can refresh a page by pressing Control + R, or Cmd + R on Mac.
Include a dedicated button so people using non-touch pointer devices or assistive technologies can refresh content with a single click.

![Browser window showing a course page with a selected reload icon in the search b](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmvpsa34l-09.png?alt=media)
