package com.example.project54

object EmergencyData {
    val emergencies: List<Emergency> = listOf(
        emergency(
            id = 1,
            titleEn = "Snake Bite",
            titleKn = "ಹಾವು ಕಡಿತ",
            categoryEn = "Bites",
            categoryKn = "ಕಡಿತ",
            descriptionEn = "Keep the patient calm and still. Reach a hospital for antivenom.",
            descriptionKn = "ರೋಗಿಯನ್ನು ಶಾಂತವಾಗಿ ಇಡಿ. ಆಂಟಿವೆನಮ್‌ಗಾಗಿ ಆಸ್ಪತ್ರೆಗೆ ಹೋಗಿ.",
            severity = Severity.Critical,
            accent = 0xFF1B8A5A,
            steps = listOf(
                step(1, "Move everyone away from the snake.", "ಎಲ್ಲರನ್ನು ಹಾವಿನಿಂದ ದೂರ ಸರಿಸಿ.", "Do not try to catch it.", "ಹಾವನ್ನು ಹಿಡಿಯಲು ಪ್ರಯತ್ನಿಸಬೇಡಿ."),
                step(2, "Keep the bitten limb still and below heart level.", "ಕಡಿದ ಭಾಗವನ್ನು ಅಲುಗಾಡಿಸದೆ ಹೃದಯಕ್ಕಿಂತ ಕೆಳಗೆ ಇಡಿ.", "Use a cloth sling if needed.", "ಅವಶ್ಯವಿದ್ದರೆ ಬಟ್ಟೆಯ ಬೆಂಬಲ ಬಳಸಿ."),
                step(3, "Remove rings, bangles, watch, or tight clothing.", "ಉಂಗುರ, ಬಳೆ, ಗಡಿಯಾರ ಅಥವಾ ಬಿಗಿಯಾದ ಬಟ್ಟೆ ತೆಗೆದುಹಾಕಿ.", "Swelling can start quickly.", "ಊತ ಬೇಗ ಆರಂಭವಾಗಬಹುದು."),
                step(4, "Call 108 and go to the nearest emergency center.", "108 ಗೆ ಕರೆ ಮಾಡಿ ಸಮೀಪದ ತುರ್ತು ಕೇಂದ್ರಕ್ಕೆ ಹೋಗಿ.", "Antivenom is the right treatment.", "ಆಂಟಿವೆನಮ್ ಸರಿಯಾದ ಚಿಕಿತ್ಸೆ.")
            ),
            dosEn = listOf("Keep patient still", "Note bite time", "Go to hospital"),
            dosKn = listOf("ರೋಗಿಯನ್ನು ಅಲುಗಾಡಿಸಬೇಡಿ", "ಕಡಿದ ಸಮಯ ಗಮನಿಸಿ", "ಆಸ್ಪತ್ರೆಗೆ ಹೋಗಿ"),
            dontsEn = listOf("Do not cut wound", "Do not suck venom", "Do not tie tight tourniquet"),
            dontsKn = listOf("ಗಾಯ ಕತ್ತರಿಸಬೇಡಿ", "ವಿಷ ಹೀರಬೇಡಿ", "ಬಿಗಿಯಾದ ಕಟ್ಟನ್ನು ಹಾಕಬೇಡಿ")
        ),
        emergency(2, "Heart Attack", "ಹೃದಯಾಘಾತ", "Chest Pain", "ಎದೆ ನೋವು", "Chest pressure, sweating, breathlessness, or left arm pain needs fast action.", "ಎದೆ ಒತ್ತಡ, ಬೆವರು, ಉಸಿರಾಟ ಕಷ್ಟ ಅಥವಾ ಎಡ ಕೈ ನೋವಿದ್ದರೆ ತಕ್ಷಣ ಕ್ರಮ ಬೇಕು.", Severity.Critical, 0xFFE23D4F,
            listOf(
                step(1, "Call 108 immediately.", "ತಕ್ಷಣ 108 ಗೆ ಕರೆ ಮಾಡಿ.", "Do not wait to see if pain goes away.", "ನೋವು ಕಡಿಮೆಯಾಗುತ್ತದೆಯೇ ಎಂದು ಕಾಯಬೇಡಿ."),
                step(2, "Make the person sit and rest with back support.", "ವ್ಯಕ್ತಿಯನ್ನು ಬೆನ್ನಿಗೆ ಬೆಂಬಲದೊಂದಿಗೆ ಕುಳ್ಳಿರಿಸಿ ವಿಶ್ರಾಂತಿ ಕೊಡಿಸಿ.", "Loosen tight clothing.", "ಬಿಗಿಯಾದ ಬಟ್ಟೆ ಸಡಿಲಿಸಿ."),
                step(3, "Ask about prescribed heart medicine.", "ವೈದ್ಯರು ನೀಡಿದ ಹೃದಯ ಔಷಧಿ ಇದೆಯೇ ಕೇಳಿ.", "Help only with their own prescribed medicine.", "ಅವರದೇ ವೈದ್ಯರು ಸೂಚಿಸಿದ ಔಷಧಿಗೆ ಮಾತ್ರ ಸಹಾಯ ಮಾಡಿ."),
                step(4, "If unconscious and not breathing, start CPR if trained.", "ಪ್ರಜ್ಞೆ ಇಲ್ಲದೆ ಉಸಿರಿಲ್ಲದಿದ್ದರೆ ತರಬೇತಿ ಇದ್ದರೆ CPR ಆರಂಭಿಸಿ.", "Keep emergency operator on speaker.", "ತುರ್ತು ಕರೆ ಸ್ಪೀಕರ್‌ನಲ್ಲಿ ಇರಲಿ.")
            ),
            listOf("Call ambulance", "Keep calm", "Monitor breathing"),
            listOf("ಆಂಬ್ಯುಲೆನ್ಸ್ ಕರೆ ಮಾಡಿ", "ಶಾಂತವಾಗಿ ಇರಿಸಿ", "ಉಸಿರಾಟ ಗಮನಿಸಿ"),
            listOf("Do not let them walk", "Do not give heavy food", "Do not delay hospital"),
            listOf("ನಡೆಯಲು ಬಿಡಬೇಡಿ", "ಭಾರವಾದ ಆಹಾರ ಕೊಡಬೇಡಿ", "ಆಸ್ಪತ್ರೆ ವಿಳಂಬ ಮಾಡಬೇಡಿ")
        ),
        emergency(3, "Choking", "ಉಸಿರುಗಟ್ಟಿಕೆ", "Breathing", "ಉಸಿರಾಟ", "Blocked airway needs confident, visible steps.", "ಉಸಿರಿನ ಮಾರ್ಗ ಮುಚ್ಚಿದರೆ ಸ್ಪಷ್ಟ ಕ್ರಮ ಬೇಕು.", Severity.Critical, 0xFFFF8A00,
            listOf(
                step(1, "Ask, 'Are you choking?' If they can cough, encourage coughing.", "'ಉಸಿರುಗಟ್ಟುತ್ತಿದೆಯೇ?' ಎಂದು ಕೇಳಿ. ಕೆಮ್ಮಬಲ್ಲರೆ ಕೆಮ್ಮಲು ಹೇಳಿ.", "Do not hit a person who is coughing strongly.", "ಬಲವಾಗಿ ಕೆಮ್ಮುತ್ತಿದ್ದರೆ ಬೆನ್ನಿಗೆ ಹೊಡೆಯಬೇಡಿ."),
                step(2, "If they cannot breathe, give 5 firm back blows.", "ಉಸಿರಾಡಲಾಗದಿದ್ದರೆ ಬೆನ್ನಿಗೆ 5 ದೃಢ ಹೊಡೆತ ಕೊಡಿ.", "Aim between shoulder blades.", "ಭುಜದ ಎಲುಬುಗಳ ಮಧ್ಯೆ ಹೊಡೆಡಿ."),
                step(3, "Give 5 abdominal thrusts for adults and older children.", "ವಯಸ್ಕರು ಮತ್ತು ದೊಡ್ಡ ಮಕ್ಕಳಿಗೆ 5 ಹೊಟ್ಟೆ ಒತ್ತಡ ಕೊಡಿ.", "Stand behind and pull inward-upward.", "ಹಿಂದೆ ನಿಂತು ಒಳಗೆ-ಮೇಲೆ ಎಳೆಡಿ."),
                step(4, "Repeat 5 back blows and 5 thrusts. Call 108 if not clearing.", "ಸ್ವಚ್ಛವಾಗುವವರೆಗೂ 5 ಬೆನ್ನ ಹೊಡೆತ ಮತ್ತು 5 ಒತ್ತಡ ಮರುಕಳಿಸಿ. ಆಗದಿದ್ದರೆ 108 ಕರೆ ಮಾಡಿ.", "If unconscious, start CPR if trained.", "ಪ್ರಜ್ಞೆ ಕಳೆದುಕೊಂಡರೆ ತರಬೇತಿ ಇದ್ದರೆ CPR ಮಾಡಿ.")
            ),
            listOf("Act immediately", "Encourage cough if possible", "Call 108 if severe"),
            listOf("ತಕ್ಷಣ ಕ್ರಮ ಕೈಗೊಳ್ಳಿ", "ಸಾಧ್ಯವಾದರೆ ಕೆಮ್ಮಲು ಹೇಳಿ", "ಗಂಭೀರವಾದರೆ 108 ಕರೆ ಮಾಡಿ"),
            listOf("Do not give water", "Do not blindly put fingers in mouth", "Do not panic"),
            listOf("ನೀರು ಕೊಡಬೇಡಿ", "ಬಾಯಿಗೆ ಕಣ್ಣುಮುಚ್ಚಿ ಬೆರಳು ಹಾಕಬೇಡಿ", "ಗಾಬರಿಯಾಗಬೇಡಿ")
        ),
        emergency(4, "Burns", "ಸುಟ್ಟ ಗಾಯ", "Injury", "ಗಾಯ", "Cooling early reduces damage and pain.", "ಆರಂಭದಲ್ಲೇ ತಣ್ಣೀರು ಬಳಿಸಿದರೆ ಹಾನಿ ಮತ್ತು ನೋವು ಕಡಿಮೆಯಾಗುತ್ತದೆ.", Severity.Urgent, 0xFFFF6B35,
            listOf(
                step(1, "Move away from heat, flame, chemical, or electricity.", "ಬೆಂಕಿ, ಬಿಸಿ, ರಾಸಾಯನಿಕ ಅಥವಾ ವಿದ್ಯುತ್ ಮೂಲದಿಂದ ದೂರ ಸರಿಸಿ.", "Protect yourself first.", "ಮೊದಲು ನಿಮ್ಮ ಸುರಕ್ಷತೆ."),
                step(2, "Cool the burn under cool running water for 20 minutes.", "ಸುಟ್ಟ ಭಾಗವನ್ನು ತಂಪಾದ ಹರಿಯುವ ನೀರಿನಲ್ಲಿ 20 ನಿಮಿಷ ಇಡಿ.", "Use cool water, not ice.", "ತಂಪಾದ ನೀರು ಬಳಸಿ, ಐಸ್ ಬೇಡ."),
                step(3, "Remove nearby jewelry or tight clothing unless stuck.", "ಅಂಟಿಕೊಂಡಿಲ್ಲದಿದ್ದರೆ ಹತ್ತಿರದ ಆಭರಣ ಅಥವಾ ಬಿಗಿ ಬಟ್ಟೆ ತೆಗೆದುಹಾಕಿ.", "Do this before swelling.", "ಊತ ಬರುವ ಮೊದಲು ಮಾಡಿ."),
                step(4, "Cover loosely with clean cloth and seek care for large, deep, face, hand, or child burns.", "ಸ್ವಚ್ಛ ಬಟ್ಟೆಯಿಂದ ಸಡಿಲವಾಗಿ ಮುಚ್ಚಿ. ದೊಡ್ಡ, ಆಳವಾದ, ಮುಖ, ಕೈ ಅಥವಾ ಮಕ್ಕಳ ಸುಟ್ಟ ಗಾಯಕ್ಕೆ ಚಿಕಿತ್ಸೆ ಪಡೆಯಿರಿ.", "Keep blisters intact.", "ಗುಳ್ಳೆಗಳನ್ನು ಒಡೆಬೇಡಿ.")
            ),
            listOf("Cool with water", "Cover cleanly", "Seek care for serious burns"),
            listOf("ನೀರಿನಿಂದ ತಂಪಾಗಿಸಿ", "ಸ್ವಚ್ಛವಾಗಿ ಮುಚ್ಚಿ", "ಗಂಭೀರ ಸುಟ್ಟ ಗಾಯಕ್ಕೆ ಚಿಕಿತ್ಸೆ ಪಡೆಯಿರಿ"),
            listOf("Do not apply butter/oil", "Do not use ice", "Do not burst blisters"),
            listOf("ಬೆಣ್ಣೆ/ಎಣ್ಣೆ ಹಾಕಬೇಡಿ", "ಐಸ್ ಬಳಿಸಬೇಡಿ", "ಗುಳ್ಳೆ ಒಡೆಬೇಡಿ")
        ),
        emergency(5, "Fracture", "ಎಲುಬು ಮುರಿತ", "Injury", "ಗಾಯ", "Support the injured part and prevent movement.", "ಗಾಯವಾದ ಭಾಗಕ್ಕೆ ಬೆಂಬಲ ನೀಡಿ ಅಲುಗಾಟ ತಪ್ಪಿಸಿ.", Severity.Urgent, 0xFF7C5CFF,
            standardInjurySteps("Stop bleeding if present.", "ರಕ್ತಸ್ರಾವ ಇದ್ದರೆ ನಿಲ್ಲಿಸಿ.", "Immobilize the injured area.", "ಗಾಯವಾದ ಭಾಗವನ್ನು ಅಲುಗಾಡದಂತೆ ಮಾಡಿ.", "Apply a cloth-wrapped cold pack.", "ಬಟ್ಟೆಯಲ್ಲಿ ಸುತ್ತಿದ ತಣ್ಣೀರಿನ ಪ್ಯಾಕ್ ಇಡಿ.", "Get medical help without forcing movement.", "ಬಲವಂತವಾಗಿ ಚಲಿಸದೆ ವೈದ್ಯಕೀಯ ಸಹಾಯ ಪಡೆಯಿರಿ."),
            listOf("Support above and below injury", "Treat for shock", "Go for X-ray"),
            listOf("ಗಾಯದ ಮೇಲೂ ಕೆಳಗೂ ಬೆಂಬಲಿಸಿ", "ಶಾಕ್‌ಗೆ ಗಮನಿಸಿ", "ಎಕ್ಸ್-ರೆ ಮಾಡಿಸಿ"),
            listOf("Do not straighten bone", "Do not massage", "Do not move neck/back injury"),
            listOf("ಎಲುಬು ನೇರ ಮಾಡಬೇಡಿ", "ಮಸಾಜ್ ಮಾಡಬೇಡಿ", "ಕುತ್ತಿಗೆ/ಬೆನ್ನು ಗಾಯ ಚಲಿಸಬೇಡಿ")
        ),
        emergency(6, "Heavy Bleeding", "ಭಾರೀ ರಕ್ತಸ್ರಾವ", "Bleeding", "ರಕ್ತಸ್ರಾವ", "Steady pressure saves blood until help arrives.", "ನಿರಂತರ ಒತ್ತಡ ಸಹಾಯ ಬರುವವರೆಗೆ ರಕ್ತ ಉಳಿಸುತ್ತದೆ.", Severity.Critical, 0xFFB00020,
            listOf(
                step(1, "Press firmly on the wound with clean cloth or gauze.", "ಸ್ವಚ್ಛ ಬಟ್ಟೆ ಅಥವಾ ಗಾಜ್‌ನಿಂದ ಗಾಯದ ಮೇಲೆ ದೃಢ ಒತ್ತಡ ಹಾಕಿ.", "Use gloves if available.", "ಲಭ್ಯವಿದ್ದರೆ ಗ್ಲೋವ್ಸ್ ಬಳಸಿ."),
                step(2, "Keep pressing continuously for at least 10 minutes.", "ಕನಿಷ್ಠ 10 ನಿಮಿಷ ನಿರಂತರ ಒತ್ತಿ ಹಿಡಿಯಿರಿ.", "Do not keep checking.", "ಮತ್ತೆ ಮತ್ತೆ ಪರಿಶೀಲಿಸಬೇಡಿ."),
                step(3, "Add more cloth if soaked. Do not remove the first cloth.", "ಬಟ್ಟೆ ನೆನೆದರೆ ಮೇಲಿಂದ ಇನ್ನೊಂದು ಬಟ್ಟೆ ಹಾಕಿ. ಮೊದಲ ಬಟ್ಟೆ ತೆಗೆದುಹಾಕಬೇಡಿ.", "Removing can restart bleeding.", "ತೆಗೆದರೆ ರಕ್ತಸ್ರಾವ ಮತ್ತೆ ಆರಂಭವಾಗಬಹುದು."),
                step(4, "Call 108 for severe bleeding, deep wounds, or weakness.", "ಭಾರೀ ರಕ್ತಸ್ರಾವ, ಆಳ ಗಾಯ ಅಥವಾ ದೌರ್ಬಲ್ಯ ಇದ್ದರೆ 108 ಕರೆ ಮಾಡಿ.", "Keep person lying down.", "ವ್ಯಕ್ತಿಯನ್ನು ಮಲಗಿಸಿ.")
            ),
            listOf("Apply firm pressure", "Elevate if possible", "Call 108 if severe"),
            listOf("ದೃಢ ಒತ್ತಡ ಹಾಕಿ", "ಸಾಧ್ಯವಾದರೆ ಮೇಲಕ್ಕೆ ಎತ್ತಿ", "ಗಂಭೀರವಾದರೆ 108 ಕರೆ ಮಾಡಿ"),
            listOf("Do not remove embedded object", "Do not use dirty cloth", "Do not apply powders"),
            listOf("ಅಂಟಿದ ವಸ್ತು ತೆಗೆದುಹಾಕಬೇಡಿ", "ಕಲುಷಿತ ಬಟ್ಟೆ ಬಳಿಸಬೇಡಿ", "ಪುಡಿ ಹಾಕಬೇಡಿ")
        ),
        emergency(7, "Electric Shock", "ವಿದ್ಯುತ್ ಆಘಾತ", "Shock", "ಆಘಾತ", "Do not touch the person until power is disconnected.", "ವಿದ್ಯುತ್ ಕಡಿತವಾಗುವವರೆಗೆ ವ್ಯಕ್ತಿಯನ್ನು ಮುಟ್ಟಬೇಡಿ.", Severity.Critical, 0xFFFFC107,
            listOf(
                step(1, "Switch off power or unplug the source.", "ವಿದ್ಯುತ್ ಸ್ವಿಚ್ ಆಫ್ ಮಾಡಿ ಅಥವಾ ಪ್ಲಗ್ ತೆಗೆದುಹಾಕಿ.", "Do not touch wires directly.", "ತಂತಿಗಳನ್ನು ನೇರವಾಗಿ ಮುಟ್ಟಬೇಡಿ."),
                step(2, "If needed, use dry wood or plastic to move the source away.", "ಅವಶ್ಯವಿದ್ದರೆ ಒಣ ಮರ ಅಥವಾ ಪ್ಲಾಸ್ಟಿಕ್ ಬಳಸಿ ಮೂಲವನ್ನು ದೂರ ಮಾಡಿ.", "Keep feet dry.", "ಕಾಲು ಒಣವಾಗಿರಲಿ."),
                step(3, "Check breathing and response.", "ಉಸಿರಾಟ ಮತ್ತು ಪ್ರತಿಕ್ರಿಯೆ ಪರಿಶೀಲಿಸಿ.", "Call 108.", "108 ಕರೆ ಮಾಡಿ."),
                step(4, "Treat burns with cool water after the area is safe.", "ಸುರಕ್ಷಿತವಾದ ನಂತರ ಸುಟ್ಟ ಗಾಯಕ್ಕೆ ತಂಪಾದ ನೀರು ಬಳಸಿ.", "Cover with clean dressing.", "ಸ್ವಚ್ಛ ಡ್ರೆಸಿಂಗ್ ಹಾಕಿ.")
            ),
            listOf("Cut power first", "Call emergency help", "Watch breathing"),
            listOf("ಮೊದಲು ವಿದ್ಯುತ್ ಕಡಿತ ಮಾಡಿ", "ತುರ್ತು ಸಹಾಯ ಕರೆ ಮಾಡಿ", "ಉಸಿರಾಟ ಗಮನಿಸಿ"),
            listOf("Do not touch directly", "Do not use metal", "Do not move if spine injury suspected"),
            listOf("ನೇರವಾಗಿ ಮುಟ್ಟಬೇಡಿ", "ಲೋಹ ಬಳಿಸಬೇಡಿ", "ಬೆನ್ನು ಗಾಯ ಶಂಕೆ ಇದ್ದರೆ ಚಲಿಸಬೇಡಿ")
        ),
        emergency(8, "Dog Bite", "ನಾಯಿ ಕಡಿತ", "Bites", "ಕಡಿತ", "Wash well and get rabies prevention advice.", "ಚೆನ್ನಾಗಿ ತೊಳೆದು ರೇಬೀಸ್ ತಡೆ ಸಲಹೆ ಪಡೆಯಿರಿ.", Severity.Urgent, 0xFF795548,
            standardInjurySteps("Wash with soap and running water for 15 minutes.", "ಸಾಬೂನು ಮತ್ತು ಹರಿಯುವ ನೀರಿನಿಂದ 15 ನಿಮಿಷ ತೊಳೆಯಿರಿ.", "Apply antiseptic if available.", "ಲಭ್ಯವಿದ್ದರೆ ಆಂಟಿಸೆಪ್ಟಿಕ್ ಹಾಕಿ.", "Cover with clean bandage.", "ಸ್ವಚ್ಛ ಬ್ಯಾಂಡೇಜ್ ಹಾಕಿ.", "Visit a doctor for rabies and tetanus advice.", "ರೇಬೀಸ್ ಮತ್ತು ಟೆಟನಸ್ ಸಲಹೆಗಾಗಿ ವೈದ್ಯರನ್ನು ಭೇಟಿ ಮಾಡಿ."),
            listOf("Wash thoroughly", "Note animal details", "Seek vaccine advice"),
            listOf("ಚೆನ್ನಾಗಿ ತೊಳೆಯಿರಿ", "ಪ್ರಾಣಿಯ ವಿವರ ಗಮನಿಸಿ", "ಲಸಿಕೆ ಸಲಹೆ ಪಡೆಯಿರಿ"),
            listOf("Do not apply mud", "Do not ignore small bites", "Do not delay vaccine advice"),
            listOf("ಮಣ್ಣು ಹಾಕಬೇಡಿ", "ಚಿಕ್ಕ ಕಡಿತ ನಿರ್ಲಕ್ಷಿಸಬೇಡಿ", "ಲಸಿಕೆ ಸಲಹೆ ವಿಳಂಬ ಮಾಡಬೇಡಿ")
        ),
        simpleEmergency(9, "Stroke", "ಪಕ್ಷಾಘಾತ", "Brain", "ಮೆದುಳು", Severity.Critical, 0xFF3949AB, "Face drooping, arm weakness, or speech trouble is an emergency.", "ಮುಖ ವಾಲಿಕೆ, ಕೈ ದುರ್ಬಲತೆ ಅಥವಾ ಮಾತಿನ ತೊಂದರೆ ತುರ್ತು ಸ್ಥಿತಿ.", "Check FAST: Face, Arms, Speech, Time.", "FAST ಪರಿಶೀಲಿಸಿ: ಮುಖ, ಕೈ, ಮಾತು, ಸಮಯ.", "Call 108 immediately and note symptom start time.", "ತಕ್ಷಣ 108 ಕರೆ ಮಾಡಿ ಮತ್ತು ಲಕ್ಷಣ ಆರಂಭದ ಸಮಯ ಗಮನಿಸಿ."),
        simpleEmergency(10, "Seizure", "ಅಪಸ್ಮಾರ", "Brain", "ಮೆದುಳು", Severity.Urgent, 0xFF673AB7, "Protect from injury and keep airway clear.", "ಗಾಯದಿಂದ ರಕ್ಷಿಸಿ ಮತ್ತು ಉಸಿರಿನ ಮಾರ್ಗ ತೆರೆದಿಡಿ.", "Move hard objects away.", "ಕಠಿಣ ವಸ್ತುಗಳನ್ನು ದೂರ ಮಾಡಿ.", "Turn on side after shaking stops. Call 108 if over 5 minutes.", "ಕಂಪನ ನಿಂತ ನಂತರ ಪಕ್ಕಕ್ಕೆ ತಿರುಗಿಸಿ. 5 ನಿಮಿಷಕ್ಕಿಂತ ಹೆಚ್ಚು ಇದ್ದರೆ 108 ಕರೆ ಮಾಡಿ."),
        simpleEmergency(11, "Fainting", "ಮೂರ್ಛೆ", "Weakness", "ದೌರ್ಬಲ್ಯ", Severity.Monitor, 0xFF0097A7, "Most fainting improves with lying down, but watch breathing.", "ಮಲಗಿಸಿದರೆ ಹೆಚ್ಚಿನ ಮೂರ್ಛೆ ಸುಧಾರಿಸುತ್ತದೆ, ಆದರೆ ಉಸಿರಾಟ ಗಮನಿಸಿ.", "Lay the person flat and raise legs.", "ವ್ಯಕ್ತಿಯನ್ನು ಮಲಗಿಸಿ ಕಾಲುಗಳನ್ನು ಎತ್ತಿ.", "If not awake in 1 minute or chest pain occurs, call 108.", "1 ನಿಮಿಷದಲ್ಲಿ ಎಚ್ಚರವಾಗದಿದ್ದರೆ ಅಥವಾ ಎದೆ ನೋವಿದ್ದರೆ 108 ಕರೆ ಮಾಡಿ."),
        simpleEmergency(12, "Heat Stroke", "ಬಿಸಿಗಾಳಿ ಆಘಾತ", "Temperature", "ತಾಪಮಾನ", Severity.Critical, 0xFFE64A19, "High body heat with confusion is dangerous.", "ಅತಿಯಾದ ದೇಹದ ಬಿಸಿ ಮತ್ತು ಗೊಂದಲ ಅಪಾಯಕಾರಿ.", "Move to shade and remove extra clothing.", "ನೆರಳಿಗೆ ಕರೆದೊಯ್ದು ಹೆಚ್ಚುವರಿ ಬಟ್ಟೆ ತೆಗೆದುಹಾಕಿ.", "Cool with wet cloth and fan. Call 108.", "ಒದ್ದೆ ಬಟ್ಟೆ ಮತ್ತು ಗಾಳಿಯಿಂದ ತಂಪಾಗಿಸಿ. 108 ಕರೆ ಮಾಡಿ."),
        simpleEmergency(13, "Hypothermia", "ಅತಿಶೀತತೆ", "Temperature", "ತಾಪಮಾನ", Severity.Urgent, 0xFF0288D1, "Cold body, shivering, or confusion needs warming.", "ದೇಹ ತಣ್ಣಗಾಗುವುದು, ನಡುಕು ಅಥವಾ ಗೊಂದಲಕ್ಕೆ ಬೆಚ್ಚಗಾಗಿಸುವುದು ಬೇಕು.", "Move indoors and remove wet clothes.", "ಒಳಗೆ ಕರೆದೊಯ್ದು ಒದ್ದೆ ಬಟ್ಟೆ ತೆಗೆದುಹಾಕಿ.", "Warm slowly with blankets. Call help if drowsy.", "ಕಂಬಳಿಯಿಂದ ನಿಧಾನವಾಗಿ ಬೆಚ್ಚಗಾಗಿಸಿ. ನಿದ್ರಾಸ್ಥಿತಿ ಇದ್ದರೆ ಸಹಾಯ ಕರೆ ಮಾಡಿ."),
        simpleEmergency(14, "Poisoning", "ವಿಷ ಸೇವನೆ", "Poison", "ವಿಷ", Severity.Critical, 0xFF00897B, "Wrong home remedies can worsen poisoning.", "ತಪ್ಪು ಮನೆಮದ್ದು ವಿಷದ ಪರಿಣಾಮ ಹೆಚ್ಚಿಸಬಹುದು.", "Move container away and check what was taken.", "ಪಾತ್ರೆಯನ್ನು ದೂರ ಮಾಡಿ ಏನು ತೆಗೆದುಕೊಂಡರು ನೋಡಿ.", "Call 108 or poison help. Do not force vomiting.", "108 ಅಥವಾ ವಿಷ ಸಹಾಯಕ್ಕೆ ಕರೆ ಮಾಡಿ. ವಾಂತಿ ಮಾಡಿಸಲು ಬಲವಂತ ಮಾಡಬೇಡಿ."),
        simpleEmergency(15, "Allergic Reaction", "ಅಲರ್ಜಿ ಪ್ರತಿಕ್ರಿಯೆ", "Allergy", "ಅಲರ್ಜಿ", Severity.Critical, 0xFFD81B60, "Swelling lips, wheeze, or breathing trouble can be anaphylaxis.", "ತುಟಿ ಊತ, ಸೀಳು ಉಸಿರು ಅಥವಾ ಉಸಿರಾಟ ಕಷ್ಟ ಅನಾಫಿಲಾಕ್ಸಿಸ್ ಆಗಬಹುದು.", "Remove trigger if safe.", "ಸುರಕ್ಷಿತವಿದ್ದರೆ ಕಾರಣವನ್ನು ತೆಗೆದುಹಾಕಿ.", "Use prescribed auto-injector if available and call 108.", "ಲಭ್ಯವಿದ್ದರೆ ಸೂಚಿಸಿದ ಆಟೋ-ಇಂಜೆಕ್ಟರ್ ಬಳಸಿ ಮತ್ತು 108 ಕರೆ ಮಾಡಿ."),
        simpleEmergency(16, "Drowning", "ಮುಳುಗುವಿಕೆ", "Breathing", "ಉಸಿರಾಟ", Severity.Critical, 0xFF0277BD, "Rescue safely and restore breathing quickly.", "ಸುರಕ್ಷಿತವಾಗಿ ರಕ್ಷಿಸಿ ಉಸಿರಾಟವನ್ನು ಬೇಗ ಮರುಸ್ಥಾಪಿಸಿ.", "Call for help and remove from water without risking yourself.", "ಸಹಾಯ ಕರೆ ಮಾಡಿ, ನಿಮಗೆ ಅಪಾಯವಿಲ್ಲದೆ ನೀರಿನಿಂದ ಹೊರತೆಗೆಡಿ.", "Check breathing. Start CPR if trained and call 108.", "ಉಸಿರಾಟ ಪರಿಶೀಲಿಸಿ. ತರಬೇತಿ ಇದ್ದರೆ CPR ಮಾಡಿ ಮತ್ತು 108 ಕರೆ ಮಾಡಿ."),
        simpleEmergency(17, "Eye Injury", "ಕಣ್ಣು ಗಾಯ", "Injury", "ಗಾಯ", Severity.Urgent, 0xFF5E35B1, "Protect the eye and avoid rubbing.", "ಕಣ್ಣನ್ನು ರಕ್ಷಿಸಿ, ಒರೆಸಬೇಡಿ.", "Rinse chemical exposure with clean water.", "ರಾಸಾಯನಿಕ ಬಿದ್ದರೆ ಸ್ವಚ್ಛ ನೀರಿನಿಂದ ತೊಳೆಯಿರಿ.", "Cover lightly and seek urgent eye care.", "ಸಡಿಲವಾಗಿ ಮುಚ್ಚಿ ತುರ್ತು ಕಣ್ಣಿನ ಚಿಕಿತ್ಸೆ ಪಡೆಯಿರಿ."),
        simpleEmergency(18, "Nosebleed", "ಮೂಗು ರಕ್ತಸ್ರಾವ", "Bleeding", "ರಕ್ತಸ್ರಾವ", Severity.Monitor, 0xFFC2185B, "Lean forward and pinch the soft nose.", "ಮುಂದಕ್ಕೆ ಬಾಗಿ ಮೂಗಿನ ಮೃದು ಭಾಗ ಒತ್ತಿ.", "Sit upright and breathe through mouth.", "ನೆಟ್ಟಗೆ ಕುಳಿತು ಬಾಯಿಯಿಂದ ಉಸಿರಾಡಿ.", "Pinch for 10 minutes. Seek care if heavy or after injury.", "10 ನಿಮಿಷ ಒತ್ತಿ. ಭಾರಿಯಾದರೆ ಅಥವಾ ಗಾಯದ ನಂತರವಾದರೆ ಚಿಕಿತ್ಸೆ ಪಡೆಯಿರಿ."),
        simpleEmergency(19, "Sprain", "ಮುರಿಕೆ", "Injury", "ಗಾಯ", Severity.Monitor, 0xFF43A047, "Rest, ice, compression, and elevation reduce swelling.", "ವಿಶ್ರಾಂತಿ, ತಂಪು, ಒತ್ತಡ ಮತ್ತು ಎತ್ತರ ಊತ ಕಡಿಮೆ ಮಾಡುತ್ತದೆ.", "Rest the joint and avoid weight.", "ಸಂಧಿಗೆ ವಿಶ್ರಾಂತಿ ನೀಡಿ ಭಾರ ಹಾಕಬೇಡಿ.", "Use cold pack and elastic wrap. Seek care if deformity or severe pain.", "ತಣ್ಣೀರಿನ ಪ್ಯಾಕ್ ಮತ್ತು ಇಲಾಸ್ಟಿಕ್ ಕಟ್ಟನ್ನು ಬಳಸಿ. ಆಕಾರ ಬದಲಾಗಿದ್ದರೆ ಅಥವಾ ತೀವ್ರ ನೋವಿದ್ದರೆ ಚಿಕಿತ್ಸೆ ಪಡೆಯಿರಿ."),
        simpleEmergency(20, "Asthma Attack", "ಆಸ್ತಮಾ ದಾಳಿ", "Breathing", "ಉಸಿರಾಟ", Severity.Critical, 0xFF00ACC1, "Breathing difficulty needs quick inhaler support.", "ಉಸಿರಾಟ ಕಷ್ಟಕ್ಕೆ ಬೇಗ ಇನ್ಹೇಲರ್ ಸಹಾಯ ಬೇಕು.", "Help the person sit upright.", "ವ್ಯಕ್ತಿಯನ್ನು ನೆಟ್ಟಗೆ ಕುಳ್ಳಿರಿಸಿ.", "Use prescribed reliever inhaler. Call 108 if no relief or lips turn blue.", "ಸೂಚಿಸಿದ ರಿಲೀವರ್ ಇನ್ಹೇಲರ್ ಬಳಸಿ. ಸುಧಾರಣೆ ಇಲ್ಲದಿದ್ದರೆ ಅಥವಾ ತುಟಿ ನೀಲಿಯಾದರೆ 108 ಕರೆ ಮಾಡಿ.")
    )

    val hospitals = listOf(
        Hospital("Narayana Health City", "Bommasandra, Bengaluru", "Trauma, cardiac, stroke", "Open Maps for live distance and ETA"),
        Hospital("Manipal Hospital", "Old Airport Road, Bengaluru", "Cardiac and stroke emergency", "Open Maps for live distance and ETA"),
        Hospital("Apollo Hospital", "Bannerghatta Road, Bengaluru", "Critical care and burns", "Open Maps for live distance and ETA"),
        Hospital("Fortis Hospital", "Bannerghatta Road, Bengaluru", "Trauma and ICU support", "Open Maps for live distance and ETA"),
        Hospital("St. John's Medical College Hospital", "Koramangala, Bengaluru", "Emergency medicine", "Open Maps for live distance and ETA"),
        Hospital("Victoria Hospital", "Kalasipalya, Bengaluru", "Government emergency care", "Open Maps for live distance and ETA"),
        Hospital("Bowring and Lady Curzon Hospital", "Shivajinagar, Bengaluru", "Government emergency care", "Open Maps for live distance and ETA"),
        Hospital("Aster CMI Hospital", "Hebbal, Bengaluru", "Emergency and critical care", "Open Maps for live distance and ETA")
    )

    val kitItems = listOf(
        KitItem("Sterile gauze pads", "ಜೀವಾಣುರಹಿತ ಗಾಜ್ ಪ್ಯಾಡ್", "For bleeding control", "ರಕ್ತಸ್ರಾವ ನಿಯಂತ್ರಣಕ್ಕೆ"),
        KitItem("Roller bandage", "ರೋಲರ್ ಬ್ಯಾಂಡೇಜ್", "For wrapping wounds", "ಗಾಯ ಮುಚ್ಚಲು"),
        KitItem("Adhesive bandages", "ಅಂಟು ಬ್ಯಾಂಡೇಜ್", "For small cuts", "ಚಿಕ್ಕ ಗಾಯಗಳಿಗೆ"),
        KitItem("Antiseptic wipes", "ಆಂಟಿಸೆಪ್ಟಿಕ್ ವೈಪ್ಸ್", "For cleaning skin", "ಚರ್ಮ ಸ್ವಚ್ಛಗೊಳಿಸಲು"),
        KitItem("Medical tape", "ವೈದ್ಯಕೀಯ ಟೇಪ್", "To hold dressings", "ಡ್ರೆಸಿಂಗ್ ಹಿಡಿಯಲು"),
        KitItem("Disposable gloves", "ಒಮ್ಮೆ ಬಳಕೆಯ ಗ್ಲೋವ್ಸ್", "For infection safety", "ಸೋಂಕು ಸುರಕ್ಷತೆಗೆ"),
        KitItem("Scissors and tweezers", "ಕತ್ತರಿ ಮತ್ತು ಟ್ವೀಜರ್", "For dressing support", "ಡ್ರೆಸಿಂಗ್ ಸಹಾಯಕ್ಕೆ"),
        KitItem("Digital thermometer", "ಡಿಜಿಟಲ್ ತಾಪಮಾನ ಮಾಪಕ", "For fever and heat illness", "ಜ್ವರ ಮತ್ತು ಬಿಸಿಗಾಳಿ ಸಮಸ್ಯೆಗೆ"),
        KitItem("ORS packets", "ಓಆರ್‌ಎಸ್ ಪ್ಯಾಕೆಟ್", "For dehydration", "ನೀರಿನ ಕೊರತೆಗೆ"),
        KitItem("Emergency contact card", "ತುರ್ತು ಸಂಪರ್ಕ ಕಾರ್ಡ್", "Keep family and doctor numbers", "ಕುಟುಂಬ ಮತ್ತು ವೈದ್ಯರ ಸಂಖ್ಯೆಗಳು")
    )

    private fun emergency(
        id: Int,
        titleEn: String,
        titleKn: String,
        categoryEn: String,
        categoryKn: String,
        descriptionEn: String,
        descriptionKn: String,
        severity: Severity,
        accent: Long,
        steps: List<EmergencyStep>,
        dosEn: List<String>,
        dosKn: List<String>,
        dontsEn: List<String>,
        dontsKn: List<String>
    ) = Emergency(id, titleEn, titleKn, categoryEn, categoryKn, descriptionEn, descriptionKn, severity, accent, steps, dosEn, dosKn, dontsEn, dontsKn)

    private fun simpleEmergency(
        id: Int,
        titleEn: String,
        titleKn: String,
        categoryEn: String,
        categoryKn: String,
        severity: Severity,
        accent: Long,
        descriptionEn: String,
        descriptionKn: String,
        firstActionEn: String,
        firstActionKn: String,
        finalActionEn: String,
        finalActionKn: String
    ) = emergency(
        id = id,
        titleEn = titleEn,
        titleKn = titleKn,
        categoryEn = categoryEn,
        categoryKn = categoryKn,
        descriptionEn = descriptionEn,
        descriptionKn = descriptionKn,
        severity = severity,
        accent = accent,
        steps = listOf(
            step(1, "Check the scene and keep yourself safe.", "ಸ್ಥಳ ಪರಿಶೀಲಿಸಿ, ನಿಮ್ಮ ಸುರಕ್ಷತೆ ಕಾಪಾಡಿ.", "Do not become a second patient.", "ನೀವು ಎರಡನೇ ರೋಗಿಯಾಗಬೇಡಿ."),
            step(2, firstActionEn, firstActionKn, "Speak calmly and clearly.", "ಶಾಂತವಾಗಿ ಸ್ಪಷ್ಟವಾಗಿ ಮಾತನಾಡಿ."),
            step(3, finalActionEn, finalActionKn, "Use speaker mode for emergency calls.", "ತುರ್ತು ಕರೆಯಲ್ಲಿ ಸ್ಪೀಕರ್ ಮೋಡ್ ಬಳಸಿ."),
            step(4, "Stay with the person until help arrives.", "ಸಹಾಯ ಬರುವವರೆಗೆ ವ್ಯಕ್ತಿಯೊಂದಿಗೆ ಇರಿ.", "Watch breathing, pulse, and alertness.", "ಉಸಿರಾಟ, ನಾಡಿ ಮತ್ತು ಎಚ್ಚರಿಕೆ ಗಮನಿಸಿ.")
        ),
        dosEn = listOf("Stay calm", "Call 108 if severe", "Keep monitoring"),
        dosKn = listOf("ಶಾಂತವಾಗಿರಿ", "ಗಂಭೀರವಾದರೆ 108 ಕರೆ ಮಾಡಿ", "ಗಮನಿಸುತ್ತಿರಿ"),
        dontsEn = listOf("Do not use risky home remedies", "Do not delay help", "Do not crowd the patient"),
        dontsKn = listOf("ಅಪಾಯಕಾರಿ ಮನೆಮದ್ದು ಬೇಡ", "ಸಹಾಯ ವಿಳಂಬ ಮಾಡಬೇಡಿ", "ರೋಗಿಯ ಸುತ್ತ ಗುಂಪಾಗಬೇಡಿ")
    )

    private fun standardInjurySteps(
        oneEn: String,
        oneKn: String,
        twoEn: String,
        twoKn: String,
        threeEn: String,
        threeKn: String,
        fourEn: String,
        fourKn: String
    ) = listOf(
        step(1, oneEn, oneKn, "Use clean material.", "ಸ್ವಚ್ಛ ವಸ್ತು ಬಳಸಿ."),
        step(2, twoEn, twoKn, "Avoid unnecessary movement.", "ಅನಗತ್ಯ ಚಲನೆ ತಪ್ಪಿಸಿ."),
        step(3, threeEn, threeKn, "Never place ice directly on skin.", "ಐಸ್ ಅನ್ನು ನೇರವಾಗಿ ಚರ್ಮದ ಮೇಲೆ ಇಡಬೇಡಿ."),
        step(4, fourEn, fourKn, "Call 108 if severe.", "ಗಂಭೀರವಾದರೆ 108 ಕರೆ ಮಾಡಿ.")
    )

    private fun step(
        number: Int,
        instructionEn: String,
        instructionKn: String,
        tipEn: String,
        tipKn: String
    ) = EmergencyStep(number, instructionEn, instructionKn, tipEn, tipKn)
}
