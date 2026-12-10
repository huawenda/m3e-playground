# Bottom sheets

> 来源：https://m3.material.io/bottom-sheets
> 官方更新时间：2026-12-03T19:34:05.299Z
> 快照：latest

## Overview

- Use bottom sheets at compact and medium breakpoints

- Two variants: standard and modal

- Content should be secondary, and not the product’s main content

- Bottom sheets can be dismissed in order to interact with the main content

![Side by side view of standard and modal bottom sheets.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7tlnut-01.png?alt=media)

Availability & resources

Differences from M2

- Color: New color mappings and compatibility with dynamic color

- Shape: Bottom sheets have a 28dp top corner radius

- Layout: New max-width of 640dp and an optional drag handle with an accessible 48dp hit target

![M3 bottom sheet on mobile.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7tjr2j-02.png?alt=media)

## Specs

Anatomy

Modal bottom sheets are above a scrim while standard bottom sheets don't have a scrim. Besides this, both variants of bottom sheets have the same specs.

![Diagram of a bottom sheet’s container, drag handle, scrim.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx7x3zpr-01-3P.png?alt=media)

Tokens & specs
Browse the component elements, attributes, tokens, and their values. Learn more about design tokens

Color
Color values are implemented through design tokens. For design, this means working with color values that correspond with tokens. For implementation, a color value will be a token that references a value. Learn more about design tokens

![2 diagrams featuring bottom sheet elements in light and dark modes.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx7x5oog-02-3P.png?alt=media)

Measurements

Bottom sheets span the full window width up to 640dp. When the window width exceeds 640dp, bottom sheets adjust to have a top margin of 56dp and side margins of 56dp.

![Bottom sheet on larger device with 56dp top and 56dp side margins.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx7x6xni-03-3P.png?alt=media)

Attribute
Value

Drag handle alignment (horizontal)
Center

Drag handle padding top/bottom
16dp

Top margin
72dp

Top margin (window width > 640dp)
56dp

Start/end margin (window width > 640dp)
56dp

Width
Full width, up to max-width 640dp

Height
Variable

## Guidelines

![2 variants of bottom sheets.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7uf26j-01.png?alt=media)

Usage

Bottom sheets display supplementary content and actions on a mobile screen.

![Photo sharing bottom sheet with contact list, app icons, and action buttons.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7ufuxc-02.png?alt=media)

Bottom sheets are a versatile component that can contain a wide variety of information and layouts, including menu items (in list or grid layouts), actions, and supplemental content.

![Bottom sheet displaying 3 menu options.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7uggqu-03.png?alt=media)

Anatomy

A container is the only required element of a bottom sheet. Bottom sheet layouts can vary widely to support the kinds of content they contain.

![3 elements of a bottom sheet.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7uj0gs-04.png?alt=media)

Container
Bottom sheet containers hold all bottom sheet elements. Their size is determined by the space those elements occupy.
The container is the only required element of a bottom sheet. All other elements are optional.

![Empty bottom sheet container.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7ujuqe-05.png?alt=media)

List items (optional)
Lists are a continuous group of text or images. List items can include label text, icons, and text buttons, among other elements.

![A bottom sheet displaying a list of actions for a song.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7uo82c-06.png?alt=media)

Dividers (optional)
Dividers can be used to separate related content in bottom sheets.

![Bottom sheet with image action buttons and contact list separated by an inset di](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7upd5x-07.png?alt=media)

Media (optional)
Thumbnail
Bottom sheets can include thumbnails for an avatar or logo.
Image
Bottom sheets can include photos, illustrations, and other graphics, such as weather icons.
Video
Bottom sheets can include video.

![A bottom sheet displaying various media formats, including thumbnails and images](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7urluo-08.png?alt=media)

Standard bottom sheets

Standard bottom sheets co-exist with the screen’s main UI region and allow for simultaneously viewing and interacting with both regions, especially when the main UI region is frequently scrolled or panned.
Use a standard bottom sheet to display content that complements the screen’s primary content, such as an audio player in a music app.

![Bottom sheet with music player controls visible while browsing albums.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7ut6bu-09.png?alt=media)

At full-screen height, standard bottom sheets contain a collapse icon in an app bar to return to their initial position.
Standard bottom sheets can contain supplementary content that continues below the screen, such as location information over a map.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7uvceh-GM3%20-%20Botton%20sheet%20-%20Guidelines%2010-%20v01.mp4?alt=media

Modal bottom sheets

Like dialogs, modal bottom sheets appear in front of app content, disabling all other app functionality when they appear, and remaining on screen until confirmed, dismissed, or a required action has been taken.

![A modal sheet with filter options to categorize files in the app. ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7uye9k-11.png?alt=media)

Use a modal bottom sheet as an alternative to inline menus or simple dialogs on mobile, especially when offering a long list of action items, or when items require longer descriptions and icons.
Modal bottom sheets are used in mobile apps only.

![A modal bottom sheet displayed as an alternative to a traditional menu, presenti](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7v11xz-12.png?alt=media)

Visibility
To provide access to its top actions, the initial vertical position of modal bottom sheets is capped at 50% of the screen height.
Modal bottom sheets whose contents exceed 50% of the screen height can then be pulled across the full screen and scrolled internally to access their remaining items.

![A modal bottom sheet covering half of the screen, so both images and actions are](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7v2oki-14.png?alt=media)

Modal bottom sheets appear when triggered by an action, such as tapping a button or an overflow icon. They can be dismissed by:
- Tapping a menu item or action within the bottom sheet

- Tapping the scrim

- Swiping the sheet down

- Using a close affordance within the bottom sheet’s app bar, if available

Display a close affordance in a full-screen modal bottom sheet.

![A modal bottom sheet disappearing by tapping the scrim.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7v5qgk-15.png?alt=media)

![A modal bottom sheet disappearing by swiping the sheet down.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7v651r-16.png?alt=media)

Adaptive design

Compact breakpoints
At a compact breakpoint, like on mobile devices, bottom sheets extend across the width of a screen and are elevated above the primary content.

![A bottom sheet extended to the width of a mobile screen.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7v9pa1-17.png?alt=media)

Medium & expanded breakpoints
For larger screens at medium and expanded breakpoints, bottom sheets have a default max-width to prevent undesired layouts and awkward spacing. However, this can be overridden if needed. For more complex tasks and flows, consider using a non-transient surface such as a floating sheet.

![A bottom sheet extended to its max-width on a large screen device, not spanning ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7vaf4n-18.png?alt=media)

At expanded breakpoints and larger, like on desktop, a bottom sheet can be swapped for a side sheet that shows similar content.

![A side sheet on desktop.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7vffyf-19.png?alt=media)

Behavior

Bottom sheets can offer an expansion option where the sheet is fully raised and toggled between a collapsed and expanded state. This provides a more predictable footprint of the sheet, and can be set by the system or toggled by the user.

![Bottom sheet fully raised, showing photo actions, sharing options, and albums to](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7vhqha-20.png?alt=media)

![Collapsed bottom sheet, showing a focused set of options.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7vi2ab-21.png?alt=media)

Custom positioning
The drag handle can be dragged or selected to change the bottom sheet height. 

Sheets should be able to cycle through preset heights and close completely without dragging. Selecting the drag handle should toggle through preset heights or close the sheet, while selecting the scrim should always close the bottom sheet.

If the bottom sheet has multiple preset heights but can’t use a drag handle, Material requires the inclusion of a single-pointer alternative to change height.

![Bottom sheet with a visible drag handle that can be used to adjust its height.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7vjm67-22.png?alt=media)

![A bottom sheet automatically resized to fit 1 row of photos.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7vkdv0-23.png?alt=media)

Scrolling
Bottom sheets can be horizontally scrolled, independent of the rest of the screen’s content.

![Bottom sheet that can be scrolled horizontally.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7vp4rc-24.png?alt=media)

Back
On Android, a gesture called predictive back allows a person to swipe left or right on the bottom sheet. 
- Bottom sheet detaches from the left and right edges of the screen to signal it will close

- Previous screen is revealed in a preview

A list of compatible components is available in the gestures article.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7vrnow-GM3%20-%20Botton%20sheet%20-%20Guidelines%2026-%20v01.mp4?alt=media

## Accessibility

Use cases

People should be able to:
- Resize bottom sheets without having to rely on touch gestures

Interaction & style

Touch target area
The top 48dp portion of the bottom sheet is interactive when user-initiated resizing is available and the drag handle is present.

![Touch target area of a bottom sheet.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7vtxmx-01.png?alt=media)

Initial focus
The optional drag handle can be focused in the tab order and interacted with using non-touch inputs, such as keyboard or switch controls.

![Focus on the drag handle of a bottom sheet.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7vult6-02.png?alt=media)

Dragging
Include a single-pointer alternative for any action that can be completed by dragging.

Drag handles should cycle the bottom sheet through available heights when selected. If a drag handle can’t be used, add a button to do this action.

![Bottom sheet with focused drag handle at lower preset height.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7vxsqn-03.png?alt=media)

![Bottom sheet with drag handle at higher preset height.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7vy19u-04.png?alt=media)

Keyboard navigation

Keys
Actions

Tab
Focus lands on drag handle

Space or Enter
Toggles between available heights

Labeling

Label only the drag handle. The accessibility role for the drag handle is button.

![Labeled drag handle with role of button.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7w0oln-05.png?alt=media)
