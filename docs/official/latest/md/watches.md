# Design for watches

> 来源：https://m3.material.io/watches
> 官方更新时间：2026-07-17T05:36:36.316Z
> 快照：latest

Watches have special design considerations and interaction patterns

## Overview

Resources

Type
Resource

Design
About M3 Expressive

M3 Expressive on Wear OS

Figma Design Kits for Wear OS

Implementation
Android Developers: Wear OS

Jetpack Compose for Wear OS

New in GM3 Expressive
Design expressive layouts for watches with harmonious shape, animation, color, and typography treatments. All examples shown here are based on Material for Wear OS. More on M3 Expressive on Wear OS

Designed for round screens
A new shape system with edge-hugging containers and buttons creates variety and visual balance on round screens.
More on shape system for Wear OS

![Watch screenshots using rounded buttons, progress bars, and page indicators.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4amaej-01.png?alt=media)

Expressive motion & springs
A new physics-based system makes interactions and transitions feel more alive, fluid, and natural.

More on M3 motion physics

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmq5i6utk-Platforms%20-%20WearOS%20-%20Overview%2002%20-%20IA%20-V01.mp4?alt=media

Shape morphing
With shape morphing, controls respond to show interaction. Containers change corner radius.

More on M3 shape morphing

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmq5i6n4r-Platforms%20-%20WearOS%20-%20Overview%2001%20-%20IA%20-%20v01.mp4?alt=media

Rich color
Dynamic color and deep tonal palettes are applied in a system of color roles to create depth and variety.
More on color for Wear OS

![A media player on a smartwatch displaying a song title, artist, and playback con](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4aosfu-04%20alt.png?alt=media)

New type roles
Along with an updated and optimized type scale, new styles serve specific use cases for watches:
- Arc text for curved titles

- Numeral text for bigger, stylized text

More on typography for Wear OS

![3 smartwatch screens showing a fitness tracker, a timer, and a calendar notifica](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4antdv-05.png?alt=media)

## Foundations

Resources

Type
Resource

Design
Get Started with M3 Expressive

UI Design for Wear OS

Figma Design Kits for Wear OS

Implementation
Android Developers: Wear OS

Jetpack Compose for Wear OS

Anatomy

The watch face

Watch faces display the time, as well as  other information and can provide access to other functions through apps and tiles.

They can also include complications, self-contained details that can show contextual info like heart rate or progress.

Ongoing activities on the watch face show in-progress actions, like a stopwatch countdown or a workout timer.

![A watch face with hands showing analog time readout, and complications showing t](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4b8pnm-01.png?alt=media)

![A watch face with an entry point for an ongoing exercise activity.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4b9kvw-02.png?alt=media)

Physical buttons
Wearable devices can have a variety input surfaces, which include physical buttons and controls.

![3 watch faces with indications showing the locations of a rotating side button, ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4bb056-04.png?alt=media)

Design principles
- Tailor layouts for different screen sizes with adaptive design

- Design for short interactions to conserve battery

- Focus on one or two tasks at a time rather than a full app experience

- Test designs in situations that involve movement to make sure the design is usable at a glance

![Calendar screen with date, time of dentist appointment, and more button.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4bcxbd-05-do.png?alt=media)

![3 columns with times, dates, and appointment names cut off.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4bdrul-06-dont.png?alt=media)

Always relevant
Watches are always with people. Consider how to update app content based on context, such as time, place, and activity.

![A map search for a garden’s location on a watch and on a phone.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4befpv-07.png?alt=media)

Works offline
Design for slow connections and offline use, such as exercising and commuting.

![2 watches: 1 with offline music downloads list. 1 with a dialog about no interne](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4bf7c4-08.png?alt=media)

Interaction patterns

Cross-device experiences
Watches are often dependent on connected phones for functionality or complex interactions. In some cases, a watch and a phone are used together to accomplish different parts of the same task.
Consider how experiences can be consistent and complement the strengths of each device.
More on multidevice development for Android

![A contact entry shown on a phone and a watch, with options to call or message.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4bg988-09-do.png?alt=media)

Always on displays
Watches can have always on displays, which allow ambient content to be shown when the watch isn’t in use.
This are especially helpful for ongoing experiences like a timer or a workout that should remain in view. Because they remain on the screen for long time periods, consider limiting the number of pixels that are illuminated.
More on always-on apps and system ambient mode in Wear OS

![A watch face showing progress through a task and the current time.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4bgxlg-10.png?alt=media)

## Styles

Resources

Type
Resource

Design
M3 Expressive on Wear OS

Typography for Wear OS

Color for Wear OS

Motion for Wear OS

Implementation
Android Developers: Wear OS

Jetpack Compose for Wear OS

Typography
GM3 Expressive adds two type styles specially designed for watches. More on the type scale for Wear OS

Numerals
Numeral text styles display numbers, usually only a few digits at a time. This text can take on more expressive properties at larger display sizes without the accommodations usually required by text that must be localized.

![A watch face with an indication for the numeral text style used to show the time](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4bxhlf-22.png?alt=media)

Arc text
Arc text is specially designed for text following a curved path on a round screen, such as page titles, confirmation overlays, or a call to action. It optimizes character spacing for text displayed along a curve at the top or bottom of a round screen.

![A close-up of a watch face with arc text showing “check your phone” hugging the ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4byceo-23.png?alt=media)

Color
Material for Wear OS provides a custom color system to create vibrant experiences and clear visual hierarchy.

Build from black
Watches are designed with a black background, instead of the tinted background that phones use.

![2 watch screens showing sleeping app and a number picker.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4bz1nw-1.png?alt=media)

Color roles
Since watches are used throughout the day, color tokens for Wear OS are specifically tailored for dark themes in low-light environments and light themes for daylight environments.
More on color roles for Wear OS

![3 examples of “Accept” and “Decline” buttons that are legible.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4bzy9c-21.png?alt=media)

![Buttons with (2) primary dim on (1) primary or (4) primary dim on (3) primary co](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4c1f7y-22.png?alt=media)

Recommended color combinations for Wear OS
Below are some common color pairings that can help establish priority, function, and elevation.
- Use primary dim to highlight important elements and tertiary to provide standout feedback, such as tap responses

- When the main action isn't clear, use tertiary and primary for main actions and secondary container for complementary actions

- Use secondary and primary container to show two equally important options or containers, while maintaining contrast

![Three buttons, with the center one in Primary and side ones in Primary Dim. ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4c3ekq-23.png?alt=media)

![ A number pad with most keys in Primary Dim and the pressed key in Tertiary. ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4c4fsb-24.png?alt=media)

![Call button in tertiary color, open button in primary color and open on phone bu](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4c72hg-28.png?alt=media)

![accept button in primary and delete button in primary container.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4c6oau-30.png?alt=media)

![Plus button in primary color, date button is in tertiary color and appointment s](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4cam7e-27.png?alt=media)

![Bicycle button in primary, weight button in tertiary dim.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4c7zvn-31.png?alt=media)

Motion and transitions
Expressive motion makes interactions feel more alive, fluid, and natural. Use transitions give intuitive feedback to show how an app works, such as standard patterns for changes in state or hierarchy.

More on shape and motion for Wear OS

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmq5ib9cq-Platforms%20-%20WearOS%20-%20Overview%2002%20-%20IA%20-V01.mp4?alt=media

Haptics
Haptics are tactile effects used to grab a person’s attention for something important, or add emphasis to an interaction on the screen. You can use haptics to provide responsive feedback to scrolling and selecting items from a list, or controlling volume.

Use system-defined patterns and tokens (when available) to reinforce interaction expectations. Synchronize haptics with UI motion and sound to provide richer feedback.
- Use stronger haptics for key interactions, such as a payment confirmation

- Use subtler haptics for precision interactions, such as scrolling through a list

More on haptics for Wear OS

![2 watch faces with lines indicating haptics for a payment being accepted and scr](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4c8vp7-x.png?alt=media)

## Layout

Resources

Type
Resource

Design
Wear OS common design layouts

Adaptive layout for Wear OS

Figma Design Kit for Wear OS Apps

Figma Design Kit for Wear OS Tiles

Implementation
Android Developers: Wear OS

Layout principles

![A social networking scrolling screen showing Followers, sorting and search.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4d4yba-01.png?alt=media)

![An audio interface showing headphones are connected with volume indicator and co](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4d5pli-02.png?alt=media)

![A dialog confirming device access to call log and contacts.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4d6ew9-03.png?alt=media)

Standard layouts

For scrolling and non-scrolling apps:
- The time is shown on most app screens

- Edge-hugging buttons are used for round screens

- Show an indicator if more content is available on a scrolling apps

Wear OS offers Figma Design Kits for standard layouts, with components, styles, and variables.

![A watch screen showing a social media app and a watch screen showing a timer wit](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4d7u52-04.png?alt=media)

Non-scrolling layouts
Non-scrolling layouts are for focused tasks or single-screen interactions where all content fits within the display, such as: 
- Media players

- Pickers and switchers

- Fitness tracking screens

- Confirmation dialogs 

More on non-scrolling layouts for Wear OS

![A non-scrollable timer with current time 9:30, timer set for 00:25:52, and a sta](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4d8mdi-05.png?alt=media)

Scrolling layouts
Scrolling layouts can show content that exceeds the screen height, such as lists or dialogs. These might include:
- Message threads

- Contact lists

- Menu options

More on scrolling layouts for Wear OS

![A scrollable layout with current time, search button, 1st follower and avatar on](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4d98d6-06.png?alt=media)

Tiles
Tiles (or widgets) are designed for glanceability. Use them to show timely updates or to help people perform frequent tasks quickly, such as checking progress towards a goal or viewing the weather.
Tiles are accessible with a swipe from the watch face. They have a fixed screen height and don't scroll.
More on tiles for Wear OS

![Icon buttons for meditation, running, cycling, and a More button](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4dbada-07.png?alt=media)

Notifications
Notifications can be expanded to offer more interactions, such as replying to a message, opening a location on a map, or playing a song.
Wear OS provides notification templates for instant messaging and calendar events.
More on notifications for Wear OS

![A message notification shown in a drawer with dimmed notifications above and bel](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4dbzlj-08.png?alt=media)

Adaptive layout
Adaptive design allows apps to adapt to different screen sizes and device contexts. On Wear OS, this means apps scale and reorganize to maximize the available space on both small and large round displays. The Material 3 Compose component library has built-in adaptive behavior.
- Design for small screens first: Start by designing for the smallest common screen size

- Use percentages: Define margins and padding using percentages rather than fixed pixel values. This prevents clipping and ensures content remains centered and proportional as the screen size increases.

- Add value on larger screens: Use the extra space on screens larger to show more content, such as additional buttons, text lines, or data visualizations

- Test all font sizes: Font scaling and accessibility settings such as bold text may cause changes in the size of UI elements

More on adaptive layout for Wear OS

![5, 10, and 15 minute alarm buttons plus an edge-hugging more button.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4dcvb2-09.png?alt=media)

![5, 10, 15, 20 &amp; 30 minute alarm buttons plus an edge-hugging more button.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmp4dg8dm-10.png?alt=media)
