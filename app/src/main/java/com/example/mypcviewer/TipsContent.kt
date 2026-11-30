package com.example.mypcviewer

// A single tip. Tapping it opens a Bottom Sheet showing this data.
data class Tip(
    val title: String,
    val whyUseful: String,
    val howTo: List<String>,
    val important: String,
    val extraTip: String
)

// A category of tips shown on the Tips screen (e.g. "Care", "Performance").
data class TipCategoryData(
    val title: String,
    val tips: List<Tip>
)

// This object is the single source of truth for everything shown on the
// Tips screen. TipsFragment.kt only knows how to turn this data into
// views on screen - it never needs to change when content changes.
//
// TO ADD A NEW CATEGORY: add one more TipCategoryData(...) entry below.
// TO ADD A NEW TIP: add one more Tip(...) inside a category's list.
// Neither change requires touching any layout file or Fragment code.
object TipsContent {

    val categories: List<TipCategoryData> = listOf(

        TipCategoryData(
            title = "Care",
            tips = listOf(
                Tip(
                    title = "Keep Windows Updated",
                    whyUseful = "Updates fix security issues and bugs, keeping your computer safer and more stable.",
                    howTo = listOf(
                        "Open Settings",
                        "Go to Windows Update",
                        "Click \"Check for updates\"",
                        "Install any updates found"
                    ),
                    important = "Always save your work before installing updates, since your PC may restart automatically.",
                    extraTip = "Set updates to install outside your work hours to avoid interruptions."
                ),
                Tip(
                    title = "Use a Surge Protector",
                    whyUseful = "A surge protector shields your PC from sudden power spikes that can damage components.",
                    howTo = listOf(
                        "Plug your PC's power cable into a surge protector",
                        "Plug the surge protector into the wall outlet",
                        "Avoid plugging your PC directly into the wall"
                    ),
                    important = "A power strip is not the same as a surge protector - check the product label to confirm.",
                    extraTip = "Consider a UPS (battery backup) if you experience frequent power outages."
                ),
                Tip(
                    title = "Backup Important Files",
                    whyUseful = "Backups protect your files from being lost due to hardware failure, mistakes, or malware.",
                    howTo = listOf(
                        "Choose a backup method (external drive or cloud storage)",
                        "Copy your important folders to that location",
                        "Repeat regularly, or set up automatic backups"
                    ),
                    important = "Keep at least one backup copy in a different physical location or in the cloud.",
                    extraTip = "Cloud services like OneDrive or Google Drive can back up files automatically."
                ),
                Tip(
                    title = "Avoid Overheating",
                    whyUseful = "Excessive heat can slow down your PC and shorten the lifespan of its components.",
                    howTo = listOf(
                        "Keep your PC in a well-ventilated area",
                        "Make sure air vents are not blocked",
                        "Clean dust from fans and filters regularly"
                    ),
                    important = "Never place a laptop on a soft surface like a bed, as it blocks the air vents.",
                    extraTip = "A laptop cooling pad can help if you often use it on soft surfaces."
                ),
                Tip(
                    title = "Replace Thermal Paste When Necessary",
                    whyUseful = "Thermal paste dries out over the years, making CPU cooling less effective.",
                    howTo = listOf(
                        "Notice if temperatures are rising over time with no other cause",
                        "Consider replacing thermal paste every 2-4 years",
                        "If unsure, ask a professional to do this for you"
                    ),
                    important = "Opening your PC and handling the CPU cooler requires care - unplug the PC first.",
                    extraTip = "This is optional maintenance, mostly useful for older or heavily used PCs."
                )
            )
        ),

        TipCategoryData(
            title = "Performance",
            tips = listOf(
                Tip(
                    title = "Disable Startup Apps",
                    whyUseful = "Fewer apps launching at startup means your PC boots and becomes usable faster.",
                    howTo = listOf(
                        "Open Task Manager (Ctrl + Shift + Esc)",
                        "Go to the \"Startup apps\" tab",
                        "Disable apps you don't need running at startup"
                    ),
                    important = "Don't disable startup items you don't recognize, like antivirus software.",
                    extraTip = "Focus on disabling apps you rarely use daily, not system-critical ones."
                ),
                Tip(
                    title = "Basic Windows Debloat",
                    whyUseful = "Removing unused pre-installed apps frees up storage and can reduce background activity.",
                    howTo = listOf(
                        "Open Settings",
                        "Go to Apps",
                        "Review the list and uninstall apps you never use"
                    ),
                    important = "Avoid uninstalling apps you don't recognize, as some are needed by Windows itself.",
                    extraTip = "When in doubt, disable an app instead of uninstalling it, if that option exists."
                ),
                Tip(
                    title = "Keep SSD Free Space",
                    whyUseful = "SSDs perform best with some free space available - a very full drive can slow down noticeably.",
                    howTo = listOf(
                        "Open File Explorer",
                        "Check your SSD's used space in Properties",
                        "Delete unused files or move them to another drive"
                    ),
                    important = "Try to keep at least 10-15% of your SSD's total space free.",
                    extraTip = "Windows' built-in \"Storage Sense\" can automatically clean up temporary files."
                ),
                Tip(
                    title = "Update Graphics Drivers",
                    whyUseful = "Updated GPU drivers improve compatibility, stability, and often performance in games and apps.",
                    howTo = listOf(
                        "Identify your GPU brand (from the MyPC hardware info)",
                        "Visit the manufacturer's website (NVIDIA, AMD, or Intel)",
                        "Download and install the latest driver for your GPU"
                    ),
                    important = "Only download drivers from the official manufacturer's website.",
                    extraTip = "Restart your PC after installing a new graphics driver."
                ),
                Tip(
                    title = "Monitor CPU & RAM Usage",
                    whyUseful = "Watching usage helps you spot programs that are slowing your PC down unexpectedly.",
                    howTo = listOf(
                        "Open Task Manager (Ctrl + Shift + Esc)",
                        "Go to the \"Processes\" tab",
                        "Sort by CPU or Memory to see what's using the most resources"
                    ),
                    important = "Occasional high usage is normal - only worry if it stays high with nothing running.",
                    extraTip = "The MyPC app itself can help you check your total installed RAM and CPU details."
                )
            )
        ),

        TipCategoryData(
            title = "Maintenance",
            tips = listOf(
                Tip(
                    title = "Clean Your PC Regularly",
                    whyUseful = "Dust buildup can trap heat and make fans work harder, reducing performance over time.",
                    howTo = listOf(
                        "Turn off and unplug your PC",
                        "Use compressed air to blow dust out of vents and fans",
                        "Do this every few months, more often in dusty environments"
                    ),
                    important = "Never use a vacuum cleaner directly on internal components - it can cause static damage.",
                    extraTip = "Clean in a well-ventilated area to avoid breathing in dust."
                ),
                Tip(
                    title = "Clean Dust Filters",
                    whyUseful = "Dust filters block debris from entering the case, but they get clogged and need cleaning too.",
                    howTo = listOf(
                        "Locate your case's dust filters (usually front, top, or bottom)",
                        "Remove them following your case's manual",
                        "Rinse or brush off dust, then let them dry fully before reinstalling"
                    ),
                    important = "Make sure filters are completely dry before putting them back in the case.",
                    extraTip = "Clean filters more often than the internal components, since they clog up fastest."
                ),
                Tip(
                    title = "Check Fan Operation",
                    whyUseful = "A fan that stops spinning can lead to overheating and potential hardware damage.",
                    howTo = listOf(
                        "Open the side panel of your PC (while powered off)",
                        "Turn the PC on and visually check that all fans are spinning",
                        "Listen for unusual grinding or rattling noises"
                    ),
                    important = "If a fan isn't spinning or sounds unusual, consider replacing it soon.",
                    extraTip = "Software like HWiNFO can show fan speeds without opening the case."
                ),
                Tip(
                    title = "Monitor Temperatures",
                    whyUseful = "Keeping an eye on temperatures helps you catch cooling problems before they cause damage.",
                    howTo = listOf(
                        "Install a monitoring tool (such as HWiNFO or similar)",
                        "Check CPU and GPU temperatures while idle and under load",
                        "Compare them to your hardware's normal operating range"
                    ),
                    important = "Consistently high temperatures under light use can indicate a cooling problem.",
                    extraTip = "Case fans and airflow direction matter just as much as the CPU cooler itself."
                ),
                Tip(
                    title = "Check SSD Health",
                    whyUseful = "SSDs can wear out over time - checking their health helps you plan a replacement before failure.",
                    howTo = listOf(
                        "Install a drive health tool (such as CrystalDiskInfo)",
                        "Check the drive's health status and remaining lifespan",
                        "Back up your data if health shows warning signs"
                    ),
                    important = "A sudden drop in SSD health status should not be ignored - back up data right away.",
                    extraTip = "Keeping some free space on your SSD also helps it last longer."
                )
            )
        )
    )
}
