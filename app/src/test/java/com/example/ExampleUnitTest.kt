package com.example

import com.example.data.AgeGroupFilter
import com.example.data.NetworkTier
import com.example.data.PreAuthStatus
import com.example.data.ProviderType
import com.example.data.SeedData
import com.example.services.VoiceAction
import com.example.services.VoiceCommandParser
import com.example.ui.theme.TextScaleMode
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun `seed data includes mental health providers and pre-auth coverage`() {
        val mentalHealthProviders = SeedData.providers.filter {
            it.providerType == ProviderType.MENTAL_HEALTH.name
        }
        assertTrue(mentalHealthProviders.size >= 4)
        assertTrue(SeedData.coverages.any { it.preAuthStatus == PreAuthStatus.NONE_REQUIRED.name })
        assertTrue(SeedData.coverages.any { it.preAuthStatus == PreAuthStatus.REQUIRED_BEFORE_VISIT.name })
    }

    @Test
    fun `voice command parser handles navigation, tier, mental health, big text, and pre-auth`() {
        val actions = VoiceCommandParser.parse("Blue Cross Tier 1 mental health no pre auth extra large text")
        assertTrue(actions.contains(VoiceAction.FilterCarrier("Blue Cross Blue Shield")))
        assertTrue(actions.contains(VoiceAction.FilterTier(NetworkTier.TIER_1_PREFERRED)))
        assertTrue(actions.contains(VoiceAction.FilterProviderType(ProviderType.MENTAL_HEALTH)))
        assertTrue(actions.contains(VoiceAction.FilterNoPreAuthOnly(true)))
        assertTrue(actions.contains(VoiceAction.SetTextScale(TextScaleMode.EXTRA_LARGE)))
    }

    @Test
    fun `seed data includes Superior HealthPlan Texas plans and providers`() {
        val superiorPlans = SeedData.plans.filter { it.carrierName == "Superior HealthPlan" }
        val texasProviders = SeedData.providers.filter { it.state == "TX" }
        assertTrue(superiorPlans.size >= 4)
        assertTrue(texasProviders.size >= 5)
        assertTrue(VoiceCommandParser.parse("Superior HealthPlan in Austin").contains(VoiceAction.FilterCarrier("Superior HealthPlan")))
    }

    @Test
    fun `dental and vision providers and plans specify children adult and senior eligibility`() {
        val dentalProviders = SeedData.providers.filter { it.providerType == ProviderType.DENTAL.name }
        val visionProviders = SeedData.providers.filter { it.providerType == ProviderType.VISION.name }
        assertTrue(dentalProviders.size >= 5)
        assertTrue(visionProviders.size >= 5)

        assertTrue(dentalProviders.any { AgeGroupFilter.CHILDREN.matches(it.ageGroupsServed) && !AgeGroupFilter.SENIORS.matches(it.ageGroupsServed) })
        assertTrue(visionProviders.any { AgeGroupFilter.SENIORS.matches(it.ageGroupsServed) && !AgeGroupFilter.CHILDREN.matches(it.ageGroupsServed) })

        val dentaQuest = SeedData.plans.first { it.id == "dentaquest_tx_children" }
        assertTrue(AgeGroupFilter.CHILDREN.matches(dentaQuest.ageGroupEligibility))
        assertFalse(AgeGroupFilter.SENIORS.matches(dentaQuest.ageGroupEligibility))

        val eyeMedSenior = SeedData.plans.first { it.id == "eyemed_senior_access" }
        assertTrue(AgeGroupFilter.ADULTS.matches(eyeMedSenior.ageGroupEligibility))
        assertTrue(AgeGroupFilter.SENIORS.matches(eyeMedSenior.ageGroupEligibility))
        assertFalse(AgeGroupFilter.CHILDREN.matches(eyeMedSenior.ageGroupEligibility))

        val kidsDentalActions = VoiceCommandParser.parse("Pediatric dental near me")
        assertTrue(kidsDentalActions.contains(VoiceAction.FilterProviderType(ProviderType.DENTAL)))
        assertTrue(kidsDentalActions.contains(VoiceAction.FilterAgeGroup(AgeGroupFilter.CHILDREN)))

        val seniorVisionActions = VoiceCommandParser.parse("Senior vision care")
        assertTrue(seniorVisionActions.contains(VoiceAction.FilterProviderType(ProviderType.VISION)))
        assertTrue(seniorVisionActions.contains(VoiceAction.FilterAgeGroup(AgeGroupFilter.SENIORS)))

        val sampleProvider = SeedData.providers.first()
        assertTrue(sampleProvider.resolvedBookingUrl().startsWith("https://"))
    }
}
