class Country {

    public static String[] findStatesByCountry(String countryName) {

        System.out.println("Invoked findStatesByCountry");

        if (countryName == "India") {

            String[] indiaStates = {
                "Andhra Pradesh","Arunachal Pradesh","Assam","Bihar","Chhattisgarh",
                "Goa","Gujarat","Haryana","Himachal Pradesh","Jharkhand",
                "Karnataka","Kerala","Madhya Pradesh","Maharashtra","Manipur",
                "Meghalaya","Mizoram","Nagaland","Odisha","Punjab",
                "Rajasthan","Sikkim","Tamil Nadu","Telangana","Tripura",
                "Uttar Pradesh","Uttarakhand","West Bengal"
            };

            return indiaStates;
        }

        else if (countryName == "United States") {

            String[] usaStates = {
                "Alabama","Alaska","Arizona","Arkansas","California",
                "Colorado","Connecticut","Delaware","Florida","Georgia",
                "Hawaii","Idaho","Illinois","Indiana","Iowa",
                "Kansas","Kentucky","Louisiana","Maine","Maryland",
                "Massachusetts","Michigan","Minnesota","Mississippi","Missouri",
                "Montana","Nebraska","Nevada","New Hampshire","New Jersey",
                "New Mexico","New York","North Carolina","North Dakota","Ohio",
                "Oklahoma","Oregon","Pennsylvania","Rhode Island","South Carolina",
                "South Dakota","Tennessee","Texas","Utah","Vermont",
                "Virginia","Washington","West Virginia","Wisconsin","Wyoming"
            };

            return usaStates;
        }
		else if (countryName == "Australia") {
            String[] ausStates = {
                "New South Wales","Victoria","Queensland","Western Australia",
                "South Australia","Tasmania"
            };
            return ausStates;
        }

        else if (countryName == "Germany") {
            String[] germanyStates = {
                "Bavaria","Berlin","Brandenburg","Bremen","Hamburg",
                "Hesse","Lower Saxony","Mecklenburg-Vorpommern","North Rhine-Westphalia",
                "Rhineland-Palatinate","Saarland","Saxony","Saxony-Anhalt",
                "Schleswig-Holstein","Thuringia","Baden-Württemberg"
            };
            return germanyStates;
        }

        else if (countryName == "Brazil") {
            String[] brazilStates = {
                "Acre","Alagoas","Amapa","Amazonas","Bahia",
                "Ceara","Distrito Federal","Espirito Santo","Goias",
                "Maranhao","Mato Grosso","Mato Grosso do Sul",
                "Minas Gerais","Para","Paraiba","Parana","Pernambuco",
                "Piaui","Rio de Janeiro","Rio Grande do Norte",
                "Rio Grande do Sul","Rondonia","Roraima",
                "Santa Catarina","Sao Paulo","Sergipe","Tocantins"
            };
            return brazilStates;
        }

        else if (countryName == "Canada") {
            String[] canadaStates = {
                "Alberta","British Columbia","Manitoba","New Brunswick","Newfoundland and Labrador",
                "Nova Scotia","Ontario","Prince Edward Island","Quebec","Saskatchewan"
            };
            return canadaStates;
        }

        else if (countryName == "China") {
            String[] chinaStates = {
                "Anhui","Beijing","Chongqing","Fujian","Gansu","Guangdong","Guangxi",
                "Guizhou","Hainan","Hebei","Heilongjiang","Henan","Hong Kong",
                "Hubei","Hunan","Inner Mongolia","Jiangsu","Jiangxi","Jilin","Liaoning"
            };
            return chinaStates;
        }

        else if (countryName == "Russia") {
            String[] russiaStates = {
                "Adygea","Altai Republic","Bashkortostan","Buryatia","Chechnya",
                "Chukotka","Ingushetia","Kabardino-Balkaria","Kalmykia","Karachay-Cherkessia",
                "Karelia","Komi","Mari El","Mordovia","Sakha","Tatarstan","Tuva","Udmurtia","Yakutia"
            };
            return russiaStates;
        }

        else if (countryName == "Mexico") {
            String[] mexicoStates = {
                "Aguascalientes","Baja California","Baja California Sur","Campeche","Chiapas",
                "Chihuahua","Coahuila","Colima","Durango","Guanajuato","Guerrero","Hidalgo",
                "Jalisco","Mexico City","Michoacan","Morelos","Nayarit","Nuevo Leon","Oaxaca","Puebla"
            };
            return mexicoStates;
        }

        else if (countryName == "Japan") {
            String[] japanStates = {
                "Aichi","Akita","Aomori","Chiba","Ehime","Fukui","Fukuoka",
                "Fukushima","Gifu","Gunma","Hiroshima","Hokkaido","Hyogo",
                "Ibaraki","Ishikawa","Iwate","Kagawa","Kagoshima","Kanagawa","Kochi"
            };
            return japanStates;
        }

        else if (countryName == "France") {
            String[] franceStates = {
                "Auvergne-Rhone-Alpes","Bourgogne-Franche-Comte","Brittany","Centre-Val de Loire",
                "Corsica","Grand Est","Hauts-de-France","Île-de-France","Normandy","Nouvelle-Aquitaine",
                "Occitanie","Pays de la Loire","Provence-Alpes-Côte d'Azur"
            };
            return franceStates;
        }

        else if (countryName == "United Kingdom") {
            String[] ukStates = {
                "England","Scotland","Wales","Northern Ireland"
            };
            return ukStates;
        }

        else if (countryName == "Italy") {
            String[] italyStates = {
                "Abruzzo","Basilicata","Calabria","Campania","Emilia-Romagna","Friuli Venezia Giulia",
                "Lazio","Liguria","Lombardy","Marche","Molise","Piedmont","Apulia","Sardinia","Sicily",
                "Tuscany","Trentino-Alto Adige","Umbria","Aosta Valley","Veneto"
            };
            return italyStates;
        }

        else if (countryName == "South Africa") {
            String[] saStates = {
                "Eastern Cape","Free State","Gauteng","KwaZulu-Natal","Limpopo",
                "Mpumalanga","Northern Cape","North West","Western Cape"
            };
            return saStates;
        }

        else if (countryName == "Argentina") {
            String[] argentinaStates = {
                "Buenos Aires","Catamarca","Chaco","Chubut","Cordoba","Corrientes",
                "Entre Rios","Formosa","Jujuy","La Pampa","La Rioja","Mendoza",
                "Misiones","Neuquen","Rio Negro","Salta","San Juan","San Luis",
                "Santa Cruz","Santa Fe","Santiago del Estero","Tierra del Fuego","Tucuman"
            };
            return argentinaStates;
        }

        else if (countryName == "Egypt") {
            String[] egyptStates = {
                "Cairo","Giza","Alexandria","Luxor","Aswan","Suez","Port Said","Faiyum","Ismailia","Asyut"
            };
            return egyptStates;
        }

        else if (countryName == "Spain") {
            String[] spainStates = {
                "Andalusia","Aragon","Asturias","Balearic Islands","Basque Country",
                "Canary Islands","Cantabria","Castile and Leon","Castile-La Mancha","Catalonia",
                "Extremadura","Galicia","La Rioja","Madrid","Murcia","Navarre","Valencia"
            };
            return spainStates;
        }

        else if (countryName == "Saudi Arabia") {
            String[] saudiStates = {
                "Riyadh","Makkah","Madinah","Eastern Province","Asir","Tabuk","Hail","Northern Borders","Jizan","Najran","Al Bahah","Al Jawf"
            };
            return saudiStates;
        }

        else if (countryName == "Nigeria") {
            String[] nigeriaStates = {
                "Abia","Adamawa","Akwa Ibom","Anambra","Bauchi","Bayelsa","Benue","Borno","Cross River","Delta",
                "Ebonyi","Edo","Ekiti","Enugu","Gombe","Imo","Jigawa","Kaduna","Kano","Katsina",
                "Kebbi","Kogi","Kwara","Lagos","Nasarawa","Niger","Ogun","Ondo","Osun","Oyo",
                "Plateau","Rivers","Sokoto","Taraba","Yobe","Zamfara","FCT"
            };
            return nigeriaStates;
        }
		else if (countryName == "Turkey") {
            String[] turkeyStates = {
                "Adana","Adiyaman","Afyonkarahisar","Agri","Aksaray","Amasya","Ankara",
                "Antalya","Ardahan","Artvin","Aydin","Balikesir","Bartin","Batman","Bayburt"
            };
            return turkeyStates;
        }

        else if (countryName == "Iran") {
            String[] iranStates = {
                "Alborz","Ardabil","Bushehr","Chaharmahal and Bakhtiari","East Azerbaijan","Esfahan","Fars",
                "Gilan","Golestan","Hamadan","Hormozgan","Ilam","Kerman","Kermanshah","Khuzestan"
            };
            return iranStates;
        }

        else if (countryName == "Thailand") {
            String[] thailandStates = {
                "Bangkok","Chiang Mai","Chiang Rai","Chonburi","Khon Kaen","Krabi","Lampang",
                "Lamphun","Loei","Mae Hong Son","Maha Sarakham","Nakhon Nayok","Nakhon Pathom","Nakhon Ratchasima","Nakhon Si Thammarat"
            };
            return thailandStates;
        }

        else if (countryName == "Pakistan") {
            String[] pakistanStates = {
                "Punjab","Sindh","Khyber Pakhtunkhwa","Balochistan","Islamabad Capital Territory","Gilgit-Baltistan","Azad Jammu and Kashmir"
            };
            return pakistanStates;
        }

        else if (countryName == "Bangladesh") {
            String[] bangladeshStates = {
                "Dhaka","Chattogram","Khulna","Rajshahi","Barishal","Sylhet","Mymensingh","Rangpur"
            };
            return bangladeshStates;
        }

        else if (countryName == "Indonesia") {
            String[] indonesiaStates = {
                "Aceh","Bali","Banten","Bengkulu","Central Java","Central Kalimantan","Central Sulawesi","East Java",
                "East Kalimantan","East Nusa Tenggara","Gorontalo","Jakarta","Jambi","Lampung","Maluku"
            };
            return indonesiaStates;
        }

        else if (countryName == "Vietnam") {
            String[] vietnamStates = {
                "An Giang","Ba Ria-Vung Tau","Bac Giang","Bac Kan","Bac Lieu","Bac Ninh","Ben Tre","Binh Dinh","Binh Duong","Binh Phuoc"
            };
            return vietnamStates;
        }

        else if (countryName == "South Korea") {
            String[] skoreaStates = {
                "Busan","Daegu","Daejeon","Gwangju","Incheon","Seoul","Ulsan","Gyeonggi","Gangwon","North Chungcheong","South Chungcheong","North Jeolla","South Jeolla","North Gyeongsang","South Gyeongsang","Jeju"
            };
            return skoreaStates;
        }

        else if (countryName == "Philippines") {
            String[] philippineStates = {
                "Abra","Agusan del Norte","Agusan del Sur","Aklan","Albay","Antique","Apayao","Aurora","Basilan","Bataan","Batanes","Batangas","Benguet","Biliran","Bohol"
            };
            return philippineStates;
        }

        else if (countryName == "Malaysia") {
            String[] malaysiaStates = {
                "Johor","Kedah","Kelantan","Melaka","Negeri Sembilan","Pahang","Penang","Perak","Perlis","Sabah","Sarawak","Selangor","Terengganu","Kuala Lumpur","Labuan","Putrajaya"
            };
            return malaysiaStates;
        }

        else if (countryName == "Singapore") {
            String[] singaporeStates = {
                "Central Singapore","East Singapore","North Singapore","North-East Singapore","West Singapore"
            };
            return singaporeStates;
        }

        else if (countryName == "New Zealand") {
            String[] nzStates = {
                "Auckland","Bay of Plenty","Canterbury","Gisborne","Hawke's Bay","Manawatu-Wanganui","Marlborough",
                "Nelson","Northland","Otago","Southland","Taranaki","Tasman","Waikato","Wellington","West Coast"
            };
            return nzStates;
        }

        else if (countryName == "Norway") {
            String[] norwayStates = {
                "Agder","Innlandet","Møre og Romsdal","Nordland","Oslo","Rogaland","Troms og Finnmark","Trøndelag","Vestfold og Telemark","Vestland","Viken"
            };
            return norwayStates;
        }

        else if (countryName == "Sweden") {
            String[] swedenStates = {
                "Blekinge","Dalarna","Gotland","Gävleborg","Halland","Jämtland","Jönköping","Kalmar","Kronoberg","Norrbotten","Skåne","Stockholm","Södermanland","Uppsala","Värmland","Västerbotten","Västernorrland","Västmanland","Västra Götaland","Örebro","Östergötland"
            };
            return swedenStates;
        }

        else if (countryName == "Finland") {
            String[] finlandStates = {
                "Åland Islands","Central Finland","Central Ostrobothnia","Kainuu","Kanta-Häme","Lapland","North Karelia","Northern Ostrobothnia","Northern Savonia","Ostrobothnia","Päijät-Häme","Satakunta","South Karelia","Southern Ostrobothnia","Southern Savonia","Tavastia Proper","Uusimaa","Varsinais-Suomi"
            };
            return finlandStates;
        }

        else if (countryName == "Denmark") {
            String[] denmarkStates = {
                "Capital Region","Central Denmark Region","North Denmark Region","Region of Southern Denmark","Region Zealand"
            };
            return denmarkStates;
        }

        else if (countryName == "Netherlands") {
            String[] netherlandsStates = {
                "Drenthe","Flevoland","Friesland","Gelderland","Groningen","Limburg","North Brabant","North Holland","Overijssel","South Holland","Utrecht","Zeeland"
            };
            return netherlandsStates;
        }

        else if (countryName == "Belgium") {
            String[] belgiumStates = {
                "Antwerp","Brussels","East Flanders","Flemish Brabant","Hainaut","Liège","Limburg","Luxembourg","Namur","Walloon Brabant","West Flanders"
            };
            return belgiumStates;
        }

        else if (countryName == "Switzerland") {
            String[] switzerlandStates = {
                "Aargau","Appenzell Ausserrhoden","Appenzell Innerrhoden","Basel-Landschaft","Basel-Stadt",
                "Bern","Fribourg","Geneva","Glarus","Graubünden","Jura","Lucerne","Neuchâtel","Nidwalden","Obwalden","Schaffhausen","Schwyz","Solothurn","St. Gallen","Thurgau","Ticino","Uri","Valais","Vaud","Zug","Zurich"
            };
            return switzerlandStates;
        }
		else if (countryName == "Austria") {
            String[] austriaStates = {
                "Burgenland","Carinthia","Lower Austria","Salzburg","Styria","Tyrol","Upper Austria","Vienna","Vorarlberg"
            };
            return austriaStates;
        }

        else if (countryName == "Poland") {
            String[] polandStates = {
                "Greater Poland","Kuyavian-Pomeranian","Lesser Poland","Lodz","Lower Silesian","Lublin","Lubusz",
                "Masovian","Opole","Podlaskie","Pomeranian","Silesian","Subcarpathian","Swietokrzyskie","Warmian-Masurian",
                "West Pomeranian"
            };
            return polandStates;
        }

        else if (countryName == "Portugal") {
            String[] portugalStates = {
                "Aveiro","Beja","Braga","Bragança","Castelo Branco","Coimbra","Évora","Faro","Guarda","Leiria",
                "Lisbon","Portalegre","Porto","Santarém","Setúbal","Viana do Castelo","Vila Real","Viseu"
            };
            return portugalStates;
        }

        else if (countryName == "Greece") {
            String[] greeceStates = {
                "Achaea","Aetolia-Acarnania","Argolis","Arta","Attica","Chania","Corfu","Cyclades","Drama","Euboea",
                "Evros","Heraklion","Imathia","Ioannina","Karditsa","Kastoria","Kavala","Kefalonia","Kilkis","Kozani"
            };
            return greeceStates;
        }

        else if (countryName == "Ireland") {
            String[] irelandStates = {
                "Carlow","Cavan","Clare","Cork","Donegal","Dublin","Galway","Kerry","Kildare","Kilkenny",
                "Laois","Leitrim","Limerick","Longford","Louth","Mayo","Meath","Monaghan","Offaly","Roscommon",
                "Sligo","Tipperary","Waterford","Westmeath","Wexford","Wicklow"
            };
            return irelandStates;
        }

        else if (countryName == "Iceland") {
            String[] icelandStates = {
                "Capital Region","Southern Peninsula","Westfjords","West","North","East","South"
            };
            return icelandStates;
        }

        else if (countryName == "Czech Republic") {
            String[] czechStates = {
                "Prague","Central Bohemian","South Bohemian","Plzen","Karlovy Vary","Usti nad Labem","Liberec",
                "Hradec Kralove","Pardubice","Vysocina","South Moravian","Olomouc","Zlin","Moravian-Silesian"
            };
            return czechStates;
        }

        else if (countryName == "Slovakia") {
            String[] slovakiaStates = {
                "Bratislava","Trnava","Trencin","Nitra","Zilina","Banska Bystrica","Presov","Kosice"
            };
            return slovakiaStates;
        }

        else if (countryName == "Hungary") {
            String[] hungaryStates = {
                "Baranya","Bacs-Kiskun","Bekes","Borsod-Abauj-Zemplen","Budapest","Csongrad","Fejer","Gyor-Moson-Sopron",
                "Hajdu-Bihar","Heves","Jasz-Nagykun-Szolnok","Komarom-Esztergom","Nograd","Pest","Somogy","Szabolcs-Szatmar-Bereg",
                "Tolna","Vas","Veszprem","Zala"
            };
            return hungaryStates;
        }

        else if (countryName == "Romania") {
            String[] romaniaStates = {
                "Alba","Arad","Arges","Bacau","Bihor","Bistrita-Nasaud","Botosani","Braila","Brasov","Bucuresti",
                "Buzau","Caras-Severin","Calarasi","Cluj","Constanta","Covasna","Dambovita","Dolj","Galati","Giurgiu"
            };
            return romaniaStates;
        }

        else if (countryName == "Bulgaria") {
            String[] bulgariaStates = {
                "Blagoevgrad","Burgas","Varna","Veliko Tarnovo","Vidin","Vratsa","Gabrovo","Dobrich","Kardzhali","Kyustendil",
                "Lovech","Montana","Pazardzhik","Pernik","Pleven","Plovdiv","Razgrad","Ruse","Silistra","Sliven"
            };
            return bulgariaStates;
        }

        else if (countryName == "Croatia") {
            String[] croatiaStates = {
                "Bjelovar-Bilogora","Brodsko-Posavska","Dubrovnik-Neretva","Istra","Karlovac","Koprivnica-Krizhevci",
                "Krapina-Zagorje","Lika-Senj","Medimurje","Osijek-Baranja","Pozega-Slavonia","Primorje-Gorski Kotar",
                "Sibenik-Knin","Sisak-Moslavina","Split-Dalmatia","Varazdin","Virovitica-Podravina","Vukovar-Srijem","Zadar","Zagreb"
            };
            return croatiaStates;
        }

        else if (countryName == "Slovenia") {
            String[] sloveniaStates = {
                "Ajdovscina","Bled","Bohinj","Borovnica","Bovec","Brezice","Celje","Cerklje na Gorenjskem","Cerknica","Cerkno",
                "Crnomelj","Domzale","Dravograd","Gornja Radgona","Gornji Grad","Grosuplje","Hrastnik","Hrpelje-Kozina","Idrija","Ig"
            };
            return sloveniaStates;
        }

        else if (countryName == "Estonia") {
            String[] estoniaStates = {
                "Harju","Hiiu","Ida-Viru","Jõgeva","Järva","Lääne","Lääne-Viru","Põlva","Pärnu","Rapla",
                "Saare","Tartu","Valga","Viljandi","Võru"
            };
            return estoniaStates;
        }

        else if (countryName == "Latvia") {
            String[] latviaStates = {
                "Kurzeme","Latgale","Riga","Vidzeme","Zemgale"
            };
            return latviaStates;
        }

        else if (countryName == "Lithuania") {
            String[] lithuaniaStates = {
                "Alytus","Kaunas","Klaipeda","Marijampole","Panevezys","Siauliai","Taurage","Telsiai","Utena","Vilnius"
            };
            return lithuaniaStates;
        }

        else if (countryName == "Belarus") {
            String[] belarusStates = {
                "Brest","Gomel","Grodno","Minsk","Mogilev","Vitebsk"
            };
            return belarusStates;
        }

        else if (countryName == "Ukraine") {
            String[] ukraineStates = {
                "Cherkasy","Chernihiv","Chernivtsi","Dnipropetrovsk","Donetsk","Ivano-Frankivsk","Kharkiv",
                "Kherson","Khmelnytskyi","Kirovohrad","Krym","Kiev","Kirovohrad","Luhansk","Lviv","Mykolaiv",
                "Odessa","Poltava","Rivne","Sumy","Ternopil","Vinnytsia","Volyn","Zakarpattia","Zaporizhia","Zhytomyr"
            };
            return ukraineStates;
        }

        else if (countryName == "Belize") {
            String[] belizeStates = {
                "Belize","Cayo","Corozal","Orange Walk","Stann Creek","Toledo"
            };
            return belizeStates;
        }

        else if (countryName == "Costa Rica") {
            String[] costaRicaStates = {
                "Alajuela","Cartago","Guanacaste","Heredia","Limon","Puntarenas","San Jose"
            };
            return costaRicaStates;
        }

        else if (countryName == "Panama") {
            String[] panamaStates = {
                "Bocas del Toro","Chiriqui","Cocle","Colon","Darien","Herrera","Los Santos","Panama","Veraguas","San Blas"
            };
            return panamaStates;
        }

        else if (countryName == "Colombia") {
            String[] colombiaStates = {
                "Amazonas","Antioquia","Arauca","Atlantico","Bolivar","Boyaca","Caldas","Caqueta","Casanare","Cauca",
                "Cesar","Choco","Cordoba","Cundinamarca","Guainia","Guaviare","Huila","La Guajira","Magdalena","Meta"
            };
            return colombiaStates;
        }
		else if (countryName == "Chile") {
            String[] chileStates = {
                "Arica y Parinacota","Tarapacá","Antofagasta","Atacama","Coquimbo",
                "Valparaíso","Metropolitana","O’Higgins","Maule","Ñuble","Biobío","Araucanía",
                "Los Ríos","Los Lagos","Aysén","Magallanes"
            };
            return chileStates;
        }

        else if (countryName == "Peru") {
            String[] peruStates = {
                "Amazonas","Ancash","Apurímac","Arequipa","Ayacucho","Cajamarca","Callao",
                "Cusco","Huancavelica","Huánuco","Ica","Junín","La Libertad","Lambayeque",
                "Lima","Loreto","Madre de Dios","Moquegua","Pasco","Piura","Puno","San Martín",
                "Tacna","Tumbes","Ucayali"
            };
            return peruStates;
        }

        else if (countryName == "Venezuela") {
            String[] venezuelaStates = {
                "Amazonas","Anzoátegui","Apure","Aragua","Barinas","Bolívar","Carabobo","Cojedes",
                "Delta Amacuro","Falcón","Guárico","Lara","Mérida","Miranda","Monagas","Nueva Esparta",
                "Portuguesa","Sucre","Táchira","Trujillo","Vargas","Yaracuy","Zulia","Capital District"
            };
            return venezuelaStates;
        }

        else if (countryName == "Ecuador") {
            String[] ecuadorStates = {
                "Azuay","Bolívar","Cañar","Carchi","Chimborazo","Cotopaxi","El Oro","Esmeraldas",
                "Galápagos","Guayas","Imbabura","Loja","Los Ríos","Manabí","Morona Santiago","Napo",
                "Orellana","Pastaza","Pichincha","Santa Elena","Santo Domingo de los Tsáchilas","Sucumbíos","Tungurahua","Zamora-Chinchipe"
            };
            return ecuadorStates;
        }

        else if (countryName == "Bolivia") {
            String[] boliviaStates = {
                "Chuquisaca","La Paz","Cochabamba","Oruro","Potosí","Santa Cruz","Beni","Pando"
            };
            return boliviaStates;
        }

        else if (countryName == "Paraguay") {
            String[] paraguayStates = {
                "Alto Paraná","Amambay","Asunción","Boquerón","Caaguazú","Caazapá","Canindeyú","Central",
                "Concepción","Cordillera","Guairá","Itapúa","Misiones","Neembucú","Paraguarí","Presidente Hayes","San Pedro"
            };
            return paraguayStates;
        }

        else if (countryName == "Uruguay") {
            String[] uruguayStates = {
                "Artigas","Canelones","Cerro Largo","Colonia","Durazno","Flores","Florida","Lavalleja",
                "Maldonado","Montevideo","Paysandú","Río Negro","Rivera","Rocha","Salto","San José",
                "Soriano","Tacuarembó","Treinta y Tres"
            };
            return uruguayStates;
        }

        else if (countryName == "Morocco") {
            String[] moroccoStates = {
                "Casablanca-Settat","Marrakesh-Safi","Rabat-Salé-Kénitra","Fès-Meknès","Tanger-Tetouan-Al Hoceima",
                "Souss-Massa","Béni Mellal-Khénifra","Oriental","Drâa-Tafilalet","Guelmim-Oued Noun","Laâyoune-Sakia El Hamra",
                "Dakhla-Oued Ed-Dahab"
            };
            return moroccoStates;
        }

        else if (countryName == "Algeria") {
            String[] algeriaStates = {
                "Adrar","Chlef","Laghouat","Oum El Bouaghi","Batna","Béjaïa","Biskra","Béchar","Blida","Bouira",
                "Tamanrasset","Tébessa","Tlemcen","Tiaret","Tizi Ouzou","Algiers","Djelfa","Jijel","Sétif","Saïda",
                "Skikda","Sidi Bel Abbès","Annaba","Guelma","Constantine","Médéa","Mostaganem","M'Sila","Mascara","Ouargla",
                "Oran","El Bayadh","Illizi","Bordj Bou Arreridj","Boumerdès","El Tarf","Tindouf","Tissemsilt","El Oued","Khenchela",
                "Souk Ahras","Tipaza","Mila","Aïn Defla","Naama","Aïn Témouchent","Ghardaïa","Relizane"
            };
            return algeriaStates;
        }

        else if (countryName == "Tunisia") {
            String[] tunisiaStates = {
                "Ariana","Beja","Ben Arous","Bizerte","Gabes","Gafsa","Jendouba","Kairouan",
                "Kasserine","Kebili","Kef","Mahdia","Manouba","Medenine","Monastir","Nabeul",
                "Sfax","Sidi Bouzid","Siliana","Sousse","Tataouine","Tozeur","Tunis","Zaghouan"
            };
            return tunisiaStates;
        }

        else if (countryName == "Libya") {
            String[] libyaStates = {
                "Tripoli","Benghazi","Misrata","Al Jufrah","Al Kufrah","Ajdabiya","Al Marj","Al Wahat","Benghazi","Zawiya"
            };
            return libyaStates;
        }

        else if (countryName == "Sudan") {
            String[] sudanStates = {
                "Khartoum","North Darfur","South Darfur","West Darfur","East Darfur","North Kordofan","South Kordofan",
                "West Kordofan","Blue Nile","White Nile","Northern","River Nile","Gezira","Sennar","Red Sea"
            };
            return sudanStates;
        }

        else if (countryName == "Ethiopia") {
            String[] ethiopiaStates = {
                "Addis Ababa","Afar","Amhara","Benishangul-Gumuz","Dire Dawa","Gambela","Harari","Oromia","Sidama","Somali","Southern Nations, Nationalities, and Peoples' Region","Tigray"
            };
            return ethiopiaStates;
        }

        else if (countryName == "Kenya") {
            String[] kenyaStates = {
                "Mombasa","Kwale","Kilifi","Tana River","Lamu","Taita-Taveta","Garissa","Wajir","Mandera","Marsabit",
                "Isiolo","Meru","Tharaka-Nithi","Embu","Kitui","Machakos","Makueni","Nyandarua","Nyeri","Kirinyaga",
                "Murang'a","Kiambu","Turkana","West Pokot","Samburu","Trans-Nzoia","Uasin Gishu","Elgeyo-Marakwet","Nandi","Baringo",
                "Laikipia","Nakuru","Narok","Kajiado","Kericho","Bomet","Kakamega","Vihiga","Bungoma","Busia"
            };
            return kenyaStates;
        }

        else if (countryName == "Tanzania") {
            String[] tanzaniaStates = {
                "Arusha","Dar es Salaam","Dodoma","Geita","Iringa","Kagera","Katavi","Kigoma","Kilimanjaro","Lindi",
                "Manyara","Mara","Mbeya","Morogoro","Mtwara","Mwanza","Njombe","Pemba North","Pemba South","Pwani",
                "Rukwa","Ruvuma","Shinyanga","Simiyu","Singida","Tabora","Tanga","Zanzibar North","Zanzibar South"
            };
            return tanzaniaStates;
        }

        else if (countryName == "Uganda") {
            String[] ugandaStates = {
                "Central","Eastern","Northern","Western"
            };
            return ugandaStates;
        }

        else if (countryName == "Ghana") {
            String[] ghanaStates = {
                "Ahafo","Ashanti","Bono","Bono East","Central","Eastern","Greater Accra","North East","Northern",
                "Oti","Savannah","Upper East","Upper West","Volta","Western","Western North"
            };
            return ghanaStates;
        }
		else if (countryName == "Nigeria") {
            String[] nigeriaStates = {
                "Abia","Adamawa","Akwa Ibom","Anambra","Bauchi","Bayelsa","Benue","Borno","Cross River","Delta",
                "Ebonyi","Edo","Ekiti","Enugu","Gombe","Imo","Jigawa","Kaduna","Kano","Katsina",
                "Kebbi","Kogi","Kwara","Lagos","Nasarawa","Niger","Ogun","Ondo","Osun","Oyo",
                "Plateau","Rivers","Sokoto","Taraba","Yobe","Zamfara","FCT"
            };
            return nigeriaStates;
        }

        else if (countryName == "South Africa") {
            String[] saStates = {
                "Eastern Cape","Free State","Gauteng","KwaZulu-Natal","Limpopo","Mpumalanga","Northern Cape","North West","Western Cape"
            };
            return saStates;
        }

        else if (countryName == "Egypt") {
            String[] egyptStates = {
                "Cairo","Giza","Alexandria","Luxor","Aswan","Suez","Port Said","Faiyum","Ismailia","Asyut",
                "Red Sea","North Sinai","South Sinai","Qalyubia","Qena","Beni Suef","Fayoum","Gharbia","Sharqia","Sohag"
            };
            return egyptStates;
        }

        else if (countryName == "Morocco") {
            String[] moroccoStates = {
                "Casablanca-Settat","Marrakesh-Safi","Rabat-Salé-Kénitra","Fès-Meknès","Tanger-Tetouan-Al Hoceima",
                "Souss-Massa","Béni Mellal-Khénifra","Oriental","Drâa-Tafilalet","Guelmim-Oued Noun","Laâyoune-Sakia El Hamra",
                "Dakhla-Oued Ed-Dahab"
            };
            return moroccoStates;
        }

        else if (countryName == "Algeria") {
            String[] algeriaStates = {
                "Adrar","Chlef","Laghouat","Oum El Bouaghi","Batna","Béjaïa","Biskra","Béchar","Blida","Bouira",
                "Tamanrasset","Tébessa","Tlemcen","Tiaret","Tizi Ouzou","Algiers","Djelfa","Jijel","Sétif","Saïda",
                "Skikda","Sidi Bel Abbès","Annaba","Guelma","Constantine","Médéa","Mostaganem","M'Sila","Mascara","Ouargla",
                "Oran","El Bayadh","Illizi","Bordj Bou Arreridj","Boumerdès","El Tarf","Tindouf","Tissemsilt","El Oued","Khenchela",
                "Souk Ahras","Tipaza","Mila","Aïn Defla","Naama","Aïn Témouchent","Ghardaïa","Relizane"
            };
            return algeriaStates;
        }

        else if (countryName == "Kenya") {
            String[] kenyaStates = {
                "Mombasa","Kwale","Kilifi","Tana River","Lamu","Taita-Taveta","Garissa","Wajir","Mandera","Marsabit",
                "Isiolo","Meru","Tharaka-Nithi","Embu","Kitui","Machakos","Makueni","Nyandarua","Nyeri","Kirinyaga",
                "Murang'a","Kiambu","Turkana","West Pokot","Samburu","Trans-Nzoia","Uasin Gishu","Elgeyo-Marakwet","Nandi","Baringo",
                "Laikipia","Nakuru","Narok","Kajiado","Kericho","Bomet","Kakamega","Vihiga","Bungoma","Busia"
            };
            return kenyaStates;
        }

        else if (countryName == "Uganda") {
            String[] ugandaStates = {
                "Central","Eastern","Northern","Western"
            };
            return ugandaStates;
        }

        else if (countryName == "Tanzania") {
            String[] tanzaniaStates = {
                "Arusha","Dar es Salaam","Dodoma","Geita","Iringa","Kagera","Katavi","Kigoma","Kilimanjaro","Lindi",
                "Manyara","Mara","Mbeya","Morogoro","Mtwara","Mwanza","Njombe","Pemba North","Pemba South","Pwani",
                "Rukwa","Ruvuma","Shinyanga","Simiyu","Singida","Tabora","Tanga","Zanzibar North","Zanzibar South"
            };
            return tanzaniaStates;
        }

        else if (countryName == "Ghana") {
            String[] ghanaStates = {
                "Ahafo","Ashanti","Bono","Bono East","Central","Eastern","Greater Accra","North East","Northern",
                "Oti","Savannah","Upper East","Upper West","Volta","Western","Western North"
            };
            return ghanaStates;
        }

        else if (countryName == "Ethiopia") {
            String[] ethiopiaStates = {
                "Addis Ababa","Afar","Amhara","Benishangul-Gumuz","Dire Dawa","Gambela","Harari","Oromia","Sidama","Somali","Southern Nations, Nationalities, and Peoples' Region","Tigray"
            };
            return ethiopiaStates;
        }

        else if (countryName == "Sudan") {
            String[] sudanStates = {
                "Khartoum","North Darfur","South Darfur","West Darfur","East Darfur","North Kordofan","South Kordofan",
                "West Kordofan","Blue Nile","White Nile","Northern","River Nile","Gezira","Sennar","Red Sea"
            };
            return sudanStates;
        }

        else if (countryName == "Cameroon") {
            String[] cameroonStates = {
                "Adamawa","Centre","East","Far North","Littoral","North","North-West","South","South-West","West"
            };
            return cameroonStates;
        }

        else if (countryName == "Ivory Coast") {
            String[] ivoryCoastStates = {
                "Abidjan","Bas-Sassandra","Comoé","Denguélé","Dix-Huit Montagnes","Fromager","Haut-Sassandra","Lacs",
                "Lagunes","Montagnes","Sassandra-Marahoué","Savanes","Vallée du Bandama","Woroba","Yamoussoukro","Zanzan"
            };
            return ivoryCoastStates;
        }

        else if (countryName == "Senegal") {
            String[] senegalStates = {
                "Dakar","Diourbel","Fatick","Kaolack","Kédougou","Kolda","Louga","Matam","Saint-Louis","Sédhiou","Tambacounda","Thiès","Ziguinchor"
            };
            return senegalStates;
        }

        else if (countryName == "Mali") {
            String[] maliStates = {
                "Bamako","Gao","Kayes","Kidal","Koulikoro","Mopti","Segou","Sikasso","Tombouctou"
            };
            return maliStates;
        }

        else if (countryName == "Burkina Faso") {
            String[] burkinaStates = {
                "Boucle du Mouhoun","Cascades","Centre","Centre-Est","Centre-Nord","Centre-Ouest","Centre-Sud",
                "Est","Hauts-Bassins","Nord","Plateau-Central","Sahel","Sud-Ouest"
            };
            return burkinaStates;
        }

        else if (countryName == "Niger") {
            String[] nigerStates = {
                "Agadez","Diffa","Dosso","Maradi","Niamey","Tahoua","Tillabéri","Zinder"
            };
            return nigerStates;
        }
		else if (countryName == "Argentina") {
            String[] argentinaStates = {
                "Buenos Aires","Catamarca","Chaco","Chubut","Córdoba","Corrientes","Entre Ríos","Formosa",
                "Jujuy","La Pampa","La Rioja","Mendoza","Misiones","Neuquén","Río Negro","Salta",
                "San Juan","San Luis","Santa Cruz","Santa Fe","Santiago del Estero","Tierra del Fuego","Tucumán"
            };
            return argentinaStates;
        }

        else if (countryName == "Brazil") {
            String[] brazilStates = {
                "Acre","Alagoas","Amapá","Amazonas","Bahia","Ceará","Distrito Federal","Espírito Santo","Goiás","Maranhão",
                "Mato Grosso","Mato Grosso do Sul","Minas Gerais","Pará","Paraíba","Paraná","Pernambuco","Piauí",
                "Rio de Janeiro","Rio Grande do Norte","Rio Grande do Sul","Rondônia","Roraima","Santa Catarina","São Paulo","Sergipe","Tocantins"
            };
            return brazilStates;
        }

        else if (countryName == "Mexico") {
            String[] mexicoStates = {
                "Aguascalientes","Baja California","Baja California Sur","Campeche","Chiapas","Chihuahua",
                "Coahuila","Colima","Durango","Guanajuato","Guerrero","Hidalgo","Jalisco","México","Michoacán",
                "Morelos","Nayarit","Nuevo León","Oaxaca","Puebla","Querétaro","Quintana Roo","San Luis Potosí",
                "Sinaloa","Sonora","Tabasco","Tamaulipas","Tlaxcala","Veracruz","Yucatán","Zacatecas"
            };
            return mexicoStates;
        }

        else if (countryName == "Canada") {
            String[] canadaStates = {
                "Alberta","British Columbia","Manitoba","New Brunswick","Newfoundland and Labrador",
                "Nova Scotia","Ontario","Prince Edward Island","Quebec","Saskatchewan","Northwest Territories",
                "Nunavut","Yukon"
            };
            return canadaStates;
        }

        else if (countryName == "United Kingdom") {
            String[] ukStates = {
                "England","Scotland","Wales","Northern Ireland"
            };
            return ukStates;
        }

        else if (countryName == "Ireland") {
            String[] irelandStates = {
                "Carlow","Cavan","Clare","Cork","Donegal","Dublin","Galway","Kerry","Kildare","Kilkenny",
                "Laois","Leitrim","Limerick","Longford","Louth","Mayo","Meath","Monaghan","Offaly","Roscommon",
                "Sligo","Tipperary","Waterford","Westmeath","Wexford","Wicklow"
            };
            return irelandStates;
        }

        else if (countryName == "Australia") {
            String[] australiaStates = {
                "New South Wales","Queensland","South Australia","Tasmania","Victoria","Western Australia","Australian Capital Territory","Northern Territory"
            };
            return australiaStates;
        }

        else if (countryName == "New Zealand") {
            String[] nzStates = {
                "Auckland","Bay of Plenty","Canterbury","Gisborne","Hawke's Bay","Manawatu-Wanganui","Marlborough",
                "Nelson","Northland","Otago","Southland","Taranaki","Tasman","Waikato","Wellington","West Coast"
            };
            return nzStates;
        }

        else if (countryName == "Japan") {
            String[] japanStates = {
                "Aichi","Akita","Aomori","Chiba","Ehime","Fukui","Fukuoka","Fukushima","Gifu","Gunma",
                "Hiroshima","Hokkaido","Hyogo","Ibaraki","Ishikawa","Iwate","Kagawa","Kagoshima","Kanagawa",
                "Kochi","Kumamoto","Kyoto","Mie","Miyagi","Miyazaki","Nagano","Nagasaki","Nara","Niigata",
                "Oita","Okayama","Okinawa","Osaka","Saga","Saitama","Shiga","Shimane","Shizuoka","Tochigi",
                "Tokushima","Tokyo","Tottori","Toyama","Wakayama","Yamagata","Yamaguchi","Yamanashi"
            };
            return japanStates;
        }

        else if (countryName == "China") {
            String[] chinaStates = {
                "Anhui","Beijing","Chongqing","Fujian","Gansu","Guangdong","Guangxi","Guizhou","Hainan","Hebei",
                "Heilongjiang","Henan","Hong Kong","Hubei","Hunan","Inner Mongolia","Jiangsu","Jiangxi","Jilin",
                "Liaoning","Macau","Ningxia","Qinghai","Shaanxi","Shandong","Shanghai","Shanxi","Sichuan","Tianjin",
                "Tibet","Xinjiang","Yunnan","Zhejiang"
            };
            return chinaStates;
        }

        else if (countryName == "India") {
            String[] indiaStates = {
                "Andhra Pradesh","Arunachal Pradesh","Assam","Bihar","Chhattisgarh",
                "Goa","Gujarat","Haryana","Himachal Pradesh","Jharkhand",
                "Karnataka","Kerala","Madhya Pradesh","Maharashtra","Manipur",
                "Meghalaya","Mizoram","Nagaland","Odisha","Punjab",
                "Rajasthan","Sikkim","Tamil Nadu","Telangana","Tripura",
                "Uttar Pradesh","Uttarakhand","West Bengal"
            };
            return indiaStates;
        }

        else if (countryName == "Russia") {
            String[] russiaStates = {
                "Adygea","Altai Krai","Altai Republic","Amur Oblast","Arkhangelsk Oblast","Astrakhan Oblast","Bashkortostan",
                "Belgorod Oblast","Bryansk Oblast","Buryatia","Chechen Republic","Chelyabinsk Oblast","Chukotka","Chuvashia",
                "Dagestan","Ingushetia","Irkutsk Oblast","Ivanovo Oblast","Jewish Autonomous Oblast","Kabardino-Balkaria",
                "Kaliningrad Oblast","Kalmykia","Kaluga Oblast","Kamchatka Krai","Karachay-Cherkessia","Karelia","Kemerovo Oblast",
                "Khabarovsk Krai","Khakassia","Khanty-Mansi Autonomous Okrug","Kirov Oblast","Komi","Kostroma Oblast","Krasnodar Krai",
                "Krasnoyarsk Krai","Kurgan Oblast","Kursk Oblast","Leningrad Oblast","Lipetsk Oblast","Magadan Oblast","Mari El",
                "Mordovia","Moscow","Moscow Oblast","Murmansk Oblast","Nenets Autonomous Okrug","Nizhny Novgorod Oblast"
            };
            return russiaStates;
        }

        else if (countryName == "South Korea") {
            String[] skoreaStates = {
                "Busan","Daegu","Daejeon","Gwangju","Incheon","Seoul","Ulsan","Gyeonggi","Gangwon","North Chungcheong","South Chungcheong","North Jeolla","South Jeolla","North Gyeongsang","South Gyeongsang","Jeju"
            };
            return skoreaStates;
        }

        return null;
    }
	public static void displayStates(String[] states) {

        System.out.println("Fetching states...");

            for (String state : states) {
                System.out.println(state);
            }

        System.out.println("End of method");
    }
}
