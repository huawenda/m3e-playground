# Tabs

> 来源：https://m3.material.io/tabs
> 官方更新时间：2026-12-02T21:36:23.109Z
> 快照：latest

## Overview

- Use tabs to group content into helpful categories

- Two variants: primary and secondary

- Tabs can horizontally scroll, so a UI can have as many tabs as needed

- Place tabs next to each other as peers

![A bar of primary tabs with destinations labeled Flights, Trips, and Explore. And](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlamg4dj-01.png?alt=media)

Availability & resources

Differences from M2

- Color: New color mappings and compatibility with dynamic color

- Layout: Icons and labels are now vertically centered within the container

![Bar of primary tabs with destinations labeled Flights, Trips, and Explore](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmpcofhv1-02.png?alt=media)

## Specs

Tokens & specs
Select a component variant below to see its elements, attributes, tokens, and their values.

Primary tabs

![6 elements of primary tabs.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx6ksuv9-01-3P.png?alt=media)

Primary tabs color
Color values are implemented through design tokens. For design, this means working with color values that correspond with tokens. For implementation, a color value will be a token that references a value. Learn more about design tokens

![7 color roles applied to primary tabs.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx6ktwei-02-3P.png?alt=media)

Primary tabs states

![Diagram of all primary tab states in both light and dark mode.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx6kx7e9-03-3P.png?alt=media)

Secondary tabs

![5 elements of secondary tabs.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx6ky1lo-04-3P.png?alt=media)

Secondary tabs color
Color values are implemented through design tokens. For design, this means working with color values that correspond with tokens. For implementation, a color value will be a token that references a value. Learn more about design tokens

![5 color roles applied to secondary tabs in light and dark themes.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx6kyvzs-05-3P.png?alt=media)

Secondary tabs states

![Diagram of all secondary tab states in both light and dark mode.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx6kzdp8-06-3P.png?alt=media)

Measurements

![Diagram of measurements for 4 and 2 tabs per container, including icon and label](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx6l0ty3-07-3P.png?alt=media)

![Diagram of Primary tab active indicator measurements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx6l1y6o-08-3P.png?alt=media)

Attribute
Value

Container height (label text only)
47dp

Container height (icon and label text)
63dp

Icon size
24dp

Divider height
1dp

Primary active indicator height

3dp

Secondary active indicator height
2dp

Active indicator shape
3, 3, 0, 0

Active indicator minimum length
24dp

Padding between inline icon and text
8dp

Padding between inline text and badge
4dp

Overlap of badge on stacked icon
6dp

## Guidelines

Usage

Tabs organize groups of related content that are at the same level of hierarchy.

![Mobile screen with 3 tabs: video, photos and audio. Each tab has an an icon and ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlamvmq3-01.png?alt=media)

There are two variants of tabs:
- Primary tabs

- Secondary tabs

Primary tabs are placed at the top of the content pane under app bars. They display the main content destinations.

Secondary tabs are used within a content area to further separate related content and establish hierarchy.

![3 primary tabs above 3 secondary tabs.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlamxbti-02.png?alt=media)

Related content

Use tabs to group related content, not sequential content.

![Scrolling up and down through content, then swiping left through tabs.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlamyk1x-03_do.png?alt=media)

![Mobile screen with scrollable tabs of sequential content: Chapter 1, Chapter 2, ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlamztcr-04_don't.png?alt=media)

Anatomy

![6 components of tabs.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlan0qct-05.png?alt=media)

Container
The container holds multiple tabs. Its contents can be fixed or scrollable.
It should always extend the full width of the window, with each tab equal in size.
The container is defined by a divider on the bottom edge to separate it from the content below. Content may scroll under the container.

![Mobile screen with fixed tabs with a dotted border to illustrate the container a](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlan29sj-06.png?alt=media)

Icon (optional)
Icons communicate the kind of content within a tab. Icons should be simple and recognizable.

![Media screen with primary tabs with icons and labels.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlan4cgy-07.png?alt=media)

Icons alone aren’t as effective as text labels at communicating complex content.
Use caution when representing tab content with icons alone, as an icon’s meaning may not be clear.

![Mobile screen with tabs represented by icons for “wishlist” and “location”.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlanptij-08_do.png?alt=media)

![Mobile screen with 1 tab labeled “Wishlist” and a second tab labeled “Orders” wi](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlan6pjz-09_don't.png?alt=media)

Label
Text labels should clearly and succinctly describe the content within the tab.
Tab labels appear in a single row. Labels can use a second line if needed, with truncated text. Alternatively, scrollable tabs can allow room for longer titles.

![A mobile app with the header “Fungi types” and primary tabs listing types of fun](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlans72y-10.png?alt=media)

When using scrollable tabs, the first visible tab should be offset by 52dp from the left side of the device for both web and mobile. The width of each tab is defined by the length of its text label.
Avoid using inconsistent padding on each tab.

![Screen with scrollable tabs offset from the leading edge by 52dp.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlanton0-11_do.png?alt=media)

![Screen with scrollable tabs, with labels truncated with ellipsis.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlanu9st-12_don't.png?alt=media)

Badge (optional) 
Badges can be used on primary or secondary tabs to show notifications or updates related to a specific tab. Limit badge content to four characters, including a "+".
Once the user views the relevant content in the tab, the badge value should update or the badge should disappear entirely.
Small and large badges can both be used with tabs. Read the badge guidance for more details.

![Media app with 3 tabs labeled “Video”, “Photos”, and “Audio”. “Photos” is badged](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlanw05n-13.png?alt=media)

Active indicator
To differentiate an active tab from an inactive tab, apply an underline and color change to the active tab’s text and icon.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlanxmxd-GM3%20-%20Tabs%20-%20Guidelines%2014%20-%20DG%20-%20v01.mp4?alt=media

Choosing the tab variant

Primary tabs should be used when just one set of tabs is needed.

Secondary tabs are necessary when a screen requires more than one level of tabs. These tabs use a simpler style of indicator, but their function is identical to primary tabs.

![Mobile screen with primary tabs near the top of the screen.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlao01uj-15.png?alt=media)

Placement

Tabs are displayed in a single row, with each tab connected to the content it represents. As a set, all tabs are unified by a shared topic.

Secondary tabs should always be placed below primary tabs.

![Mobile screen with secondary tabs below the primary tabs.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlao1t0g-16.png?alt=media)

Adaptive design

Compact
For fixed tabs, the maximum width for each tab should be determined by the width of the widest tab. The group of tabs should use a fluid margin and align to the center or leading edge of the body region.
Avoid using more than four tabs at once. At five or more tabs, the container becomes cramped.

![4 fixed tabs spaced to match one another.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlao4fqu-17.png?alt=media)

Behavior

States
By default, tabs inherit enabled states with one active state.
The inactive and active states of a tab can inherit a hover, focus, and pressed state.

![4 states of an active tab.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmx6lmh7p-18.png?alt=media)

Fixed tabs
Fixed tabs display all tabs in a set simultaneously. They are best for switching between related content quickly, such as between transportation methods in a map. To navigate between fixed tabs, tap an individual tab, or swipe left or right in the content area.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlao7yb9-GM3%20-%20Tabs%20-%20Guidelines%2019%20-%20DG%20-%20v01.mp4?alt=media

Tap a tab
Tapping a tab selects it.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlao9y9w-GM3%20-%20Tabs%20-%20Guidelines%2020%20-%20DG%20-%20v01.mp4?alt=media

Swipe within the content area
To navigate between tabs, users can swipe left or right within the content area.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlaob2bc-GM3%20-%20Tabs%20-%20Guidelines%2021%20-%20DG%20-%20v01.mp4?alt=media

Use caution when placing other swipeable content (such as interactive maps or list items) in the content area.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlaoeoc5-GM3%20-%20Tabs%20-%20Guidelines%2022%20-%20DG%20-%20v01.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlaosxdw-GM3%20-%20Tabs%20-%20Guidelines%2023%20-%20DG%20-%20v01.mp4?alt=media

Scrollable tabs
When a set of tabs can't fit on screen, use scrollable tabs. Scrollable tabs can use longer text labels and a larger number of tabs. They are best used for browsing on touch interfaces.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlaomg2j-GM3%20-%20Tab%20-%20Guidelines%2024%20-%20IA%20-%20v01%20(1).mp4?alt=media

Scrolling content
When a screen scrolls up and down through content, tabs can either be fixed to the top of the screen, or scroll off the screen. If they scroll off the screen, they will return when the user scrolls upward.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlaooj30-GM3%20-%20Tabs%20-%20Guidelines%2025%20-%20DG%20-%20v01.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlaoqcl6-GM3%20-%20Tabs%20-%20Guidelines%2026%20-%20DG%20-%20v01.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlaou87b-GM3_Tab_Guidelines_27_IA_v01.mp4?alt=media

## Accessibility

Use cases

People should be able to use assistive tech to:
- Undertake actions or invoke navigation to a new destination

- Select an action or destination from an off-screen tab

- Maintain access to primary actions when the content is in a scrolled state

Interaction & style

Touch
- When a user taps on an icon button, a touch ripple appears, indicating interaction feedback

- The selected indicator becomes active and shifts into position once the touch has been engaged

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlaoxwho-GM3%20-%20Tabs%20-%20Accessibility%2001%20-%20DG%20-%20v01.mp4?alt=media

Scrollable
- When a set of tabs cannot fit on screen, scrollable tabs are used. They are best used for browsing on touch interfaces.

- To navigate between scrollable tabs, users swipe the set left or right. Users can also use arrow/tab to navigate through.

- It's not recommended to loop a tab set where it scrolls infinitely. This can trap users who are navigating linearly with a screen reader.

- To select an individual tab, users tap or press space/enter.

- Horizontal scrolling tabs meet accessibility requirements because they need to increase in width to respond to label text without affecting the layout, and horizontal scrolling is necessary to view those labels.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlap071k-GM3%20-%20Tabs%20-%20Accessibility%2002%20-%20DG%20-%20v01.mp4?alt=media

Cursor
- When hovered, the hover state appears, providing a visual cue that the icon button is interactive. When clicked (in both active and inactive states), a ripple appears and the indicator shifts into position, showing the user feedback.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlap1lwx-GM3%20-%20Tabs%20-%20Accessibility%2003%20-%20DG%20-%20v01.mp4?alt=media

Keyboard & switch 
- When tabbed, a focus indicator appears, providing a visual cue to the user that the destination is now selected

- When the user engages with the selected tab via Space or Enter in active states, the user is taken to a new destination

- Within the tab menu, the user is able to arrow/tab through the menu items, Space or Enter to select an item, or tab to exit the active state

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlap54g2-GM3%20-%20Tabs%20-%20Accessibility%2004%20-%20DG%20-%20v01.mp4?alt=media

Avoid applying density by default
Don't apply density to tabs by default — this lowers their targets below our best practice of 48x48 CSS pixels. Instead, give people a way to choose a higher density, like selecting a denser layout or changing the theme.
To ensure that this density setting can be easily reverted when it's active, keep all the targets to change it at minimum 48x48 CSS pixels each.

Initial focus

On arrow/tab in a tab menu, the active indicator appears on the first interactive element, providing feedback to the user that it is selected. The user is then able to tab to additional interactive elements until all available items are complete within the tab menu.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlap7wxi-GM3%20-%20Tabs%20-%20Accessibility%2005%20-%20DG%20-%20v01.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlap9ese-GM3%20-%20Tabs%20-%20Accessibility%2006%20-%20DG%20-%20v01.mp4?alt=media

Keyboard navigation

Keys
Actions

Arrow
Focus lands on the next available navigation destination

Space or Enter
Activates the focused navigation destination

Arrow
Allows navigation through menu items

Labeling elements

When the visible UI text is ambiguous, or there is no visible UI text, accessibility labels need to be more descriptive. For example, an icon button that visually represents a video camera requires additional information in its accessibility label to clarify the icon’s intent.

![Small device screen  with the tab highlighted and the label and role illustrated](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlapbu4q-07.png?alt=media)
