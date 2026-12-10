# Carousel

> 来源：https://m3.material.io/carousel
> 官方更新时间：2026-11-23T18:47:55.647Z
> 快照：latest

## Overview

- Contain visual items like images or video, along with optional label text

- Six layouts: Multi-browse, uncontained, uncontained multi-aspect ratio, hero, center-aligned hero and full-screen

- Layouts can be start-aligned or center-aligned

- Item visuals have a parallax effect when scrolled

- Items change size as they move through the carousel

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwuthdnj-GM3-Components-Carousel-Overview-1-v01.mp4?alt=media

Availability & resources

Updates

November 2025
New carousel layout:
- Uncontained multi-aspect ratio

2023 
Additional layouts and configurations:
- Uncontained

- Full-screen

- Centered carousels

- Hero carousel layout

- Multi-browse layout

![Items of different widths in an uncontained multi-aspect ratio layout.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmljue787-02.png?alt=media)

Differences from M2

This component is new in Material 3.
- Shape: Dynamic carousel items change shape when scrolled
- Motion: Carousel items move at a different speed than their content, creating a parallax effect
- Interaction: When scrolled, carousel items snap into place to maintain the same layout. Hero carousels swipe through one item at a time. Multi-browse carousels scroll through many items at once.

![Carousel in a contained layout with a large item and a small item.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwur4ddz-3.png?alt=media)

Research

The Material Research Team conducted two studies (quantitative and qualitative) with over 200 participants to understand their perspectives of five different carousel designs. The studies measured their understanding of how to interact with each carousel, their expectations of the number of items in each design, and how they expected carousels to be used.
Summary of findings:
- Participants thought carousels were a good way to explore many different kinds of content

- A previewed or squished item strongly indicated that there was more content to swipe through

- Participants expected around 10 items in a carousel that scrolled multiple items at once

- While some contexts were considered better for some carousel designs, all designs were considered similarly usable

## Specs

![4 elements of a carousel.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Flyr7cydt-1.png?alt=media)

Tokens & specs

Browse the component elements, attributes, tokens, and their values.

Color
Color values are implemented through design tokens. For design, this means working with color values that correspond with tokens. For implementation, a color value will be a token that references a value. Learn more about design tokens

![2 color roles of a carousel.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Flyr7dtgs-2.png?alt=media)

States
States are visual representations used to communicate the status of a component or interactive element. Learn more about interaction states

![5 states of a carousel in light and dark schemes.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fm8tafq6c-3.png?alt=media)

Carousel item dynamic widths

All kinds of carousel items dynamically adapt to the width of the container.
Large items have a customizable maximum width that's used to optimally fit carousel items into the available space.
Small carousel items have a minimum width of 40dp and a maximum width of 56dp.
Items change size as they move through the carousel layout.

![Measurements for a small carousel item.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmi9mff4k-04-3P.png?alt=media)

Multi-browse
The multi-browse layout shows at least one large, medium, and small carousel item.

![4 elements of a multi-browse carousel layout.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Flyr7hu8z-5.png?alt=media)

Measurements

![Measurements of a multi-browse carousel layout.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmi9meptr-06-3P.png?alt=media)

AttributeValue
AlignmentVertically centered
Leading/trailing padding16dp
Top/bottom padding
8dp
Padding between elements
8dp
Large item widthDynamic, or user-set
Medium item widthDynamic
Small item width40–56dp, dynamic
Item corner radius28dp

Uncontained
The uncontained layout shows items that scroll to the edge of the container.

![4 elements of an uncontained carousel layout.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Flyr7jh4c-7.png?alt=media)

Measurements

![Measurements of an uncontained carousel layout.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmi9mdco2-08-3P.png?alt=media)

AttributeValue
AlignmentVertically centered
Leading padding16dp
Top/bottom padding
8dp
Padding between elements
8dp
Item corner radius28dp

Uncontained mutli-aspect ratio
The uncontained multi-aspect ratio layout shows carousel items of various widths.

![4 elements of an uncontained carousel layout](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmi9lyvnk-09-3P.png?alt=media)

Measurements

![](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmi9m4p2v-10-3P.png?alt=media)

AttributeValue
AlignmentVertically centered
Leading padding16dp
Top/bottom padding
8dp
Padding between elements
8dp
Item corner radius28dp

Hero
The hero layout shows at least one large item and one small item.

![3 elements of a hero carousel layout.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Flyr7l425-9.png?alt=media)

Measurements

![Measurements of a hero carousel layout.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmi9macpj-12-3P.png?alt=media)

AttributeValue
AlignmentVertically centered
Leading/Trailing padding16dp
Top/bottom padding8dp
Padding between elements8dp
Large item widthDynamic
Small item width40-56dp, dynamic
Item corner radius28dp

Center-aligned hero
The center-aligned hero layout shows at least one large item and two small items.

![3 elements of a center-aligned hero carousel layout.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Flyr7mksj-11.png?alt=media)

Measurements

![Measurements of a center-aligned hero carousel layout.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmi9mb8nd-14-3P.png?alt=media)

AttributeValue

AlignmentVertically centered
Leading/Trailing padding16dp
Top/bottom padding8dp
Padding between elements8dp
Large item widthDynamic
Small item width40-56dp, dynamic
Item corner radius28dp

Full-screen
The full-screen layout shows one edge-to-edge large item.

![2 elements of a full-screen carousel layout.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Flyr7o850-13.png?alt=media)

Measurements

![Measurements of a full-screen carousel layout.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmi9mbqt5-16-3P.png?alt=media)

AttributeValue
AlignmentCentered
Leading/Trailing padding0dp
Top/bottom padding
0dp
Padding between elements
16dp

## Guidelines

![Carousel items adapting dynamically to device size by shrinking and reducing in ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwusb1kq-1.png?alt=media)

Usage

Carousels display a scrollable list of items. Carousel items emphasize visuals, but can also contain brief text that adapts to the item size.
There are four carousel layouts:
- Multi-browse

- Uncontained

- Hero

- Full-screen

All of these layouts can be centered, though center-aligned hero is the most common centered carousel.
Carousels can scroll in two ways:
- Default: Standard scrolling. Recommended for uncontained layouts.

- Snap-scrolling: Scrolled items snap to the carousel's layout. Recommended for multi-browse, hero, and full-screen layouts

![Contained carousel with a large, medium, and small item. Text is hidden on the s](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwusbuoo-2.png?alt=media)

Choose the best carousel layout for your product. Some layouts are more visual-focused, while others are more customizable.

Layout
Best used for

Multi-browseBrowsing many visual items at once (like photos), dynamic designs
UncontainedHighly-customized or text-heavy carousels, stacked imaged and text, traditional carousel behavior
HeroSpotlighting very large visual items (like a movie or featured app)
Center-aligned hero
Centered, large visual items
Full-screen
Vertically-scrolling video or image feeds, immersive experiences

Carousel items must be fully visible on-screen (except for the uncontained layout). When scrolled, items automatically change size and snap into place to maintain the same layout.

![Multi-browse carousel with all images and text easily legible.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwuscosc-3-do.png?alt=media)

![Multi-browse carousel with a very thin small item, making the image unrecognizab](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwusd3wu-3-don't.png?alt=media)

Accessibility requirements on scrolling pages
On vertically-scrolling pages, carousels require an accessible way to view all the items without horizontally scrolling. (This requirement doesn't apply to full-screen carousels.)
Material recommends adding a Show all button below the carousel, which opens a dedicated vertically-scrolling page of all carousel items.
If the carousel has a header, you can use an arrow icon button instead. 
View the accessibility tab for more details and alternate solutions.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwutlc75-GM3-Components-Carousel-Guidelines-1-v01.mp4?alt=media

Multi-browse
The multi-browse layout is best for browsing many items at once, like photos or event feeds. Snap-scrolling is recommended to ensure items are recognizable and consistently sized.
On larger screens, more large and medium items are visible in this layout.
Avoid using this layout if the carousel items need lots of text or have complicated imagery.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwutm3x8-GM3-Components-Carousel-Guidelines-2-v01.mp4?alt=media

At compact breakpoints, only show up to three carousel items if they have text.
If you need to show more than three items, make sure the images and content are easy to understand and recognize.

![Carousel on a phone. 2 large, 1 medium, and 1 small item are fully visible but t](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwusga4v-6.png?alt=media)

Uncontained
The uncontained layout is most similar to a traditional carousel, where items are a single size and flow past the edge of the screen.
Both default scrolling and snap-scrolling work well with this layout.
Since items don't change size, this layout can be customized to show more text or other UI above or below each item without the text being masked or cropped.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwutpwf6-GM3-Components-Carousel-Guidelines-3-v01.mp4?alt=media

Uncontained multi-aspect ratio
The uncontained multi-aspect ratio carousel has the same layout as the uncontained carousel but contains items of various sizes.
Item widths can range anywhere between 9:16 for min width size to 16:9 for max width.
Only use this carousel layout if the items have various widths.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmgtvndn1-GM3_Expressive_Carousel_Guidelines%2008_IA_v02.mp4?alt=media

Hero
The hero layout is best for spotlighting content that needs more attention, like movie, shows, or other media thumbnails. It highlights one large image to focus on, while providing a sneak peek of what’s next. 
On larger screens, more large items are visible.
Use snap-scrolling so users can easily cycle through items one at a time.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwutqti0-GM3-Components-Carousel-Guidelines-4-v01.mp4?alt=media

Center-aligned hero
When the hero layout is center-aligned, it adds an additional previewed item on the leading edge, making the large carousel item centered.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwuts7ja-GM3-Components-Carousel-Guidelines-5-v01.mp4?alt=media

Full-screen
The full-screen layout is best used for immersive experiences like video articles, featured headlines, or items that are visually rich. It can contain text and other UI elements on top of the image.
This layout works best with content that is taller than it is wide, and scrolls vertically. It only works in portrait orientation in compact and medium breakpoints. Don't use this layout in landscape orientation.
Use snap-scrolling for full-screen layouts. Don't use default scrolling.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwutt19y-GM3-Components-Carousel-Guidelines-6-v01.mp4?alt=media

Anatomy

![4 elements of a carousel.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwushw0z-11.png?alt=media)

Container
The carousel container holds all carousel items. The number of carousel items visible in the container can change based on the carousel layout and breakpoint.

![An empty rectangle representing a carousel container.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwusikhn-12.png?alt=media)

Carousel items
Carousel items hold content. A carousel item has no fixed width; it changes width depending on the breakpoint or its position in the carousel's layout. There are three dynamic widths an item can be: large, medium, and small.

![3 sizes of carousel items.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwusj1ii-13.png?alt=media)

Large items have a max width that can be adjusted. This changes how all other large, medium, and small carousel items fit on screen. Large items must remain big enough to be easy to understand and recognize.
Medium items adjust width dynamically to the carousel size and available space. 
Small items have a width range of 40–56dp.

![2 sizes of carousel items for hero layouts.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwusjjti-14.png?alt=media)

When the large item's max width is narrow enough, more items can be shown on screen at once. At compact breakpoints, this is only recommended for carousels with simple imagery.

![3 sizes of carousel items for multi-browse layouts. 2 large items are visible.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwuslefr-15.png?alt=media)

Item text (optional)
Carousel items are primarily visual. Item text is optional and should be brief. 
If your carousel items require a lot of text, consider using the uncontained layout, which can show more information, or use a series of cards instead.

![Contained carousel items with 5 lines of content: a title, a description, and a ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwusmns4-16.png?alt=media)

Content within a carousel item can adapt dynamically based on the container and breakpoint. 
Text should always be understandable at each size. Consider adapting the text to use brief labels on smaller carousel items.

![A carousel item at 3 different sizes to show  how text changes at each size.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwusqbrm-17.png?alt=media)

Adaptive design

As the carousel container size increases, so do the number of carousel items visible at a time.
At compact breakpoints, carousels can comfortably show up to three carousel items at once.
At larger breakpoints, more carousel items are added and scale in size.
Full-screen carousels only ever show one item at once.

![8 carousel items visible at once on a tablet in landscape orientation.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwuso0q8-18.png?alt=media)

Behavior

Scrolling
Carousel items have a parallax effect when they're scrolled.
The default scrolling behavior doesn't snap items to a layout grid. They can stop anywhere in the container. Only use this for the uncontained layout.
The snap-scrolling behavior aligns carousel items to the layout grid after they're scrolled. Items snap to the grid when released. Use this for multi-browse, hero, and full-screen layouts.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwutupr4-GM3-Components-Carousel-Guidelines-7-v01.mp4?alt=media

In full-screen layouts, make sure the carousel items snap to the edges of the carousel container. Avoid letting them scroll freely or stop halfway.
Full-screen layouts must use snap-scrolling.

![Full-screen carousel with items stopping halfway off screen once scrolled.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwuspl2g-20-don't.png?alt=media)

## Accessibility

Use cases

Users should be able to do the following with assistive technology:
- Navigate to the carousel container
- Navigate between different carousel items
- Activate a carousel item
- Skip over the carousel items

Requirements on scrolling pages

On vertically-scrolling pages, carousels require an accessible way to view all the items without horizontally scrolling. (This requirement doesn't apply to full-screen carousels.)
Material recommends adding a Show all button below the carousel, which opens a dedicated vertically-scrolling page of all carousel items.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwutxg2r-GM3-Components-Carousel-Accesibility-1-v01.mp4?alt=media

![Measurements of a "show all" button added below a carousel.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwut0q8v-2.png?alt=media)

If the carousel has a header, you can use an arrow icon button instead. Place the arrow icon directly next to the header or in the same row.
Make sure the header is also displayed on the page of all carousel items.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwutykt0-GM3-Components-Carousel-Accesibility-2-v01.mp4?alt=media

![Measurements of an arrow icon button added next to a carousel header.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwut172a-4.png?alt=media)

Avoid customizing the accessibility solution when possible. However, if your product needs an alternative solution, consider adding a Show all button in nearby navigation, or add alternative control buttons close to the carousel.
Avoid adding UI elements, like arrows or other icons, within or beside the carousel.

![Arrow icons on the left and right of the carousel, reducing container width.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwykx1vc-5a-don't.png?alt=media)

![Arrow icons floating on top of the carousel edge, concealing items.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwykxhsn-5b-don't.png?alt=media)

Interaction & style

Touch
Tapping on a carousel item changes the shape slightly, and creates a touch ripple for interaction feedback.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwuu2jae-GM3-Components-Carousel-Accesibility-3-v01.mp4?alt=media

Cursor
The hover state provides a visual cue that the carousel item is interactive.
When the carousel item is clicked (in both active and inactive states), a ripple appears for interaction feedback.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwuu32xk-GM3-Components-Carousel-Accesibility-4-v02.mp4?alt=media

Initial focus
When navigating to a carousel using assistive technology, use Tab to place initial focus on the first carousel item. Then, use Tab or the arrow keys to navigate the carousel items.
Use the up and down arrow keys to leave the carousel and focus on the next element on the page, like the Show all button.

![Diagram of how to navigate a carousel using assistive technology.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwut9phs-8.png?alt=media)

![Diagram of how not to navigate a carousel using assistive technology.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwuta5uo-9.png?alt=media)

Keyboard navigation

KeysActions
Tab or ArrowsMoves to the previous or next carousel item

Space or EnterActivates the focused carousel item

Labeling elements

The carousel container has the container role.

![Accessibility labels of a carousel.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwutav24-10.png?alt=media)

Each carousel may have a different number of items, so the label reads out the total amount of items and the current item in focus.

![Accessibility labels of a carousel item.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwutbdy7-11.png?alt=media)

Reduced motion

When reduced motion settings are turned on, the parallax effect should be removed and carousel items should no longer expand as they come into view. All items are the same size.
Make sure carousels with reduced motion reach the edges of the window to avoid clipping visuals.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwuu4mjv-GM3-Components-Carousel-Accesibility-5-v01.mp4?alt=media

For hero carousels with reduced motion, the small carousel item is only partially shown on screen.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwuu5ddb-GM3-Components-Carousel-Accesibility-6-v01.mp4?alt=media
