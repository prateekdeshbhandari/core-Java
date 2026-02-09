class Supermarket {

public static void main(String[] args) {

String fruits[] = {"Apple","Banana","Mango","Orange","Grapes","Papaya","Pineapple","Guava","Watermelon","Kiwi",
		"Strawberry","Cherry","Peach","Pear","Plum","Lemon","Coconut","Pomegranate","Dates","Jackfruit",
		"Fig","Apricot","Avocado","Blueberry","Lychee"};

String vegetables[] = {"Potato","Tomato","Onion","Carrot","Cabbage","Cauliflower","Spinach","Beans","Peas","Brinjal",
		"LadyFinger","Pumpkin","Radish","Beetroot","Cucumber","Capsicum","Chilli","Garlic","Ginger","Mushroom",
		"Turnip","Corn","BottleGourd","RidgeGourd","Drumstick"};

String dairy[] = {"Milk","Curd","Butter","Cheese","Paneer","Ghee","Cream","FlavouredMilk","MilkPowder","Yogurt",
		"Lassi","Buttermilk","IceCream","CheeseSlice","ButterMilk","CondensedMilk","WhippingCream","MilkShake",
		"SourCream","Custard","Khoya","Rabri","CheeseBlock","CheeseCube","MilkCake"};

String grains[] = {"Rice","Wheat","Maize","Barley","Oats","Jowar","Bajra","Ragi","Cornflakes","Poha",
		"Dalia","BrownRice","BasmatiRice","Quinoa","Millet","Semolina","BrokenWheat","RolledOats",
		"RiceFlakes","WheatFlour","Maida","Besan","MultigrainFlour","CornMeal","RiceBran"};

String pulses[] = {"ToorDal","MoongDal","MasoorDal","UradDal","ChanaDal","Rajma","KabuliChana","KalaChana",
		"GreenGram","BlackGram","Soybean","Peas","Lobia","HorseGram","RedLentils","YellowPeas",
		"WhitePeas","BrownLentils","SplitPeas","MixDal","Sprouts","MoongBeans","Chickpeas",
		"DryBeans","FieldPeas"};

String snacks[] = {"Chips","Biscuits","Namkeen","Samosa","Kachori","Pakoda","Popcorn","Nachos","Wafers","Cookies",
		"Cake","Pastry","Chocolate","Candy","Donut","Brownie","Toast","BreadStick","Crackers","Peanuts",
		"Murukku","Mixture","Khakhra","Mathri","Sev"};

String beverages[] = {"Water","Tea","Coffee","GreenTea","BlackTea","ColdDrink","Juice","OrangeJuice","AppleJuice",
		"MangoJuice","Lemonade","Soda","EnergyDrink","MilkShake","IcedTea","ColdCoffee","Buttermilk",
		"Lassi","CoconutWater","Mocktail","FlavouredWater","HerbalTea","DietSoda","SportsDrink","FruitPunch"};

String bakery[] = {"Bread","BrownBread","Buns","Pav","Toast","Croissant","Muffin","CupCake","Cookies","Cake",
		"Pastry","Donut","PizzaBase","BurgerBun","GarlicBread","Rusk","BreadCrumbs","FruitCake",
		"PlumCake","SwissRoll","SpongeCake","CreamRoll","JamRoll","Puff","BreadLoaf"};

String frozen[] = {"FrozenPeas","FrozenCorn","FrozenPizza","FrozenFries","FrozenVeggies","FrozenParatha",
		"FrozenRoti","FrozenSamosa","FrozenBurger","FrozenNuggets","FrozenFish","FrozenChicken",
		"FrozenPaneer","FrozenBerries","FrozenMomos","FrozenSpringRoll","FrozenCutlet","FrozenIdli",
		"FrozenDosa","FrozenKebab","FrozenPrawns","FrozenIceCream","FrozenDessert","FrozenFalafel","FrozenSnack"};

String spices[] = {"Salt","Sugar","Turmeric","ChilliPowder","CorianderPowder","Cumin","MustardSeeds","Pepper",
		"Cloves","Cardamom","Cinnamon","BayLeaf","Asafoetida","Fenugreek","Nutmeg","Mace","Fennel",
		"StarAnise","DryGinger","KasuriMethi","ChaatMasala","GaramMasala","SambarPowder","RasamPowder","PavBhajiMasala"};

String oils[] = {"SunflowerOil","MustardOil","GroundnutOil","CoconutOil","OliveOil","SoybeanOil","RiceBranOil","PalmOil",
		"SesameOil","CornOil","CanolaOil","CottonseedOil","AvocadoOil","FlaxseedOil","WalnutOil","AlmondOil",
		"Ghee","ButterOil","RefinedOil","ColdPressedOil","ExtraVirginOliveOil","BlendedOil",
		"VegetableOil","CookingOil","LightOil"};

String cleaning[] = {"Detergent","WashingPowder","DishWashLiquid","FloorCleaner","Phenyl","ToiletCleaner","Bleach",
		"ScrubPad","Scrubber","LiquidSoap","HandWash","Sanitizer","GlassCleaner","RoomFreshener","InsectKiller",
		"Mop","Broom","CleaningCloth","Disinfectant","SoapBar","LaundryLiquid","FabricSoftener",
		"StainRemover","DrainCleaner","SurfaceCleaner"};

String personalCare[] = {"Soap","Shampoo","Conditioner","HairOil","FaceWash","Toothpaste","Toothbrush","Mouthwash",
		"FaceCream","BodyLotion","Deodorant","Perfume","TalcumPowder","ShavingCream","Razor","HairGel",
		"FaceMask","Sunscreen","LipBalm","HandCream","FootCream","HairSerum","BodyWash","BeardOil","AfterShave"};

String babyCare[] = {"BabySoap","BabyShampoo","BabyOil","BabyPowder","BabyLotion","Diapers","WetWipes","BabyCream",
		"BabyWash","FeedingBottle","BabyFood","Cereal","Teether","Pacifier","BabyTowel","BabyNapkin",
		"BabySoapBar","BabyMassageOil","BabySkinCream","BabyCologne","BabyLaundryDetergent","BabySocks",
		"BabyCap","BabyBib","BabyComb"};

String petCare[] = {"DogFood","CatFood","PetTreats","PetShampoo","PetSoap","PetCollar","PetLeash","PetBowl",
		"PetBed","PetToy","PetBrush","PetComb","PetVitamins","PetMedicine","PetBiscuits","PetLitter",
		"PetSpray","PetCleaner","PetTrainingPad","PetCage","PetHarness","PetNailCutter",
		"PetConditioner","PetPerfume","PetWaterBottle"};

String canned[] = {"CannedBeans","CannedCorn","CannedPeas","CannedTomato","CannedFruit","CannedSoup","CannedFish",
		"CannedChicken","CannedMushroom","CannedPineapple","CannedOlives","CannedChickpeas","CannedLentils",
		"CannedMixedVeg","CannedJuice","CannedMilk","CannedCream","CannedCoconutMilk","CannedSardines",
		"CannedTuna","CannedSweetCorn","CannedPeaches","CannedApricots","CannedPlums","CannedCherries"};

String breakfast[] = {"Cornflakes","Oats","Muesli","Granola","Poha","UpmaMix","IdliMix","DosaMix","PancakeMix","Bread",
		"Butter","Jam","Honey","PeanutButter","Milk","Eggs","Cheese","FruitJuice","Tea","Coffee",
		"Waffles","CerealBars","Toast","SandwichSpread","Chocos"};

String instantFood[] = {"InstantNoodles","CupNoodles","Pasta","Macaroni","Vermicelli","ReadyRice","ReadyDal",
		"ReadyCurry","InstantSoup","InstantUpma","InstantPoha","InstantIdli","InstantDosa","InstantBiryani",
		"InstantKhichdi","InstantPulao","InstantPorridge","InstantPasta","InstantMacaroni","InstantSnacks",
		"ReadyToEatMeal","FrozenReadyMeal","InstantDessert","InstantHalwa","InstantKheer"};

String sweets[] = {"Ladoo","Barfi","GulabJamun","Rasgulla","Jalebi","SoanPapdi","KajuKatli","Halwa","Peda","Modak",
		"MysorePak","Kalakand","Rasmalai","ChamCham","Sandesh","Malpua","Imarti","Balushahi","MilkCake",
		"Chikki","ChocolateSweet","DryFruitSweet","SugarCandy","Toffee","Caramel"};



System.out.println("Fruits size : " + fruits.length);
System.out.println("Fruits names :\n");
for(String x : fruits) System.out.println(x);

System.out.println("\nVegetables size : " + vegetables.length);
System.out.println("Vegetables names :\n");
for(String x : vegetables) System.out.println(x);

System.out.println("\nDairy size : " + dairy.length);
System.out.println("Dairy names :\n");
for(String x : dairy) System.out.println(x);

System.out.println("\nGrains size : " + grains.length);
System.out.println("Grains names :\n");
for(String x : grains) System.out.println(x);

System.out.println("\nPulses size : " + pulses.length);
System.out.println("Pulses names :\n");
for(String x : pulses) System.out.println(x);

System.out.println("\nSnacks size : " + snacks.length);
System.out.println("Snacks names :\n");
for(String x : snacks) System.out.println(x);

System.out.println("\nBeverages size : " + beverages.length);
System.out.println("Beverages names :\n");
for(String x : beverages) System.out.println(x);

System.out.println("\nBakery size : " + bakery.length);
System.out.println("Bakery names :\n");
for(String x : bakery) System.out.println(x);

System.out.println("\nFrozen size : " + frozen.length);
System.out.println("Frozen names :\n");
for(String x : frozen) System.out.println(x);

System.out.println("\nSpices size : " + spices.length);
System.out.println("Spices names :\n");
for(String x : spices) System.out.println(x);

System.out.println("\nOils size : " + oils.length);
System.out.println("Oils names :\n");
for(String x : oils) System.out.println(x);

System.out.println("\nCleaning size : " + cleaning.length);
System.out.println("Cleaning names :\n");
for(String x : cleaning) System.out.println(x);

System.out.println("\nPersonalCare size : " + personalCare.length);
System.out.println("PersonalCare names :\n");
for(String x : personalCare) System.out.println(x);

System.out.println("\nBabyCare size : " + babyCare.length);
System.out.println("BabyCare names :\n");
for(String x : babyCare) System.out.println(x);

System.out.println("\nPetCare size : " + petCare.length);
System.out.println("PetCare names :\n");
for(String x : petCare) System.out.println(x);

System.out.println("\nCanned size : " + canned.length);
System.out.println("Canned names :\n");
for(String x : canned) System.out.println(x);

System.out.println("\nBreakfast size : " + breakfast.length);
System.out.println("Breakfast names :\n");
for(String x : breakfast) System.out.println(x);

System.out.println("\nInstantFood size : " + instantFood.length);
System.out.println("InstantFood names :\n");
for(String x : instantFood) System.out.println(x);

System.out.println("\nSweets size : " + sweets.length);
System.out.println("Sweets names :\n");
for(String x : sweets) System.out.println(x);
}
}
