# Easing and duration

> 来源：https://m3.material.io/motion-easing-and-duration
> 官方更新时间：2026-12-09T15:59:20.260Z
> 快照：latest

Easing and duration create responsive and expressive motion

## Applying easing & duration

star
Note:
In the expressive update, components and motion now use the motion physics system, which uses springs. Products should migrate to the new system. The easing and duration system is still used for transitions and can be used by teams that haven't yet updated to M3 Expressive, but is no longer maintained.

Easing & duration system

The easing and duration system uses those two parameters to define how motion moves and feels. Easing determines how long it takes for objects to start and stop moving, defined by a curve, and duration determines the overall time of the animation.

Suggested easing & duration pairs

Choosing the right combination of easing and duration can be complicated. As a simple starting point, these are sensible defaults that will work for most transitions.

Easing DurationTransition type
Emphasized500msBegin and end on screen
Emphasized decelerate400msEnter the screen
Emphasized accelerate200msExit the screen
Standard300msBegin and end on screen
Standard decelerate250msEnter the screen
Standard accelerate
200msExit the screen

Easing

In the physical world, objects don’t start or stop instantaneously. Instead, they take time to speed up and slow down. Transitions without easing look stiff and mechanical, while a transition with easing appears more natural.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo5kg57-GM3-Styles-Motion-EasingAndDuration-1-v01.mp4?alt=media

Compared to the utilitarian style of M2, M3 easing is more expressive. Transitions have snappy take offs and very soft landings. 
Durations are slightly longer compared to M2. This gives transitions time to come to a gentle rest without feeling abrupt.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo5kzx8-GM3-Styles-Motion-EasingAndDuration-2-v01.mp4?alt=media

Choosing an easing set

The emphasized easing set is recommended for most transitions to capture the style of M3.
The standard easing set can be used for small utility focused transitions that need to be quick. The standard set is also a fallback for platforms that don't support emphasized easing, like iOS and web.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo5meuq-04%20-%20Emphasized%20easing.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo5ncde-GM3-Styles-Motion-EasingAndDuration-3-2-v01.mp4?alt=media

Choosing an easing type
Easing types are chosen based on how a transition moves in relation to the screen.

Begin & end on screen
These transitions use emphasized easing. It speeds up quickly and then comes to a gentle rest in order to emphasize the end of the transition.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo5oi36-01%20-%20Start%20and%20End%20on%20screen_1.mp4?alt=media

Enter the screen
These transitions use emphasized decelerate easing. It begins at peak velocity then comes to a gentle rest.

Exit the screen permanently
These transitions use emphasized accelerate easing. It begins at rest and ends at peak velocity. By ending at peak velocity, it gives the impression the exiting component cannot be retrieved.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo5p261-02%20-%20Enter%20and%20Exit%20the%20screen.mp4?alt=media

Exit the screen temporarily
These transitions use emphasized easing. By ending at rest just off screen, it gives the impression the exiting component can be retrieved.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo5po4q-03%20-%20Exit%20Temporarily.mp4?alt=media

Duration

Transitions shouldn’t be jarringly fast or so slow that people feel as though they’re waiting. The right combination of duration and easing produces smooth and responsive transitions.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo5s08u-05%20-%20Duration%20-%20Do%202.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo5r2t6-04%20-%20Duration%20-%20Dont%202.mp4?alt=media

Choosing a duration
Durations are chosen based on these criteria:

Transition size
Transitions that cover small areas of the screen have short durations. Those that traverse large areas have long durations. Scaling duration with the size of a transition area gives a consistent sense of speed.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo7qkkx-06%20-%20Small%20area%202.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo7qvzl-08%20-%20Large%20area%202.mp4?alt=media

Enter vs. exit transitions
Transitions that exit, dismiss, or collapse an element use shorter durations. Exit transitions are faster because they require less attention than a person’s next task.
Transitions that enter or remain persistent on the screen use longer durations. This helps people focus attention on what's new on screen.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo7rtzk-09%20-%20Enter%20Exit.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo7sfc7-10%20-%20Enter%20Exit.mp4?alt=media

## Tokens & specs

star
Note:
In the expressive update, components and motion now use the motion physics system, which uses springs. Products should migrate to the new system. The easing and duration system is still used for transitions and can be used by teams that haven't yet updated to M3 Expressive, but is no longer maintained.

Tokens

Motion easing and duration can be implemented using easing and duration tokens. Learn more about design tokens

Easing

Emphasized easing set
This set is the most common because it captures the expressive style of M3.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo7ug8i-GM3-Styles-Motion-Easing_Duration-Tokens-1-1-v01.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo7uv91-GM3-Styles-Motion-Easing_Duration-Tokens-1-2-v01.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo7v6ah-GM3-Styles-Motion-Easing_Duration-Tokens-1-3-v01.mp4?alt=media

Info/Platform
Emphasized
Emphasized decelerate
Emphasized accelerate

Token
md.sys.motion.easing.emphasized
md.sys.motion.easing.emphasized.decelerate
md.sys.motion.easing.emphasized.accelerate

Android
pathInterpolator(M 0,0 C 0.05, 0, 0.133333, 0.06, 0.166666, 0.4 C 0.208333, 0.82, 0.25, 1, 1, 1)

PathInterpolator(0.05f, 0.7f, 0.1f, 1f)
PathInterpolator(0.3f, 0f, 0.8f, 0.15f)

CSS
N/A (Use standard as a fallback)
cubic-bezier(0.05, 0.7, 0.1, 1.0)
cubic-bezier(0.3, 0.0, 0.8, 0.15)

Flutter
easeInOutCubicEmphasized
Cubic(0.05, 0.7, 0.1, 1.0);
Cubic(0.3, 0.0, 0.8, 0.15);

iOS
N/A (Use standard as a fallback)
ControlPoints:0.05f:0.7f:0.1f:1.0f];
ControlPoints:0.3f:0.0f:0.8f:0.15f];

After Effects
Use After Effects easing panel (download)

Standard easing set
This set is used for simple, small, or utility-focused transitions.

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo7vu4c-GM3-Styles-Motion-Easing_Duration-Tokens-2-1-v01.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo7w7mt-GM3-Styles-Motion-Easing_Duration-Tokens-2-2-v01.mp4?alt=media

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo7wjde-GM3-Styles-Motion-Easing_Duration-Tokens-2-3-v01.mp4?alt=media

Standard
Standard decelerate
Standard accelerate

Token
md.sys.motion.easing.standard
md.sys.motion.easing.standard.decelerate
md.sys.motion.easing.standard.accelerate

Android
PathInterpolator(0.2f, 0f, 0f, 1f)
PathInterpolator(0f, 0f, 0f, 1f)
PathInterpolator(0.3f, 0f, 1f, 1f)

CSS
cubic-bezier(0.2, 0.0, 0, 1.0);
cubic-bezier(0, 0, 0, 1);
cubic-bezier(0.3, 0, 1, 1);

Flutter
Cubic(0.2, 0.0, 0, 1.0);
Cubic(0, 0, 0, 1);
Cubic(0.3, 0, 1, 1);

iOS
ControlPoints:0.2f:0.0f:0.0f:1.0f

ControlPoints:0.0f:0.0f:0.0f:1.0f
ControlPoints:0.3f:0.0f:1.0f:1.0f];

After Effects
Use After Effects easing panel (download)

Duration

Short durations
These are used for small utility-focused transitions.

TokenValue
md.sys.motion.duration.short150ms
md.sys.motion.duration.short2100ms
md.sys.motion.duration.short3150ms
md.sys.motion.duration.short4200ms

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo7xbhz-GM3-Styles-Motion-Easing_Duration-Tokens-3-v01.mp4?alt=media

Medium durations
These are used for transitions that traverse a medium area of the screen.

TokenValue
md.sys.motion.duration.medium1250ms
md.sys.motion.duration.medium2300ms
md.sys.motion.duration.medium3350ms
md.sys.motion.duration.medium4400ms

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo7xucu-GM3-Styles-Motion-Easing_Duration-Tokens-4-v01.mp4?alt=media

Long durations
These durations are often paired with emphasized easing. They're used for large expressive transitions.

TokenValue
md.sys.motion.duration.long1450ms
md.sys.motion.duration.long2500ms
md.sys.motion.duration.long3550ms
md.sys.motion.duration.long4600ms

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo7ysp0-GM3-Styles-Motion-Easing_Duration-Tokens-5-v01.mp4?alt=media

Extra-long durations
Though rare, some transitions use durations above 600ms. These are usually used for ambient transitions that don't involve user input.

TokenValue
md.sys.motion.duration.extra-long1700ms
md.sys.motion.duration.extra-long2800ms
md.sys.motion.duration.extra-long3900ms
md.sys.motion.duration.extra-long41000ms

[视频] https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flxo7z9jk-GM3-Styles-Motion-Easing_Duration-Tokens-6-v01.mp4?alt=media
