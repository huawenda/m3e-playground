# Selection

> 来源：https://m3.material.io/selection
> 官方更新时间：2026-11-30T22:16:55.879Z
> 快照：latest

Selection is how people interact with UI elements or choose which items to act on

## Tab 1

- Selection is shown through changes to surface color or other visible elements
- An entire component can be selected, or just certain parts in a component
- Selection can be performed via tap, cursor, keyboard, or voice

Resources

Type
Link
Status

Design
Design Kit (Figma)
Available

Selection indicators

Selections are displayed using a check mark icon, a checkbox component, a change in surface color, or a combination.
Selections are inherited by the following components: 
- Cards
- Checkboxes
- Chips
- Data tables
- Icon buttons
- List items
- Menu items
- Pickers
- Radio buttons
- Segmented buttons
- Sliders
- Switch

![Seven types of selected  components.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx3te90b-01.png?alt=media)

The following components use an active indicator to represent which item is currently selected:
- Navigation bar
- Navigation drawer
- Navigation rail
- Tabs
The color and shape of the active indicator varies between components. In these components, only one item should be selected at a time.

![Tabs and navigation drawer with one destination item selected. Selection is iden](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmx3tfixw-02.png?alt=media)

Types of selection

Touch
On touch devices, select items using:
- Long press touch or two-finger touch
- Selection shortcut, if available, such as tapping an avatar

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwvoyebi-GM3-Foundations-Interaction-Selection-Guidelines-1-v01.mp4?alt=media

Entering & exiting selection mode
To select an item and enter selection mode, long press the item or use a shortcut, such as tapping the item’s avatar. To select additional items, tap each of them.
To exit a selection mode, tap each selected item until they’re unselected, or tap an action on the toolbar.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwvozn9v-GM3-Foundations-Interaction-Selection-Guidelines-2-v02.mp4?alt=media

Larger selections
To select multiple items simultaneously, long press and drag across items. Don’t use this gesture combination if it's already in use to pick up and move items, like cards.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwvp1iai-GM3-Foundations-Interaction-Selection-Guidelines-3-v01.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flwvp2p5n-GM3-Foundations-Interaction-Selection-Guidelines-4-v01.mp4?alt=media

Click
On desktop, checkboxes are always visible when selection is the primary activity. When selection is secondary, checkboxes (or other indicators) are displayed:
- As a single checkbox for that item on hover
- For all items after one item is selected
To make a selection, hover over an item to reveal a checkbox. The checkbox can then be clicked.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fm0b935j3-GM3-Foundations-Interaction-Selection-Guidelines-5-v01.mp4?alt=media
