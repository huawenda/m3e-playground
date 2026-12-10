# Usability

> 来源：https://m3.material.io/usability
> 官方更新时间：2026-07-17T05:36:34.121Z
> 快照：latest

Usability focuses on making products intuitive and easy to understand for everyone

## Overview

Key takeaways

- Emphasize key actions to create effective visual hierarchy
- Leverage expressive design tactics to improve usability
- Don't overwhelm the user with too much visual information
- Test and iterate to validate designs

Usability helps create digital products that are easy to use and engaging. By leveraging M3 Expressive design tactics like containment, size, shape, color, and typography, designers can guide users through experiences and emphasize key actions to create intuitive, usable products.

![](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejie2v2-Hero%20image.png?alt=media)

What is usability?

The Nielsen Norman Group defines usability by how effectively users interact with a product through five aspects:

Aspect
Definition

EfficiencyUsers can efficiently complete tasks and goals
ErrorsProper design reduces the likelihood of mistakes, and users can easily correct any errors that do occur
LearnabilityNew users learn to use the product and complete tasks easily, even if it’s the first time they’re using it
MemorabilityWhen users come back to a product, they remember how to use it
SatisfactionUsers are satisfied with the designed experience

How is usability different from accessibility?

Accessibility focuses on making products accessible for people with disabilities. Accessible experiences are perceivable, operable, understandable and robust, and support people who use assistive technology. More on accessibility
Usability focuses on making products intuitive and easy to understand for everyone.

Usability design tactics

There are many ways to design for usability; not all design tactics need to be combined at the same time. An effective combination of design tactics can: 
- Make a product easily understood, learnable, and memorable
- Help people quickly identify what do to next
- Minimize distractions to focus on the task
Start by creating a strong visual hierarchy to emphasize important information by using color, size, spacing, placement, containment, and other tactics. Then add unique emphasis to celebrate success or progress, by adding illustrations, scale, shapes, and shape morph.

Color & color contrast
Use eye-catching primary and secondary colors to create hierarchy and emphasize key actions. Instead of similar colors, try using contrasting colors, like purple and green. Colors should always follow basic accessibility guidelines. 
Tip: Material Design’s dynamic color roles automatically create color palettes with proper emphasis and accessible contrast ratios.
More on Color & color contrast

![Light purple, dark purple, yellow and dark green colors on a light purple backgr](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejighrd-Contrast.png?alt=media)

Containment & grouping content
Group related elements in subtle containers to make them easier to understand. Break content into manageable sections using containment, spacing, and headings.

![Four different rectangular shapes with round or rounded corners](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejiivyt-Visual%20Hierarchy.png?alt=media)

Motion
Motion emphasizes key moments or unique experiences. However, use it sparingly since motion can be distracting.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmhjgvjyu-GM3_Usability_Aura%20app%20Flower%20only_IA_v01.mp4?alt=media

Shape & shape morph
The Material shape library has 35 shapes to apply to designs. Shapes are often used to mask imagery or fill empty space.
Shape: 
- Adds emphasis and delight 

- Guides focus

- Differentiates containers, buttons and animations

- Signals interaction 

- Sets emotional tone  

Every shape can morph into another in the set. Shape morph is also applied when interacting with components like buttons. Shape morph: 
- Communicates interaction states, like selected, tap, swipe, scroll, release, long press

- Emphasize actions in progress

More on shape & shape morph

![Five shapes from the Material Shape set](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejiksvb-Shape.png?alt=media)

Size
The size and scale of elements shows their level of importance. The most important action or the main call to action (CTA) should be the largest element.
Using larger sizes for key actions dramatically increases usability and makes products more efficient. Users are satisfied, they make fewer errors, and find the products to be more learnable.

![Small, medium, and large soft burst](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejimbjk-Size.png?alt=media)

Typography 
Type can separate different hierarchies of information. More important information might use one font and less important or supplemental content might use another.
- The largest, most legible text on the screen could signal a primary action 

- Smaller text signals secondary or tertiary action 

- Group similar content by using the same font style

More on typography

![Different weights and width of letters](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejin9xv-Typography.png?alt=media)

Design based on primary goals

Primary goals are the main tasks to use a product successfully, like starting a process or making decisions, so they need the strongest emphasis. Secondary and tertiary goals add to the experience of the product but aren’t required, like viewing statuses or settings. Identify primary, secondary, and tertiary goals by considering product needs and user satisfaction.
To guide people to the primary goal while ensuring that other goals are still discoverable, try: 
- Creating a strong visual hierarchy with size, color, and other design tactics
- Simplifying to one primary task on each page, leveraging empty space to focus attention
- Making core actions recognizable and easily reachable, like using large buttons for the most frequent actions
- Designing a harmonious experience that is aesthetically pleasing and easy to understand
- Not using too many expressive tactics at the same time as they can be distracting

Iterate

Test, iterate, and gather feedback early and often from a range of users and contexts to validate design choices and minimize errors. User testing offers valuable insights into how users perceive and interact with the usability of the product experience.

## Applying M3 Expressive

Aura: An example app showcasing usability with M3 Expressive

![Four key screens of the breathing app.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmhjgyvci-Core%20Flow.png?alt=media)

Aura is a conceptual breathing app that illustrates how Material 3 (M3) Expressive design tactics can make an app more usable and draw the user’s attention to the most important actions. It’s used with a smart watch to measure heart rate. It was created based on the eye tracking and focus group research that played a key role in the creation of M3 Expressive. Research showed that participants were able to spot key UI elements up to four times faster in the M3 Expressive designs compared to other designs.  
Examples include:
- Using scale, color, and containment to guide people to start a breathing session

- Using shape, color, and empty space to guide people to breathe slowly and with intention

- Minimizing cognitive load by using empty space and fewer actions, so people can stay focused on their breath

- Balancing primary tasks with supportive data to show progress and impact of a session

Example 1: Start a breathing session

Starting the session is the primary goal when opening the app. Size, placement, color, and contrast guide the user to the Start breathing button. The button’s large size and low placement makes it easy to reach when holding a phone.
The settings use a secondary color to draw attention, but they’re not as emphasized as the button.
The daily message is the least emphasized, but uses large containment and type to draw attention.
Expressive components used:
- Extra large button

- Button groups

- Switch

- Navigation bar

![3 elements of the landing page of a breathing app.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejir1iw-Visual%20Hierarchy%20(1).png?alt=media)

Usability design tactics

Color & contrastThe prominent dark purple Start breathing button (1) on a soft light purple background uses Material primary color roles to create high contrast, making the button easy to find and remember.
HierarchyThe main goal is to tap the large Start breathing button (1). The daily message (3) and settings (2) are in lighter colors and in subtle containers because they are supportive actions, but not required.
PlacementThe button (1) is close to the bottom so it’s easy to reach. It’s the final, most prominent element in the vertical flow, naturally guiding the eye down the screen without competing with other content.
ShapeThe rounded button form reinforces it as a distinct, touchable control.
SizeThe button (1) is extra large to make it the most emphasized element on the screen.
SpacingGenerous spacing separates the button (1) from the message (3) and settings (2).
TypographyThe button (1) has larger text to emphasize the primary action.
Visual harmony & hierarchyThe daily message is placed at the top in a soft blue container with medium sized text, setting a reflective tone without drawing too much focus. 
The hierarchy guides the user from the daily message (3) to settings (2) and finally to the Start breathing button (1).

Example 2: Breathing session (inhale & exhale)

The guided breathing exercise is the hero moment. A large central flower expands and contracts, serving as the visual guide for each breath, while a countdown shows remaining seconds for inhaling, exhaling, and holding the breath. 
The pause and stop buttons are less prominent than the flower to encourage people to focus on the session. The buttons are placed at the bottom so they’re easy to reach.
Expressive components and styles used:
- Large buttons in a button group

- Material shape library (“flower” and “sunny”)

- Emphasized typography

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmhjh7by4-GM3_Usability_Aura%20app_Hold%20included_IA_v02.mp4?alt=media

Usability design tactics

Color & contrast
The vibrant yellow appears when inhaling to contrast the soft purple background and be obvious.

Motion
The flower expands and contracts to guide the pace of the breath. The motion uses Material Spring Motion Tokens.

Placement
The pause and stop buttons are at the bottom, spaced away from the flower, but easy to reach. The navigation bar hides during the breathing journey.

Shape
The flower uses the “flower” and “sunny” Material shapes to draw attention and clearly stand apart from the simple pause and stop buttons.

Size
The size of the animating, breathing flower dominates the screen to draw attention.

Typography
The countdown numbers are very large in comparison to the inhale, hold, and exhale text to focus attention on the exercise. This provides strong visual contrast, while still keeping the instructions associated with the countdown.

Example 3: Breathing report

The breathing report comes after the breathing exercise. It’s the secondary goal in the app, not the primary hero moment, so it uses fewer design tactics to reduce cognitive load.
It draws attention to each data point on the page using shapes and decreasing size. The button is less emphasized than the Start breathing button on the landing page.
Expressive components and elements used:
- Medium button
- Material shape library
- Emphasized typography

![The breathing report provides data (total breaths taken, exercise duration, hear](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejiz13p-Breathing%20Report%20Do.png?alt=media)

Usability design tactics

Color & contrastDark text on the light flower shapes creates a strong contrast, making each metric easy to read at a glance. 
The solid, dark purple Finish button stands out clearly against the light purple background, guiding users to the next step.

PlacementThe metrics are spread out across the screen in a loose cluster, guiding the user from one to the next. 
The Finish button is centered at the bottom so it’s easy to reach.

ShapeThe metrics are inside Material flower shapes, making achievements stand out. The use of flower shapes make the design look consistent.
Size & typographyKey numbers like 18 and 3min are larger and use emphasized styles, making it easy to scan the most important data.
Spacing & groupingAmple spacing around each metric avoids clutter, while making the layout tide any scannable. 
Playful Material shapes serve as clear containers, making the grouping feel lively.

Example 4: Check progress

The progress report is a tertiary goal in the app to track statistics and see progress over a monthly view. Since it’s not a primary goal or hero moment, it uses more subtle design tactics to make the app usable and draw more attention.
The key data is dark on a light background to draw attention, while the yellow shapes on the calendar highlight completed sessions.
Expressive components and elements used:
- App bar
- Progress indicator
- Medium button
- Navigation bar
- Material shape library
- Emphasized typography

![A progress screen shows data in dark primary colors, then statuses in secondary ](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejj1yj5-Progress%20-%20WIP.png?alt=media)

Usability design tactics

Color & contrastThe data uses the primary role to be darker than all other elements and draw attention.
The yellow accents on the daily goal bar and calendar use the secondary roles to highlight progress.

Grouping & spacingThe metrics (days, breaths, and minutes) are grouped together. The equal vertical spacing between elements makes it easy to scan data.
ShapeThe rounded Material flower shape on the highlighted days in the calendar makes data more expressive. 
The flower shapes remind the user of the breathing exercise visualization.

SizeCustom-scaled numbers for key statistics such as days, breaths, and minutes are large enough to scan, but they don’t dominate the screen.

Testing & iteration improves the experience

By testing the experience with users, it’s easy to identify usability issues and address them. From version 1 to 2, the design shifts from cluttered to calm and simplified.

![A button to start breathing followed by loosely-grouped settings for duration, s](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejj3nr8-Home%20Caution%20Uglyfied.png?alt=media)

![A list of settings consistently styled followed by an extra large button to star](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejj4ua6-Home%20Right.png?alt=media)

Version 1 loaded the screen with settings for duration, sound, and haptics all fighting for attention, creating unnecessary complexity. In Version 2, these options are neatly grouped as list items above the main action. The focus stays on starting the breathing session.
By carefully using hierarchy, containment, shape, and color, the final design is easier to follow and more intuitive. Exploring different design refinements can result in an experience that feels intuitive and easy for the user to follow.

Best practices for applying usability design tactics

Use clear scale and placement
Avoid crowding the screen with too many large or equally prominent elements. Scale and placement create a clear focal point.

![The aura app home page with similar-sized elements competing for attention.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejj6t5h-Home%20Caution%20Uglyfied%20Deux.png?alt=media)

![The aura app home page with a clear visual hierarchy and appropriate emphasis pe](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejj8ce1-Frame%202147228808.png?alt=media)

Reinforce with consistent color roles
Use different color roles for actions and data to create a visual hierarchy that makes it simple for users to identify what they can do.

![3 color roles incorrectly used in the aura app.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejjaaz6-BEFORE%20Primary%20Secondary%20roles.png?alt=media)

![3 color roles used in the aura app.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejjb7xf-AFTER%20Primary%20Secondary%20roles.png?alt=media)

Create calm, balanced layouts
Use uniform shapes and sizes. Add space between shapes and data to make it simple to compare data. Create gentle visual rhythm by aligning elements in a consistent flow to support a serene, focused experience.

![Breathing report statistics in containers that overlap each other.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejjcz6i-Breathing%20Report%20Caution.png?alt=media)

![Breathing reports statistics in containers neatly organized on the page.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Fmejjk8lk-Breathing%20Report%20Do%20(1).png?alt=media)

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmhjhu4pj-GM3_Usability_Aura%20app%20Caution_IA_v01.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmhjhxmxp-GM3_Usability_Aura%20app%20Do_IA_v02.mp4?alt=media
