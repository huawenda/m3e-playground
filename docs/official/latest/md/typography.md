# Typography

> 来源：https://m3.material.io/typography
> 官方更新时间：2026-11-23T18:47:37.354Z
> 快照：latest

Use typography to make content readable and beautiful

## Overview

- M3 type scale has 30 type styles: 15 baseline and 15 emphasized
- Use variable fonts for more control over expression in editorial treatments
- Use Material tokens to easily define font, line height, size, tracking, weight, and more

![Type at different scales.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmac4t99d-1.png?alt=media)

Availability & resources

This shows where the type scale is available and implemented into Material components.

Type
Link
Status

Design
Design Kit
Available

Google Fonts
Available

Implementation
Flutter
Available

Jetpack Compose
Available

Jetpack Compose: Expressive
Available

Android Views (MDC-Android)
Available

Android Views (MDC-Android): Expressive
Available

Web
Available

Web: Expressive
Unavailable

Updates

Aug 2026
Language script height support
Material’s type scale can adapt line height automatically based on language script height category: small, medium, large, and extra large.
Components can then adapt their size based on these language heights.
More on language height

![Different line heights produced by different languages using Roboto Flex.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmsnchyy9-07-3p.png?alt=media)

M3 Expressive update

May 2025
Updated M3 type scale with emphasized styles
Material’s type scale includes fifteen baseline type styles, the same as before, and fifteen new emphasized type styles. 
The emphasized type styles add more expression to highlighted moments.
Roboto Flex can be used on its own to show a range of emotional states, but is not yet part of the M3 typescale.
More on how to use emphasized styles
More on M3 Expressive

![Type scale showing roles for “display”, “headline,” “title,” “label,” and “body.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmac5g88o-2.png?alt=media)

Emphasized type style tokens
Design tokens offer an improved way to define typography in products by assigning an element's type style by a configurable value, rather than a set value.
Emphasized tokens allow for clearer hierarchies and prioritized components within a layout.
Type roles describe size—such as small, medium, and large—enabling them to adapt and respond to the device or context.

![Close crop of markdown text showing type scales referenced as “display-large” an](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmac5las9-3.png?alt=media)

Google Design: Making Google Sans Flex
Learn how seven design problems shaped Google’s iconic typeface — from inception to going open-source.

Read the article on design.google

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmphesmyk-01_GSF-Hero-Light-mode--16x9%205%20(1).mp4?alt=media

Previous updates

Variable fonts
Roboto Flex, Roboto Serif, & Roboto Mono
Updated considerations for using variable fonts and different combinations of their customizable axes, including grade, width, weight, slant, and optical size.

![Roboto Flex, Roboto Mono, and Roboto Serif type rendered in different weights.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmac5s4nr-4.png?alt=media)

Style roles
Type styles are defined by five roles: display, headline, title, body, and label.
These names are more descriptive, allowing for easier matching of type style to use case.

![Different examples of Roboto scaled to their respective roles: display, headline](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmac5vn8t-5.png?alt=media)

## Fonts

Static fonts like Roboto are currently applied by default to all Material 3 components. Variable fonts like Roboto Flex have many more axes for expression, but aren't yet part of the M3 typescale.

Default typefaces

Roboto
Roboto is the default typeface for Android, and is used in the M3 typescale. 
Roboto includes over 3,300 glyphs for representing hundreds of languages around the world.

![A type specimen of Roboto.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmac6ta60-1.png?alt=media)

Roboto Flex
Roboto Flex is a variable font which adds more flexibility to typography. It has an extended range of weights, widths, and additional customizable attributes (like size-specific designs), and includes over 900 glyphs with support for Latin, Greek, and Cyrillic.
Roboto Flex is available as a standalone font.

![A type specimen of Roboto Flex.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmac6xqph-2.png?alt=media)

Roboto Serif
Roboto Serif is another variable font family, designed to create a comfortable reading experience. Minimal and highly functional, it can be used anywhere (even in app interfaces) due to its extensive set of weights and widths across a broad range of sizes.

![A type specimen of Roboto Serif.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmac73g8d-3.png?alt=media)

Roboto Mono
Roboto Mono is a monospaced version of the classic Roboto design. Being monospaced means each letter has equal space, and letterforms are adjusted to properly fill the space. 
Monospaced fonts are easier to scan vertically, so are particularly useful for code and keeping numbers aligned. Learn more about monospaced numbers

![A type specimen of Roboto Mono.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmaca32t3-4.png?alt=media)

Noto Sans
Noto Sans is a global font collection for all modern and ancient languages.
Each Noto Sans family is compatible with Roboto and Noto Sans supports more than 150 scripts and thousands of languages. It is used as a “fallback” font, when a language is unsupported.
Learn more about typography language considerations

![A type specimen of several Noto Sans fonts.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmaca7fj8-5.png?alt=media)

Variable font
Available axes

Roboto FlexSlant, Width, Weight, Grade, Optical Size. 
Advanced axes: Thick stroke (XOPQ), thin stroke (YOPQ), counter width (XTRA), uppercase height (YTUC), lowercase height (YTLC), ascender height (YTAS), descender depth (YTDE), figure height (YTFI)

Roboto MonoWeight, Italic
Noto SansWidth, Weight, Italic

Fallback protection with variable fonts

Font fallback is when a similar font is used as a replacement when the current font doesn't support the text's characters.

For example, products using the variable font Roboto Flex should apply font fallback in the following order:
- Roboto Flex
- Roboto
- Noto Sans font collection
This ensures that text will have a consistent visual style regardless of font support. Designers should connect with their product and engineering partners to confirm that font fallback is available.

![Text examples from Roboto Flex, Roboto, and Noto Sans all show similar styling.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmacamced-6.png?alt=media)

## Type scale & tokens

Type scale

A type scale is a selection of type styles used across a product to ensure consistency.

M3 type scale

Material 3 has one type scale containing two sets of type styles: 15 baseline and 15 emphasized. Both of these style sets follow the same scale from Display Large to Label Small.
The emphasized styles were added in the expressive update. They have a higher weight and other minor adjustments compared to the baseline styles, and are best applied to bold, selection, and other areas of emphasis. Baseline and emphasized styles are meant to be used together.

![Diagram of the M3 type scale.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmacb26zl-1.png?alt=media)

Type scale tokens

Each of the 30 styles has a single token that captures all the default properties. Tokens are separated into the baseline and emphasized sets. Each axis and property, such as font, line height, size, tracking, and weight, also has an individual token for greater customization. Learn more about design tokens

Baseline type style tokens

Emphasized type styles

The M3 type scale has 15 emphasized type styles. Use both baseline and emphasized type styles together to achieve expressive experiences. Material recommends using emphasized styles for selection, actions, headlines, and other editorial treatments.

Emphasized type style tokens

Where emphasized styles can be used

Components
When used in components, emphasized type styles can communicate hierarchy or importance, such as an active or selected component, or an unread message. The emphasized styles work well with:
- Badges
- Buttons (for primary actions)
- Extended FAB
- Selected list items
- Selected menu items
Material components don’t use emphasized type styles by default. To use an emphasized type style, swap the baseline token for the emphasized token of the same style. For example:
- Baseline: md.sys.typescale.display-large
- Emphasized: md.sys.typescale.emphasized.display-large

Weight
Use the emphasized styles on text that already uses weight (such as medium, bold) to communicate hierarchy.
Context
Use emphasized styles to draw attention to specifics aspects of components, such as selected states, unread messages, or key interactions.
Emphasized context and weight can be used at the same time.

![Diagram showing emphasized styles being applied in and UI of an active call with](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmacdkln0-2.png?alt=media)

Customize the typeface

The M3 type scale has the option to set different typefaces at different sizes. 
- The brand typeface is used for larger type styles, like Headline and Display, to focus on expression. 
- The plain typeface is used for smaller type styles, like Body and Label, to focus on readability. 
- Roboto is the default for both typefaces.
Consider replacing Roboto with different typefaces to boost brand expression in your product. On emphasized styles, this can help important text stand out even more.

![Diagram showing emphasized styles being applied in a UI of an active call with l](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmace0z70-3.png?alt=media)

Brand and plain typeface tokens

Language height support

The type scale can adapt line height automatically based on language height category: small, medium, large, and extra large.
Development considerations:
- It’s recommended to default to medium language height, as most languages fall in that category, and switch to other sizes based on detected language.

- Material components that use vertical padding should adapt to language height automatically. Components with fixed heights are built for small values and may not adapt by default.

- Ignoring language height can lead to overlapping text and broken UI elements, leading to major internationalization issues and failing readability standards.

![Different font stylings produced by Google Sans Flex.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmsnco8tv-07-3p.png?alt=media)

Language script categories
- Small (base): Cyrillic, Greek, Hebrew, Latin-based languages (except Vietnamese)

- Medium (~7% taller): Amharic, Arabic, Armenian, Bangla, Chinese, Gujarati, Hindi, Japanese, Kannada, Khmer, Korean, Lao, Malayalam, Odia, Punjabi, Sinhala, Tamil, Thai, Vietnamese, most other languages.

- Large (~30% taller): Burmese, Telugu

- Extra large (~100% taller): Nastaliq

Language height tokens
To view the language height tokens:
- Open the line height folder (Note: Other tokens like fonts and weights are in the same token set)

- Change the language height context at the top of the token module

Customizing type styles

To customize existing type styles, follow these steps:
- If using a different typeface, change the brand and plain typeface tokens. 
- Adjust properties like line height and letter spacing to refine the appearance. Avoid changing the type size; this can affect how components render and reflow.
- Repeat for both baseline and emphasized type styles. Try to keep emphasized styles visually consistent, like all wider than baseline.
Heavier fonts may require wider letter spacing, while fonts with long ascenders and descenders will require different line heights. Axes can be further adjusted as necessary.
Note: Customizing the M3 type scale or individual styles may prevent you from receiving typography token updates from Material.

![Example type scales with custom typefaces and weights.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmace6o98-4.png?alt=media)

Different typefaces can be used for baseline and emphasized type styles.

![Example type scales with custom typefaces and weights.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmaceaanz-5.png?alt=media)

Customizing your type scale

When different sizes from the defaults are needed, such as for different devices, you can customize the type scale by adding or removing styles, and even swapping out Roboto for a font of your choice.

Material Design uses the Major Second type scale with 14 as its key base size. This anchors to the most essential style used most often for typesetting body text.

![Material Design’s default type scale; showing display, headline, and title sizes](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmaceu8zs-6.png?alt=media)

Sizes on the rendered type scale should aim to provide impactful contrast between sizes by avoiding small differences.

![Material Design’s default type scale; showing display, headline, and title sizes](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmafu03rn-7.png?alt=media)

![ Display, headline, and title sizes shown next to the Major Second type scale.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmafu0asd-8.png?alt=media)

![A size modification of Material Design’s default type scale where display medium](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmafu0fju-9.png?alt=media)

Font size units
The following units are used to express font size on Android and the web.

PlatformAndroidWeb
Font size unitsprem
Conversion ratio1.00.0625

Web browsers calculate the REM (the root em size) based on the root element size. The default for modern web browsers is 16px, so the conversion is SP_SIZE/16 = rem.

Example conversions
AndroidWeb
10sp0.625rem
12sp0.75rem
24sp1.5rem
60sp3.75rem

Letter spacing units
The following units are for spacing letters in a UI.

Platform
Android
Web

Letter spacing unit
emrem
Conversion ratio
(Tracking value in px / font size in sp) = letter spacing(Tracking value in px / font size in sp) = letter spacing

Letter spacing examples
AndroidWeb
(.2 tracking / 16sp font size) = 0.0125 em
(.2 tracking / 16px font size) = 0.0125 rem

## Applying type

Applying type

The Material 3 type scale organizes styles into five roles that are named to describe their purposes: display, headline, title, label, body. Each role has three sizes: large, medium, and small. These roles and sizes create clear page hierarchy and work across many devices.

Roles

Display
There are three display styles in the default type scale: Large, medium, and small. As the largest text on the screen, display styles are reserved for short, important text or numerals. They work best on large screens.
For display type, consider choosing a more expressive font, such as a handwritten or script style.
If available, set the appropriate optical size to your usage.

![Example display typeface.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmacjmd1h-01.png?alt=media)

![Card featuring display size font.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmacjqddd-02.png?alt=media)

![Large expressive typeface set above text.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmacjwt1d-03.png?alt=media)

Headline
Headlines are best-suited for short, high-emphasis text on smaller screens. These styles can be good for marking primary passages of text or important regions of content.
Headlines can also make use of expressive typefaces, provided that appropriate line height and letter spacing is also integrated to maintain readability.

![Example expressive headline typeface on phone screen.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmacjyz7x-04.png?alt=media)

![The name Ana Russo in headline style in a contact card.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmack0w9r-05.png?alt=media)

![Headline style set above body text.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmack28hn-06.png?alt=media)

Title
Titles are smaller than headline styles, and should be used for medium-emphasis text that remains relatively short. For example, consider using title styles to divide secondary passages of text or secondary regions of content.
For titles, use caution when using expressive fonts, including display, handwritten, and script styles.

![An article card using title style for the article title.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmack408c-07.png?alt=media)

![Top app bar using title style for the contact name, Aki Aro.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmack6viy-08.png?alt=media)

![Title style stating ‘Top News’ above headlines.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmack8igb-09.png?alt=media)

Body
Body styles are used for longer passages of text in your app.
Use typefaces intended for body styles, which are readable at smaller sizes and can be comfortably read in longer passages.
Avoid expressive or decorative fonts for body text because these can be harder to read at small sizes.

![Body-style typeface.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmackbvpu-10.png?alt=media)

![Body style text in article.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmackfzlx-11.png?alt=media)

![Three stacked examples of body style in app setup flow.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmackjtaf-12.png?alt=media)

Label
Label styles are smaller, utilitarian styles, used for things like the text inside components or for very small text in the content body, such as captions.
Buttons, for example, use the label large style.

![Several label-style buttons on compact window.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fm845h3dq-13-3P.png?alt=media)

![Music player timecode featuring label style.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmackqp3j-14.png?alt=media)

![Five labels set horizontally across the navigation bar.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmafuf50h-15.png?alt=media)

Typesetting

Vertical typesetting relies on padding, bounding boxes, and baselines to ensure text legibility at any size.
Take engineering considerations and the conventions of your platform into account when making decisions for typesetting, text resizing, density, and using text in adaptive layouts.

Using padding and bounding boxes
Use this method for web products, and iOS products, where applicable. Note that some design tools also use bounding boxes for typesetting, but their methods vary and will need to be reconciled with the engineering implementation.

In web UIs, the line height and bounding box height are the same. Text is vertically centered within the bounding box, following the “half-leading” behavior established by CSS.
The vertical position of the text isn’t controlled directly, but through the combination of the bounding box and font metrics.

![Diagram of bounding box equaling line height.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmackyuk9-16.png?alt=media)

Padding is the space between UI elements, such as between an image and a bounding box, or between the inner edge of the bounding box and the text.

![Diagram of 20 dp padding above text.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmacl0ia5-17.png?alt=media)

Specify the distance of UI elements from fixed reference points, such as the container edge. For the web, automate this calculation using Sass or CSS.

![Measurements of label text padding.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmacl33y5-18.png?alt=media)

Vertical alignment using padding and bounding boxes:
- Line height 
Measure the height of the bounding box.
- Centering 
Ensure equal top and bottom padding around the inner edge of the bounding box by using center align
- Spacing 
Use the height of the bounding box, and top and bottom padding to determine spacing

![Diagram of using padding and bounding boxes to measure line height, alignment, a](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmacl7cnr-19.png?alt=media)

Using the baseline
Use this method for Android products or platform-agnostic specs.

The baseline is the invisible line upon which a line of text rests. In Material Design, the baseline is an important specification in measuring the vertical distance between text and an element.

![Diagram indicating the baseline of text.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmacldncz-20.png?alt=media)

For Android, specifying distances relative to baseline enables accurate implementation.
The baseline can also be used to communicate text position between designers in a way that's agnostic to the platform or design tool.

![Diagram of the distances between overline and container edge, plus subhead, over](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmafug7pc-21.png?alt=media)

Vertical alignment using the baseline: 
- Line height 
Measure distance from the text baseline of one line to the text baseline of the next line
- Centering 
Specify center alignment as a reference instead of measuring the distance to the text baseline
- Spacing 
Use the distance from a reference point to the text baseline

![Diagram of using distance to baseline to measure line height, alignment, and spa](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmacln6jx-22.png?alt=media)

Ensuring readability

Line height
Line height is the space between each line of text and is directly connected to type size.
Material’s type tokens are optimized for intended size and use.

![An example of larger type with a line height ratio of 1.2](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmacludjq-23.png?alt=media)

![An example of body type with a line height ratio of 1.5.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmaclv7q4-24.png?alt=media)

Tabular numbers
Use tabular figures (also known as monospaced numbers) rather than proportional digits in tables or places where values may change often, such as clocks.
Use monospaced tabular numbers to keep values optically aligned for better scanning.

![Vertical view showing the spacing variation in proportional numbers versus monos](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmacly990-25.png?alt=media)

![Times displayed in tabular numbers.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmaclzivd-26.png?alt=media)

Using Material Symbols with typography

Properly aligning typography with Material Symbols can improve cohesion and unity in your product. Learn more about matching icons and text

Accessibility

Color & contrast
Support visual accessibility by choosing the appropriate color contrast between your product’s text and background. Contrast is the perceived difference between the lightness or darkness of two colors, and is quantified by a contrast ratio.

![Contrast between two colors, quantified by a contrast ratio, supports visual acc](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmadkak1u-27.png?alt=media)

Text should achieve sufficient contrast between its color and that of its background. 
Material aims for two main text contrast levels:
- 3:1 for large text
- 4.5:1 for small text
Learn more about contrast ratios

![Large text should achieve a contrast ratio of 3:1.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmadpdpks-28.png?alt=media)

![Small text should achieve a contrast ratio of 4.5:1.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmadpf3uf-29.png?alt=media)

The default color for typography is on surface, although on surface variant is a strong alternative.

![Diagram showing the default color for text is "on surface."](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmadpks74-30.png?alt=media)

For hyperlinked text appearing on top of a surface color, use primary. However, tertiary can be used to make links less prominent.
Hyperlinked text must also be underlined.

![In a paragraph, md.sys.color.primary color is applied to an underlined hyperlink](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmadprtta-31.png?alt=media)

Scaling type

Maintain hierarchy and scaling across devices by modifying certain elements as you scale.
Scaling from watch to mobile: Increase the size of headlines, display, and body.
Scaling from mobile or tablet to desktop: Increase the size of display and headline.

![](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fkuhiupqv-Watch%20phone.png?alt=media)

When scaling between a desktop and TV display, increase the size of headlines and body type.

![](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fkuhiw34t-Tablet%20TV%20(1).png?alt=media)

Multi-column scaling
As your layout adapts to different device sizes, consider maintaining the focus of an area by increasing the type size of that element. This example shows a column configuration scaling from a closed mobile device to an unfolded mobile device. The most prominent card (1) scales to maintain hierarchy.

![](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fkuob7g0r-Multi-column%20scaling.png?alt=media)

(removed per b/304969883)
Line length
Line length is how many characters are on a single line of text. 
For longer body text, the recommended line length is between 40 to 60 characters.
For shorter lines of text, the ideal length is 20 to 40 characters.

![Range of longer text lengths from 0 to 90 characters per line, with ideal set at](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fl1fee676-type-length.png?alt=media)

![Range of shorter text lengths from 0 to 50 characters per line, with ideal set a](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fl1fehc9v-type-length-short.png?alt=media)

## Editorial treatments

Editorial treatments

Editorial treatments are standalone, showcase moments driven by type. They involve dynamic, attention-grabbing use of custom sizes, which can involve larger display type or a blockier look and feel. They should depart from purely functional layouts or basic stages in a user flow. 
In the expressive system, editorial treatments can be combined with elements such as motion, shape, or color, to create product-wide hero moments.

![A series of editorial moments making dynamic use of type, including a calculator](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmadq1nd5-01type.png?alt=media)

Examples of editorial treatments

Use editorial treatments in three key ways: to celebrate content, to highlight the voice of the user, or to draw attention to bespoke functionality within the product.

Celebrating content
Editorial treatments can dramatically take over the screen to mark a particular user action, memory, or preference.
Try matching the text to the tone of the product or a strong emotion, like a narrow, thin style for serenity, or a bolder, italicized style for liveliness.

![Large type reading “Mesa Verde National Park” with a hiker in the foreground.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmadq59l2-02.png?alt=media)

Voice of the user
Express the voice of the user by letting them personalize the appearance of typography or by adjusting text based on their input.
Use customization selectively to frame a user’s mood and make it stand out.

![A text exchange in which one party is responding enthusiastically in extremely l](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmadq8d7w-03.png?alt=media)

Bespoke functionality
Editorial treatments can also be used to help express moments of unique functionality within the product experience.

![A slider to adjust bedroom lights. The characters increase in width and weight a](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmadqb4ho-04.png?alt=media)

Editorial treatment best practices

As there is intentionally much room for choice in developing editorial treatments, there are a few guard rails that will prevent inconsistency, illegibility, or distracting design.
These best practices include:
- Ensuring consistency between similar-looking editorial moments, creating tokens for each where needed
- Matching the emotional tone of text to the task at hand
- Not mixing multiple or clashing styles in the same layout
- Not mimicking personalization theming

![A UI showing two instances of editorial treatments with consistent styling.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmadqewpk-05.png?alt=media)

![A UI featuring a name in which the first is using a different custom type treatm](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmaeb01ji-06.png?alt=media)

Use variable axes to make editorial treatments
Adjust variable font axes like weight, grade, width, and optical size to match the font to the feeling. Baseline and emphasized type styles can still be used. Though, editorial treatments shouldn’t be used in labels or just to give information.

Weight
Weight is the primary attribute that defines the overall thickness of a typeface’s strokes in any given font. The most common weights are regular and bold, but weights can cover extremes from the very light to the very heavy.
If the typeface is variable, it provides a full, continuous range of stroke thicknesses, making the number of weights effectively unlimited.
Learn more about weight on Google Fonts

![Many examples of Roboto Flex weights.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmaeb490s-07.png?alt=media)

![Light text in use as body text.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmadqr5nh-08.png?alt=media)

![Navigation bar using bold typography for label text, making it challenging to re](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmaebxgxh-09.png?alt=media)

Grade
Grade is a secondary modifier of a typeface’s optical weight, independent of the weight axis. Both weight and grade axes affect a letter’s thickness, but adjustments with grade are much more granular and don’t change any letter widths or line breaks.
Learn more about grade on Google Fonts

![Three ampersands set in Roboto Flex without grade over Roboto Flex with 150 grad](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmadqz6gm-11.png?alt=media)

![A light and dark screen each showing the letter B.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmadr3fuu-12.png?alt=media)

![A list of amenities where the filter chip for “Elevator” and “Cats OK” are selec](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmaec8aam-13.png?alt=media)

Width
Width is the result of how much horizontal space is taken up by a typeface’s characters.
A narrow width allows more characters to fit per line while a wider width may offer more personality.
Learn more about width on Google Fonts

![The letter ‘N’, set in Roboto Flex, rendered in varying widths.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmaecbedx-14.png?alt=media)

![A bottom navigation bar with four icons using narrow label text under the icons.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmadrfrnd-15.png?alt=media)

![Top app bar with the title best thrift stores in wide type next to three icons.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmaecc80f-16.png?alt=media)

Optical size
Optical sizes are different versions of a typeface optimized for use at different sizes.
Small size designs focus on enhancing readability, while large size designs can show off the intricacies of the letter forms and offer many more weights and widths.
Learn about choosing typefaces that have optical sizes.

![The word hello at a small optical size overlaid over the word hello at a large o](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmaecgvtl-17.png?alt=media)

![The words “massive” and “tiny” with optical sizes that match their type size.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmadru5uv-18.png?alt=media)

![Two paragraphs of text set with an optical size larger than the type size.](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fm3%2Fimages%2Fmaechab8-19.png?alt=media)
