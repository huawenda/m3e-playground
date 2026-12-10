# Grids &amp; spacing

> 来源：https://m3.material.io/grids-spacing
> 官方更新时间：2026-07-17T05:07:21.447Z
> 快照：latest

Grids and spacing organize content and actions for any layout

## Overview

- Grids create a consistent foundation and adapt across breakpoints (previously window size classes)

- Use spacing to group related information and direct people’s attention to key actions

- Density helps people see and compare more information in data-heavy views

![Mobile and desktop UIs with grid lines.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4if1f9-01.png?alt=media)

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

What’s new

May 2026
- How to use grids and rulers to adapt layouts across devices

- Expressive spacing guidelines

![Tablet with content divided into 8 columns. Each pane of content is 4 columns wi](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4int8e-02.png?alt=media)

## Grids

- Layouts in Material are based on a grid that adapts across all breakpoints (previously window size classes)

- Parts of the layout scaffold like rails and panes are positioned on this grid to create consistent adaptive layouts

- The structure and spacing values used in a grid can add personality to a product’s layout

How to use grids

Start with placing grid columns
Grids adapt across breakpoints. As the size increases, column count, width, and spacing change as well.

![A mockup of grid columns, showing compact, medium/expanded, and large/extra-larg](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp54500h-03.png?alt=media)

When moving between sizes, column count may increase to show more content or controls.

![A course listing on a compact screen, with 4 columns.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp54dby8-04.png?alt=media)

![A course listing on a foldable screen, with 8 columns.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp54ejyh-05.png?alt=media)

Place bars & rails
Populate regions of the layout scaffold that are closest to the edges of the screen’s usable space first. This may include:
- Bars like the navigation bar and rail

- Components like toolbars and app bars

![A compact screen with a toolbar highlighted.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp55v0r6-06.png?alt=media)

![A large screen with a leading navigation rail highlighted.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp55w2g9-07.png?alt=media)

Place panes
Next, populate the main region of the screen with panes with content and components, based on available space and structure.
See the canonical layout examples for ideas on which panes are appropriate for a product.

![Mobile UI with 1 pane. Foldable UI with 2 panes in a supporting pane layout.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp55yqda-08.png?alt=media)

Rulers & alignment

Rulers are a set of recommended global alignment lines that help create consistent focal points in a product, while keeping content and components consistently aligned.
How to implement rulers in Compose

![1 compact and 1 desktop UI mapping rulers.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp56n0pg-09.png?alt=media)

Bar & safety rulers
Bar and safety rulers reserve space for system UI elements like the status bar and gesture navigation.
They ensure actionable content like app bars aren’t covered by system UI.

![2 mobile UIs showing bar and safety rulers at the top and bottom.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp573btr-10.png?alt=media)

Title rulers
The title ruler creates consistency for the screen’s title, aligning the text, icons, and other components in an app bar.

![1 mobile and 1 desktop UI showing title rulers.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp574ab3-11-key02%20-%20TO%20PUBLISH.png?alt=media)

Content rulers
Use content rulers to align and anchor key content, such as headlines and carousels.
- First content ruler: Emphasizes major blocks like hero images, headlines, or primary components

- Secondary rulers: Determine where supplementary text or actions begin

![1 mobile and 1 desktop UI showing content rulers.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp575wo3-12-key02%20-%20TO%20PUBLISH.png?alt=media)

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5778zb-GM3%20-Layout%20-%20Grids%20%20-%20Spacing%20-13%20-%20Ruler%20Hero%20-%20IA%20-%20v02.mp4?alt=media

Ruler options
Margin rulers come with some wiggle room to determine how tight or loose a product’s content feels on-screen. The standard ruler can be adjusted to the left or right.
Choosing a narrower or wider margin can create or remove negative space, or create expressive moments in a content-forward product.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp578joa-GM3%20-Layout%20-%20Grids%20%20-%20Spacing%20-14%20-%20Ruler%20Options%20-%20IA%20-%20v02.mp4?alt=media

Rulers can also be used to create more immersive experiences. For example, a photo grid can take the full width of the screen, while components like search use wider margins.

![Mobile UI for a photo app showing a full-width image grid and a search bar with ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp579mwo-15.png?alt=media)

## Spacing

- Spacing helps group content, direct attention, and shape the personality of a product

- A denser layout can feel more serious and focused, while a more spacious layout can feel calm and open

- Material’s spacing system can adapt to breakpoints and density settings. More on the spacing system

![2 screens: 1 mobile with tight spacing, 1 desktop with wider spacing.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp51ef8p-01.png?alt=media)

Spacing to group content

Grouping connects related elements that share context, such as an image and its caption. Use spacing to visually tie elements together and establish boundaries between unrelated items.

![Photo of dumplings with a caption reading “restaurants in the area”.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp51khdt-02.png?alt=media)

Explicit grouping uses visual boundaries like outlines, dividers, and shadows to group related elements in an enclosed area. 
It can also indicate that an item is interactive, such as:
- List items between dividers

- A card displaying an image and its caption

![A contact grouped in an outlined card with a photo and caption.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5334mv-03.png?alt=media)

Implicit grouping uses close proximity and open space (rather than lines and shadows) to group related items. 
For example, the items in a carousel are placed close together, with space around the composition to separate them from other content.

![Carousel of food-related photos.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5346br-04.png?alt=media)

Spacing to direct attention

Use rhythm, similarity, and other grouping principles to distinguish and highlight important elements.

Rhythm
Consistent spacing between related elements or groups makes them easier to navigate with the eye.

![4 art courses in a row of cards with consistent horizontal spacing and different](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp53c1l8-05.png?alt=media)

Similarity
Similar elements should have the same spacing and sizing in a layout to show they’re related.
Leading elements like thumbnails, avatars, or icons should always be aligned.

![3 shopping basket list items with the same thumbnail sizes and text styles.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp53g651-06.png?alt=media)

Proximity
Place components near each other to create cohesive groups. This helps people understand the relationships between information and actions.
For example, buttons should be close to the content they’re affecting.

![Email message with Reply and Reply all buttons positioned close together.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp71sefu-07.png?alt=media)

Continuity
Place related elements in a container, row, or column to establish a clear group or relationship.

![Clothing product page with a horizontal row of size chips, with 6 selected.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp53i2w6-08.png?alt=media)

Spacing as expression

Give the most important content, tasks, or actions visual prominence with generous spacing and the brightest surfaces.

Focal points
Consistent placement of key actions and information helps build recognizable focal points across a product.

![2 mobile screens showing carousels with identical layouts and title placement.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp53roq5-09.png?alt=media)

Negative space
Allow negative space to give form and meaning to elements on screen. Framing important actions or content with generous spacing creates emphasis.

![A mobile screen shows  generous negative space around carousel images.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp53ttu6-10.png?alt=media)

## Density

- Information density is the consideration of the amount of information visible on the screen

- The default target size should be at least 48x48 CSS pixels

- People can change density as long as the density controls are accessible

- Apply density thoughtfully; not every layout needs it

- Layout and component scaling (component adaptation or component density) can allow people to scan, view, or compare more information at once

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5c4fqq-m6fec25z-GM3-Components-Density-2-v03.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5c5sj5-m6fedlg1-GM3-Components-Density-1-v02.mp4?alt=media

Information density
- Information density can be achieved through layout and design decisions without using component scaling

- Some people may not benefit from increased density

Component scaling
- Components can adapt and change dimensions to help people scan, view, or compare different amounts of information

- Don't apply component scaling by default if it would result in a target below 48x48 CSS pixels

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5but2k-m6feg3jn-GM3-Components-Density-3-v02.mp4?alt=media

Information density

Information density refers to the amount of content (such as text, images, or videos) in a given space.
A layout’s spacing dimensions, including margins, spacers, and padding, can change to increase or decrease its information density. High density layouts are useful when people need to scan, view, or compare a lot of information, such as in a data table. Increasing the layout density of lists, tables, and long forms makes more content available on-screen.
Consider density settings in the context of a device. Although a person may prefer a denser layout for desktop, they may not for mobile. Density shouldn’t automatically change across breakpoints or orientation unless a person changes it.

![2 layouts: 1 with low density and 1 with high density.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5bjd4j-03.png?alt=media)

![News website on desktop displaying a high information density. ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5bh69d-04.png?alt=media)

![News website on desktop displaying a low information density.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5bi6cs-05.png?alt=media)

Component scaling

The component density scale controls the internal spacing of individual components.
The density scale is numbered, starting at 0 for a component’s default density. The scale moves to negative numbers (-1, -2, -3) as space decreases, creating higher density.
Higher density is typically applied by decreasing the top and bottom padding or overall height by 4dp.

![3 buttons with densities  of 0, -1, -2.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5b9chq-07.png?alt=media)

Center the grouped element within the component container.
Text size shouldn’t change as the container size scales.

![Text field showing 20dp between label and input](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5b68d4-08.png?alt=media)

![Parent container showing label above input.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5b7f5f-09.png?alt=media)

![Dropdown menu with high density items and selectable space height of 38dp.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5b2pqp-10-dont.png?alt=media)

![Single-line snackbar with high density.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp5b47ji-11-dont.png?alt=media)

Avoid applying component scaling by default

People should be able to opt in to dense layouts and components.
To ensure density settings can be easily reverted, settings interactions must use default target sizes (48x48 CSS pixels).  
Don't scale layouts below 48x48dp by default.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fm7fb8wiw-GM3_Expressive_Density_12a_IA_v03.mp4?alt=media

Targets

Dense components can be less accessible because interactive elements are smaller, so use caution when increasing information density.

![Selectable target of only 40dp.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp58kiob-13-caution.png?alt=media)

Use caution when applying density to interaction targets. Accessible targets should retain a minimum of 48x48dp, even if the visual element, such as an icon, is smaller.

![Settings button icon is 24x24dp, but has interaction target of 48x48dp.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp58gdij-14.png?alt=media)

![Button with height of 36dp and interaction target of 48dp.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp58i79t-15.png?alt=media)

Pixel density

Pixel density is the number of pixels per inch. High-density screens have more pixels per inch than low-density ones. Elements with the same pixel dimensions appear larger on low-density screens and smaller on high-density screens.
To calculate pixel density:
Pixel density = Screen width (or height) in pixels / Screen width (or height) in inches

![Magnified UI element  showing a high number of pixels in the focus area.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp586kzq-16.png?alt=media)

![Magnified UI element  showing a low number of pixels in the focus area.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp587qzn-17.png?alt=media)

Density-independent pixels
Density-independent pixels, written as dp, are flexible units that scale to have uniform dimensions on any screen. They provide a flexible way to accommodate a design across devices. The Material design system uses density-independent pixels to display elements consistently on screens with different densities.
A dp is equal to one physical pixel on a screen with a density of 160.
To calculate dp: 
dp = (width in pixels * 160) / screen density

![Screen with grid representing a low number of pixels.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp57upl7-18.png?alt=media)

![Screen with grid representing a high number of pixels.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp57w9fy-19.png?alt=media)

Screen physical width
Screen density
Screen width in pixels
Screen width in dps

1.5 in
120
180 px
240dp

1.5 in
160
240 px

1.5 in
240
360 px
