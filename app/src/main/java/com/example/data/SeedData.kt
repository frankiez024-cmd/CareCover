package com.example.data

object SeedData {

    val plans: List<InsurancePlanEntity> = listOf(
        InsurancePlanEntity(
            id = "bcbs_gold_ppo",
            carrierName = "Blue Cross Blue Shield",
            planName = "Blue Shield Gold 80 PPO",
            planCode = "BCBS-PPO-G80",
            planType = "PPO",
            metalLevel = "Gold",
            networkTier = NetworkTier.TIER_1_PREFERRED.name,
            networkTierLabel = "Tier 1 Preferred & Tier 2 PPO",
            typicalPrimaryCopay = "$20 Tier 1 / $35 Tier 2",
            typicalUrgentCopay = "$40 copay",
            deductibleSummary = "$1,000 individual / $2,000 family",
            memberSupportPhone = "1-888-254-2721",
            notes = "Broad nationwide PPO network; no primary care referral required for specialists."
        ),
        InsurancePlanEntity(
            id = "bcbs_silver_hmo",
            carrierName = "Blue Cross Blue Shield",
            planName = "Blue Shield Silver 70 Trio HMO",
            planCode = "BCBS-HMO-S70",
            planType = "HMO",
            metalLevel = "Silver",
            networkTier = NetworkTier.HMO_IN_NETWORK.name,
            networkTierLabel = "HMO In-Network",
            typicalPrimaryCopay = "$30 copay",
            typicalUrgentCopay = "$55 copay",
            deductibleSummary = "$3,200 individual / $6,400 family",
            memberSupportPhone = "1-888-254-2721",
            notes = "Requires selecting a Primary Care Physician (PCP) for specialist referrals."
        ),
        InsurancePlanEntity(
            id = "bcbs_bronze_hdhp",
            carrierName = "Blue Cross Blue Shield",
            planName = "Blue Cross Bronze HDHP 6500",
            planCode = "BCBS-HDHP-B65",
            planType = "HDHP",
            metalLevel = "Bronze",
            networkTier = NetworkTier.TIER_2_STANDARD.name,
            networkTierLabel = "Tier 2 Standard PPO",
            typicalPrimaryCopay = "$45 after deductible",
            typicalUrgentCopay = "$75 after deductible",
            deductibleSummary = "$6,500 individual HSA-eligible",
            memberSupportPhone = "1-888-254-2721",
            notes = "Preventive visits covered 100% before deductible; HSA compatible."
        ),
        InsurancePlanEntity(
            id = "uhc_choice_plus",
            carrierName = "UnitedHealthcare",
            planName = "UHC Choice Plus Tiered PPO",
            planCode = "UHC-CP-T1",
            planType = "PPO",
            metalLevel = "Employer Group",
            networkTier = NetworkTier.TIER_1_PREFERRED.name,
            networkTierLabel = "Tier 1 Premium & Tier 2 Standard",
            typicalPrimaryCopay = "$15 Tier 1 / $35 Tier 2",
            typicalUrgentCopay = "$45 copay",
            deductibleSummary = "$1,250 individual / $2,500 family",
            memberSupportPhone = "1-866-633-2446",
            notes = "Tier 1 UnitedHealth Premium Care physicians offer lowest out-of-pocket cost."
        ),
        InsurancePlanEntity(
            id = "uhc_navigate_hmo",
            carrierName = "UnitedHealthcare",
            planName = "UHC Navigate Balanced HMO",
            planCode = "UHC-NAV-HMO",
            planType = "HMO",
            metalLevel = "Silver",
            networkTier = NetworkTier.HMO_IN_NETWORK.name,
            networkTierLabel = "HMO Coordinated Network",
            typicalPrimaryCopay = "$25 copay",
            typicalUrgentCopay = "$50 copay",
            deductibleSummary = "$2,500 individual / $5,000 family",
            memberSupportPhone = "1-866-633-2446",
            notes = "PCP referral required for specialist appointments; urgent care walk-ins covered."
        ),
        InsurancePlanEntity(
            id = "uhc_medicare_adv",
            carrierName = "UnitedHealthcare",
            planName = "AARP Medicare Advantage Choice PPO",
            planCode = "UHC-MA-PPO",
            planType = "Medicare Advantage",
            metalLevel = "Medicare Part C",
            networkTier = NetworkTier.MEDICARE_ADVANTAGE.name,
            networkTierLabel = "Medicare Advantage PPO",
            typicalPrimaryCopay = "$0 Tier 1 / $15 Tier 2",
            typicalUrgentCopay = "$35 copay",
            deductibleSummary = "$0 medical deductible",
            memberSupportPhone = "1-877-370-4892",
            ageGroupEligibility = "Seniors (65+)",
            notes = "Includes Part D prescription, preventive dental, and annual vision exam."
        ),
        InsurancePlanEntity(
            id = "aetna_open_access_epo",
            carrierName = "Aetna",
            planName = "Aetna Open Access Elect Choice EPO",
            planCode = "AET-EPO-OA",
            planType = "EPO",
            metalLevel = "Gold",
            networkTier = NetworkTier.EPO_IN_NETWORK.name,
            networkTierLabel = "EPO In-Network (No Referrals)",
            typicalPrimaryCopay = "$25 copay",
            typicalUrgentCopay = "$50 copay",
            deductibleSummary = "$1,500 individual / $3,000 family",
            memberSupportPhone = "1-800-872-3862",
            notes = "In-network only except emergencies; no specialist referrals required."
        ),
        InsurancePlanEntity(
            id = "aetna_cvs_silver",
            carrierName = "Aetna",
            planName = "Aetna CVS Health Silver 4",
            planCode = "AET-CVS-S4",
            planType = "POS",
            metalLevel = "Silver",
            networkTier = NetworkTier.TIER_1_PREFERRED.name,
            networkTierLabel = "Tier 1 MinuteClinic & Standard",
            typicalPrimaryCopay = "$20 copay ($0 MinuteClinic)",
            typicalUrgentCopay = "$45 copay",
            deductibleSummary = "$2,900 individual / $5,800 family",
            memberSupportPhone = "1-855-586-6959",
            notes = "$0 walk-in visits at in-network MinuteClinic & CVS HealthHUB locations."
        ),
        InsurancePlanEntity(
            id = "cigna_open_access_ppo",
            carrierName = "Cigna",
            planName = "Cigna Open Access Plus PPO",
            planCode = "CIG-OAP-PPO",
            planType = "PPO",
            metalLevel = "Employer Group",
            networkTier = NetworkTier.PPO_IN_NETWORK.name,
            networkTierLabel = "PPO Open Access Tier 1 & 2",
            typicalPrimaryCopay = "$20 copay",
            typicalUrgentCopay = "$45 copay",
            deductibleSummary = "$1,000 individual / $2,000 family",
            memberSupportPhone = "1-800-997-1654",
            notes = "National Open Access Plus network including telehealth and behavioral health."
        ),
        InsurancePlanEntity(
            id = "cigna_connect_epo",
            carrierName = "Cigna",
            planName = "Cigna Connect Bronze 6000 EPO",
            planCode = "CIG-CON-EPO",
            planType = "EPO",
            metalLevel = "Bronze",
            networkTier = NetworkTier.EPO_IN_NETWORK.name,
            networkTierLabel = "EPO Focused Network",
            typicalPrimaryCopay = "$40 first 3 visits",
            typicalUrgentCopay = "$70 copay",
            deductibleSummary = "$6,000 individual / $12,000 family",
            memberSupportPhone = "1-800-997-1654",
            notes = "Focused regional EPO network; verify facility tier before scheduling."
        ),
        InsurancePlanEntity(
            id = "kaiser_platinum_hmo",
            carrierName = "Kaiser Permanente",
            planName = "Kaiser Permanente Platinum 90 HMO",
            planCode = "KP-HMO-P90",
            planType = "HMO",
            metalLevel = "Platinum",
            networkTier = NetworkTier.HMO_IN_NETWORK.name,
            networkTierLabel = "Integrated HMO Tier 1",
            typicalPrimaryCopay = "$15 copay",
            typicalUrgentCopay = "$15 copay",
            deductibleSummary = "$0 deductible",
            memberSupportPhone = "1-800-464-4000",
            notes = "All-in-one Kaiser Permanente medical centers, labs, and pharmacies."
        ),
        InsurancePlanEntity(
            id = "kaiser_silver_hmo",
            carrierName = "Kaiser Permanente",
            planName = "Kaiser Permanente Silver 70 HMO",
            planCode = "KP-HMO-S70",
            planType = "HMO",
            metalLevel = "Silver",
            networkTier = NetworkTier.HMO_IN_NETWORK.name,
            networkTierLabel = "Integrated HMO Network",
            typicalPrimaryCopay = "$40 copay",
            typicalUrgentCopay = "$40 copay",
            deductibleSummary = "$3,700 individual / $7,400 family",
            memberSupportPhone = "1-800-464-4000",
            notes = "Integrated electronic records across Kaiser clinics and pharmacies."
        ),
        InsurancePlanEntity(
            id = "humana_gold_plus",
            carrierName = "Humana",
            planName = "Humana Gold Plus Medicare HMO",
            planCode = "HUM-MA-HMO",
            planType = "Medicare Advantage",
            metalLevel = "Medicare Part C",
            networkTier = NetworkTier.MEDICARE_ADVANTAGE.name,
            networkTierLabel = "Medicare Advantage HMO",
            typicalPrimaryCopay = "$0 primary care",
            typicalUrgentCopay = "$30 copay",
            deductibleSummary = "$0 deductible",
            memberSupportPhone = "1-800-457-4708",
            ageGroupEligibility = "Seniors (65+)",
            notes = "Includes dental, hearing aid allowance, and SilverSneakers."
        ),
        InsurancePlanEntity(
            id = "humana_choice_ppo",
            carrierName = "Humana",
            planName = "HumanaChoice Regional PPO",
            planCode = "HUM-REG-PPO",
            planType = "PPO",
            metalLevel = "Medicare Part C",
            networkTier = NetworkTier.PPO_IN_NETWORK.name,
            networkTierLabel = "PPO Tier 1 & Tier 2",
            typicalPrimaryCopay = "$10 Tier 1 / $25 Tier 2",
            typicalUrgentCopay = "$40 copay",
            deductibleSummary = "$500 annual deductible",
            memberSupportPhone = "1-800-457-4708",
            ageGroupEligibility = "Seniors (65+)",
            notes = "Allows out-of-network visits at higher cost-share; no referral needed."
        ),
        InsurancePlanEntity(
            id = "medicare_original",
            carrierName = "Medicare",
            planName = "Original Medicare (Part A & Part B)",
            planCode = "MED-ORIG-AB",
            planType = "Federal Fee-for-Service",
            metalLevel = "Federal Program",
            networkTier = NetworkTier.MEDICARE_ADVANTAGE.name,
            networkTierLabel = "Medicare Participating Providers",
            typicalPrimaryCopay = "20% after Part B deductible",
            typicalUrgentCopay = "20% coinsurance",
            deductibleSummary = "$240 Part B annual deductible",
            memberSupportPhone = "1-800-633-4227",
            ageGroupEligibility = "Seniors (65+)",
            notes = "Accepted by any Medicare-participating physician or hospital nationwide."
        ),
        InsurancePlanEntity(
            id = "medicaid_managed",
            carrierName = "Medicaid",
            planName = "State Medicaid Managed Care",
            planCode = "MCD-MC-STD",
            planType = "Medicaid",
            metalLevel = "State Program",
            networkTier = NetworkTier.MEDICAID_MANAGED.name,
            networkTierLabel = "Medicaid Managed Network",
            typicalPrimaryCopay = "$0 - $3 copay",
            typicalUrgentCopay = "$0 copay",
            deductibleSummary = "$0 deductible",
            memberSupportPhone = "1-877-267-2323",
            notes = "Covers community health centers, clinics, hospitals, dental, and prescriptions."
        ),
        InsurancePlanEntity(
            id = "molina_silver_care",
            carrierName = "Molina Healthcare",
            planName = "Molina Marketplace Silver 70",
            planCode = "MOL-MKT-S70",
            planType = "HMO",
            metalLevel = "Silver",
            networkTier = NetworkTier.MEDICAID_MANAGED.name,
            networkTierLabel = "Tier 1 Community & HMO",
            typicalPrimaryCopay = "$20 copay",
            typicalUrgentCopay = "$45 copay",
            deductibleSummary = "$2,800 individual / $5,600 family",
            memberSupportPhone = "1-888-562-5442",
            notes = "Strong coverage across community clinics and federally qualified health centers."
        ),
        InsurancePlanEntity(
            id = "ambetter_balanced_care",
            carrierName = "Ambetter / Centene",
            planName = "Ambetter Balanced Care 12",
            planCode = "AMB-BC12-EPO",
            planType = "EPO",
            metalLevel = "Silver",
            networkTier = NetworkTier.TIER_2_STANDARD.name,
            networkTierLabel = "Tier 2 Marketplace EPO",
            typicalPrimaryCopay = "$25 copay",
            typicalUrgentCopay = "$55 copay",
            deductibleSummary = "$3,500 individual / $7,000 family",
            memberSupportPhone = "1-877-687-1169",
            notes = "Includes virtual 24/7 urgent care and prescription drug tiers."
        ),
        InsurancePlanEntity(
            id = "superior_tx_star_medicaid",
            carrierName = "Superior HealthPlan",
            planName = "Superior HealthPlan STAR (Texas Medicaid)",
            planCode = "SUP-TX-STAR",
            planType = "Medicaid STAR",
            metalLevel = "Texas Medicaid",
            networkTier = NetworkTier.MEDICAID_MANAGED.name,
            networkTierLabel = "Texas STAR Medicaid In-Network",
            typicalPrimaryCopay = "$0 copay",
            typicalUrgentCopay = "$0 copay",
            deductibleSummary = "$0 deductible",
            memberSupportPhone = "1-800-783-5386",
            ageGroupEligibility = "Children & Youth, Pregnant Adults (TX Medicaid)",
            notes = "Texas Medicaid STAR plan covering primary care, urgent care, mental health, maternity, and prescriptions across Texas."
        ),
        InsurancePlanEntity(
            id = "superior_tx_star_plus",
            carrierName = "Superior HealthPlan",
            planName = "Superior HealthPlan STAR+PLUS (TX)",
            planCode = "SUP-TX-SPLUS",
            planType = "Medicaid STAR+PLUS",
            metalLevel = "Texas Medicaid",
            networkTier = NetworkTier.MEDICAID_MANAGED.name,
            networkTierLabel = "STAR+PLUS Long-Term & Medical",
            typicalPrimaryCopay = "$0 copay",
            typicalUrgentCopay = "$0 copay",
            deductibleSummary = "$0 deductible",
            memberSupportPhone = "1-877-277-9772",
            ageGroupEligibility = "Adults & Seniors (65+)",
            notes = "Integrated acute, behavioral health, and long-term support services for Texas seniors and adults with disabilities."
        ),
        InsurancePlanEntity(
            id = "superior_tx_ambetter",
            carrierName = "Superior HealthPlan",
            planName = "Ambetter from Superior HealthPlan (TX Silver)",
            planCode = "SUP-TX-AMB-S",
            planType = "HMO / Marketplace",
            metalLevel = "Silver",
            networkTier = NetworkTier.TIER_1_PREFERRED.name,
            networkTierLabel = "Tier 1 Texas Marketplace Network",
            typicalPrimaryCopay = "$15 Tier 1 / $30 Tier 2",
            typicalUrgentCopay = "$45 copay",
            deductibleSummary = "$2,500 individual / $5,000 family",
            memberSupportPhone = "1-877-687-1196",
            ageGroupEligibility = "Children, Adults & Seniors",
            notes = "Texas ACA Marketplace plan backed by Superior HealthPlan; includes 24/7 telehealth and Texas hospital access."
        ),
        InsurancePlanEntity(
            id = "superior_tx_wellcare",
            carrierName = "Superior HealthPlan",
            planName = "Wellcare by Allwell (Superior TX Medicare Adv.)",
            planCode = "SUP-TX-MA-HMO",
            planType = "Medicare Advantage",
            metalLevel = "Medicare Part C",
            networkTier = NetworkTier.MEDICARE_ADVANTAGE.name,
            networkTierLabel = "Texas Medicare Advantage Tier 1",
            typicalPrimaryCopay = "$0 primary care",
            typicalUrgentCopay = "$30 copay",
            deductibleSummary = "$0 medical deductible",
            memberSupportPhone = "1-844-796-6811",
            ageGroupEligibility = "Seniors (65+)",
            notes = "Texas Medicare Advantage plan from Superior HealthPlan with dental, vision, hearing, and Part D coverage."
        ),
        InsurancePlanEntity(
            id = "delta_dental_ppo",
            carrierName = "Delta Dental",
            planName = "Delta Dental PPO Family & Senior",
            planCode = "DD-PPO-FAM",
            planType = "Dental PPO",
            metalLevel = "Dental Plan",
            networkTier = NetworkTier.PPO_IN_NETWORK.name,
            networkTierLabel = "Delta Dental PPO Premier",
            typicalPrimaryCopay = "$0 cleanings & exams",
            typicalUrgentCopay = "20% basic / emergency dental",
            deductibleSummary = "$50 annual dental deductible",
            memberSupportPhone = "1-800-765-6003",
            ageGroupEligibility = "Children, Adults & Seniors",
            notes = "100% preventive cleanings, X-rays, and pediatric fluoride for children, adults, and seniors."
        ),
        InsurancePlanEntity(
            id = "dentaquest_tx_children",
            carrierName = "DentaQuest",
            planName = "DentaQuest Texas Medicaid & CHIP Dental",
            planCode = "DQ-TX-CHIP",
            planType = "Medicaid Dental",
            metalLevel = "Children's Dental",
            networkTier = NetworkTier.MEDICAID_MANAGED.name,
            networkTierLabel = "Texas CHIP / STAR Dental",
            typicalPrimaryCopay = "$0 preventive & exams",
            typicalUrgentCopay = "$0 emergency dental",
            deductibleSummary = "$0 deductible",
            memberSupportPhone = "1-800-516-0165",
            ageGroupEligibility = "Children & Youth (Under 21)",
            notes = "Texas Medicaid STAR and CHIP dental benefits for infants, children, and teens up to age 20."
        ),
        InsurancePlanEntity(
            id = "vsp_vision_choice",
            carrierName = "VSP Vision Care",
            planName = "VSP Choice Family Vision Plan",
            planCode = "VSP-CH-FAM",
            planType = "Vision PPO",
            metalLevel = "Vision Plan",
            networkTier = NetworkTier.TIER_1_PREFERRED.name,
            networkTierLabel = "VSP Choice Tier 1",
            typicalPrimaryCopay = "$15 annual eye exam",
            typicalUrgentCopay = "$20 urgent eye exam",
            deductibleSummary = "$150 annual frame allowance",
            memberSupportPhone = "1-800-877-7195",
            ageGroupEligibility = "Children, Adults & Seniors",
            notes = "Covers comprehensive eye exams, pediatric lenses, and progressive senior eyeglasses."
        ),
        InsurancePlanEntity(
            id = "eyemed_senior_access",
            carrierName = "EyeMed",
            planName = "EyeMed Access Adult & Senior Vision",
            planCode = "EYE-ACC-SR",
            planType = "Vision Network",
            metalLevel = "Adult & Senior Vision",
            networkTier = NetworkTier.PPO_IN_NETWORK.name,
            networkTierLabel = "EyeMed Access Network",
            typicalPrimaryCopay = "$10 annual exam",
            typicalUrgentCopay = "$20 medical eye visit",
            deductibleSummary = "$175 frame or low-vision aid allowance",
            memberSupportPhone = "1-866-939-3633",
            ageGroupEligibility = "Adults & Seniors (65+)",
            notes = "Specialized adult & senior vision plan covering diabetic retinal exams, glaucoma screening, and low-vision magnifiers."
        ),
        InsurancePlanEntity(
            id = "superior_tx_envolve_vision_dental",
            carrierName = "Superior HealthPlan",
            planName = "Superior Envolve Dental & Vision (TX)",
            planCode = "SUP-TX-ENV-DV",
            planType = "Dental & Vision",
            metalLevel = "Texas Medicaid / CHIP",
            networkTier = NetworkTier.MEDICAID_MANAGED.name,
            networkTierLabel = "Superior Envolve TX Network",
            typicalPrimaryCopay = "$0 exam & cleanings",
            typicalUrgentCopay = "$0 emergency dental/eye",
            deductibleSummary = "$0 deductible",
            memberSupportPhone = "1-800-783-5386",
            ageGroupEligibility = "Children, Adults & Seniors",
            notes = "Vision and dental benefit package through Superior HealthPlan for Texas children, adults, and STAR+PLUS seniors."
        )
    )

    val providers: List<ProviderEntity> = listOf(
        // Bay Area / Silicon Valley (centered near Mountain View 37.422, -122.084)
        ProviderEntity(
            id = "prov_mv_harbor",
            name = "El Camino Family Health Clinic",
            providerType = ProviderType.PRIMARY_CARE.name,
            specialty = "Family Medicine & Preventive Care",
            address = "2500 Grant Rd, Suite 120",
            city = "Mountain View",
            state = "CA",
            zipCode = "94040",
            latitude = 37.3728,
            longitude = -122.0785,
            phone = "(650) 555-0142",
            hours = "Mon-Sat 7:30 AM - 6:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Step-free entrance, Large-print forms, Hearing loop",
            languages = "English, Spanish, Mandarin",
            rating = 4.8,
            regionPackId = "bay_area"
        ),
        ProviderEntity(
            id = "prov_mv_urgent",
            name = "Shoreline Walk-In Urgent Care",
            providerType = ProviderType.URGENT_CARE.name,
            specialty = "Same-Day Urgent Care & X-Ray",
            address = "1040 N Shoreline Blvd",
            city = "Mountain View",
            state = "CA",
            zipCode = "94043",
            latitude = 37.4165,
            longitude = -122.0812,
            phone = "(650) 555-0188",
            hours = "Daily 8:00 AM - 9:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Wheelchair accessible, Curbside check-in, Voice kiosk",
            languages = "English, Spanish",
            rating = 4.7,
            regionPackId = "bay_area"
        ),
        ProviderEntity(
            id = "prov_mv_pharmacy",
            name = "Castro Care Pharmacy & MinuteClinic",
            providerType = ProviderType.PHARMACY.name,
            specialty = "Retail Pharmacy, Vaccines & Walk-In Clinic",
            address = "855 Castro St",
            city = "Mountain View",
            state = "CA",
            zipCode = "94041",
            latitude = 37.3861,
            longitude = -122.0839,
            phone = "(650) 555-0119",
            hours = "Daily 8:00 AM - 8:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Large-print medication labels, Drive-thru, Audio prescription reader",
            languages = "English, Spanish, Tagalog",
            rating = 4.6,
            regionPackId = "bay_area"
        ),
        ProviderEntity(
            id = "prov_mv_kaiser",
            name = "Kaiser Permanente Mountain View Medical",
            providerType = ProviderType.PRIMARY_CARE.name,
            specialty = "Integrated Primary Care, Lab & Pharmacy",
            address = "555 Castro St",
            city = "Mountain View",
            state = "CA",
            zipCode = "94041",
            latitude = 37.3894,
            longitude = -122.0815,
            phone = "(650) 555-0190",
            hours = "Mon-Sat 8:00 AM - 6:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Braille signage, Elevator access, ASL interpreter on-site",
            languages = "English, Spanish, Hindi, Cantonese",
            rating = 4.7,
            regionPackId = "bay_area"
        ),
        ProviderEntity(
            id = "prov_pa_stanford",
            name = "Palo Alto Medical Foundation & Hospital",
            providerType = ProviderType.HOSPITAL.name,
            specialty = "24/7 Emergency, Cardiology & Outpatient Surgery",
            address = "795 El Camino Real",
            city = "Palo Alto",
            state = "CA",
            zipCode = "94301",
            latitude = 37.4384,
            longitude = -122.1618,
            phone = "(650) 555-0205",
            hours = "Open 24 Hours (Emergency)",
            acceptingNewPatients = true,
            accessibilityFeatures = "Full ADA hospital access, Patient escort, Large-print summaries",
            languages = "English, Spanish, Mandarin, Korean, Russian",
            rating = 4.9,
            regionPackId = "bay_area"
        ),
        ProviderEntity(
            id = "prov_pa_cardio",
            name = "Bay Heart & Vascular Specialists",
            providerType = ProviderType.SPECIALIST.name,
            specialty = "Cardiology, Echocardiography & Hypertension",
            address = "1101 Welch Rd, Bldg A",
            city = "Palo Alto",
            state = "CA",
            zipCode = "94304",
            latitude = 37.4342,
            longitude = -122.1781,
            phone = "(650) 555-0244",
            hours = "Mon-Fri 8:00 AM - 5:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Valet wheelchair drop-off, High-contrast signage",
            languages = "English, Mandarin, Farsi",
            rating = 4.8,
            regionPackId = "bay_area"
        ),
        ProviderEntity(
            id = "prov_sv_dental",
            name = "Sunnyvale ClearView Dental Clinic",
            providerType = ProviderType.DENTAL.name,
            specialty = "Preventive Dentistry, Cleanings & Senior Restorative",
            address = "415 W El Camino Real",
            city = "Sunnyvale",
            state = "CA",
            zipCode = "94087",
            latitude = 37.3769,
            longitude = -122.0361,
            phone = "(408) 555-0163",
            hours = "Mon-Sat 8:30 AM - 5:30 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Wide exam rooms, Large-print forms, Step-free entry",
            languages = "English, Spanish, Vietnamese",
            rating = 4.9,
            regionPackId = "bay_area",
            ageGroupsServed = "Children, Adults & Seniors"
        ),
        ProviderEntity(
            id = "prov_mv_vision",
            name = "Mountain View Family & Pediatric Optometry",
            providerType = ProviderType.VISION.name,
            specialty = "Comprehensive Eye Exams, Pediatric Glasses & Contacts",
            address = "920 El Camino Real",
            city = "Mountain View",
            state = "CA",
            zipCode = "94040",
            latitude = 37.3812,
            longitude = -122.0842,
            phone = "(650) 555-0174",
            hours = "Mon-Sat 9:00 AM - 6:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Low-vision magnification bar, Large-print eye charts, Step-free entry",
            languages = "English, Spanish, Mandarin",
            rating = 4.8,
            regionPackId = "bay_area",
            ageGroupsServed = "Children, Adults & Seniors"
        ),
        ProviderEntity(
            id = "prov_pa_kids_dental",
            name = "Palo Alto Pediatric & Youth Dental",
            providerType = ProviderType.DENTAL.name,
            specialty = "Children's Dentistry, Sealants & Adolescent Orthodontics",
            address = "815 Middlefield Rd",
            city = "Palo Alto",
            state = "CA",
            zipCode = "94301",
            latitude = 37.4451,
            longitude = -122.1512,
            phone = "(650) 555-0196",
            hours = "Mon-Fri 8:00 AM - 5:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Sensory-friendly pediatric bays, Wheelchair accessible",
            languages = "English, Spanish",
            rating = 4.9,
            regionPackId = "bay_area",
            ageGroupsServed = "Children & Youth"
        ),
        ProviderEntity(
            id = "prov_sv_senior_vision",
            name = "Peninsula Senior Eye & Low-Vision Center",
            providerType = ProviderType.VISION.name,
            specialty = "Low-Vision Rehabilitation, Cataract & Glaucoma Care",
            address = "510 E Charleston Rd",
            city = "Palo Alto",
            state = "CA",
            zipCode = "94306",
            latitude = 37.4198,
            longitude = -122.1140,
            phone = "(650) 555-0218",
            hours = "Mon-Fri 8:30 AM - 5:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Audio prescription readers, Tactile paths, High-contrast exam lighting",
            languages = "English, Spanish, Mandarin",
            rating = 4.9,
            regionPackId = "bay_area",
            ageGroupsServed = "Seniors (65+)"
        ),
        ProviderEntity(
            id = "prov_sv_mental",
            name = "Peninsula Behavioral & Counseling Center",
            providerType = ProviderType.MENTAL_HEALTH.name,
            specialty = "Psychiatry, Therapy & Senior Support",
            address = "1280 S Wolfe Rd",
            city = "Sunnyvale",
            state = "CA",
            zipCode = "94086",
            latitude = 37.3522,
            longitude = -122.0147,
            phone = "(408) 555-0177",
            hours = "Mon-Fri 8:00 AM - 7:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Quiet waiting rooms, Telehealth phone/audio support",
            languages = "English, Spanish, Hindi",
            rating = 4.7,
            regionPackId = "bay_area",
            ageGroupsServed = "Adults & Seniors (65+)"
        ),
        ProviderEntity(
            id = "prov_la_community",
            name = "MayView Community Health Center",
            providerType = ProviderType.PRIMARY_CARE.name,
            specialty = "Community Primary Care, Pediatrics & Senior Care",
            address = "270 Grant Ave",
            city = "Palo Alto",
            state = "CA",
            zipCode = "94306",
            latitude = 37.4258,
            longitude = -122.1446,
            phone = "(650) 555-0131",
            hours = "Mon-Fri 8:00 AM - 5:30 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Sliding-fee & Medicaid support, Large-print materials, Interpreter line",
            languages = "English, Spanish, Tagalog",
            rating = 4.6,
            regionPackId = "bay_area"
        ),
        ProviderEntity(
            id = "prov_sj_hospital",
            name = "Santa Clara Valley Regional Medical Center",
            providerType = ProviderType.HOSPITAL.name,
            specialty = "Level 1 Trauma, ER, Orthopedics & Rehabilitation",
            address = "751 S Bascom Ave",
            city = "San Jose",
            state = "CA",
            zipCode = "95128",
            latitude = 37.3134,
            longitude = -121.9317,
            phone = "(408) 555-0299",
            hours = "Open 24 Hours (Emergency)",
            acceptingNewPatients = true,
            accessibilityFeatures = "24/7 ASL & Blind Assistance Navigators, Braille elevators",
            languages = "English, Spanish, Vietnamese, Mandarin",
            rating = 4.5,
            regionPackId = "bay_area"
        ),
        ProviderEntity(
            id = "prov_sf_ucsf",
            name = "Bayfront Specialty & Eye Institute",
            providerType = ProviderType.SPECIALIST.name,
            specialty = "Ophthalmology, Neurology & Endocrinology",
            address = "400 Parnassus Ave",
            city = "San Francisco",
            state = "CA",
            zipCode = "94143",
            latitude = 37.7631,
            longitude = -122.4586,
            phone = "(415) 555-0182",
            hours = "Mon-Fri 7:30 AM - 5:30 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Tactile floor guides, Low-vision magnification clinic",
            languages = "English, Cantonese, Spanish",
            rating = 4.9,
            regionPackId = "bay_area"
        ),
        ProviderEntity(
            id = "prov_mv_mental",
            name = "Mountain View Mind & Wellness Counseling",
            providerType = ProviderType.MENTAL_HEALTH.name,
            specialty = "Individual Therapy, CBT, Anxiety & Depression Care",
            address = "701 E El Camino Real, Suite 210",
            city = "Mountain View",
            state = "CA",
            zipCode = "94040",
            latitude = 37.3792,
            longitude = -122.0631,
            phone = "(650) 555-0158",
            hours = "Mon-Sat 8:00 AM - 7:30 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Calm sensory-friendly lobby, Audio appointment reminders, Step-free entry",
            languages = "English, Spanish, Mandarin",
            rating = 4.9,
            regionPackId = "bay_area"
        ),
        ProviderEntity(
            id = "prov_pa_mental",
            name = "Stanford & Peninsula Psychiatry Associates",
            providerType = ProviderType.MENTAL_HEALTH.name,
            specialty = "Adult & Geriatric Psychiatry, Medication Management",
            address = "600 University Ave, Suite 300",
            city = "Palo Alto",
            state = "CA",
            zipCode = "94301",
            latitude = 37.4489,
            longitude = -122.1558,
            phone = "(650) 555-0261",
            hours = "Mon-Fri 8:30 AM - 6:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Telehealth phone visits, Large-print care plans, Elevator access",
            languages = "English, Spanish, Korean",
            rating = 4.8,
            regionPackId = "bay_area"
        ),
        // New York Metro
        ProviderEntity(
            id = "prov_ny_chelsea",
            name = "Chelsea Midtown Primary Care",
            providerType = ProviderType.PRIMARY_CARE.name,
            specialty = "Internal Medicine & Geriatrics",
            address = "235 W 23rd St",
            city = "New York",
            state = "NY",
            zipCode = "10011",
            latitude = 40.7448,
            longitude = -73.9969,
            phone = "(212) 555-0140",
            hours = "Mon-Sat 8:00 AM - 6:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Step-free lobby, Large-print forms, Hearing loop",
            languages = "English, Spanish",
            rating = 4.8,
            regionPackId = "nyc",
            ageGroupsServed = "Adults & Seniors (65+)"
        ),
        ProviderEntity(
            id = "prov_ny_urgent",
            name = "Hudson Express Urgent Care",
            providerType = ProviderType.URGENT_CARE.name,
            specialty = "Walk-In Urgent Care, Labs & Stitches",
            address = "312 8th Ave",
            city = "New York",
            state = "NY",
            zipCode = "10001",
            latitude = 40.7468,
            longitude = -73.9977,
            phone = "(212) 555-0195",
            hours = "Daily 8:00 AM - 10:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Audio check-in alerts, Wheelchair ramp",
            languages = "English, Spanish, French",
            rating = 4.6,
            regionPackId = "nyc"
        ),
        ProviderEntity(
            id = "prov_ny_hospital",
            name = "Bellevue & Midtown Medical Hospital",
            providerType = ProviderType.HOSPITAL.name,
            specialty = "24/7 Emergency, Trauma & Specialty Care",
            address = "462 1st Ave",
            city = "New York",
            state = "NY",
            zipCode = "10016",
            latitude = 40.7392,
            longitude = -73.9754,
            phone = "(212) 555-0211",
            hours = "Open 24 Hours",
            acceptingNewPatients = true,
            accessibilityFeatures = "Full ADA hospital navigation, Multilingual interpreters",
            languages = "English, Spanish, Mandarin, Arabic",
            rating = 4.7,
            regionPackId = "nyc"
        ),
        ProviderEntity(
            id = "prov_ny_mental",
            name = "Union Square Behavioral Health & Therapy",
            providerType = ProviderType.MENTAL_HEALTH.name,
            specialty = "Psychotherapy, Psychiatry & Stress Counseling",
            address = "41 E 14th St, Floor 4",
            city = "New York",
            state = "NY",
            zipCode = "10003",
            latitude = 40.7351,
            longitude = -73.9912,
            phone = "(212) 555-0184",
            hours = "Mon-Sat 8:00 AM - 8:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Elevator access, Hearing loop, Telehealth audio sessions",
            languages = "English, Spanish, French",
            rating = 4.8,
            regionPackId = "nyc",
            ageGroupsServed = "Adults & Seniors (65+)"
        ),
        ProviderEntity(
            id = "prov_ny_dental",
            name = "Chelsea Family & Pediatric Dental",
            providerType = ProviderType.DENTAL.name,
            specialty = "Pediatric Cleanings, Family Dentistry & Senior Dentures",
            address = "210 W 23rd St",
            city = "New York",
            state = "NY",
            zipCode = "10011",
            latitude = 40.7443,
            longitude = -73.9960,
            phone = "(212) 555-0162",
            hours = "Mon-Sat 8:30 AM - 6:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Step-free entrance, Large-print dental plans",
            languages = "English, Spanish",
            rating = 4.8,
            regionPackId = "nyc",
            ageGroupsServed = "Children, Adults & Seniors"
        ),
        ProviderEntity(
            id = "prov_ny_vision",
            name = "Midtown ClearSight Optometry",
            providerType = ProviderType.VISION.name,
            specialty = "Diabetic Eye Exams, Senior Low-Vision & Prescription Lenses",
            address = "347 5th Ave, Suite 302",
            city = "New York",
            state = "NY",
            zipCode = "10016",
            latitude = 40.7481,
            longitude = -73.9845,
            phone = "(212) 555-0178",
            hours = "Mon-Sat 9:00 AM - 6:30 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Low-vision magnifier demo bar, Elevator access, Audio forms",
            languages = "English, Spanish, Mandarin",
            rating = 4.9,
            regionPackId = "nyc",
            ageGroupsServed = "Adults & Seniors (65+)"
        ),
        // Chicago
        ProviderEntity(
            id = "prov_chi_north",
            name = "Lakefront Internal Medicine & Care",
            providerType = ProviderType.PRIMARY_CARE.name,
            specialty = "Primary Care & Chronic Condition Management",
            address = "676 N St Clair St",
            city = "Chicago",
            state = "IL",
            zipCode = "60611",
            latitude = 41.8946,
            longitude = -87.6227,
            phone = "(312) 555-0155",
            hours = "Mon-Fri 7:30 AM - 6:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Braille room numbers, Step-free entry",
            languages = "English, Spanish, Polish",
            rating = 4.8,
            regionPackId = "chicago"
        ),
        ProviderEntity(
            id = "prov_chi_urgent",
            name = "Loop QuickCare Urgent & Pharmacy",
            providerType = ProviderType.URGENT_CARE.name,
            specialty = "Urgent Care & On-Site Pharmacy",
            address = "205 W Randolph St",
            city = "Chicago",
            state = "IL",
            zipCode = "60606",
            latitude = 41.8842,
            longitude = -87.6341,
            phone = "(312) 555-0174",
            hours = "Daily 8:00 AM - 8:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Large-print receipts, Wheelchair accessible",
            languages = "English, Spanish",
            rating = 4.6,
            regionPackId = "chicago",
            ageGroupsServed = "Children, Adults & Seniors"
        ),
        ProviderEntity(
            id = "prov_chi_dental",
            name = "River North Kids & Family Dental",
            providerType = ProviderType.DENTAL.name,
            specialty = "Pediatric Dentistry, Family Cleanings & Fillings",
            address = "445 N Franklin St",
            city = "Chicago",
            state = "IL",
            zipCode = "60654",
            latitude = 41.8904,
            longitude = -87.6352,
            phone = "(312) 555-0188",
            hours = "Mon-Sat 8:00 AM - 5:30 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Stroller & wheelchair elevator, Sensory-friendly rooms",
            languages = "English, Spanish, Polish",
            rating = 4.8,
            regionPackId = "chicago",
            ageGroupsServed = "Children & Adults"
        ),
        ProviderEntity(
            id = "prov_chi_vision",
            name = "Michigan Ave Vision & Senior Eye Care",
            providerType = ProviderType.VISION.name,
            specialty = "Family Eye Exams, Senior Low-Vision & Cataract Follow-Up",
            address = "625 N Michigan Ave",
            city = "Chicago",
            state = "IL",
            zipCode = "60611",
            latitude = 41.8934,
            longitude = -87.6241,
            phone = "(312) 555-0193",
            hours = "Mon-Fri 8:30 AM - 5:30 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "High-contrast signage, Low-vision specialist on staff",
            languages = "English, Spanish",
            rating = 4.7,
            regionPackId = "chicago",
            ageGroupsServed = "Children, Adults & Seniors"
        ),
        // Austin
        ProviderEntity(
            id = "prov_atx_central",
            name = "Congress Ave Family & Senior Clinic",
            providerType = ProviderType.PRIMARY_CARE.name,
            specialty = "Family Practice & Medicare Wellness",
            address = "1105 S Congress Ave",
            city = "Austin",
            state = "TX",
            zipCode = "78704",
            latitude = 30.2528,
            longitude = -97.7495,
            phone = "(512) 555-0133",
            hours = "Mon-Fri 8:00 AM - 5:30 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Zero-step entry, Audio intake assistance",
            languages = "English, Spanish",
            rating = 4.8,
            regionPackId = "austin"
        ),
        ProviderEntity(
            id = "prov_atx_hosp",
            name = "Seton Central Texas Medical Center",
            providerType = ProviderType.HOSPITAL.name,
            specialty = "Emergency Care, Orthopedics & Heart Center",
            address = "1201 W 38th St",
            city = "Austin",
            state = "TX",
            zipCode = "78705",
            latitude = 30.3055,
            longitude = -97.7458,
            phone = "(512) 555-0240",
            hours = "Open 24 Hours",
            acceptingNewPatients = true,
            accessibilityFeatures = "ADA patient transport, ASL & Spanish staff",
            languages = "English, Spanish",
            rating = 4.7,
            regionPackId = "austin"
        ),
        ProviderEntity(
            id = "prov_atx_mental",
            name = "Lone Star Behavioral Health & Counseling",
            providerType = ProviderType.MENTAL_HEALTH.name,
            specialty = "Outpatient Therapy, Psychiatry & Bilingual Care",
            address = "3701 Guadalupe St, Suite 220",
            city = "Austin",
            state = "TX",
            zipCode = "78705",
            latitude = 30.3036,
            longitude = -97.7376,
            phone = "(512) 555-0189",
            hours = "Mon-Sat 8:00 AM - 7:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Step-free access, Quiet sensory lobby, Telehealth phone visits",
            languages = "English, Spanish",
            rating = 4.9,
            regionPackId = "austin"
        ),
        ProviderEntity(
            id = "prov_hou_clinic",
            name = "Texas Medical Center Community & Urgent Clinic",
            providerType = ProviderType.URGENT_CARE.name,
            specialty = "Primary Care, Walk-In Urgent Care & Pediatrics",
            address = "6550 Fannin St, Suite 400",
            city = "Houston",
            state = "TX",
            zipCode = "77030",
            latitude = 29.7104,
            longitude = -95.4018,
            phone = "(713) 555-0172",
            hours = "Daily 7:30 AM - 9:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Wheelchair accessible, Large-print forms, Spanish & Vietnamese interpreters",
            languages = "English, Spanish, Vietnamese",
            rating = 4.8,
            regionPackId = "austin"
        ),
        ProviderEntity(
            id = "prov_dal_health",
            name = "North Texas Family & Senior Medical Associates",
            providerType = ProviderType.PRIMARY_CARE.name,
            specialty = "Internal Medicine, Geriatrics & Chronic Care",
            address = "5909 Harry Hines Blvd",
            city = "Dallas",
            state = "TX",
            zipCode = "75235",
            latitude = 32.8152,
            longitude = -96.8397,
            phone = "(214) 555-0164",
            hours = "Mon-Fri 8:00 AM - 6:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Braille room labels, Hearing loop, Curbside drop-off",
            languages = "English, Spanish",
            rating = 4.7,
            regionPackId = "austin"
        ),
        ProviderEntity(
            id = "prov_sa_clinic",
            name = "Alamo City Behavioral & Family Wellness",
            providerType = ProviderType.MENTAL_HEALTH.name,
            specialty = "Mental Health, Family Counseling & Primary Care",
            address = "7703 Floyd Curl Dr",
            city = "San Antonio",
            state = "TX",
            zipCode = "78229",
            latitude = 29.5074,
            longitude = -98.5748,
            phone = "(210) 555-0148",
            hours = "Mon-Sat 8:00 AM - 6:30 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Step-free entry, Large-print intake, Bilingual care navigators",
            languages = "English, Spanish",
            rating = 4.8,
            regionPackId = "austin",
            ageGroupsServed = "Children, Adults & Seniors"
        ),
        ProviderEntity(
            id = "prov_atx_dental",
            name = "Austin Smiling Kids & Youth Dental",
            providerType = ProviderType.DENTAL.name,
            specialty = "Texas CHIP & Medicaid Pediatric Dentistry, Sealants & Care",
            address = "2104 S Lamar Blvd",
            city = "Austin",
            state = "TX",
            zipCode = "78704",
            latitude = 30.2491,
            longitude = -97.7689,
            phone = "(512) 555-0166",
            hours = "Mon-Sat 8:00 AM - 5:30 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Pediatric sensory-friendly rooms, Bilingual staff, Step-free entry",
            languages = "English, Spanish",
            rating = 4.9,
            regionPackId = "austin",
            ageGroupsServed = "Children & Youth"
        ),
        ProviderEntity(
            id = "prov_atx_vision",
            name = "Texas Hill Country Eye & Low-Vision Care",
            providerType = ProviderType.VISION.name,
            specialty = "Pediatric Vision, Adult Optometry & Senior Glaucoma Screening",
            address = "1500 S Congress Ave",
            city = "Austin",
            state = "TX",
            zipCode = "78704",
            latitude = 30.2485,
            longitude = -97.7501,
            phone = "(512) 555-0194",
            hours = "Mon-Fri 8:30 AM - 6:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Large-print vision charts, Low-vision aids, Wheelchair access",
            languages = "English, Spanish",
            rating = 4.8,
            regionPackId = "austin",
            ageGroupsServed = "Children, Adults & Seniors"
        ),
        ProviderEntity(
            id = "prov_hou_dental_senior",
            name = "Houston Senior & Adult Restorative Dental",
            providerType = ProviderType.DENTAL.name,
            specialty = "Adult Dentistry, Senior Dentures, Crowns & Preventive Cleanings",
            address = "6624 Fannin St, Suite 310",
            city = "Houston",
            state = "TX",
            zipCode = "77030",
            latitude = 29.7091,
            longitude = -95.4005,
            phone = "(713) 555-0199",
            hours = "Mon-Fri 8:00 AM - 5:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Elevator access, Hearing loop, Large-print treatment plans",
            languages = "English, Spanish, Vietnamese",
            rating = 4.8,
            regionPackId = "austin",
            ageGroupsServed = "Adults & Seniors (65+)"
        ),
        ProviderEntity(
            id = "prov_dal_vision",
            name = "Dallas Metro Optical & Senior Eye Clinic",
            providerType = ProviderType.VISION.name,
            specialty = "Senior Cataract Comanagement, Low-Vision & Adult Eye Exams",
            address = "5323 Harry Hines Blvd",
            city = "Dallas",
            state = "TX",
            zipCode = "75235",
            latitude = 32.8119,
            longitude = -96.8421,
            phone = "(214) 555-0181",
            hours = "Mon-Fri 8:00 AM - 5:30 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Braille & tactile markers, Low-vision testing, Curbside drop-off",
            languages = "English, Spanish",
            rating = 4.7,
            regionPackId = "austin",
            ageGroupsServed = "Adults & Seniors (65+)"
        ),
        ProviderEntity(
            id = "prov_sa_dental",
            name = "Alamo Kids & Family Dental",
            providerType = ProviderType.DENTAL.name,
            specialty = "Children's Medicaid Dental, Family Exams & Senior Care",
            address = "7430 Louis Pasteur Dr",
            city = "San Antonio",
            state = "TX",
            zipCode = "78229",
            latitude = 29.5059,
            longitude = -98.5712,
            phone = "(210) 555-0192",
            hours = "Mon-Sat 8:00 AM - 5:30 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Bilingual Spanish care, Wheelchair accessible, Large-print consent",
            languages = "English, Spanish",
            rating = 4.9,
            regionPackId = "austin",
            ageGroupsServed = "Children, Adults & Seniors"
        ),
        // Seattle
        ProviderEntity(
            id = "prov_sea_belltown",
            name = "Puget Sound Neighborhood Clinic",
            providerType = ProviderType.PRIMARY_CARE.name,
            specialty = "Primary Care, Immunizations & Lab",
            address = "2101 4th Ave",
            city = "Seattle",
            state = "WA",
            zipCode = "98121",
            latitude = 47.6143,
            longitude = -122.3418,
            phone = "(206) 555-0168",
            hours = "Mon-Sat 8:00 AM - 6:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Large-print signage, Hearing induction loop",
            languages = "English, Spanish, Vietnamese",
            rating = 4.8,
            regionPackId = "seattle"
        ),
        ProviderEntity(
            id = "prov_sea_urgent",
            name = "Capitol Hill Walk-In Urgent Care",
            providerType = ProviderType.URGENT_CARE.name,
            specialty = "Urgent Care & Diagnostic Imaging",
            address = "1420 Broadway",
            city = "Seattle",
            state = "WA",
            zipCode = "98122",
            latitude = 47.6137,
            longitude = -122.3207,
            phone = "(206) 555-0191",
            hours = "Daily 8:00 AM - 9:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Accessible exam tables, Voice queue callouts",
            languages = "English, Mandarin, Spanish",
            rating = 4.7,
            regionPackId = "seattle"
        ),
        ProviderEntity(
            id = "prov_sea_mental",
            name = "Emerald City Mental Health & Counseling",
            providerType = ProviderType.MENTAL_HEALTH.name,
            specialty = "Outpatient Psychiatry, Grief & Family Counseling",
            address = "1601 5th Ave, Suite 500",
            city = "Seattle",
            state = "WA",
            zipCode = "98101",
            latitude = 47.6119,
            longitude = -122.3358,
            phone = "(206) 555-0179",
            hours = "Mon-Fri 8:00 AM - 6:30 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Step-free entry, Large-print forms, ASL support",
            languages = "English, Spanish, Vietnamese",
            rating = 4.8,
            regionPackId = "seattle",
            ageGroupsServed = "Children, Adults & Seniors"
        ),
        ProviderEntity(
            id = "prov_sea_dental",
            name = "Belltown Family & Senior Dental",
            providerType = ProviderType.DENTAL.name,
            specialty = "Family Preventive Dental & Senior Prosthodontics",
            address = "2208 4th Ave",
            city = "Seattle",
            state = "WA",
            zipCode = "98121",
            latitude = 47.6152,
            longitude = -122.3430,
            phone = "(206) 555-0184",
            hours = "Mon-Fri 8:00 AM - 5:30 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Step-free entrance, Large-print instructions",
            languages = "English, Spanish, Vietnamese",
            rating = 4.8,
            regionPackId = "seattle",
            ageGroupsServed = "Children, Adults & Seniors"
        ),
        ProviderEntity(
            id = "prov_sea_vision",
            name = "Puget Sound Vision & Pediatric Eye Care",
            providerType = ProviderType.VISION.name,
            specialty = "Children's Vision Therapy, Adult Optometry & Senior Eye Care",
            address = "1510 5th Ave",
            city = "Seattle",
            state = "WA",
            zipCode = "98101",
            latitude = 47.6108,
            longitude = -122.3349,
            phone = "(206) 555-0197",
            hours = "Mon-Sat 9:00 AM - 6:00 PM",
            acceptingNewPatients = true,
            accessibilityFeatures = "Low-vision magnification room, Braille elevator, Step-free lobby",
            languages = "English, Mandarin, Spanish",
            rating = 4.9,
            regionPackId = "seattle",
            ageGroupsServed = "Children, Adults & Seniors"
        )
    )

    val coverages: List<ProviderPlanCoverageEntity> = buildList {
        fun addCov(
            providerId: String,
            planId: String,
            tier: NetworkTier,
            copay: String,
            referral: Boolean = false,
            preAuth: PreAuthStatus? = null,
            preAuthNotes: String? = null,
            notes: String = "Contracted in-network facility"
        ) {
            val resolvedPreAuth = preAuth ?: when {
                referral -> PreAuthStatus.REQUIRED_BEFORE_VISIT
                providerId.contains("hospital") || providerId.contains("stanford") -> PreAuthStatus.CONDITIONAL_PROCEDURES
                providerId.contains("cardio") || providerId.contains("ucsf") -> PreAuthStatus.REQUIRED_BEFORE_VISIT
                providerId.contains("mental") && (planId.contains("hmo") || planId.contains("epo")) -> PreAuthStatus.CONDITIONAL_PROCEDURES
                else -> PreAuthStatus.NONE_REQUIRED
            }
            val resolvedPreAuthNotes = preAuthNotes ?: when (resolvedPreAuth) {
                PreAuthStatus.NONE_REQUIRED ->
                    "No prior authorization required for office or walk-in visits."
                PreAuthStatus.CONDITIONAL_PROCEDURES ->
                    "Standard visits & emergencies need no pre-auth; advanced imaging, inpatient stays, or intensive programs require prior approval."
                PreAuthStatus.REQUIRED_BEFORE_VISIT ->
                    "Prior authorization (1–3 business days) required from your insurer before your first visit."
            }
            add(
                ProviderPlanCoverageEntity(
                    providerId = providerId,
                    planId = planId,
                    acceptedTier = tier.name,
                    copayEstimate = copay,
                    referralRequired = referral,
                    preAuthStatus = resolvedPreAuth.name,
                    preAuthNotes = resolvedPreAuthNotes,
                    verifiedDate = "Verified Dec 5, 2026",
                    notes = notes
                )
            )
        }

        // El Camino Family Health Clinic (Mountain View)
        addCov("prov_mv_harbor", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$20 copay")
        addCov("prov_mv_harbor", "bcbs_silver_hmo", NetworkTier.HMO_IN_NETWORK, "$30 copay", referral = false)
        addCov("prov_mv_harbor", "bcbs_bronze_hdhp", NetworkTier.TIER_2_STANDARD, "$45 after ded.")
        addCov("prov_mv_harbor", "uhc_choice_plus", NetworkTier.TIER_1_PREFERRED, "$15 Tier 1")
        addCov("prov_mv_harbor", "uhc_medicare_adv", NetworkTier.MEDICARE_ADVANTAGE, "$0 copay")
        addCov("prov_mv_harbor", "aetna_open_access_epo", NetworkTier.EPO_IN_NETWORK, "$25 copay")
        addCov("prov_mv_harbor", "cigna_open_access_ppo", NetworkTier.PPO_IN_NETWORK, "$20 copay")
        addCov("prov_mv_harbor", "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "20% Part B")

        // Shoreline Walk-In Urgent Care (Mountain View)
        addCov("prov_mv_urgent", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$40 urgent")
        addCov("prov_mv_urgent", "bcbs_silver_hmo", NetworkTier.HMO_IN_NETWORK, "$55 urgent")
        addCov("prov_mv_urgent", "uhc_choice_plus", NetworkTier.TIER_2_STANDARD, "$45 urgent")
        addCov("prov_mv_urgent", "uhc_navigate_hmo", NetworkTier.HMO_IN_NETWORK, "$50 urgent")
        addCov("prov_mv_urgent", "aetna_open_access_epo", NetworkTier.EPO_IN_NETWORK, "$50 urgent")
        addCov("prov_mv_urgent", "aetna_cvs_silver", NetworkTier.TIER_2_STANDARD, "$45 urgent")
        addCov("prov_mv_urgent", "cigna_open_access_ppo", NetworkTier.PPO_IN_NETWORK, "$45 urgent")
        addCov("prov_mv_urgent", "humana_choice_ppo", NetworkTier.PPO_IN_NETWORK, "$40 urgent")
        addCov("prov_mv_urgent", "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "20% coinsurance")

        // Castro Care Pharmacy & MinuteClinic (Mountain View)
        addCov("prov_mv_pharmacy", "aetna_cvs_silver", NetworkTier.TIER_1_PREFERRED, "$0 MinuteClinic")
        addCov("prov_mv_pharmacy", "aetna_open_access_epo", NetworkTier.TIER_1_PREFERRED, "$15 walk-in")
        addCov("prov_mv_pharmacy", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$10 Rx / $20 visit")
        addCov("prov_mv_pharmacy", "uhc_choice_plus", NetworkTier.TIER_1_PREFERRED, "$15 Tier 1")
        addCov("prov_mv_pharmacy", "cigna_open_access_ppo", NetworkTier.PPO_IN_NETWORK, "$20 walk-in")
        addCov("prov_mv_pharmacy", "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "Part D & B covered")
        addCov("prov_mv_pharmacy", "medicaid_managed", NetworkTier.MEDICAID_MANAGED, "$0 - $3 Rx")

        // Kaiser Permanente Mountain View Medical
        addCov("prov_mv_kaiser", "kaiser_platinum_hmo", NetworkTier.HMO_IN_NETWORK, "$15 copay", notes = "Integrated Kaiser Tier 1 center")
        addCov("prov_mv_kaiser", "kaiser_silver_hmo", NetworkTier.HMO_IN_NETWORK, "$40 copay", notes = "Integrated Kaiser HMO center")
        addCov("prov_mv_kaiser", "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "Kaiser Senior Adv.")

        // Palo Alto Medical Foundation & Hospital
        addCov("prov_pa_stanford", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$20 clinic / $150 ER")
        addCov("prov_pa_stanford", "bcbs_bronze_hdhp", NetworkTier.TIER_2_STANDARD, "20% after ded.")
        addCov("prov_pa_stanford", "uhc_choice_plus", NetworkTier.TIER_1_PREFERRED, "$15 Tier 1")
        addCov("prov_pa_stanford", "uhc_medicare_adv", NetworkTier.MEDICARE_ADVANTAGE, "$0 primary / $90 ER")
        addCov("prov_pa_stanford", "aetna_open_access_epo", NetworkTier.EPO_IN_NETWORK, "$25 copay")
        addCov("prov_pa_stanford", "cigna_open_access_ppo", NetworkTier.PPO_IN_NETWORK, "$20 copay")
        addCov("prov_pa_stanford", "humana_gold_plus", NetworkTier.MEDICARE_ADVANTAGE, "$0 primary")
        addCov("prov_pa_stanford", "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "Part A & B accepted")

        // Bay Heart & Vascular Specialists (Palo Alto)
        addCov("prov_pa_cardio", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$35 specialist")
        addCov("prov_pa_cardio", "uhc_choice_plus", NetworkTier.TIER_2_STANDARD, "$50 Tier 2 specialist")
        addCov("prov_pa_cardio", "uhc_navigate_hmo", NetworkTier.HMO_IN_NETWORK, "$45 specialist", referral = true)
        addCov("prov_pa_cardio", "cigna_open_access_ppo", NetworkTier.PPO_IN_NETWORK, "$40 specialist")
        addCov("prov_pa_cardio", "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "20% Part B")

        // Sunnyvale ClearView Dental Clinic
        addCov("prov_sv_dental", "delta_dental_ppo", NetworkTier.PPO_IN_NETWORK, "$0 preventive cleaning")
        addCov("prov_sv_dental", "uhc_medicare_adv", NetworkTier.MEDICARE_ADVANTAGE, "$0 routine dental")
        addCov("prov_sv_dental", "humana_gold_plus", NetworkTier.MEDICARE_ADVANTAGE, "$0 preventive dental")
        addCov("prov_sv_dental", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$15 dental exam")
        addCov("prov_sv_dental", "medicaid_managed", NetworkTier.MEDICAID_MANAGED, "$0 preventive")
        addCov("prov_sv_dental", "molina_silver_care", NetworkTier.MEDICAID_MANAGED, "$10 exam")

        // Mountain View Family & Pediatric Optometry
        addCov("prov_mv_vision", "vsp_vision_choice", NetworkTier.TIER_1_PREFERRED, "$15 eye exam")
        addCov("prov_mv_vision", "eyemed_senior_access", NetworkTier.PPO_IN_NETWORK, "$10 adult/senior exam")
        addCov("prov_mv_vision", "uhc_medicare_adv", NetworkTier.MEDICARE_ADVANTAGE, "$0 annual vision exam")
        addCov("prov_mv_vision", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$20 vision exam")
        addCov("prov_mv_vision", "medicaid_managed", NetworkTier.MEDICAID_MANAGED, "$0 pediatric/adult exam")

        // Palo Alto Pediatric & Youth Dental
        addCov("prov_pa_kids_dental", "delta_dental_ppo", NetworkTier.PPO_IN_NETWORK, "$0 pediatric cleaning")
        addCov("prov_pa_kids_dental", "medicaid_managed", NetworkTier.MEDICAID_MANAGED, "$0 youth dental")
        addCov("prov_pa_kids_dental", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$10 child exam")
        addCov("prov_pa_kids_dental", "molina_silver_care", NetworkTier.MEDICAID_MANAGED, "$0 child preventive")

        // Peninsula Senior Eye & Low-Vision Center
        addCov("prov_sv_senior_vision", "eyemed_senior_access", NetworkTier.PPO_IN_NETWORK, "$10 senior vision exam")
        addCov("prov_sv_senior_vision", "vsp_vision_choice", NetworkTier.TIER_1_PREFERRED, "$15 low-vision exam")
        addCov("prov_sv_senior_vision", "uhc_medicare_adv", NetworkTier.MEDICARE_ADVANTAGE, "$0 Medicare vision")
        addCov("prov_sv_senior_vision", "humana_gold_plus", NetworkTier.MEDICARE_ADVANTAGE, "$0 senior eye exam")
        addCov("prov_sv_senior_vision", "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "20% medical eye Part B")

        // Peninsula Behavioral & Counseling Center (Sunnyvale)
        addCov("prov_sv_mental", "cigna_open_access_ppo", NetworkTier.PPO_IN_NETWORK, "$20 therapy")
        addCov("prov_sv_mental", "aetna_open_access_epo", NetworkTier.EPO_IN_NETWORK, "$25 therapy")
        addCov("prov_sv_mental", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$20 therapy")
        addCov("prov_sv_mental", "uhc_choice_plus", NetworkTier.TIER_1_PREFERRED, "$15 therapy")
        addCov("prov_sv_mental", "ambetter_balanced_care", NetworkTier.TIER_2_STANDARD, "$25 therapy")
        addCov("prov_sv_mental", "medicaid_managed", NetworkTier.MEDICAID_MANAGED, "$0 copay")

        // MayView Community Health Center (Palo Alto)
        addCov("prov_la_community", "medicaid_managed", NetworkTier.MEDICAID_MANAGED, "$0 copay")
        addCov("prov_la_community", "molina_silver_care", NetworkTier.TIER_1_PREFERRED, "$15 copay")
        addCov("prov_la_community", "ambetter_balanced_care", NetworkTier.TIER_2_STANDARD, "$25 copay")
        addCov("prov_la_community", "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "FQHC Medicare covered")
        addCov("prov_la_community", "bcbs_silver_hmo", NetworkTier.HMO_IN_NETWORK, "$30 copay")

        // Santa Clara Valley Regional Medical Center (San Jose)
        addCov("prov_sj_hospital", "medicaid_managed", NetworkTier.MEDICAID_MANAGED, "$0 ER / clinic")
        addCov("prov_sj_hospital", "molina_silver_care", NetworkTier.TIER_1_PREFERRED, "$20 clinic")
        addCov("prov_sj_hospital", "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "Part A & B accepted")
        addCov("prov_sj_hospital", "bcbs_gold_ppo", NetworkTier.TIER_2_STANDARD, "$35 Tier 2")
        addCov("prov_sj_hospital", "uhc_choice_plus", NetworkTier.TIER_2_STANDARD, "$35 Tier 2")
        addCov("prov_sj_hospital", "cigna_connect_epo", NetworkTier.EPO_IN_NETWORK, "$40 copay")

        // Bayfront Specialty & Eye Institute (San Francisco)
        addCov("prov_sf_ucsf", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$35 specialist")
        addCov("prov_sf_ucsf", "uhc_choice_plus", NetworkTier.TIER_1_PREFERRED, "$30 specialist")
        addCov("prov_sf_ucsf", "aetna_open_access_epo", NetworkTier.EPO_IN_NETWORK, "$40 specialist")
        addCov("prov_sf_ucsf", "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "20% Part B")
        addCov("prov_sf_ucsf", "humana_choice_ppo", NetworkTier.PPO_IN_NETWORK, "$35 specialist")

        // New York Providers
        listOf("prov_ny_chelsea", "prov_ny_urgent", "prov_ny_hospital").forEach { pid ->
            addCov(pid, "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$20 copay")
            addCov(pid, "uhc_choice_plus", NetworkTier.TIER_1_PREFERRED, "$15 Tier 1")
            addCov(pid, "aetna_open_access_epo", NetworkTier.EPO_IN_NETWORK, "$25 copay")
            addCov(pid, "cigna_open_access_ppo", NetworkTier.PPO_IN_NETWORK, "$20 copay")
            addCov(pid, "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "Part A & B accepted")
            addCov(pid, "medicaid_managed", NetworkTier.MEDICAID_MANAGED, "$0 copay")
        }

        // Chicago Providers
        listOf("prov_chi_north", "prov_chi_urgent").forEach { pid ->
            addCov(pid, "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$20 copay")
            addCov(pid, "bcbs_silver_hmo", NetworkTier.HMO_IN_NETWORK, "$30 copay")
            addCov(pid, "uhc_choice_plus", NetworkTier.TIER_2_STANDARD, "$35 Tier 2")
            addCov(pid, "aetna_cvs_silver", NetworkTier.TIER_1_PREFERRED, "$20 copay")
            addCov(pid, "humana_gold_plus", NetworkTier.MEDICARE_ADVANTAGE, "$0 copay")
            addCov(pid, "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "20% Part B")
        }

        // Austin & Texas Providers (including Superior HealthPlan networks)
        listOf(
            "prov_atx_central",
            "prov_atx_hosp",
            "prov_atx_mental",
            "prov_hou_clinic",
            "prov_dal_health",
            "prov_sa_clinic"
        ).forEach { pid ->
            addCov(pid, "superior_tx_star_medicaid", NetworkTier.MEDICAID_MANAGED, "$0 copay")
            addCov(pid, "superior_tx_star_plus", NetworkTier.MEDICAID_MANAGED, "$0 copay")
            addCov(pid, "superior_tx_ambetter", NetworkTier.TIER_1_PREFERRED, "$15 Tier 1")
            addCov(pid, "superior_tx_wellcare", NetworkTier.MEDICARE_ADVANTAGE, "$0 primary")
            addCov(pid, "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$20 copay")
            addCov(pid, "uhc_choice_plus", NetworkTier.TIER_1_PREFERRED, "$15 copay")
            addCov(pid, "cigna_open_access_ppo", NetworkTier.PPO_IN_NETWORK, "$20 copay")
            addCov(pid, "ambetter_balanced_care", NetworkTier.TIER_2_STANDARD, "$25 copay")
            addCov(pid, "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "Part A & B accepted")
            addCov(pid, "medicaid_managed", NetworkTier.MEDICAID_MANAGED, "$0 copay")
        }

        // Seattle Providers
        listOf("prov_sea_belltown", "prov_sea_urgent").forEach { pid ->
            addCov(pid, "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$20 copay")
            addCov(pid, "kaiser_platinum_hmo", NetworkTier.HMO_IN_NETWORK, "$15 copay")
            addCov(pid, "kaiser_silver_hmo", NetworkTier.HMO_IN_NETWORK, "$40 copay")
            addCov(pid, "uhc_medicare_adv", NetworkTier.MEDICARE_ADVANTAGE, "$0 copay")
            addCov(pid, "molina_silver_care", NetworkTier.MEDICAID_MANAGED, "$15 copay")
            addCov(pid, "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "20% Part B")
        }
        // Mountain View & Palo Alto Mental Health Providers
        addCov("prov_mv_mental", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$20 therapy")
        addCov("prov_mv_mental", "bcbs_silver_hmo", NetworkTier.HMO_IN_NETWORK, "$25 therapy")
        addCov("prov_mv_mental", "uhc_choice_plus", NetworkTier.TIER_1_PREFERRED, "$15 Tier 1 therapy")
        addCov("prov_mv_mental", "aetna_open_access_epo", NetworkTier.EPO_IN_NETWORK, "$25 therapy")
        addCov("prov_mv_mental", "cigna_open_access_ppo", NetworkTier.PPO_IN_NETWORK, "$20 therapy")
        addCov("prov_mv_mental", "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "20% Part B")
        addCov("prov_mv_mental", "medicaid_managed", NetworkTier.MEDICAID_MANAGED, "$0 copay")

        addCov("prov_pa_mental", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$30 psychiatry")
        addCov("prov_pa_mental", "uhc_choice_plus", NetworkTier.TIER_2_STANDARD, "$40 Tier 2")
        addCov("prov_pa_mental", "uhc_medicare_adv", NetworkTier.MEDICARE_ADVANTAGE, "$15 specialist")
        addCov("prov_pa_mental", "cigna_open_access_ppo", NetworkTier.PPO_IN_NETWORK, "$30 psychiatry")
        addCov("prov_pa_mental", "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "20% Part B")

        // New York Mental Health
        addCov("prov_ny_mental", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$20 therapy")
        addCov("prov_ny_mental", "uhc_choice_plus", NetworkTier.TIER_1_PREFERRED, "$15 therapy")
        addCov("prov_ny_mental", "aetna_open_access_epo", NetworkTier.EPO_IN_NETWORK, "$25 therapy")
        addCov("prov_ny_mental", "cigna_open_access_ppo", NetworkTier.PPO_IN_NETWORK, "$20 therapy")
        addCov("prov_ny_mental", "medicaid_managed", NetworkTier.MEDICAID_MANAGED, "$0 copay")

        // Seattle Mental Health, Dental & Vision
        addCov("prov_sea_mental", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$20 therapy")
        addCov("prov_sea_mental", "kaiser_platinum_hmo", NetworkTier.HMO_IN_NETWORK, "$15 therapy")
        addCov("prov_sea_mental", "molina_silver_care", NetworkTier.MEDICAID_MANAGED, "$10 therapy")
        addCov("prov_sea_mental", "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "20% Part B")

        addCov("prov_sea_dental", "delta_dental_ppo", NetworkTier.PPO_IN_NETWORK, "$0 preventive cleaning")
        addCov("prov_sea_dental", "uhc_medicare_adv", NetworkTier.MEDICARE_ADVANTAGE, "$0 senior dental")
        addCov("prov_sea_dental", "molina_silver_care", NetworkTier.MEDICAID_MANAGED, "$0 preventive")

        addCov("prov_sea_vision", "vsp_vision_choice", NetworkTier.TIER_1_PREFERRED, "$15 eye exam")
        addCov("prov_sea_vision", "eyemed_senior_access", NetworkTier.PPO_IN_NETWORK, "$10 adult/senior exam")
        addCov("prov_sea_vision", "uhc_medicare_adv", NetworkTier.MEDICARE_ADVANTAGE, "$0 annual exam")

        // New York Dental & Vision
        addCov("prov_ny_dental", "delta_dental_ppo", NetworkTier.PPO_IN_NETWORK, "$0 preventive cleaning")
        addCov("prov_ny_dental", "medicaid_managed", NetworkTier.MEDICAID_MANAGED, "$0 child & adult dental")
        addCov("prov_ny_dental", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$15 dental")

        addCov("prov_ny_vision", "vsp_vision_choice", NetworkTier.TIER_1_PREFERRED, "$15 exam")
        addCov("prov_ny_vision", "eyemed_senior_access", NetworkTier.PPO_IN_NETWORK, "$10 senior exam")
        addCov("prov_ny_vision", "medicare_original", NetworkTier.MEDICARE_ADVANTAGE, "20% Part B eye care")

        // Chicago Dental & Vision
        addCov("prov_chi_dental", "delta_dental_ppo", NetworkTier.PPO_IN_NETWORK, "$0 preventive")
        addCov("prov_chi_dental", "bcbs_gold_ppo", NetworkTier.TIER_1_PREFERRED, "$15 dental")
        addCov("prov_chi_vision", "vsp_vision_choice", NetworkTier.TIER_1_PREFERRED, "$15 exam")
        addCov("prov_chi_vision", "eyemed_senior_access", NetworkTier.PPO_IN_NETWORK, "$10 adult/senior exam")
        addCov("prov_chi_vision", "humana_gold_plus", NetworkTier.MEDICARE_ADVANTAGE, "$0 senior eye exam")

        // Texas Dental & Vision (Austin, Houston, Dallas, San Antonio)
        listOf("prov_atx_dental", "prov_sa_dental").forEach { pid ->
            addCov(pid, "dentaquest_tx_children", NetworkTier.MEDICAID_MANAGED, "$0 TX CHIP / STAR kids")
            addCov(pid, "superior_tx_star_medicaid", NetworkTier.MEDICAID_MANAGED, "$0 TX STAR dental")
            addCov(pid, "superior_tx_envolve_vision_dental", NetworkTier.MEDICAID_MANAGED, "$0 preventive dental")
            addCov(pid, "delta_dental_ppo", NetworkTier.PPO_IN_NETWORK, "$0 cleaning")
        }
        addCov("prov_hou_dental_senior", "superior_tx_star_plus", NetworkTier.MEDICAID_MANAGED, "$0 STAR+PLUS dental")
        addCov("prov_hou_dental_senior", "superior_tx_wellcare", NetworkTier.MEDICARE_ADVANTAGE, "$0 senior dental")
        addCov("prov_hou_dental_senior", "superior_tx_envolve_vision_dental", NetworkTier.MEDICAID_MANAGED, "$0 preventive")
        addCov("prov_hou_dental_senior", "delta_dental_ppo", NetworkTier.PPO_IN_NETWORK, "$0 cleaning")
        addCov("prov_hou_dental_senior", "uhc_medicare_adv", NetworkTier.MEDICARE_ADVANTAGE, "$0 senior exam")

        listOf("prov_atx_vision", "prov_dal_vision").forEach { pid ->
            addCov(pid, "superior_tx_envolve_vision_dental", NetworkTier.MEDICAID_MANAGED, "$0 TX Envolve vision")
            addCov(pid, "superior_tx_wellcare", NetworkTier.MEDICARE_ADVANTAGE, "$0 Wellcare eye exam")
            addCov(pid, "superior_tx_star_plus", NetworkTier.MEDICAID_MANAGED, "$0 STAR+PLUS vision")
            addCov(pid, "vsp_vision_choice", NetworkTier.TIER_1_PREFERRED, "$15 vision exam")
            addCov(pid, "eyemed_senior_access", NetworkTier.PPO_IN_NETWORK, "$10 adult/senior exam")
        }
        addCov("prov_atx_vision", "superior_tx_star_medicaid", NetworkTier.MEDICAID_MANAGED, "$0 kids & youth exam")
    }

    val offlinePacks: List<OfflineRegionPackEntity> = listOf(
        OfflineRegionPackEntity(
            id = "bay_area",
            regionName = "Silicon Valley & SF Bay Area, CA",
            zipPrefixes = "940, 941, 943, 950, 951",
            centerLat = 37.4220,
            centerLng = -122.0841,
            providerCount = 16,
            planCount = 27,
            sizeLabel = "2.2 MB",
            isDownloaded = true,
            lastSyncedLabel = "Dec 5, 2026"
        ),
        OfflineRegionPackEntity(
            id = "nyc",
            regionName = "New York City Metro, NY",
            zipPrefixes = "100, 101, 102, 112",
            centerLat = 40.7448,
            centerLng = -73.9969,
            providerCount = 6,
            planCount = 27,
            sizeLabel = "1.4 MB",
            isDownloaded = true,
            lastSyncedLabel = "Dec 5, 2026"
        ),
        OfflineRegionPackEntity(
            id = "chicago",
            regionName = "Chicagoland & Loop, IL",
            zipPrefixes = "606, 607",
            centerLat = 41.8902,
            centerLng = -87.6285,
            providerCount = 4,
            planCount = 27,
            sizeLabel = "1.1 MB",
            isDownloaded = false,
            lastSyncedLabel = "Not cached"
        ),
        OfflineRegionPackEntity(
            id = "austin",
            regionName = "Texas Statewide (Austin, Houston, Dallas, San Antonio)",
            zipPrefixes = "787, 770, 752, 782",
            centerLat = 30.2672,
            centerLng = -97.7431,
            providerCount = 11,
            planCount = 27,
            sizeLabel = "1.8 MB",
            isDownloaded = true,
            lastSyncedLabel = "Dec 5, 2026"
        ),
        OfflineRegionPackEntity(
            id = "seattle",
            regionName = "Greater Seattle, WA",
            zipPrefixes = "981, 980",
            centerLat = 47.6140,
            centerLng = -122.3321,
            providerCount = 5,
            planCount = 27,
            sizeLabel = "1.1 MB",
            isDownloaded = false,
            lastSyncedLabel = "Not cached"
        )
    )

    val initialChangeLogs: List<InsuranceChangeLogEntity> = listOf(
        InsuranceChangeLogEntity(
            id = "chg_2026_12_05_1",
            dateLabel = "Dec 5, 2026",
            carrierName = "Blue Cross Blue Shield",
            planName = "Blue Shield Gold 80 PPO",
            providerName = "Shoreline Walk-In Urgent Care",
            changeType = InsuranceChangeType.TIER_UPGRADED.name,
            summary = "Upgraded from Tier 2 to Tier 1 Preferred ($40 urgent care copay).",
            timestampMs = 1796515200000L
        ),
        InsuranceChangeLogEntity(
            id = "chg_2026_12_05_2",
            dateLabel = "Dec 5, 2026",
            carrierName = "Superior HealthPlan",
            planName = "Superior Envolve Dental & Vision (TX)",
            providerName = "Austin Smiling Kids & Youth Dental",
            changeType = InsuranceChangeType.NEWLY_ACCEPTED.name,
            summary = "Added Texas Children's Dental & Vision eligibility ($0 exam, no prior auth) alongside Adult & Senior STAR+PLUS clinics.",
            timestampMs = 1796511600000L
        ),
        InsuranceChangeLogEntity(
            id = "chg_2026_12_04_1",
            dateLabel = "Dec 4, 2026",
            carrierName = "VSP Vision Care",
            planName = "VSP Choice Family Vision Plan",
            providerName = "Mountain View Family & Pediatric Optometry",
            changeType = InsuranceChangeType.NEWLY_ACCEPTED.name,
            summary = "Confirmed Children, Adult & Senior low-vision coverage at $15 annual eye exam.",
            timestampMs = 1796428800000L
        )
    )

    // Offline Gazetteer for instant offline City / ZIP -> Coordinate resolution
    val offlineGazetteer: List<LocationAnchor> = listOf(
        LocationAnchor("Mountain View, CA (94043)", 37.4220, -122.0841, LocationSource.MANUAL_CITY_OR_ZIP),
        LocationAnchor("Mountain View Downtown, CA (94041)", 37.3861, -122.0839, LocationSource.MANUAL_CITY_OR_ZIP),
        LocationAnchor("Palo Alto, CA (94301)", 37.4419, -122.1430, LocationSource.MANUAL_CITY_OR_ZIP),
        LocationAnchor("Sunnyvale, CA (94086)", 37.3688, -122.0363, LocationSource.MANUAL_CITY_OR_ZIP),
        LocationAnchor("San Jose, CA (95128)", 37.3382, -121.8863, LocationSource.MANUAL_CITY_OR_ZIP),
        LocationAnchor("San Francisco, CA (94143)", 37.7749, -122.4194, LocationSource.MANUAL_CITY_OR_ZIP),
        LocationAnchor("Austin, TX (78704)", 30.2528, -97.7495, LocationSource.MANUAL_CITY_OR_ZIP),
        LocationAnchor("Houston, TX (77030)", 29.7104, -95.4018, LocationSource.MANUAL_CITY_OR_ZIP),
        LocationAnchor("Dallas, TX (75235)", 32.8152, -96.8397, LocationSource.MANUAL_CITY_OR_ZIP),
        LocationAnchor("San Antonio, TX (78229)", 29.5074, -98.5748, LocationSource.MANUAL_CITY_OR_ZIP),
        LocationAnchor("New York, NY (10001)", 40.7484, -73.9967, LocationSource.MANUAL_CITY_OR_ZIP),
        LocationAnchor("Chelsea, New York, NY (10011)", 40.7448, -73.9969, LocationSource.MANUAL_CITY_OR_ZIP),
        LocationAnchor("Chicago, IL (60611)", 41.8946, -87.6227, LocationSource.MANUAL_CITY_OR_ZIP),
        LocationAnchor("Seattle, WA (98121)", 47.6143, -122.3418, LocationSource.MANUAL_CITY_OR_ZIP)
    )
}
