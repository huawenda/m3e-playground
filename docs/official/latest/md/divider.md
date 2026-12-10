# Divider

> 来源：https://m3.material.io/divider
> 官方更新时间：2026-12-03T16:26:22.241Z
> 快照：latest

## Overview

- Make dividers visible but not bold
- Only use dividers if items can’t be grouped with open space
- Use dividers to group things, not separate individual items

![A mobile app with a list of 5 podcasts, each separated by a divider.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7p9wy0-01.png?alt=media)

Availability & resources

Differences from M2

- Color: New color mappings and compatibility with dynamic color

- Configurations: Ability to have vertical dividers

![Inbox with 3 emails, separated by GM3 dividers.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7pas95-02.png?alt=media)

## Specs

![Diagram of divider set on horizontal line.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx7qwdr0-01-3P.png?alt=media)

Tokens & specs
Browse the component elements, attributes, tokens, and their values.

Color

Color values are implemented through design tokens. For design, this means working with color values that correspond with tokens. For implementation, a color value will be a token that references a value. Learn more about design tokens

![2 dividers, in light and dark themes.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx7qyij4-02-3P.png?alt=media)

Measurements

![Measurement diagram of a divider with 1dp thickness and flexible width.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx7qzuym-03-3P.png?alt=media)

Attribute
Value

Divider full width
100%

Divider inset leading margin
16dp

Divider inset trailing margin
0dp

Divider middle-inset leading margin
16dp

Divider middle-inset trailing margin
16dp

Space between divider & supporting text
4dp

Divider top margin
8dp

Divider bottom margin
8dp

## Guidelines

![Inbox app using full-width dividers to separate messages.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7ptvb0-01.png?alt=media)

Usage

Dividers are one way to visually group components and create hierarchy. They can also be used to imply nested parent and child relationships.

The divider can be used in two ways: 
- Full width

- Inset

![Inbox app using full-width dividers to separate messages.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7pv37i-02.png?alt=media)

![Music app using inset dividers to separate songs in a playlist.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7pvhkr-03.png?alt=media)

Anatomy

A divider is a simple line.

![Illustration of a divider.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7pw244-04.png?alt=media)

Full-width dividers

Use full-width dividers to separate larger sections of unrelated content. They can be used directly on a surface or inside other components like cards or lists.

Full-width dividers can also separate interactive areas from non-interactive areas. 

They are used to group visual elements together, and indicate when elements are related to each other from an interaction perspective.

![Inbox messages visually separated by full-width dividers for improved readabilit](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7pxccs-05.png?alt=media)

![Non-interactive information on a card and a clickable read more link separated b](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7q07er-06-do.png?alt=media)

![Full-width dividers used after every piece of content on a page.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7q0n5j-07-caution.png?alt=media)

Inset dividers

Use inset dividers to separate related content within a section.

Inset dividers are equally indented from both sides of the screen by default.

![2 different content sections separated by an inset divider.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7q2acx-08.png?alt=media)

![3 types of related content separated by inset dividers on a mobile screen.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7q3lmy-09.png?alt=media)

![Inset divider separating body text and selection chips.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7q3vvz-10.png?alt=media)

Using dividers both ways on the same screen
If dividers are used both ways in a UI, they must reinforce the hierarchy of information within different sections.
- To separate a different kind of content, use a full-width divider

- To separate nested content items, use inset dividers

![Dividers used to show content hierarchy: full-width for sections, inset for rela](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7q501h-11-do.png?alt=media)

List items with repetitive formats may not require an inset divider. Using only the margin between items is acceptable.

![List with repetitive item formats. Visual separation achieved through margins on](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7q7i2m-12-do.png?alt=media)

Vertical divider

A vertical divider can be used to arrange content on a larger screen, such as separating paragraph text from video or imagery media.

![Image and text side-by-side, separated by a vertical divider on a large screen.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7q98ha-13.png?alt=media)

## Accessibility

Dividers are decorative elements, which have no contrast minimums.

![Divider separating messages in an inbox that are already separated with type sty](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx7qcal0-01.png?alt=media)
