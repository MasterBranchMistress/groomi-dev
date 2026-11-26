package com.semestalabs.semestauikit.ui.templates.recipesapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class Recipe(
    val id: Int,
    val title: String,
    val category: String,
    val timeToCook: String,
    val cookingLevel: String,
    val description: String,
    val ingredients: List<Ingredient>,
    val instructions: List<Instruction>,
    @DrawableRes val image: Int,
)

data class Ingredient(
    val name: String,
    val quantity: String,
    @DrawableRes val image: Int,
)

data class Instruction(
    val step: Int,
    val description: String,
)

val recipes = listOf(
    Recipe(
        id = 1,
        title = "Creamy Garlic Butter Shrimp Pasta",
        category = "Main Dish",
        timeToCook = "30 mins",
        cookingLevel = "Intermediate",
        description = "A decadent and flavorful pasta dish featuring tender shrimp sautéed in a rich " +
                "garlic butter sauce, combined with a creamy base and tossed with perfectly cooked pasta. " +
                "This recipe is ideal for a satisfying weeknight dinner or a special occasion meal, " +
                "offering a balance of elegance and comfort.",
        ingredients = listOf(
            Ingredient("Shrimp", "200g", R.drawable.sample_image_shrimp_ingredient),
            Ingredient("Pasta", "250g", R.drawable.sample_image_pasta_ingredient),
            Ingredient("Garlic", "3 cloves", R.drawable.sample_image_garlic_ingredient),
            Ingredient("Butter", "3 tbsp", R.drawable.sample_image_butter_ingredient),
            Ingredient("Tomato", "2 pieces", R.drawable.sample_image_tomato_ingredient),
            Ingredient("Parmesan Cheese", "1/4 cup", R.drawable.sample_image_parmesan_cheese_ingredient),
            Ingredient("Egg", "2 pieces", R.drawable.sample_image_egg_ingredient),
            Ingredient("Pepper", "to taste", R.drawable.sample_image_pepper_ingredient)
        ),
        instructions = listOf(
            Instruction(1, "Cook the pasta according to package instructions."),
            Instruction(2, "In a pan, melt butter and sauté garlic until fragrant."),
            Instruction(3, "Add shrimp and cook until pink."),
            Instruction(4, "Stir in heavy cream and Parmesan cheese."),
            Instruction(5, "Toss cooked pasta with the sauce. Serve warm.")
        ),
        image = R.drawable.sample_image_garlic_recipe
    ),
    Recipe(
        id = 2,
        title = "Classic Margherita Pizza",
        category = "Pizza",
        timeToCook = "20 mins",
        cookingLevel = "Easy",
        description = "A simple yet exquisite pizza that highlights the best of Italian flavors. " +
                "With a thin, crispy crust, tangy tomato sauce, fresh basil, and melted mozzarella " +
                "cheese, this dish is a celebration of traditional and fresh ingredients. Perfect " +
                "for pizza lovers seeking an authentic and delicious experience.",
        ingredients = listOf(
            Ingredient("Shrimp", "200g", R.drawable.sample_image_shrimp_ingredient),
            Ingredient("Pasta", "250g", R.drawable.sample_image_pasta_ingredient),
            Ingredient("Garlic", "3 cloves", R.drawable.sample_image_garlic_ingredient),
            Ingredient("Butter", "3 tbsp", R.drawable.sample_image_butter_ingredient),
            Ingredient("Tomato", "2 pieces", R.drawable.sample_image_tomato_ingredient),
            Ingredient("Parmesan Cheese", "1/4 cup", R.drawable.sample_image_parmesan_cheese_ingredient),
            Ingredient("Egg", "2 pieces", R.drawable.sample_image_egg_ingredient),
            Ingredient("Pepper", "to taste", R.drawable.sample_image_pepper_ingredient)
        ),
        instructions = listOf(
            Instruction(1, "Preheat the oven to 250°C (480°F)."),
            Instruction(2, "Spread tomato sauce on the pizza dough."),
            Instruction(3, "Top with mozzarella cheese and fresh basil leaves."),
            Instruction(4, "Drizzle with olive oil."),
            Instruction(5, "Bake for 10–12 minutes until crust is golden.")
        ),
        image = R.drawable.sample_image_pizza_recipe
    ),
    Recipe(
        id = 3,
        title = "Vegan Chocolate Avocado Mousse",
        category = "Dessert",
        timeToCook = "10 mins",
        cookingLevel = "Easy",
        description = "A luscious and silky dessert made with ripe avocados, rich cocoa powder, " +
                "and natural sweeteners like maple syrup. This guilt-free treat is not only healthy " +
                "but also indulgent, offering a vegan alternative to traditional chocolate mousse " +
                "without compromising on taste.",
        ingredients = listOf(
            Ingredient("Shrimp", "200g", R.drawable.sample_image_shrimp_ingredient),
            Ingredient("Pasta", "250g", R.drawable.sample_image_pasta_ingredient),
            Ingredient("Garlic", "3 cloves", R.drawable.sample_image_garlic_ingredient),
            Ingredient("Butter", "3 tbsp", R.drawable.sample_image_butter_ingredient),
            Ingredient("Tomato", "2 pieces", R.drawable.sample_image_tomato_ingredient),
            Ingredient("Parmesan Cheese", "1/4 cup", R.drawable.sample_image_parmesan_cheese_ingredient),
            Ingredient("Egg", "2 pieces", R.drawable.sample_image_egg_ingredient),
            Ingredient("Pepper", "to taste", R.drawable.sample_image_pepper_ingredient)
        ),
        instructions = listOf(
            Instruction(1, "Blend avocado, cocoa powder, maple syrup, vanilla extract, and salt until smooth."),
            Instruction(2, "Transfer to serving bowls and chill for 1 hour."),
            Instruction(3, "Serve with your choice of toppings, like berries or nuts.")
        ),
        image = R.drawable.sample_image_chocolate_recipe
    ),
    Recipe(
        id = 4,
        title = "Spicy Thai Coconut Curry Soup",
        category = "Soup",
        timeToCook = "40 mins",
        cookingLevel = "Intermediate",
        description = "A fragrant and vibrant soup that combines the creaminess of coconut milk with " +
                "the bold spiciness of Thai curry paste. Packed with fresh vegetables, tender protein, " +
                "and rice noodles, this dish is a warming bowl of comfort with exotic flavors that " +
                "transport you to Thailand.",
        ingredients = listOf(
            Ingredient("Shrimp", "200g", R.drawable.sample_image_shrimp_ingredient),
            Ingredient("Pasta", "250g", R.drawable.sample_image_pasta_ingredient),
            Ingredient("Garlic", "3 cloves", R.drawable.sample_image_garlic_ingredient),
            Ingredient("Butter", "3 tbsp", R.drawable.sample_image_butter_ingredient),
            Ingredient("Tomato", "2 pieces", R.drawable.sample_image_tomato_ingredient),
            Ingredient("Parmesan Cheese", "1/4 cup", R.drawable.sample_image_parmesan_cheese_ingredient),
            Ingredient("Egg", "2 pieces", R.drawable.sample_image_egg_ingredient),
            Ingredient("Pepper", "to taste", R.drawable.sample_image_pepper_ingredient)
        ),
        instructions = listOf(
            Instruction(1, "In a pot, heat red curry paste until fragrant."),
            Instruction(2, "Add coconut milk and bring to a simmer."),
            Instruction(3, "Stir in vegetables and protein of choice."),
            Instruction(4, "Add fish sauce and lime juice. Simmer until cooked."),
            Instruction(5, "Serve over rice noodles, garnished with cilantro.")
        ),
        image = R.drawable.sample_image_curry_recipe
    ),
    Recipe(
        id = 5,
        title = "Honey Glazed Baked Salmon",
        category = "Main Dish",
        timeToCook = "25 mins",
        cookingLevel = "Easy",
        description = "A quick and healthy main course featuring salmon fillets brushed with a " +
                "sweet and tangy honey glaze. Baked to perfection, this dish offers a caramelized " +
                "exterior with a moist, flaky interior, making it a delightful choice for busy " +
                "weeknights or elegant dinners.",
        ingredients = listOf(
            Ingredient("Shrimp", "200g", R.drawable.sample_image_shrimp_ingredient),
            Ingredient("Pasta", "250g", R.drawable.sample_image_pasta_ingredient),
            Ingredient("Garlic", "3 cloves", R.drawable.sample_image_garlic_ingredient),
            Ingredient("Butter", "3 tbsp", R.drawable.sample_image_butter_ingredient),
            Ingredient("Tomato", "2 pieces", R.drawable.sample_image_tomato_ingredient),
            Ingredient("Parmesan Cheese", "1/4 cup", R.drawable.sample_image_parmesan_cheese_ingredient),
            Ingredient("Egg", "2 pieces", R.drawable.sample_image_egg_ingredient),
            Ingredient("Pepper", "to taste", R.drawable.sample_image_pepper_ingredient)
        ),
        instructions = listOf(
            Instruction(1, "Preheat the oven to 200°C (400°F)."),
            Instruction(2, "Mix honey, soy sauce, garlic, and lemon juice in a bowl."),
            Instruction(3, "Place salmon on a baking sheet and brush with the glaze."),
            Instruction(4, "Bake for 15–20 minutes, basting occasionally."),
            Instruction(5, "Serve hot, garnished with fresh herbs.")
        ),
        image = R.drawable.sample_image_salmon_recipe
    ),
    Recipe(
        id = 6,
        title = "Fluffy Blueberry Pancakes",
        category = "Breakfast",
        timeToCook = "20 mins",
        cookingLevel = "Easy",
        description = "Start your morning right with these light and fluffy pancakes, bursting with " +
                "juicy blueberries in every bite. This classic breakfast favorite is easy to prepare " +
                "and perfect for weekend brunches, topped with maple syrup, butter, or fresh fruit " +
                "for added indulgence.",
        ingredients = listOf(
            Ingredient("Shrimp", "200g", R.drawable.sample_image_shrimp_ingredient),
            Ingredient("Pasta", "250g", R.drawable.sample_image_pasta_ingredient),
            Ingredient("Garlic", "3 cloves", R.drawable.sample_image_garlic_ingredient),
            Ingredient("Butter", "3 tbsp", R.drawable.sample_image_butter_ingredient),
            Ingredient("Tomato", "2 pieces", R.drawable.sample_image_tomato_ingredient),
            Ingredient("Parmesan Cheese", "1/4 cup", R.drawable.sample_image_parmesan_cheese_ingredient),
            Ingredient("Egg", "2 pieces", R.drawable.sample_image_egg_ingredient),
            Ingredient("Pepper", "to taste", R.drawable.sample_image_pepper_ingredient)
        ),
        instructions = listOf(
            Instruction(1, "Mix dry ingredients in a bowl."),
            Instruction(2, "Whisk milk and egg in another bowl."),
            Instruction(3, "Combine wet and dry ingredients, folding in blueberries."),
            Instruction(4, "Cook pancakes on a greased skillet until golden on both sides."),
            Instruction(5, "Serve with syrup or your favorite toppings.")
        ),
        image = R.drawable.sample_image_pancake_recipe
    ),
    Recipe(
        id = 7,
        title = "Grilled Lemon Herb Chicken",
        category = "Main Dish",
        timeToCook = "40 mins",
        cookingLevel = "Intermediate",
        description = "A juicy and flavorful grilled chicken recipe marinated in a blend of zesty " +
                "lemon juice, fresh rosemary, garlic, and olive oil. This dish brings out the " +
                "natural flavors of the chicken while adding a refreshing herby twist, making it a " +
                "perfect choice for summer barbecues or healthy meals.",
        ingredients = listOf(
            Ingredient("Shrimp", "200g", R.drawable.sample_image_shrimp_ingredient),
            Ingredient("Pasta", "250g", R.drawable.sample_image_pasta_ingredient),
            Ingredient("Garlic", "3 cloves", R.drawable.sample_image_garlic_ingredient),
            Ingredient("Butter", "3 tbsp", R.drawable.sample_image_butter_ingredient),
            Ingredient("Tomato", "2 pieces", R.drawable.sample_image_tomato_ingredient),
            Ingredient("Parmesan Cheese", "1/4 cup", R.drawable.sample_image_parmesan_cheese_ingredient),
            Ingredient("Egg", "2 pieces", R.drawable.sample_image_egg_ingredient),
            Ingredient("Pepper", "to taste", R.drawable.sample_image_pepper_ingredient)
        ),
        instructions = listOf(
            Instruction(1, "Mix lemon juice, olive oil, garlic, rosemary, salt, and pepper to make a marinade."),
            Instruction(2, "Marinate the chicken for at least 30 minutes."),
            Instruction(3, "Preheat the grill to medium heat."),
            Instruction(4, "Grill the chicken for 6–7 minutes on each side or until cooked through."),
            Instruction(5, "Serve with your choice of side dishes.")
        ),
        image = R.drawable.sample_image_garlic_chicken_recipe
    ),
    Recipe(
        id = 8,
        title = "Rustic Apple Crumble",
        category = "Dessert",
        timeToCook = "50 mins",
        cookingLevel = "Easy",
        description = "A heartwarming dessert that combines tender, spiced apples with a buttery oat " +
                "crumble topping. Baked to golden perfection, this dish is a comforting treat that’s " +
                "ideal for fall evenings, especially when served with a scoop of vanilla ice cream " +
                "or a dollop of whipped cream.",
        ingredients = listOf(
            Ingredient("Shrimp", "200g", R.drawable.sample_image_shrimp_ingredient),
            Ingredient("Pasta", "250g", R.drawable.sample_image_pasta_ingredient),
            Ingredient("Garlic", "3 cloves", R.drawable.sample_image_garlic_ingredient),
            Ingredient("Butter", "3 tbsp", R.drawable.sample_image_butter_ingredient),
            Ingredient("Tomato", "2 pieces", R.drawable.sample_image_tomato_ingredient),
            Ingredient("Parmesan Cheese", "1/4 cup", R.drawable.sample_image_parmesan_cheese_ingredient),
            Ingredient("Egg", "2 pieces", R.drawable.sample_image_egg_ingredient),
            Ingredient("Pepper", "to taste", R.drawable.sample_image_pepper_ingredient)
        ),
        instructions = listOf(
            Instruction(1, "Preheat the oven to 180°C (350°F)."),
            Instruction(2, "Place sliced apples in a baking dish and sprinkle with cinnamon and nutmeg."),
            Instruction(3, "Mix flour, oats, brown sugar, and butter until crumbly."),
            Instruction(4, "Spread the crumble mixture over the apples."),
            Instruction(5, "Bake for 30–35 minutes until golden brown. Serve warm.")
        ),
        image = R.drawable.sample_image_apple_pie_recipe
    ),
    Recipe(
        id = 9,
        title = "Classic Caesar Salad",
        category = "Salad",
        timeToCook = "15 mins",
        cookingLevel = "Easy",
        description = "An all-time favorite salad that pairs crisp romaine lettuce with a creamy " +
                "Caesar dressing, crunchy croutons, and grated Parmesan cheese. With its bold, " +
                "savory flavors and variety of textures, this dish is both simple to prepare and " +
                "impressively delicious, making it a versatile addition to any meal.",
        ingredients = listOf(
            Ingredient("Shrimp", "200g", R.drawable.sample_image_shrimp_ingredient),
            Ingredient("Pasta", "250g", R.drawable.sample_image_pasta_ingredient),
            Ingredient("Garlic", "3 cloves", R.drawable.sample_image_garlic_ingredient),
            Ingredient("Butter", "3 tbsp", R.drawable.sample_image_butter_ingredient),
            Ingredient("Tomato", "2 pieces", R.drawable.sample_image_tomato_ingredient),
            Ingredient("Parmesan Cheese", "1/4 cup", R.drawable.sample_image_parmesan_cheese_ingredient),
            Ingredient("Egg", "2 pieces", R.drawable.sample_image_egg_ingredient),
            Ingredient("Pepper", "to taste", R.drawable.sample_image_pepper_ingredient)
        ),
        instructions = listOf(
            Instruction(1, "Wash and chop the romaine lettuce."),
            Instruction(2, "Toss lettuce with Caesar dressing."),
            Instruction(3, "Add croutons and Parmesan cheese."),
            Instruction(4, "Top with anchovy fillets if desired."),
            Instruction(5, "Serve immediately.")
        ),
        image = R.drawable.sample_image_salad_recipe
    ),
    Recipe(
        id = 10,
        title = "Hearty Beef Stew",
        category = "Soup",
        timeToCook = "2 hours",
        cookingLevel = "Intermediate",
        description = "A wholesome and comforting dish packed with tender beef chunks, hearty " +
                "vegetables, and a rich, savory broth. This slow-cooked stew is perfect for warming " +
                "up on a chilly day, offering deep flavors and satisfying nourishment for the whole family.",
        ingredients = listOf(
            Ingredient("Shrimp", "200g", R.drawable.sample_image_shrimp_ingredient),
            Ingredient("Pasta", "250g", R.drawable.sample_image_pasta_ingredient),
            Ingredient("Garlic", "3 cloves", R.drawable.sample_image_garlic_ingredient),
            Ingredient("Butter", "3 tbsp", R.drawable.sample_image_butter_ingredient),
            Ingredient("Tomato", "2 pieces", R.drawable.sample_image_tomato_ingredient),
            Ingredient("Parmesan Cheese", "1/4 cup", R.drawable.sample_image_parmesan_cheese_ingredient),
            Ingredient("Egg", "2 pieces", R.drawable.sample_image_egg_ingredient),
            Ingredient("Pepper", "to taste", R.drawable.sample_image_pepper_ingredient)
        ),
        instructions = listOf(
            Instruction(1, "In a pot, sear the beef cubes until browned."),
            Instruction(2, "Add onions and garlic; cook until fragrant."),
            Instruction(3, "Stir in tomato paste and cook for 2 minutes."),
            Instruction(4, "Add beef broth, potatoes, and carrots. Simmer for 90 minutes."),
            Instruction(5, "Season with salt and pepper to taste. Serve hot.")
        ),
        image = R.drawable.sample_image_beef_recipe
    )
)
