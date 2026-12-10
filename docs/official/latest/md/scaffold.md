# Scaffold

> 来源：https://m3.material.io/scaffold
> 官方更新时间：2026-07-17T05:27:27.930Z
> 快照：latest

A fundamental UI design structure that provides a standard platform for assembling key components

## Overview

- The layout scaffold structures every piece of an adaptive layout into bars, rails, and panes

- Bars can frame the page to help people navigate through a product

- Rails create the perimeter space surrounding panes, creating space for elements like navigation and toolbars

- Panes hold a product’s primary content, adapting to breakpoints (previously window size classes) and other conditions

Availability & resources

Type
Resource
Status

Design
M3 Design Kit (Figma)
Available

Spacing system & tokens
Available

Implementation
Jetpack Compose: Rulers
Available

![2 diagrams of mobile and desktop layouts, identifying the parts of a scaffold.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3n7x8n-01.png?alt=media)

## Bars

Bars

Bars frame the screen to help people navigate through a product. They typically contain an app bar or bottom navigation bar.
Bars can span a single pane or across the full width of a window.

![Navigation bar on mobile and app bar on desktop.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3nck82-01.png?alt=media)

App bars are placed at the top of the screen to help people navigate, providing a title and 1–2 essential actions like search or back.

![A photo app with an app bar below the safety region and above a grid of photos.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3nejq3-02.png?alt=media)

Navigation bars let people switch between 3–5 primary UI views at compact or medium breakpoints.

![A photo app with a navigation bar below a grid of photos.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3ng1v5-03.png?alt=media)

Safety region
Bars are placed adjacent to the safety regions, which contain system UI elements.
The safety region shouldn’t contain primary content.

![A photo app with a safety region above an app bar and grid of photos.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3nk11i-04.png?alt=media)

## Rails

Rails
Rails are the next level in layout after bars, filling the perimeter space surrounding panes or floating above them.

![Rail regions highlighted, a bottom toolbar on mobile, and a leading and trailing](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3nmktk-01.png?alt=media)

On compact screens, the top and bottom rail regions can be used for components like:
- Toolbars

- Chat inputs

- FABs

- Other primary controls related to an individual screen

![A mobile photo app highlighting a toolbar above a navigation bar.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3nowjr-02.png?alt=media)

On larger screens, there are rails on the sides of the screen (as well as top and bottom). The leading side rail region commonly holds the navigation rail.

![A photo app on desktop, highlighting an expanded navigation rail.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3thuiz-03.png?alt=media)

The rail region on the trailing side of a large screen can hold supporting controls or actions that modify or relate to the content in a pane.

![A photo app on desktop, highlighting a trailing vertical toolbar.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3nu4r2-04.png?alt=media)

In XR, rail components can become orbiters, which float outside the visible content area.

![A photo app in immersive XR, with a navigation rail floating outside the pane.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3nvyg3-05.png?alt=media)

## Panes

Panes
All layouts are made up of 1–3 panes. The type of layout and amount of panes you choose should depend on the breakpoint (previously window size classes) and the type of product being built.

![A two-pane layout on desktop.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3nyytv-13-key01.png?alt=media)

All layouts are made up of 1–3 visible panes. The type of layout and amount of panes you choose should depend on the breakpoint and the type of product you're building.

Breakpoint
Recommended pane total
Other pane totals

Compact
1
--

Medium
1
2

Expanded
2
1

Large
2
1

Extra-large
2
1, 3

Panes can be:
- Fixed: Width doesn’t change based on available space

- Flexible: Width changes based on available space, and can grow and shrink

All layouts need at least one flexible pane.

![A device with 2 panes: 1 fixed and 1 flexible. ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3o5axo-01.png?alt=media)

Panes can be permanent or temporary. Temporary panes can appear and be dismissed when necessary, affecting the layout and size of other panes.

![2 permanent panes.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3o6q96-02.png?alt=media)

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3o8609-GM3_Applying%20Layouts_Co-planar%20semi-permanent%2006_IA_v01.mp4?alt=media

Single-pane layouts
Single-pane layouts use one flexible pane that extends to fit the available space in a layout’s width. They can be used at any breakpoint, but are recommended for compact and medium.

![A mobile screen with 1 flexible pane.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3oanue-04.png?alt=media)

Two-pane layouts
Split-pane layout
A split-pane layout keeps the spacer visually centered. It’s best for foldable devices and dynamic layouts.
When a navigation rail or drawer is present, it only reduces the size of one pane. The other pane remains at 50% of the window width.

![2 flexible panes in a split-pane layout.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3ocqkb-05.png?alt=media)

With a navigation bar, or no navigation, both panes span 50% of the window width by default.

![2 flexible panes at 50% width, with a navigation bar below them spanning the who](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3oeb3e-06.png?alt=media)

Fixed-and-flexible layout
This layout is common for expanded, large, and extra-large breakpoints. The fixed-and-flexible panes can appear in whichever order is best for the content.
The fixed pane is often temporary, and used for side sheets or lists with light information density.

![Fixed and flexible panes arranged 2 different ways.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3ogbeu-07.png?alt=media)

Three-pane layouts
While less common, the extra-large breakpoint supports using a standard side sheet as a third pane. When the side sheet is present, the expanded navigation rail can remain visible, change into a collapsed navigation rail, or hide completely. Don't use more than three panes. 
Note: Fixed panes at this breakpoint are recommended to be 412dp, but side sheets have a default maximum width of 400dp.

![Extra large breakpoint with 2 panes and a side sheet acting as a third pane.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3ojkaq-08.png?alt=media)

Pane expansion & resizing

Panes can be resized, expanded, and collapsed using drag handles. 
- In a split-pane layout, both flexible panes can be freely adjusted, or can snap to certain widths.

- In a fixed-and-flexible layout, the drag handle can fully collapse and expand the fixed pane. This makes it easy to switch between a single-pane and two-pane layout.

The drag handle should also toggle between layout sizes when selected. This can be a tap, double tap, or long press.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3omlsl-GM3_Applaying%20Layout_Understanding_Part_09_IA_v01.mp4?alt=media

At expanded, large, and extra-large breakpoints, two-pane layouts can be customized to snap to set widths when resized.
The recommended custom widths are:
- 360dp

- 412dp

- Split-pane with spacer centered visually

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3ooyrc-GM3_Applaying%20Layout_Understanding_Part_10_IA_v01.mp4?alt=media

Persistent pane resizing
The persistent resizing behavior remembers a person's pane width preference. Use this for most resizable layouts.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3org16-GM3_Applaying%20Layout_Understanding_Part_11_IA_v01.mp4?alt=media

The width persists even after a breakpoint change. This means that if a two-pane layout is collapsed to one pane at any size, it’ll remain collapsed even when changing breakpoints.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3otau7-GM3_Applaying%20Layout_Understanding_Part_12_IA_v02.mp4?alt=media

Temporary pane resizing
The temporary resizing behavior doesn't remember a person’s preferences for pane width. This is primarily used in supporting pane layouts where resizing is uncommon.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5bgps3-GM3_Applaying%20Layout_Understanding_Part_13_IA_v01.mp4?alt=media

With temporary resizing, panes should always return to the default layout after the pane or product is closed and reopened. This ensures content is a suitable size for most interactions.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5bk7hu-lxx28ijn-GM3-Styles-Foundations-Layout-UnderstandingLayout-Parts-6-v02.mp4?alt=media

Displaying multiple panes

Multiple panes can be displayed in three ways: co-planar, floating, or docked. The layout depends on breakpoint, what the pane does, and how people interact with it:
- Co-planar: Two side-by-side panes. To stay accessible, persistent utilities like tool panels should be co-planar with primary content.

- Floating: A small pane displays above larger panes. Temporary tasks should remain floating regardless of breakpoint, such as a dialog.

- Docked: A small pane pinned to the edge of a window. For example, a bottom sheet can be docked to show additional actions.

![A foldable open screen with 2 co-planar panes displayed side by side.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3ow4kk-15.png?alt=media)

![ A foldable open screen with a floating pane displayed above other elements. ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3oxadg-16.png?alt=media)

![A foldable open screen with a docked pane to the bottom of the screen displayed ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3oxtwa-17.png?alt=media)

How panes adapt

Pane layouts can adapt using three strategies: show and hide, levitate, or reflow. When a window is resized or changes orientation, these strategies allow panes to reorganize themselves to preserve context and meaning.

Show and hide
As the breakpoint size or orientation changes, panes can enter and exit the screen or appear next to one another.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3p0wwo-GM3_Applying%20Layouts_Understanding_Parts_Reflow_17_IA_V01.mp4?alt=media

Levitate
Panes can be elevated above other content as floating or docked panes. This strategy helps panes appear relative to their triggers.
Floating panes:
- Appear in front of the body content

- Can be customized to be dragged or resized

When adding controls that resize or move a floating pane, provide accessible controls.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3p3knn-GM3_Applying%20Layouts_Understanding_Parts_Reflow_18_IA_v01.mp4?alt=media

On large screens:
- Floating panes are the default

- The scrim behind a floating pane is optional

![2 ways of showing floating panes on large screens, with and without a scrim.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3p9uz9-20.png?alt=media)

Docked panes are usually at the bottom of the window, like a bottom sheet.
At medium and expanded breakpoints, docked panes can adapt into floating panes.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3rcrfk-GM3_Applying%20Layouts_Understanding_Parts_Bottom%20Sheet%20to%20Floating%20Pane_19_IA_v01.mp4?alt=media

Alternatively, at medium and expanded breakpoints, a docked pane can adapt into a co-planar pane.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3rfkvn-GM3_Applying%20Layouts_Understanding_Parts_Bottom%20Sheet%20to%20Co-planar%20Pane_20_IA_v01.mp4?alt=media

On large screens, consider changing docked panes into co-planar panes.

![A docked pane on mobile and a co-planar pane on a tablet.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3riptw-23.png?alt=media)

Reflow
Panes can be reorganized on screen as the breakpoint or orientation changes, also known as reflow. 
For example, in a vertical orientation, the supporting pane can move underneath the primary pane.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3skf28-GM3_Applying%20Layouts_Understanding_Parts_Reflow_23_IA_v01.mp4?alt=media

Reflow also applies to breakpoints. When there’s not enough horizontal space for panes, they can stack vertically instead.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3smk3l-GM3_Applying%20Layouts_Understanding_Parts_Reflow%20wsc%20Change%2024_%20IA_v01.mp4?alt=media

Spatial panels
On XR devices, pane layouts can be presented in disconnected spatial panels. These panels must have clear containment to make them easy to see on any background.

The content in a spatial panel can use implicit grouping when the pane has an explicit container to distinguish it from the environment.

![2-pane layout in XR with implicit content grouping and a virtual reality backgro](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp3sp9gc-07-key01.png?alt=media)

Accessibility considerations

Coplanar panes
- The focus order should match the visual arrangement of the panes on screen

Floating panes
Modal floating pane:
- When active, the elements behind it can’t be interacted with

- Focus moves automatically to the first element in the pane, and when the pane is closed, focus moves back to the element that triggered it, like a dialog

- If triggered automatically, focus should still move to it, but when it’s closed, focus should go to the next most logical element on screen

- It disappears when a person interacts with something behind it.

Non-modal floating pane:
- When open, other parts of a product can be interacted with

- Focus should be able to move to and from the pane

- The pane should be available in a logical reading order of the screen

Docked panes
- Have the same focus requirements as modal and non-modal panes

- The focus order should match the visual arrangement of the panes on screen
