package com.example.mypcviewer

// A single common problem. Tapping it opens a Bottom Sheet showing this data.
data class Problem(
    val title: String,
    val whatsHappening: String,
    val howToFix: List<String>,
    val important: String,
    val whenToSeekHelp: String
)

// A category of problems shown on the Basic Problems screen
// (e.g. "Screen & Display", "Performance").
data class ProblemCategoryData(
    val title: String,
    val problems: List<Problem>
)

// This object is the single source of truth for everything shown on the
// Basic Problems screen. BasicProblemsFragment.kt only knows how to turn
// this data into views on screen - it never needs to change when content
// changes.
//
// TO ADD A NEW CATEGORY: add one more ProblemCategoryData(...) below.
// TO ADD A NEW PROBLEM: add one more Problem(...) inside a category's list.
// Neither change requires touching any layout file or Fragment code.
object BasicProblemsContent {

    val categories: List<ProblemCategoryData> = listOf(

        ProblemCategoryData(
            title = "Screen & Display",
            problems = listOf(
                Problem(
                    title = "Black Screen on Startup",
                    whatsHappening = "The PC turns on (fans spin, lights are on) but nothing appears on the monitor.",
                    howToFix = listOf(
                        "Check that the monitor cable is firmly connected on both ends",
                        "Make sure the monitor itself is powered on and set to the right input",
                        "If you have integrated and dedicated graphics, try connecting to the other one",
                        "Restart the PC and watch for any lights or beeps"
                    ),
                    important = "Avoid opening the case while the PC is plugged in - unplug it first if you need to check cables inside.",
                    whenToSeekHelp = "If the screen stays black after trying different cables and ports, this may be a hardware issue worth professional diagnosis."
                ),
                Problem(
                    title = "Screen Freezes Randomly",
                    whatsHappening = "The image on screen stops updating, even though the PC may still be running in the background.",
                    howToFix = listOf(
                        "Wait a few seconds - it may just be a temporary slowdown",
                        "Try pressing Ctrl + Alt + Delete to see if that responds",
                        "If nothing responds, hold the power button to force a restart",
                        "Update your graphics driver after restarting"
                    ),
                    important = "Forcing a restart can cause you to lose unsaved work - only do this if the PC is truly unresponsive.",
                    whenToSeekHelp = "If freezes happen very often, it could point to a driver, overheating, or hardware problem worth investigating further."
                ),
                Problem(
                    title = "Wrong Screen Resolution",
                    whatsHappening = "Text and icons look too big, too small, or blurry compared to what you're used to.",
                    howToFix = listOf(
                        "Right-click on the desktop and choose Display Settings",
                        "Look for \"Display resolution\"",
                        "Select the option marked \"(Recommended)\" for your monitor"
                    ),
                    important = "Choosing a resolution far from your monitor's native one can make everything look stretched or blurry.",
                    whenToSeekHelp = "If the recommended resolution isn't available, your graphics driver may need to be updated."
                ),
                Problem(
                    title = "Flickering Screen",
                    whatsHappening = "The screen brightness or image flashes or blinks unexpectedly.",
                    howToFix = listOf(
                        "Check that the monitor cable is fully plugged in on both ends",
                        "Try a different cable or port if one is available",
                        "Update your graphics driver",
                        "Check Display Settings for the refresh rate and try a standard value like 60Hz"
                    ),
                    important = "A loose cable is one of the most common causes - always check that first before assuming a hardware fault.",
                    whenToSeekHelp = "If flickering continues with a different cable and updated drivers, the monitor or graphics card itself may need testing."
                )
            )
        ),

        ProblemCategoryData(
            title = "Performance",
            problems = listOf(
                Problem(
                    title = "Computer Running Slow",
                    whatsHappening = "Programs take longer than usual to open, and everything feels sluggish.",
                    howToFix = listOf(
                        "Open Task Manager (Ctrl + Shift + Esc) and check what's using CPU or Memory",
                        "Close programs you're not actively using",
                        "Restart the PC - this clears temporary slowdowns",
                        "Check available storage space, since a nearly full drive can slow things down"
                    ),
                    important = "Avoid closing processes you don't recognize in Task Manager, as some are needed by Windows.",
                    whenToSeekHelp = "If slowness continues after a restart and freeing up space, the hardware itself (RAM or storage) may need an upgrade."
                ),
                Problem(
                    title = "PC Freezes or Hangs",
                    whatsHappening = "The whole system stops responding to mouse or keyboard input for a period of time.",
                    howToFix = listOf(
                        "Wait about 30 seconds - some freezes resolve on their own",
                        "Try Ctrl + Alt + Delete to open the security screen",
                        "If nothing works, hold the power button for a few seconds to force shut down",
                        "Check Task Manager after restarting for anything using unusually high resources"
                    ),
                    important = "Forcing a shutdown should be a last resort, since it can lead to losing unsaved work.",
                    whenToSeekHelp = "Frequent hangs, especially under normal use, can indicate a deeper hardware or driver issue."
                ),
                Problem(
                    title = "Loud Fan Noise",
                    whatsHappening = "The PC's fans spin faster and louder than usual, even during light tasks.",
                    howToFix = listOf(
                        "Check that vents aren't blocked by dust, furniture, or objects",
                        "Clean dust from fans and filters if it's been a while",
                        "Check Task Manager for any program using high CPU unexpectedly",
                        "Make sure the PC is in a well-ventilated area"
                    ),
                    important = "Loud fans are often the PC's way of cooling itself under load - it's not always a problem by itself.",
                    whenToSeekHelp = "If fans are loud even when idle and cleaning doesn't help, a fan or cooler may need replacing."
                ),
                Problem(
                    title = "High CPU Usage",
                    whatsHappening = "Task Manager shows the CPU running near 100% even when you're not doing much.",
                    howToFix = listOf(
                        "Open Task Manager (Ctrl + Shift + Esc)",
                        "Go to the \"Processes\" tab and sort by CPU",
                        "Identify which program is using the most, and close it if unnecessary",
                        "Check for pending Windows updates, which can temporarily spike CPU usage"
                    ),
                    important = "Some background processes (like antivirus scans or updates) are expected to use high CPU temporarily.",
                    whenToSeekHelp = "If one unfamiliar process constantly uses high CPU, consider researching it before removing it, or asking someone with more experience."
                )
            )
        ),

        ProblemCategoryData(
            title = "Internet & Wi-Fi",
            problems = listOf(
                Problem(
                    title = "No Internet Connection",
                    whatsHappening = "Websites and apps fail to load, and Windows may show a \"No internet\" icon.",
                    howToFix = listOf(
                        "Check that other devices at home also have no internet (this points to the router/provider)",
                        "Restart your router and modem by unplugging them for 10 seconds",
                        "Restart your PC",
                        "Try connecting with a cable instead of Wi-Fi, if possible, to narrow down the cause"
                    ),
                    important = "If other devices also lose connection, the issue is likely with your router or internet provider, not your PC.",
                    whenToSeekHelp = "If only your PC has no internet while other devices work fine, and restarting doesn't help, contact your internet provider or a technician."
                ),
                Problem(
                    title = "Slow Internet Speed",
                    whatsHappening = "Pages take a long time to load, or videos keep buffering.",
                    howToFix = listOf(
                        "Move closer to your Wi-Fi router if you're using a wireless connection",
                        "Close other devices or apps that may be using a lot of bandwidth",
                        "Restart your router",
                        "Run an internet speed test to compare with what your provider promises"
                    ),
                    important = "Speed can vary depending on the time of day and how many devices are connected at once.",
                    whenToSeekHelp = "If speed test results are consistently far below what you're paying for, contact your internet provider."
                ),
                Problem(
                    title = "Wi-Fi Keeps Disconnecting",
                    whatsHappening = "Your PC connects to Wi-Fi but loses the connection every few minutes.",
                    howToFix = listOf(
                        "Update your Wi-Fi adapter driver",
                        "Move closer to the router to rule out signal issues",
                        "Forget the Wi-Fi network in Settings, then reconnect and re-enter the password",
                        "Restart the router"
                    ),
                    important = "Interference from other electronics (microwaves, other routers) can sometimes cause repeated disconnects.",
                    whenToSeekHelp = "If disconnects continue on every network you try, the Wi-Fi adapter itself may be failing."
                ),
                Problem(
                    title = "Can't Connect to Wi-Fi Network",
                    whatsHappening = "Your PC either doesn't see the Wi-Fi network, or fails when trying to connect to it.",
                    howToFix = listOf(
                        "Make sure Wi-Fi is turned on in Windows Settings",
                        "Double-check you're entering the correct password",
                        "Restart the PC and the router",
                        "Try \"Forget\" the network and connecting again from scratch"
                    ),
                    important = "Double-check for similarly named networks (like a 2.4GHz and 5GHz version) - you may be trying to join the wrong one.",
                    whenToSeekHelp = "If your PC can't see any Wi-Fi networks at all, the Wi-Fi adapter or its driver may need attention."
                )
            )
        ),

        ProblemCategoryData(
            title = "Sound & Audio",
            problems = listOf(
                Problem(
                    title = "No Sound at All",
                    whatsHappening = "Nothing plays through your speakers or headphones, even at full volume.",
                    howToFix = listOf(
                        "Check that the volume isn't muted or set to 0",
                        "Make sure the correct playback device is selected in Windows Sound Settings",
                        "Check that speakers/headphones are properly plugged in",
                        "Restart the PC"
                    ),
                    important = "If using headphones, make sure they're plugged into the correct port (some PCs have separate mic and headphone jacks).",
                    whenToSeekHelp = "If sound doesn't return after these steps, the audio driver or the sound hardware itself may need attention."
                ),
                Problem(
                    title = "Microphone Not Working",
                    whatsHappening = "Other people can't hear you in calls, or recording apps show no audio input.",
                    howToFix = listOf(
                        "Check Windows Settings > Privacy > Microphone, and make sure apps are allowed access",
                        "Make sure the correct microphone is selected as the input device",
                        "Check the physical mute button or switch, if your microphone has one",
                        "Test the microphone in a different app to rule out an app-specific issue"
                    ),
                    important = "Some apps need microphone permission granted individually, separate from the general Windows setting.",
                    whenToSeekHelp = "If the microphone doesn't work in any app after checking permissions, it may be a hardware or driver problem."
                ),
                Problem(
                    title = "Sound Cutting Out",
                    whatsHappening = "Audio plays but randomly stutters, crackles, or cuts out for a moment.",
                    howToFix = listOf(
                        "Update your audio driver",
                        "Try a different pair of speakers or headphones to rule out the hardware",
                        "Check if the issue happens with Bluetooth audio specifically, which can be affected by interference",
                        "Restart the PC"
                    ),
                    important = "Bluetooth audio issues are often caused by interference or distance, not necessarily the PC itself.",
                    whenToSeekHelp = "If cutting out happens with wired audio too, after driver updates, the sound card may need testing."
                ),
                Problem(
                    title = "Wrong Audio Output Device",
                    whatsHappening = "Sound plays through the wrong device, like a monitor's speakers instead of your headphones.",
                    howToFix = listOf(
                        "Right-click the speaker icon in the taskbar",
                        "Choose \"Sound settings\" or \"Choose your output device\"",
                        "Select the correct device from the list"
                    ),
                    important = "Windows sometimes switches audio output automatically when a new device is connected.",
                    whenToSeekHelp = "If the correct device isn't showing up in the list at all, check that it's properly connected or paired."
                )
            )
        ),

        ProblemCategoryData(
            title = "Mouse & Keyboard",
            problems = listOf(
                Problem(
                    title = "Mouse Not Responding",
                    whatsHappening = "The mouse cursor doesn't move, or clicks don't register.",
                    howToFix = listOf(
                        "Try a different USB port",
                        "If wireless, check or replace the batteries",
                        "Try the mouse on another PC to check if the mouse itself is the problem",
                        "Restart the PC"
                    ),
                    important = "For wireless mice, make sure the USB receiver (if any) is plugged in directly, not through a hub.",
                    whenToSeekHelp = "If the mouse doesn't work on another PC either, it likely needs to be replaced."
                ),
                Problem(
                    title = "Keyboard Not Typing Correctly",
                    whatsHappening = "Some keys don't respond, type the wrong character, or repeat unexpectedly.",
                    howToFix = listOf(
                        "Check Windows Settings > Time & Language > Language, to confirm the correct keyboard layout is selected",
                        "Try the keyboard in a different USB port",
                        "Clean around and under the keys if physically stuck",
                        "Test the keyboard on another PC if possible"
                    ),
                    important = "A wrong keyboard layout setting is a very common cause of keys \"typing the wrong letter.\"",
                    whenToSeekHelp = "If specific keys are physically unresponsive even after cleaning, the keyboard may need repair or replacement."
                ),
                Problem(
                    title = "Wireless Mouse/Keyboard Not Connecting",
                    whatsHappening = "A wireless mouse or keyboard doesn't pair with the PC, or keeps disconnecting.",
                    howToFix = listOf(
                        "Check or replace the batteries",
                        "Make sure the device is turned on (many have a physical power switch)",
                        "Re-pair the device by following the manufacturer's pairing steps",
                        "Try a different USB port for the receiver, if applicable"
                    ),
                    important = "Low batteries are one of the most common causes of wireless devices acting unreliable before fully dying.",
                    whenToSeekHelp = "If re-pairing doesn't work with fresh batteries, the receiver or device itself may be faulty."
                ),
                Problem(
                    title = "Touchpad Not Working (Laptop)",
                    whatsHappening = "The laptop's built-in touchpad doesn't respond to touch or clicks.",
                    howToFix = listOf(
                        "Check for a touchpad on/off key (often combined with the function keys, look for a touchpad icon)",
                        "Go to Windows Settings > Bluetooth & devices > Touchpad, and confirm it's enabled",
                        "Restart the laptop",
                        "Update the touchpad driver"
                    ),
                    important = "Some laptops disable the touchpad automatically when an external mouse is connected.",
                    whenToSeekHelp = "If the touchpad remains unresponsive after these steps, it may need professional repair."
                )
            )
        ),

        ProblemCategoryData(
            title = "Startup Issues",
            problems = listOf(
                Problem(
                    title = "Computer Won't Turn On",
                    whatsHappening = "Pressing the power button does nothing at all - no lights, no fans, no sound.",
                    howToFix = listOf(
                        "Check that the power cable is firmly plugged in at both ends",
                        "Try a different power outlet",
                        "For laptops, try charging for at least 15-30 minutes before pressing power again",
                        "Check the power supply switch, if your PC's power supply has one, and make sure it's on"
                    ),
                    important = "Never open the power supply unit yourself - it can hold a charge even when unplugged.",
                    whenToSeekHelp = "If none of this brings any sign of life, the power supply or motherboard may need professional diagnosis."
                ),
                Problem(
                    title = "Stuck on Loading Screen",
                    whatsHappening = "The PC turns on and shows the Windows logo, but never finishes loading.",
                    howToFix = listOf(
                        "Wait a few extra minutes, since some updates take longer than usual",
                        "Force a restart by holding the power button, then try turning it on again",
                        "If it happens repeatedly, try booting into Safe Mode from the recovery options",
                        "Check for a recent hardware or software change that coincided with the issue"
                    ),
                    important = "Forcing a restart during an actual Windows update can cause further issues - only do this if it's clearly stuck for a long time.",
                    whenToSeekHelp = "If the PC repeatedly fails to get past this screen, consider getting help with Windows repair options."
                ),
                Problem(
                    title = "Blue Screen of Death (BSOD)",
                    whatsHappening = "The screen turns blue with an error message, and the PC restarts on its own.",
                    howToFix = listOf(
                        "Note down the error code or name shown on the blue screen, if visible",
                        "Restart the PC normally and see if it happens again",
                        "Update your drivers, especially graphics and chipset drivers",
                        "Check Windows Update for any pending system updates"
                    ),
                    important = "A single, one-time Blue Screen isn't necessarily serious - repeated occurrences are the real warning sign.",
                    whenToSeekHelp = "If Blue Screens happen frequently, especially with the same error code, it's worth getting help troubleshooting the specific cause."
                ),
                Problem(
                    title = "Computer Restarts Unexpectedly",
                    whatsHappening = "The PC suddenly reboots on its own, without you choosing to restart it.",
                    howToFix = listOf(
                        "Check if it happens during specific tasks (gaming, video, etc.), which can point to overheating",
                        "Make sure vents aren't blocked and fans are spinning normally",
                        "Update your graphics and chipset drivers",
                        "Check Windows Update for pending updates that might be forcing a restart"
                    ),
                    important = "Unexpected restarts during demanding tasks are a common sign of overheating or a power supply issue.",
                    whenToSeekHelp = "If restarts happen often, especially outside of heavy use, this is worth having checked by someone with hardware experience."
                )
            )
        )
    )
}
