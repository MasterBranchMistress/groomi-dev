package com.semestalabs.semestauikit.ui.templates.newsapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class News(
    val id: Int,
    val title: String,
    val category: String,
    val publishedAt: String,
    val authorName: String,
    val description: String,
    @DrawableRes val authorImage: Int,
    @DrawableRes val image: Int,
)

val newsList = listOf(
    News(
        id = 1,
        title = "Tech Giant Launches New AI-Powered Smartphone",
        category = "Technology",
        publishedAt = "2024-11-20",
        authorName = "Sophia Green",
        description = "A leading tech company has unveiled its latest AI-powered smartphone, a device poised to redefine the boundaries of mobile technology. With unparalleled machine learning capabilities, it adapts to user behavior, offering smart suggestions and efficient multitasking tools.\n\n" +
                "The smartphone's design also includes a state-of-the-art camera system, boasting AI-enhanced image processing that ensures stunning photographs in any lighting condition. Coupled with an advanced display, it provides an immersive visual experience.\n\n" +
                "Under the hood, the device features cutting-edge hardware optimized for lightning-fast performance, supporting intensive apps and seamless gameplay. Its long-lasting battery is complemented by AI-driven power management.\n\n" +
                "This launch represents a pivotal moment in consumer electronics, setting the stage for a new era of innovation and user convenience. Industry experts predict this device will lead to groundbreaking changes in smartphone usage patterns.",
        authorImage = R.drawable.sample_user_profile_05,
        image = R.drawable.sample_image_technology_news
    ),
    News(
        id = 2,
        title = "Global Leaders Discuss Climate Change at Summit",
        category = "World",
        publishedAt = "2024-11-18",
        authorName = "James Carter",
        description = "World leaders gathered at an international summit to confront the urgent challenges posed by climate change. The event saw spirited discussions on reducing global carbon emissions and adopting renewable energy sources.\n\n" +
                "Key agreements included new investments in green infrastructure and international collaborations to combat deforestation. These commitments are expected to mitigate the most severe impacts of global warming.\n\n" +
                "Experts presented compelling research on the economic and humanitarian benefits of addressing climate change. A growing consensus emphasized the moral and financial imperative of immediate action.\n\n" +
                "The summit ended with optimism as nations pledged to accelerate their efforts, inspiring hope for a more sustainable future. Stakeholders vowed to ensure accountability in fulfilling these promises.",
        authorImage = R.drawable.sample_user_profile_02,
        image = R.drawable.sample_image_climate_news
    ),
    News(
        id = 3,
        title = "Breakthrough in Cancer Research Announced",
        category = "Health",
        publishedAt = "2024-11-21",
        authorName = "Emily Wong",
        description = "Researchers have achieved a monumental breakthrough in the field of oncology, unveiling a treatment that targets cancer cells with unprecedented accuracy. This innovative approach minimizes harm to healthy cells, reducing side effects significantly.\n\n" +
                "The treatment involves a combination of advanced gene editing and targeted immunotherapy, providing a personalized approach tailored to each patient’s unique genetic profile. Early trials have shown remarkable success rates.\n\n" +
                "This development has the potential to revolutionize cancer treatment, offering hope to millions worldwide. Experts believe this marks the beginning of a new era in precision medicine.\n\n" +
                "Further studies are underway to validate these findings and expand their application to other cancer types. The global medical community has hailed this as a game-changing advancement.",
        authorImage = R.drawable.sample_user_profile_08,
        image = R.drawable.sample_image_cancer_news
    ),
    News(
        id = 4,
        title = "Historic Soccer Victory for Underdog Team",
        category = "Sports",
        publishedAt = "2024-11-22",
        authorName = "Alex Johnson",
        description = "In a stunning turn of events, an underdog soccer team emerged victorious in the championship final, overcoming overwhelming odds. The match was a nail-biting contest, with the team showcasing exceptional skill and teamwork.\n\n" +
                "Fans were captivated as the team’s defense held firm against a formidable opponent. A spectacular goal in the final minutes sealed their place in history, sparking celebrations across their home country.\n\n" +
                "This victory is being hailed as one of the greatest upsets in sports history. Players credited their success to relentless training, a supportive fan base, and an unwavering belief in their potential.\n\n" +
                "The triumph has inspired countless young athletes and reinforced the idea that with determination and grit, anything is possible. Media outlets worldwide are celebrating their extraordinary journey.",
        authorImage = R.drawable.sample_user_profile_07,
        image = R.drawable.sample_image_soccer_news
    ),
    News(
        id = 5,
        title = "New Fantasy Novel Tops Bestseller Charts",
        category = "Entertainment",
        publishedAt = "2024-11-15",
        authorName = "Laura Bennett",
        description = "A newly released fantasy novel has taken the literary world by storm, quickly rising to the top of bestseller charts worldwide. Its rich narrative and complex characters have captivated readers from diverse backgrounds.\n\n" +
                "The novel's world-building is particularly noteworthy, drawing readers into a realm filled with mythical creatures, ancient conflicts, and breathtaking landscapes. Many have praised the author’s ability to create a universe that feels both magical and relatable.\n\n" +
                "The book also touches on profound themes of identity, sacrifice, and the quest for justice, resonating deeply with audiences. This multi-layered storytelling approach has drawn critical acclaim from literary reviewers.\n\n" +
                "Fans are eagerly anticipating the possibility of sequels, with discussions about film adaptations already making waves in the entertainment industry. The book’s success is redefining the modern fantasy genre.",
        authorImage = R.drawable.sample_user_profile_03,
        image = R.drawable.sample_image_novel_news
    ),
    News(
        id = 6,
        title = "Revolutionary Electric Car Hits the Market",
        category = "Technology",
        publishedAt = "2024-11-19",
        authorName = "Michael Lee",
        description = "A revolutionary electric car has officially entered the market, earning widespread acclaim for its innovative features and commitment to sustainability. With a record-breaking driving range, the car is designed to address the range anxiety often associated with electric vehicles.\n\n" +
                "The car's sleek design combines aesthetics with aerodynamics, enhancing both its appearance and energy efficiency. Inside, the vehicle offers a futuristic user interface, complete with voice-activated controls and a suite of smart features.\n\n" +
                "The manufacturer has emphasized their commitment to eco-friendly production, utilizing recycled materials and renewable energy sources during manufacturing. This effort aligns with the growing consumer demand for environmentally responsible products.\n\n" +
                "Analysts believe this model could be a game-changer for the industry, accelerating the global transition to electric mobility. It stands as a symbol of innovation, blending cutting-edge technology with environmental consciousness.",
        authorImage = R.drawable.sample_user_profile_10,
        image = R.drawable.sample_image_car_news
    ),
    News(
        id = 7,
        title = "Art Exhibition Celebrates Modern Abstract Works",
        category = "Culture",
        publishedAt = "2024-11-17",
        authorName = "Rebecca Owens",
        description = "A new art exhibition featuring the works of prominent modern abstract artists has opened to critical acclaim. The showcase is a celebration of bold experimentation with color, form, and texture.\n\n" +
                "Visitors have described the experience as emotionally engaging and intellectually stimulating, as the pieces challenge conventional ideas of representation and storytelling. The exhibition encourages viewers to interpret meaning through personal reflection.\n\n" +
                "Curators have highlighted the historical and cultural significance of modern abstract art, showcasing its evolution and influence over the decades. Many pieces explore themes of identity, freedom, and the human condition.\n\n" +
                "The event has drawn large crowds and sparked lively discussions within the art community. It is expected to inspire a new generation of artists to push the boundaries of creativity.",
        authorImage = R.drawable.sample_user_profile_05,
        image = R.drawable.sample_image_art_news
    ),
    News(
        id = 8,
        title = "Groundbreaking Space Mission Explores Distant Planet",
        category = "Science",
        publishedAt = "2024-11-14",
        authorName = "Dr. Ethan Clarke",
        description = "In an extraordinary achievement, a robotic space probe has reached a distant planet, marking a milestone in the history of space exploration. This mission aims to gather crucial data about the planet’s geology and atmosphere.\n\n" +
                "Initial images and measurements suggest the planet has features unlike any previously observed, raising questions about its formation and history. Researchers are particularly excited about the potential discovery of water or organic molecules.\n\n" +
                "The success of the mission is a testament to decades of planning, innovation, and international collaboration among leading space agencies. It has also reignited public interest in space science and exploration.\n\n" +
                "As the probe continues its journey, scientists eagerly await further revelations that could expand our understanding of the universe and the possibilities of life beyond Earth.",
        authorImage = R.drawable.sample_user_profile_01,
        image = R.drawable.sample_image_space_news
    ),
    News(
        id = 9,
        title = "Breakthrough in Quantum Computing Achieved",
        category = "Technology",
        publishedAt = "2024-11-13",
        authorName = "Dr. Alan Prescott",
        description = "A team of researchers has achieved a groundbreaking milestone in quantum computing, developing a system capable of solving complex problems exponentially faster than traditional computers. This advancement is being hailed as a pivotal moment in computational science.\n\n" +
                "The new quantum computer utilizes innovative qubit architecture, dramatically improving error correction and stability. It opens doors to applications in fields such as cryptography, drug discovery, and artificial intelligence.\n\n" +
                "Experts predict that this leap in quantum technology could revolutionize industries by enabling tasks previously deemed impossible due to computational limitations. The potential to optimize supply chains, model molecular interactions, and enhance data encryption is immense.\n\n" +
                "As development continues, ethical considerations surrounding the technology's use are becoming a central focus. Governments and corporations are now discussing frameworks to ensure responsible deployment of this transformative innovation.",
        authorImage = R.drawable.sample_user_profile_06,
        image = R.drawable.sample_image_computer_news
    ),
    News(
        id = 10,
        title = "Wildlife Conservation Efforts Yield Positive Results",
        category = "Environment",
        publishedAt = "2024-11-16",
        authorName = "Natalie Rivers",
        description = "In a significant victory for wildlife conservation, recent efforts to protect endangered species have shown promising results. Population numbers of several at-risk animals, including tigers and rhinos, have started to recover.\n\n" +
                "Conservationists attribute this success to a combination of habitat restoration, anti-poaching measures, and community engagement. Local populations have played a crucial role by embracing eco-friendly practices and participating in conservation programs.\n\n" +
                "The initiatives have not only benefited wildlife but also brought economic opportunities to rural areas through eco-tourism and sustainable agriculture. This holistic approach is being studied as a model for similar projects worldwide.\n\n" +
                "While challenges remain, the progress achieved thus far serves as an inspiration to continue efforts toward protecting our planet’s biodiversity. Conservationists are calling for sustained funding and global cooperation to ensure these successes are not short-lived.",
        authorImage = R.drawable.sample_user_profile_09,
        image = R.drawable.sample_image_wildlife_news
    )
)
