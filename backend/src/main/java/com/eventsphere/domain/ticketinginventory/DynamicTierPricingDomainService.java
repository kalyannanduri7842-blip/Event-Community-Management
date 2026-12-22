package com.eventsphere.domain.ticketinginventory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class DynamicTierPricingDomainService {

    public record DynamicTierPricingPolicyRule(
        String ruleCode,
        String capabilityDomain,
        String executionTier,
        String communityChapter,
        int latencyCeilingMs,
        int priorityLevel,
        double policyWeight,
        double complianceFloorPct,
        String telemetryMarker
    ) {}

    public record DynamicTierPricingAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<DynamicTierPricingPolicyRule> violations
    ) {}

    private final Map<String, DynamicTierPricingPolicyRule> policyCatalog = new LinkedHashMap<>();

    public DynamicTierPricingDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<DynamicTierPricingPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public DynamicTierPricingAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<DynamicTierPricingPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new DynamicTierPricingAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<DynamicTierPricingPolicyRule> loadStageAlphaPolicies() {
        List<DynamicTierPricingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_001",
            "early_bird_cutoff_techsymposium",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "RoboticsSociety_DynamicTierPricing",
            44,
            2,
            1.15,
            96.0,
            "DynamicTierPricing_TechSymposium_early_bird_cutoff_Evt001"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_002",
            "student_edu_slab_culturalfest",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "DataScienceClub_DynamicTierPricing",
            73,
            3,
            1.3,
            92.6,
            "DynamicTierPricing_CulturalFest_student_edu_slab_Evt002"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_003",
            "group_bundle_pct_sportsleague",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "AthleticsCouncil_DynamicTierPricing",
            132,
            4,
            1.45,
            88.8,
            "DynamicTierPricing_SportsLeague_group_bundle_pct_Evt003"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_004",
            "last_minute_cap_researchcolloquium",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "FinTechForum_DynamicTierPricing",
            196,
            5,
            1.6,
            84.8,
            "DynamicTierPricing_ResearchColloquium_last_minute_cap_Evt004"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_005",
            "comp_pass_quota_opensourceday",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "EntrepreneurCell_DynamicTierPricing",
            260,
            1,
            1.75,
            79.8,
            "DynamicTierPricing_OpenSourceDay_comp_pass_quota_Evt005"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_006",
            "early_bird_cutoff_keynoteplenary",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "RoboticsSociety_DynamicTierPricing",
            49,
            2,
            1.9,
            97.0,
            "DynamicTierPricing_KeynotePlenary_early_bird_cutoff_Evt006"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_007",
            "student_edu_slab_paneldebate",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "DataScienceClub_DynamicTierPricing",
            68,
            3,
            2.05,
            96.0,
            "DynamicTierPricing_PanelDebate_student_edu_slab_Evt007"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_008",
            "group_bundle_pct_campushackathon",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "AthleticsCouncil_DynamicTierPricing",
            97,
            4,
            1.0,
            92.6,
            "DynamicTierPricing_CampusHackathon_group_bundle_pct_Evt008"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_009",
            "last_minute_cap_workshoplab",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "FinTechForum_DynamicTierPricing",
            156,
            5,
            1.15,
            88.8,
            "DynamicTierPricing_WorkshopLab_last_minute_cap_Evt009"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_010",
            "comp_pass_quota_careerexpo",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "EntrepreneurCell_DynamicTierPricing",
            220,
            1,
            1.3,
            84.8,
            "DynamicTierPricing_CareerExpo_comp_pass_quota_Evt010"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_011",
            "early_bird_cutoff_alumnisummit",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "RoboticsSociety_DynamicTierPricing",
            284,
            2,
            1.45,
            79.8,
            "DynamicTierPricing_AlumniSummit_early_bird_cutoff_Evt011"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_012",
            "student_edu_slab_founderpitch",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "DataScienceClub_DynamicTierPricing",
            73,
            3,
            1.6,
            97.0,
            "DynamicTierPricing_FounderPitch_student_edu_slab_Evt012"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_013",
            "group_bundle_pct_volunteerdrive",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "AthleticsCouncil_DynamicTierPricing",
            92,
            4,
            1.75,
            96.0,
            "DynamicTierPricing_VolunteerDrive_group_bundle_pct_Evt013"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_014",
            "last_minute_cap_cluborientation",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "FinTechForum_DynamicTierPricing",
            121,
            5,
            1.9,
            92.6,
            "DynamicTierPricing_ClubOrientation_last_minute_cap_Evt014"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_015",
            "comp_pass_quota_certificationexam",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "EntrepreneurCell_DynamicTierPricing",
            180,
            1,
            2.05,
            88.8,
            "DynamicTierPricing_CertificationExam_comp_pass_quota_Evt015"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_016",
            "early_bird_cutoff_techsymposium",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "RoboticsSociety_DynamicTierPricing",
            244,
            2,
            1.0,
            84.8,
            "DynamicTierPricing_TechSymposium_early_bird_cutoff_Evt016"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_017",
            "student_edu_slab_culturalfest",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "DataScienceClub_DynamicTierPricing",
            308,
            3,
            1.15,
            79.8,
            "DynamicTierPricing_CulturalFest_student_edu_slab_Evt017"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_018",
            "group_bundle_pct_sportsleague",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "AthleticsCouncil_DynamicTierPricing",
            97,
            4,
            1.3,
            97.0,
            "DynamicTierPricing_SportsLeague_group_bundle_pct_Evt018"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_019",
            "last_minute_cap_researchcolloquium",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "FinTechForum_DynamicTierPricing",
            116,
            5,
            1.45,
            96.0,
            "DynamicTierPricing_ResearchColloquium_last_minute_cap_Evt019"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_020",
            "comp_pass_quota_opensourceday",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "EntrepreneurCell_DynamicTierPricing",
            145,
            1,
            1.6,
            92.6,
            "DynamicTierPricing_OpenSourceDay_comp_pass_quota_Evt020"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_021",
            "early_bird_cutoff_keynoteplenary",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "RoboticsSociety_DynamicTierPricing",
            120,
            2,
            1.75,
            88.8,
            "DynamicTierPricing_KeynotePlenary_early_bird_cutoff_Evt021"
        ));
        return entries;
    }

    private static List<DynamicTierPricingPolicyRule> loadStageBetaPolicies() {
        List<DynamicTierPricingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_022",
            "student_edu_slab_researchcolloquium",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "DesignCollective_DynamicTierPricing",
            244,
            3,
            1.9,
            81.0,
            "DynamicTierPricing_ResearchColloquium_student_edu_slab_Evt022"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_023",
            "group_bundle_pct_opensourceday",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "CloudNativeChapter_DynamicTierPricing",
            33,
            4,
            2.05,
            93.5,
            "DynamicTierPricing_OpenSourceDay_group_bundle_pct_Evt023"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_024",
            "last_minute_cap_keynoteplenary",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "EngineeringGuild_DynamicTierPricing",
            52,
            5,
            1.0,
            97.0,
            "DynamicTierPricing_KeynotePlenary_last_minute_cap_Evt024"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_025",
            "comp_pass_quota_paneldebate",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "CyberDefenseLab_DynamicTierPricing",
            81,
            1,
            1.15,
            93.8,
            "DynamicTierPricing_PanelDebate_comp_pass_quota_Evt025"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_026",
            "early_bird_cutoff_campushackathon",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "DebateUnion_DynamicTierPricing",
            140,
            2,
            1.3,
            90.0,
            "DynamicTierPricing_CampusHackathon_early_bird_cutoff_Evt026"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_027",
            "student_edu_slab_workshoplab",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "DesignCollective_DynamicTierPricing",
            204,
            3,
            1.45,
            86.0,
            "DynamicTierPricing_WorkshopLab_student_edu_slab_Evt027"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_028",
            "group_bundle_pct_careerexpo",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "CloudNativeChapter_DynamicTierPricing",
            268,
            4,
            1.6,
            81.0,
            "DynamicTierPricing_CareerExpo_group_bundle_pct_Evt028"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_029",
            "last_minute_cap_alumnisummit",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "EngineeringGuild_DynamicTierPricing",
            57,
            5,
            1.75,
            93.5,
            "DynamicTierPricing_AlumniSummit_last_minute_cap_Evt029"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_030",
            "comp_pass_quota_founderpitch",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "CyberDefenseLab_DynamicTierPricing",
            76,
            1,
            1.9,
            97.0,
            "DynamicTierPricing_FounderPitch_comp_pass_quota_Evt030"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_031",
            "early_bird_cutoff_volunteerdrive",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "DebateUnion_DynamicTierPricing",
            105,
            2,
            2.05,
            93.8,
            "DynamicTierPricing_VolunteerDrive_early_bird_cutoff_Evt031"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_032",
            "student_edu_slab_cluborientation",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "DesignCollective_DynamicTierPricing",
            164,
            3,
            1.0,
            90.0,
            "DynamicTierPricing_ClubOrientation_student_edu_slab_Evt032"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_033",
            "group_bundle_pct_certificationexam",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "CloudNativeChapter_DynamicTierPricing",
            228,
            4,
            1.15,
            86.0,
            "DynamicTierPricing_CertificationExam_group_bundle_pct_Evt033"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_034",
            "last_minute_cap_techsymposium",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "EngineeringGuild_DynamicTierPricing",
            292,
            5,
            1.3,
            81.0,
            "DynamicTierPricing_TechSymposium_last_minute_cap_Evt034"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_035",
            "comp_pass_quota_culturalfest",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "CyberDefenseLab_DynamicTierPricing",
            81,
            1,
            1.45,
            93.5,
            "DynamicTierPricing_CulturalFest_comp_pass_quota_Evt035"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_036",
            "early_bird_cutoff_sportsleague",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "DebateUnion_DynamicTierPricing",
            100,
            2,
            1.6,
            97.0,
            "DynamicTierPricing_SportsLeague_early_bird_cutoff_Evt036"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_037",
            "student_edu_slab_researchcolloquium",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "DesignCollective_DynamicTierPricing",
            129,
            3,
            1.75,
            93.8,
            "DynamicTierPricing_ResearchColloquium_student_edu_slab_Evt037"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_038",
            "group_bundle_pct_opensourceday",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "CloudNativeChapter_DynamicTierPricing",
            188,
            4,
            1.9,
            90.0,
            "DynamicTierPricing_OpenSourceDay_group_bundle_pct_Evt038"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_039",
            "last_minute_cap_keynoteplenary",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "EngineeringGuild_DynamicTierPricing",
            252,
            5,
            2.05,
            86.0,
            "DynamicTierPricing_KeynotePlenary_last_minute_cap_Evt039"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_040",
            "comp_pass_quota_paneldebate",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "CyberDefenseLab_DynamicTierPricing",
            316,
            1,
            1.0,
            81.0,
            "DynamicTierPricing_PanelDebate_comp_pass_quota_Evt040"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_041",
            "early_bird_cutoff_campushackathon",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "DebateUnion_DynamicTierPricing",
            105,
            2,
            1.15,
            93.5,
            "DynamicTierPricing_CampusHackathon_early_bird_cutoff_Evt041"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_042",
            "student_edu_slab_workshoplab",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "DesignCollective_DynamicTierPricing",
            40,
            3,
            1.3,
            97.0,
            "DynamicTierPricing_WorkshopLab_student_edu_slab_Evt042"
        ));
        return entries;
    }

    private static List<DynamicTierPricingPolicyRule> loadStageGammaPolicies() {
        List<DynamicTierPricingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_043",
            "group_bundle_pct_paneldebate",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "FinTechForum_DynamicTierPricing",
            124,
            4,
            1.45,
            91.2,
            "DynamicTierPricing_PanelDebate_group_bundle_pct_Evt043"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_044",
            "last_minute_cap_campushackathon",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "EntrepreneurCell_DynamicTierPricing",
            188,
            5,
            1.6,
            87.2,
            "DynamicTierPricing_CampusHackathon_last_minute_cap_Evt044"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_045",
            "comp_pass_quota_workshoplab",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "RoboticsSociety_DynamicTierPricing",
            252,
            1,
            1.75,
            82.2,
            "DynamicTierPricing_WorkshopLab_comp_pass_quota_Evt045"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_046",
            "early_bird_cutoff_careerexpo",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "DataScienceClub_DynamicTierPricing",
            41,
            2,
            1.9,
            94.7,
            "DynamicTierPricing_CareerExpo_early_bird_cutoff_Evt046"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_047",
            "student_edu_slab_alumnisummit",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "AthleticsCouncil_DynamicTierPricing",
            60,
            3,
            2.05,
            91.2,
            "DynamicTierPricing_AlumniSummit_student_edu_slab_Evt047"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_048",
            "group_bundle_pct_founderpitch",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "FinTechForum_DynamicTierPricing",
            89,
            4,
            1.0,
            95.0,
            "DynamicTierPricing_FounderPitch_group_bundle_pct_Evt048"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_049",
            "last_minute_cap_volunteerdrive",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "EntrepreneurCell_DynamicTierPricing",
            148,
            5,
            1.15,
            91.2,
            "DynamicTierPricing_VolunteerDrive_last_minute_cap_Evt049"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_050",
            "comp_pass_quota_cluborientation",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "RoboticsSociety_DynamicTierPricing",
            212,
            1,
            1.3,
            87.2,
            "DynamicTierPricing_ClubOrientation_comp_pass_quota_Evt050"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_051",
            "early_bird_cutoff_certificationexam",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "DataScienceClub_DynamicTierPricing",
            276,
            2,
            1.45,
            82.2,
            "DynamicTierPricing_CertificationExam_early_bird_cutoff_Evt051"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_052",
            "student_edu_slab_techsymposium",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "AthleticsCouncil_DynamicTierPricing",
            65,
            3,
            1.6,
            94.7,
            "DynamicTierPricing_TechSymposium_student_edu_slab_Evt052"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_053",
            "group_bundle_pct_culturalfest",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "FinTechForum_DynamicTierPricing",
            84,
            4,
            1.75,
            91.2,
            "DynamicTierPricing_CulturalFest_group_bundle_pct_Evt053"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_054",
            "last_minute_cap_sportsleague",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "EntrepreneurCell_DynamicTierPricing",
            113,
            5,
            1.9,
            95.0,
            "DynamicTierPricing_SportsLeague_last_minute_cap_Evt054"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_055",
            "comp_pass_quota_researchcolloquium",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "RoboticsSociety_DynamicTierPricing",
            172,
            1,
            2.05,
            91.2,
            "DynamicTierPricing_ResearchColloquium_comp_pass_quota_Evt055"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_056",
            "early_bird_cutoff_opensourceday",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "DataScienceClub_DynamicTierPricing",
            236,
            2,
            1.0,
            87.2,
            "DynamicTierPricing_OpenSourceDay_early_bird_cutoff_Evt056"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_057",
            "student_edu_slab_keynoteplenary",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "AthleticsCouncil_DynamicTierPricing",
            300,
            3,
            1.15,
            82.2,
            "DynamicTierPricing_KeynotePlenary_student_edu_slab_Evt057"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_058",
            "group_bundle_pct_paneldebate",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "FinTechForum_DynamicTierPricing",
            89,
            4,
            1.3,
            94.7,
            "DynamicTierPricing_PanelDebate_group_bundle_pct_Evt058"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_059",
            "last_minute_cap_campushackathon",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "EntrepreneurCell_DynamicTierPricing",
            108,
            5,
            1.45,
            91.2,
            "DynamicTierPricing_CampusHackathon_last_minute_cap_Evt059"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_060",
            "comp_pass_quota_workshoplab",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "RoboticsSociety_DynamicTierPricing",
            137,
            1,
            1.6,
            95.0,
            "DynamicTierPricing_WorkshopLab_comp_pass_quota_Evt060"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_061",
            "early_bird_cutoff_careerexpo",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "DataScienceClub_DynamicTierPricing",
            196,
            2,
            1.75,
            91.2,
            "DynamicTierPricing_CareerExpo_early_bird_cutoff_Evt061"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_062",
            "student_edu_slab_alumnisummit",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "AthleticsCouncil_DynamicTierPricing",
            260,
            3,
            1.9,
            87.2,
            "DynamicTierPricing_AlumniSummit_student_edu_slab_Evt062"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_063",
            "group_bundle_pct_founderpitch",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "FinTechForum_DynamicTierPricing",
            240,
            4,
            2.05,
            82.2,
            "DynamicTierPricing_FounderPitch_group_bundle_pct_Evt063"
        ));
        return entries;
    }

    private static List<DynamicTierPricingPolicyRule> loadStageDeltaPolicies() {
        List<DynamicTierPricingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_064",
            "last_minute_cap_careerexpo",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "CyberDefenseLab_DynamicTierPricing",
            44,
            5,
            1.0,
            92.4,
            "DynamicTierPricing_CareerExpo_last_minute_cap_Evt064"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_065",
            "comp_pass_quota_alumnisummit",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "DebateUnion_DynamicTierPricing",
            73,
            1,
            1.15,
            89.0,
            "DynamicTierPricing_AlumniSummit_comp_pass_quota_Evt065"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_066",
            "early_bird_cutoff_founderpitch",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "DesignCollective_DynamicTierPricing",
            132,
            2,
            1.3,
            92.4,
            "DynamicTierPricing_FounderPitch_early_bird_cutoff_Evt066"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_067",
            "student_edu_slab_volunteerdrive",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "CloudNativeChapter_DynamicTierPricing",
            196,
            3,
            1.45,
            88.4,
            "DynamicTierPricing_VolunteerDrive_student_edu_slab_Evt067"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_068",
            "group_bundle_pct_cluborientation",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "EngineeringGuild_DynamicTierPricing",
            260,
            4,
            1.6,
            83.4,
            "DynamicTierPricing_ClubOrientation_group_bundle_pct_Evt068"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_069",
            "last_minute_cap_certificationexam",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "CyberDefenseLab_DynamicTierPricing",
            49,
            5,
            1.75,
            95.9,
            "DynamicTierPricing_CertificationExam_last_minute_cap_Evt069"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_070",
            "comp_pass_quota_techsymposium",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "DebateUnion_DynamicTierPricing",
            68,
            1,
            1.9,
            92.4,
            "DynamicTierPricing_TechSymposium_comp_pass_quota_Evt070"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_071",
            "early_bird_cutoff_culturalfest",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "DesignCollective_DynamicTierPricing",
            97,
            2,
            2.05,
            89.0,
            "DynamicTierPricing_CulturalFest_early_bird_cutoff_Evt071"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_072",
            "student_edu_slab_sportsleague",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "CloudNativeChapter_DynamicTierPricing",
            156,
            3,
            1.0,
            92.4,
            "DynamicTierPricing_SportsLeague_student_edu_slab_Evt072"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_073",
            "group_bundle_pct_researchcolloquium",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "EngineeringGuild_DynamicTierPricing",
            220,
            4,
            1.15,
            88.4,
            "DynamicTierPricing_ResearchColloquium_group_bundle_pct_Evt073"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_074",
            "last_minute_cap_opensourceday",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "CyberDefenseLab_DynamicTierPricing",
            284,
            5,
            1.3,
            83.4,
            "DynamicTierPricing_OpenSourceDay_last_minute_cap_Evt074"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_075",
            "comp_pass_quota_keynoteplenary",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "DebateUnion_DynamicTierPricing",
            73,
            1,
            1.45,
            95.9,
            "DynamicTierPricing_KeynotePlenary_comp_pass_quota_Evt075"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_076",
            "early_bird_cutoff_paneldebate",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "DesignCollective_DynamicTierPricing",
            92,
            2,
            1.6,
            92.4,
            "DynamicTierPricing_PanelDebate_early_bird_cutoff_Evt076"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_077",
            "student_edu_slab_campushackathon",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "CloudNativeChapter_DynamicTierPricing",
            121,
            3,
            1.75,
            89.0,
            "DynamicTierPricing_CampusHackathon_student_edu_slab_Evt077"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_078",
            "group_bundle_pct_workshoplab",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "EngineeringGuild_DynamicTierPricing",
            180,
            4,
            1.9,
            92.4,
            "DynamicTierPricing_WorkshopLab_group_bundle_pct_Evt078"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_079",
            "last_minute_cap_careerexpo",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "CyberDefenseLab_DynamicTierPricing",
            244,
            5,
            2.05,
            88.4,
            "DynamicTierPricing_CareerExpo_last_minute_cap_Evt079"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_080",
            "comp_pass_quota_alumnisummit",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "DebateUnion_DynamicTierPricing",
            308,
            1,
            1.0,
            83.4,
            "DynamicTierPricing_AlumniSummit_comp_pass_quota_Evt080"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_081",
            "early_bird_cutoff_founderpitch",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "DesignCollective_DynamicTierPricing",
            97,
            2,
            1.15,
            95.9,
            "DynamicTierPricing_FounderPitch_early_bird_cutoff_Evt081"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_082",
            "student_edu_slab_volunteerdrive",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "CloudNativeChapter_DynamicTierPricing",
            116,
            3,
            1.3,
            92.4,
            "DynamicTierPricing_VolunteerDrive_student_edu_slab_Evt082"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_083",
            "group_bundle_pct_cluborientation",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "EngineeringGuild_DynamicTierPricing",
            145,
            4,
            1.45,
            89.0,
            "DynamicTierPricing_ClubOrientation_group_bundle_pct_Evt083"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_084",
            "last_minute_cap_certificationexam",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "CyberDefenseLab_DynamicTierPricing",
            120,
            5,
            1.6,
            92.4,
            "DynamicTierPricing_CertificationExam_last_minute_cap_Evt084"
        ));
        return entries;
    }

    private static List<DynamicTierPricingPolicyRule> loadStageEpsilonPolicies() {
        List<DynamicTierPricingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_085",
            "comp_pass_quota_volunteerdrive",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "DataScienceClub_DynamicTierPricing",
            244,
            1,
            1.75,
            84.6,
            "DynamicTierPricing_VolunteerDrive_comp_pass_quota_Evt085"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_086",
            "early_bird_cutoff_cluborientation",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "AthleticsCouncil_DynamicTierPricing",
            33,
            2,
            1.9,
            97.0,
            "DynamicTierPricing_ClubOrientation_early_bird_cutoff_Evt086"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_087",
            "student_edu_slab_certificationexam",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "FinTechForum_DynamicTierPricing",
            52,
            3,
            2.05,
            93.6,
            "DynamicTierPricing_CertificationExam_student_edu_slab_Evt087"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_088",
            "group_bundle_pct_techsymposium",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "EntrepreneurCell_DynamicTierPricing",
            81,
            4,
            1.0,
            90.2,
            "DynamicTierPricing_TechSymposium_group_bundle_pct_Evt088"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_089",
            "last_minute_cap_culturalfest",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "RoboticsSociety_DynamicTierPricing",
            140,
            5,
            1.15,
            86.4,
            "DynamicTierPricing_CulturalFest_last_minute_cap_Evt089"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_090",
            "comp_pass_quota_sportsleague",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "DataScienceClub_DynamicTierPricing",
            204,
            1,
            1.3,
            89.6,
            "DynamicTierPricing_SportsLeague_comp_pass_quota_Evt090"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_091",
            "early_bird_cutoff_researchcolloquium",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "AthleticsCouncil_DynamicTierPricing",
            268,
            2,
            1.45,
            84.6,
            "DynamicTierPricing_ResearchColloquium_early_bird_cutoff_Evt091"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_092",
            "student_edu_slab_opensourceday",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "FinTechForum_DynamicTierPricing",
            57,
            3,
            1.6,
            97.0,
            "DynamicTierPricing_OpenSourceDay_student_edu_slab_Evt092"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_093",
            "group_bundle_pct_keynoteplenary",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "EntrepreneurCell_DynamicTierPricing",
            76,
            4,
            1.75,
            93.6,
            "DynamicTierPricing_KeynotePlenary_group_bundle_pct_Evt093"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_094",
            "last_minute_cap_paneldebate",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "RoboticsSociety_DynamicTierPricing",
            105,
            5,
            1.9,
            90.2,
            "DynamicTierPricing_PanelDebate_last_minute_cap_Evt094"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_095",
            "comp_pass_quota_campushackathon",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "DataScienceClub_DynamicTierPricing",
            164,
            1,
            2.05,
            86.4,
            "DynamicTierPricing_CampusHackathon_comp_pass_quota_Evt095"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_096",
            "early_bird_cutoff_workshoplab",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "AthleticsCouncil_DynamicTierPricing",
            228,
            2,
            1.0,
            89.6,
            "DynamicTierPricing_WorkshopLab_early_bird_cutoff_Evt096"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_097",
            "student_edu_slab_careerexpo",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "FinTechForum_DynamicTierPricing",
            292,
            3,
            1.15,
            84.6,
            "DynamicTierPricing_CareerExpo_student_edu_slab_Evt097"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_098",
            "group_bundle_pct_alumnisummit",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "EntrepreneurCell_DynamicTierPricing",
            81,
            4,
            1.3,
            97.0,
            "DynamicTierPricing_AlumniSummit_group_bundle_pct_Evt098"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_099",
            "last_minute_cap_founderpitch",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "RoboticsSociety_DynamicTierPricing",
            100,
            5,
            1.45,
            93.6,
            "DynamicTierPricing_FounderPitch_last_minute_cap_Evt099"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_100",
            "comp_pass_quota_volunteerdrive",
            "WS_FANOUT_SHARD_DYNAMICTIERPRICING",
            "DataScienceClub_DynamicTierPricing",
            129,
            1,
            1.6,
            90.2,
            "DynamicTierPricing_VolunteerDrive_comp_pass_quota_Evt100"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_early_bird_cutoff_101",
            "early_bird_cutoff_cluborientation",
            "BATCH_ASYNC_JOB_DYNAMICTIERPRICING",
            "AthleticsCouncil_DynamicTierPricing",
            188,
            2,
            1.75,
            86.4,
            "DynamicTierPricing_ClubOrientation_early_bird_cutoff_Evt101"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_student_edu_slab_102",
            "student_edu_slab_certificationexam",
            "SANDBOX_WEBHOOK_DYNAMICTIERPRICING",
            "FinTechForum_DynamicTierPricing",
            252,
            3,
            1.9,
            89.6,
            "DynamicTierPricing_CertificationExam_student_edu_slab_Evt102"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_group_bundle_pct_103",
            "group_bundle_pct_techsymposium",
            "PDF_RENDER_POOL_DYNAMICTIERPRICING",
            "EntrepreneurCell_DynamicTierPricing",
            316,
            4,
            2.05,
            84.6,
            "DynamicTierPricing_TechSymposium_group_bundle_pct_Evt103"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_last_minute_cap_104",
            "last_minute_cap_culturalfest",
            "TX_PESSIMISTIC_DYNAMICTIERPRICING",
            "RoboticsSociety_DynamicTierPricing",
            105,
            5,
            1.0,
            97.0,
            "DynamicTierPricing_CulturalFest_last_minute_cap_Evt104"
        ));
        entries.add(new DynamicTierPricingPolicyRule(
            "es_dynamic_tier_pricing_comp_pass_quota_105",
            "comp_pass_quota_sportsleague",
            "INDEX_COVERED_DYNAMICTIERPRICING",
            "DataScienceClub_DynamicTierPricing",
            40,
            1,
            1.15,
            93.6,
            "DynamicTierPricing_SportsLeague_comp_pass_quota_Evt105"
        ));
        return entries;
    }

    public double computeDynamicTierPricingEarlyBirdCutoffSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for DynamicTierPricing.early_bird_cutoff");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeDynamicTierPricingStudentEduSlabSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for DynamicTierPricing.student_edu_slab");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeDynamicTierPricingGroupBundlePctSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for DynamicTierPricing.group_bundle_pct");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeDynamicTierPricingLastMinuteCapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for DynamicTierPricing.last_minute_cap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeDynamicTierPricingCompPassQuotaSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for DynamicTierPricing.comp_pass_quota");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
