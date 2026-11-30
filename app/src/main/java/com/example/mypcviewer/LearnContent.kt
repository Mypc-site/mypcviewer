package com.example.mypcviewer

// Represents one short article shown inside a category
// (e.g. "What is a CPU?" with a 2-3 line explanation).
data class LearnArticle(
    val title: String,
    val description: String
)

// Represents one category shown on the Learn screen (e.g. "CPU", "Storage").
// Each category has an icon and a list of articles.
data class LearnCategory(
    val title: String,
    val iconRes: Int,
    val articles: List<LearnArticle>
)

// This object is the single source of truth for everything shown on the
// Learn screen. LearnFragment.kt only knows how to turn this data into
// views on screen - it never needs to change when content changes.
//
// TO ADD A NEW CATEGORY: add one more LearnCategory(...) entry to the list below.
// TO ADD A NEW ARTICLE: add one more LearnArticle(...) inside a category's list.
// Neither change requires touching any layout file or the Fragment code.
object LearnContent {

    val categories: List<LearnCategory> = listOf(

        LearnCategory(
            title = "CPU",
            iconRes = R.drawable.ic_learn_cpu,
            articles = listOf(
                LearnArticle(
                    "What is a CPU?",
                    "The CPU is the main processor of your computer. It executes instructions, performs calculations, and coordinates the work of all hardware components."
                ),
                LearnArticle(
                    "Ryzen vs Intel",
                    "AMD Ryzen and Intel are the two main CPU makers for personal computers. Both offer strong performance - the best choice depends on your budget and needs."
                ),
                LearnArticle(
                    "Cores and Threads",
                    "Cores are physical processing units inside the CPU. Threads let each core handle more than one task at a time, improving multitasking performance."
                )
            )
        ),

        LearnCategory(
            title = "Motherboard",
            iconRes = R.drawable.ic_learn_motherboard,
            articles = listOf(
                LearnArticle(
                    "What is a Motherboard?",
                    "The motherboard connects every component of your computer together, letting the CPU, RAM, storage, and other parts communicate with each other."
                ),
                LearnArticle(
                    "CPU Socket",
                    "The CPU socket is where the processor physically plugs into the motherboard. Different CPU brands and generations use different socket types."
                ),
                LearnArticle(
                    "PCI Express Slots",
                    "PCI Express slots let you add expansion cards to your PC, such as graphics cards, sound cards, or extra storage controllers."
                )
            )
        ),

        LearnCategory(
            title = "Memory (RAM)",
            iconRes = R.drawable.ic_learn_ram,
            articles = listOf(
                LearnArticle(
                    "What is RAM?",
                    "RAM is short-term memory the computer uses to store data it's actively working with. More RAM generally means smoother multitasking."
                ),
                LearnArticle(
                    "DDR4 vs DDR5",
                    "DDR5 is the newer memory standard, offering higher speeds and better efficiency than DDR4, though it usually costs more."
                ),
                LearnArticle(
                    "Dual Channel",
                    "Using two matching RAM sticks instead of one lets the CPU access memory faster, thanks to a wider data path."
                )
            )
        ),

        LearnCategory(
            title = "Graphics",
            iconRes = R.drawable.ic_learn_gpu,
            articles = listOf(
                LearnArticle(
                    "What is a GPU?",
                    "The GPU (Graphics Processing Unit) renders images, video, and 3D graphics, taking that workload off the CPU."
                ),
                LearnArticle(
                    "Integrated GPU (iGPU)",
                    "An integrated GPU is built directly into the CPU. It's efficient and works well for everyday tasks, but is less powerful than a dedicated GPU."
                ),
                LearnArticle(
                    "Dedicated GPU",
                    "A dedicated GPU is a separate graphics card with its own memory, offering much better performance for gaming and creative work."
                )
            )
        ),

        LearnCategory(
            title = "Storage",
            iconRes = R.drawable.ic_learn_storage,
            articles = listOf(
                LearnArticle(
                    "HDD vs SSD",
                    "HDDs use spinning disks and are slower but cheaper per GB. SSDs use flash memory and are much faster, with no moving parts."
                ),
                LearnArticle(
                    "SATA vs NVMe",
                    "SATA is an older, slower connection standard. NVMe drives connect more directly to the system, offering much higher speeds."
                ),
                LearnArticle(
                    "M.2 SSD",
                    "M.2 is a small, compact form factor for SSDs that plugs directly into the motherboard, without needing cables."
                )
            )
        ),

        LearnCategory(
            title = "Power Supply",
            iconRes = R.drawable.ic_learn_psu,
            articles = listOf(
                LearnArticle(
                    "What is a PSU?",
                    "The Power Supply Unit (PSU) converts electricity from the wall outlet into the power your PC's components need to run."
                ),
                LearnArticle(
                    "Wattage",
                    "Wattage measures how much power a PSU can deliver. Your PC needs a PSU with enough wattage to safely power all its components."
                ),
                LearnArticle(
                    "80 Plus Certification",
                    "80 Plus is a certification that rates how efficiently a PSU converts power, reducing wasted energy and heat."
                )
            )
        ),

        LearnCategory(
            title = "Cooling",
            iconRes = R.drawable.ic_learn_cooling,
            articles = listOf(
                LearnArticle(
                    "Air Cooler",
                    "Air coolers use a metal heatsink and fan to pull heat away from the CPU and release it into the surrounding air."
                ),
                LearnArticle(
                    "Liquid Cooler",
                    "Liquid coolers use a pump and liquid coolant to move heat away from the CPU, often providing strong cooling for high-performance systems."
                ),
                LearnArticle(
                    "Thermal Paste",
                    "Thermal paste fills tiny gaps between the CPU and its cooler, helping heat transfer efficiently between the two surfaces."
                )
            )
        ),

        LearnCategory(
            title = "Operating System",
            iconRes = R.drawable.ic_learn_os,
            articles = listOf(
                LearnArticle(
                    "Windows",
                    "Windows is Microsoft's operating system, the most widely used platform for personal computers."
                ),
                LearnArticle(
                    "Drivers",
                    "Drivers are small programs that let the operating system communicate correctly with your hardware components."
                ),
                LearnArticle(
                    "BIOS vs UEFI",
                    "BIOS and UEFI are firmware that start your computer before the operating system loads. UEFI is the modern replacement for the older BIOS standard."
                )
            )
        ),

        LearnCategory(
            title = "Networking",
            iconRes = R.drawable.ic_learn_network,
            articles = listOf(
                LearnArticle(
                    "Ethernet",
                    "Ethernet is a wired networking standard that connects your PC to a router or modem using a cable, for a stable connection."
                ),
                LearnArticle(
                    "Wi-Fi",
                    "Wi-Fi lets your PC connect to a network wirelessly, offering convenience at the cost of some speed and stability compared to Ethernet."
                ),
                LearnArticle(
                    "DNS",
                    "DNS translates website names (like google.com) into the numeric addresses computers use to find each other on the internet."
                )
            )
        )
    )
}
