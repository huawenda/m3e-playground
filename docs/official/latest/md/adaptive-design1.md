# Adaptive design

> 来源：https://m3.material.io/adaptive-design1
> 官方更新时间：2026-01-14T20:19:47.571Z
> 快照：latest

Adaptive design makes products more usable by responding to device, user, and environmental contexts

## Tab 1

What does adaptive mean?

Adaptive design is a collection of techniques that allows an interface to respond or change to contexts like:
- The user: Preferences and user settings

- The device: Watch, phone, foldable, tablet, desktop, or XR devices

- Usage: Screens may dynamically change as the user resizes windows or changes orientation, or when a user switches between devices

Designing adaptive experiences goes beyond customizable properties like color, typography, and shape. Individual components and entire layouts can adapt based on device and user context.

Conditions

A condition is a signal that determines when and how an app should adapt. The Material adaptive system supports platform, window size, and input modality conditions.

![A spatial UI in XR, with a navigation rail orbiter to the left of an email inbox](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmk6f3lg8-01.png?alt=media)

![App window being resized horizontally.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmk6f4cv1-02.png?alt=media)

![Hand cursor hovering over a card.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmk6f4pej-03.png?alt=media)

Layout

The Material adaptive system uses panes and window size classes to organize content and adapt interface layouts.

Panes are the building blocks of layout; a pane is a single destination in the product. For example, in a messaging app, the list of messages is one pane, and a specific conversation thread is another.

As the pane or window resizes—or as someone navigates the product—panes may change size, enter and exit the screen, and reorganize themselves to make the experience more usable or easier to navigate. These patterns are called adaptive strategies. Material has three adaptive strategies that create a cohesive experience across window sizes: show and hide, levitate, and reflow.

![App screen presented on mobile, foldable, and tablet.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmk6f6ii1-04.png?alt=media)

Components

Components can adapt in appearance, placement, and behavior based on factors like:
- Where components are placed in relation to their containers, content, and pane boundaries
- How components use space
- How components enable usage across different device and input types
Most Material components respond using three main strategies: resizing, hiding and showing, and presentation changes.

Resizing
Components should resize in response to their content and their placement in a layout.

For example, buttons may scale along with their parent container, or hug their contents and maintain a left or right alignment.

![A card with a button that spans the full width, and a card with a button that’s ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmk6f7z44-05.png?alt=media)

Hiding & showing
Components should hide and show information, or collapse and expand to selectively reveal content that best suits the space.

For example, list items may reveal descriptions or other additional information as their parent container scales.

![A list on mobile and on tablet. List items show additional text on tablet.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmk6f9q87-06.png?alt=media)

Presentation changes
Presentation changes include the orientation of elements and changes to specific properties, like color, type, and shape. 
Components can also change configurations. For example:
- When a window size increases, a FAB can change sizes, like from medium to large

- Navigation bars can change nav items from vertical to horizontal

![Extended FAB changing to standard FAB when an app window is made smaller.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmk6fannd-07.png?alt=media)

Getting started & resources
Canonical layouts, which address some of the most common layouts across apps, are the recommended starting point for adaptive designs. Learn more about each of the canonical layouts in Material guidance, and look at inspirational examples on the Android Developers site.
