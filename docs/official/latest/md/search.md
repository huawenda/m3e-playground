# Search

> 来源：https://m3.material.io/search
> 官方更新时间：2026-12-10T15:58:42.860Z
> 快照：latest

## Overview

- Use search for navigating a product with queries

- A search bar can include a leading search icon, hinted search text, and optional trailing icons

- Search can display suggested keywords or phrases as a person types

- A search bar displays search suggestions or results in a list

- Use a search app bar to provide an emphasized, global entry-point

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlb0x4f4-GM3%20-%20Search%20Bar%20-%20Overview%2001%20-v2.mp4?alt=media

Availability & resources

M3 Expressive update

Search has a new visual style, motion, and more flexibility for trailing icons. More on M3 Expressive

February 2025 
Naming
- Search bar and search view are now collectively named search

Configurations
- Styles: Search can be contained (recommended) or divided

- Gaps can separate results into groups

Motion
- The search bar grows wider when focused

Supported platforms:
- Jetpack Compose

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlb19j2i-GM3%20-%20Search%20Bar%20-%20Overview%2002%20-v2.mp4?alt=media

Differences from M2 to M3 baseline

- Color: New color mappings and compatibility with dynamic color

- Elevation: Lower elevation and no shadow by default

- Name: Search was formerly known as open search bar

- Variants: Two official variants of search components: search bar and search view

![M2 open search bar.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlb1gn7s-04.png?alt=media)

![M3 search bar.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlb1hcrs-05.png?alt=media)

## Specs

Variants

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm28azl5-GM3%20-%20Search%20Bar%20-%20Specs%2001%20-%203P%20-%20v02.mp4?alt=media

Variant
M3
M3 Expressive

Search
Available
Available

Configurations

Style

Search comes in two styles:
- Contained: Has an expressive look and feel. It uses a filled container to separate a search bar from a list of suggestions or results

- Divided (baseline): Doesn’t have the latest visual style, motion, or flexibility

![An email inbox search bar in a contained style.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17d95o-02-3P.png?alt=media)

![An email inbox search bar in a divided style.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17dfzg-03-3P.png?alt=media)

Layout

Search suggestions and results appear in customizable lists, with two layout options: full-screen and docked. More on search layouts

![Full-screen search results with a search bar in the contained style.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17dsh8-04-3P.png?alt=media)

![Docked search results with a search bar in the contained style.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17e01j-05-3P.png?alt=media)

![Full-screen search results with a search bar in the divided style.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17e8r8-06-3P.png?alt=media)

![Docked search results with a search bar in the divided style.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17efaq-07-3P.png?alt=media)

Category
Configuration
M3
M3 Expressive

Style
Contained
--
Available

Divided
Available
Not recommended. Use contained.

Layout
Docked, full-screen
Available
Available

Tokens & specs
Use the table's menu to select a token set. The search bar set only contains tokens for the unfocused search bar. The search view set contains all other tokens when interacting with search, including all styles and layouts. Learn more about design tokens

Anatomy

Search includes a search bar and a container for suggestions and results. The container is empty by default. Use the list component to add content. In the divided (baseline) style, a divider separates the search bar and results.

![6 elements of search.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17eoxh-08-3P.png?alt=media)

Examples
- With avatar

- With one trailing icon button

- With two trailing icon buttons

- With trailing icon button and avatar

![4 search bars with different trailing elements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17exdj-10-3P.png?alt=media)

Color

Color values are implemented through design tokens. For designers, this means working with color values that correspond with tokens. In implementation, a color value will be a token that references a value.

Full-screen layout

![6 full-screen search color roles in light and dark themes.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17f6n2-12-3P.png?alt=media)

Docked layout

![6 docked search color roles in light and dark themes.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17g3kb-13.png?alt=media)

States

States are visual representations used to communicate the status of a component or an interactive element. In focused search, individual elements maintain their own interaction states. Learn more about interaction states

Search bar

![4 search bar states in light and dark mode.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17mvvh-14-3P.png?alt=media)

Search suggestions & results

Search includes a container for suggestions and results. The container is empty by default. Use the list component to add content.

![4 search result states in light and dark mode.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17n640-15-3P.png?alt=media)

Measurements

Search bar

![Search bar with leading and trailing icon size and padding measurements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17ne69-16.png?alt=media)

![Search bar with trailing avatar size and padding measurements.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17njuh-17.png?alt=media)

In M3 Expressive, the search bar expands when focused. The margins change from 24dp to 12dp.

![Unfocused search bar margins of 24dp.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17o030-18.png?alt=media)

![Focused search bar margins of 12dp.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17o810-19.png?alt=media)

Element
Attribute
Value

Container
Width
Min: 360dp, max: 720dp

Height
56dp

Label alignment
Start-aligned

Leading padding
Unfocused: 24dp, focused: 12dp

Trailing padding
Unfocused: 24dp, focused: 12dp

Leading icon and label padding (from tap target)
4dp

Label and trailing icon padding (from tap target)
4dp

Avatar
Size
30dp

Focused search

Contained style

![Full-screen layout size and padding measurements in contained style.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17on8b-20.png?alt=media)

![Docked layout size and padding measurements in contained style.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17oub1-21.png?alt=media)

Element
Attribute
Value

Full-screen container
Width
Full width

Height
Full height

Docked container
Width
Min: 360dp, max: 720dp

Height
Min: 240dp, max: 2/3 of screen height

Search bar container
Height
56dp

Label alignment
Start-aligned

Leading padding
16dp

Trailing padding
16dp

Leading icon and label padding (from tap target)
4dp

Leading icon and label padding (from tap target)
4dp

Divided style

![Full-screen layout size and padding measurements in divided style.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17p24v-22-3P.png?alt=media)

![Docked layout size and padding measurements in divided style.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmm17p7ru-23-3P.png?alt=media)

## Guidelines

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfkefwf-GM3%20-%20Search%20Bar%20-%20Guidelines%2001%20-%20v02.mp4?alt=media

Usage

Search helps people find information quickly.

Use search for products with many items to manage, such as files or messages.

![Mobile UI shows a search bar at the top of a message inbox.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfkhcoi-02.png?alt=media)

Different ways to search

The search entry point is dependent on a product’s needs, and should be easy to find:
- Search bar: Use to search contents in a specific view, like Search your messages

- Search app bar: Use this app bar variant when search is the primary, global function

- Search icon button: Use when search is a secondary action or not the main focus

![A mobile app with a search bar below the page title.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfkodgz-03.png?alt=media)

![A mobile app with a search app bar.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfkpcee-04.png?alt=media)

![A mobile app with a magnifying glass icon on the leading side of the app bar.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfkq5y2-05.png?alt=media)

Focused search
When a search entry point is selected, it opens focused search.  
- Search suggestions can appear before text is entered

- Search results can show as someone is typing or after a search is executed

- Individual elements maintain their own interaction states when search is focused

More on search states

![Focused search with a list of suggestions on a mobile screen.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfkz1fo-06.png?alt=media)

If search is the primary action, focused search can be a standalone destination reached from a navigation bar.

![Focused search on a mobile screen with a list of suggested contacts.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfkth1m-07.png?alt=media)

Search suggestions & results
Search suggestions and results both appear in a list component by default.

To help people find information quickly, consider adding variety and context, such as:
- Leading icons related to suggestions

- Category labels, like Recent, Contacts, or Suggestions

- Avatars or other high-priority items

- Filter chips to narrow down results

![Search with suggestions organized in a column, ending with a row of 5 contact av](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlflqra9-09.png?alt=media)

Gaps
Use gaps to separate a list of suggestions or results into groups.

More on using gaps in lists

![A gap separates the location and calendar list items from people and pets avatar](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfm1yld-10.png?alt=media)

Placement

A search bar is typically placed at the top of a screen to remain prominent and accessible. Its location depends on whether search is the primary focus of a product or a secondary action.

![Mobile UI with a search bar directly below a Settings headline.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfmbc2s-21.png?alt=media)

![Mobile UI with a search bar centered at the top of the screen, above a row of Fa](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfmc255-22.png?alt=media)

![A photos app with a search icon.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfmcmiv-23.png?alt=media)

Focused search layouts
When focused, search suggestions and results appear in a list below the search bar.  

There are two layout options:
- Docked opens a list below the search bar, with a scrim covering main content

- Full-screen expands to fill the screen

More on adaptive design

![Tablet UI shows a list of search results docked below the search bar.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfmf49n-08.png?alt=media)

![Mobile UI shows a list of search results filling the screen.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfmg7bg-07.png?alt=media)

Anatomy

![6 elements of search.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlgr3p93-11.png?alt=media)

Search bar container
In the contained style, the search bar container remains the same shape in both the unfocused and focused states. Avoid changing the container behavior. 

The container’s margins should be:
- Unfocused: 24dp

- Focused: 12dp

In the divided (baseline) style, a divider separates the search bar and results.

![Side-by-side comparison of a search container in unfocused and focused states.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfmu14l-13.png?alt=media)

Container color
Search bars use the surface container high color role. This role applies when the screen background is white or a tonal surface color, ensuring the container has clear contrast.

![2 mobile UIs show search bars on white and tonal backgrounds.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfmvyj4-14.png?alt=media)

Avoid using a surface container high color on a surface container background. This can cause the search bar to blend in, making it difficult for people to find.

To ensure proper contrast, use surface container roles that are more than one step apart.

![A “surface container high” search bar on a “surface container” background.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfn371r-15.png?alt=media)

Icons & icon buttons
Leading icons
The leading side of a search bar should include either: 
- A navigational icon button, such as a menu or arrow

- A non-functional search icon

![A search bar on a tablet screen contains a non-functional search icon and a trai](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfn8hr6-16.png?alt=media)

Trailing icons
A search bar should have one or two trailing icons or icon buttons.

Trailing actions can include:
- Additional modes of searching like voice search

- A separate high-level action such as current location or profile

- An overflow menu

- A decorative search icon

![A search bar with 2 trailing icon buttons: a microphone and an overflow menu.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfnb1td-17.png?alt=media)

![A search bar with a trailing microphone icon and avatar.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfncrm8-18.png?alt=media)

![Focused search with a trailing x icon to clear input text.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfndiyw-19-VQA.png?alt=media)

Text
Hinted search text
Provide a short description of the information people can search, like Search replies or Search your messages.
Input text
When a person starts typing, the hinted text is replaced with the input text.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfngra0-GM3%20-%20Search%20Bar%20-%20Guidelines%2020%20-%20v02.mp4?alt=media

Adaptive design

The search bar position and alignment should scale with the layout, and stay close to the searchable content.

In most cases, a search bar should:
- Stay in its pane and scale in width accordingly

- Internal elements anchor to the left and right as the parent container scales

More on applying layout

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfnplfk-GM3%20-%20Search%20Bar%20-%20Guidelines%2024%20-%20v01.mp4?alt=media

Focused search
When focused, search can switch between showing suggestions or results in a:
- Docked layout: Best for medium and expanded windows

- Full-screen layout: Default for compact breakpoints

More on search layouts

![Search suggestions in docked and full screen layouts.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfnv4wh-25.png?alt=media)

Search suggestions or results should swap from full-screen in compact windows to docked in larger breakpoints.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlfo0cyf-GM3%20-%20Search%20Bar%20-%20Guidelines%2026%20-%20v02.mp4?alt=media

Behavior

Focused search

When a search bar is selected, search becomes focused and can:
- Show historical suggestions before typing

- Show suggestions or results as someone is typing

- Wait to show suggestions or results until a search is queried 

The back icon releases focus, dismisses any suggestions or results, and returns the search bar to its original state.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlgr7r58-GM3%20-%20Search%20Bar%20-%20Guidelines%2027%20-%20v02.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlgr95m2-GM3%20-%20Search%20Bar%20-%20Guidelines%2030%20-%20v01.mp4?alt=media

Scroll
Depending on needs, a search bar can: 
- Scroll away with content, then reappear when a person begins scrolling up 

- Remain fixed at the top of the screen

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlgrahif-GM3%20-%20Search%20Bar%20-%20Guidelines%2029%20-%20v01.mp4?alt=media

Search results
To execute a search, a person can:
- Type a query and press Enter

- Select a suggestion or result without querying a search

Search results appear in a list below the bar, and scroll beneath the bar.   

For accessibility, focused search needs a clear status indicator that it’s searching content, like a search icon or Results label. More on search accessibility

![“Peanut” is the entered search query and the first suggestion in the list.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlgrceqs-32.png?alt=media)

When search results are queried, the input text should remain visible, but not in focus.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlgrdhl9-GM3%20-%20Search%20Bar%20-%20Guidelines%2033%20-%20v02.mp4?alt=media

Predictive back
On Android, predictive back allows a person to swipe left or right on search. 
- Search detaches from the screen edge to signal the full-screen layout will minimize

- The previous screen is revealed in a preview

More predictive back design guidance

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlgrejsr-GM3%20-%20Search%20Bar%20-%20Guidelines%2034%20-%20v02.mp4?alt=media

## Accessibility

Use cases

People should be able to use assistive technology to:
- Navigate to and focus on a search bar

- View the hinted search text or persistent label

- Input text and complete a search

- Interact with a list of search suggestions and results 

- Clear the input text

Interaction & style

Autosuggest
When search suggestions and results appear, the screen reader must announce the change. This lets people know list items are available for selection.

![Hinted search text and autocomplete results on a mobile screen.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlgrjdxa-01.png?alt=media)

Initial focus

Initial focus lands on the first interactive element. This is often a leading icon button or text field. A leading icon button usually activates search directly or opens a navigation component.

![Search bar with a focused leading icon. ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlgrkpb6-02.png?alt=media)

![Search bar with no leading icon. The text field is focused.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlgrl9ca-03.png?alt=media)

Keyboard navigation

Keys
Actions

Tab or Shift + Tab
Navigate between interactive elements

Space or Enter
Activate the search text field for input

Arrows
Navigate between search result items

Labeling elements

The hinted search text should be used as the accessibility label describing the search bar.  

The role for the input field should be:
- Android: Text field

- iOS: Search field

![Search bar with “Label: Search messages” and “Role: Text field”.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlgrql4p-04.png?alt=media)

Leading and trailing icon buttons should be labeled according to their accessibility guidance.

![A search bar with accessibility labels for its leading icon button and trailing ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlgrt6xt-05.png?alt=media)

Search suggestions and results use the list component. Screen readers automatically announce the results as a list.

For accessibility labels, follow the list accessibility guidelines.

![A search bar on mobile, showing search results in a list.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmlgrwf25-06.png?alt=media)
