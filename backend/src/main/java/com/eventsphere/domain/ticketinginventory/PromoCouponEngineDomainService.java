package com.eventsphere.domain.ticketinginventory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class PromoCouponEngineDomainService {

    public record PromoCouponEnginePolicyRule(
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

    public record PromoCouponEngineAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<PromoCouponEnginePolicyRule> violations
    ) {}

    private final Map<String, PromoCouponEnginePolicyRule> policyCatalog = new LinkedHashMap<>();

    public PromoCouponEngineDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<PromoCouponEnginePolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public PromoCouponEngineAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<PromoCouponEnginePolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new PromoCouponEngineAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<PromoCouponEnginePolicyRule> loadStageAlphaPolicies() {
        List<PromoCouponEnginePolicyRule> entries = new ArrayList<>(22);
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_001",
            "sponsor_code_cap_techsymposium",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "RoboticsSociety_PromoCouponEngine",
            44,
            2,
            1.15,
            96.0,
            "PromoCouponEngine_TechSymposium_sponsor_code_cap_Evt001"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_002",
            "first_event_perk_culturalfest",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "DataScienceClub_PromoCouponEngine",
            73,
            3,
            1.3,
            92.6,
            "PromoCouponEngine_CulturalFest_first_event_perk_Evt002"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_003",
            "org_member_rebate_sportsleague",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "AthleticsCouncil_PromoCouponEngine",
            132,
            4,
            1.45,
            88.8,
            "PromoCouponEngine_SportsLeague_org_member_rebate_Evt003"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_004",
            "blackout_vip_tier_researchcolloquium",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "FinTechForum_PromoCouponEngine",
            196,
            5,
            1.6,
            84.8,
            "PromoCouponEngine_ResearchColloquium_blackout_vip_tier_Evt004"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_005",
            "stack_rule_guard_opensourceday",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "EntrepreneurCell_PromoCouponEngine",
            260,
            1,
            1.75,
            79.8,
            "PromoCouponEngine_OpenSourceDay_stack_rule_guard_Evt005"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_006",
            "sponsor_code_cap_keynoteplenary",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "RoboticsSociety_PromoCouponEngine",
            49,
            2,
            1.9,
            97.0,
            "PromoCouponEngine_KeynotePlenary_sponsor_code_cap_Evt006"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_007",
            "first_event_perk_paneldebate",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "DataScienceClub_PromoCouponEngine",
            68,
            3,
            2.05,
            96.0,
            "PromoCouponEngine_PanelDebate_first_event_perk_Evt007"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_008",
            "org_member_rebate_campushackathon",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "AthleticsCouncil_PromoCouponEngine",
            97,
            4,
            1.0,
            92.6,
            "PromoCouponEngine_CampusHackathon_org_member_rebate_Evt008"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_009",
            "blackout_vip_tier_workshoplab",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "FinTechForum_PromoCouponEngine",
            156,
            5,
            1.15,
            88.8,
            "PromoCouponEngine_WorkshopLab_blackout_vip_tier_Evt009"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_010",
            "stack_rule_guard_careerexpo",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "EntrepreneurCell_PromoCouponEngine",
            220,
            1,
            1.3,
            84.8,
            "PromoCouponEngine_CareerExpo_stack_rule_guard_Evt010"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_011",
            "sponsor_code_cap_alumnisummit",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "RoboticsSociety_PromoCouponEngine",
            284,
            2,
            1.45,
            79.8,
            "PromoCouponEngine_AlumniSummit_sponsor_code_cap_Evt011"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_012",
            "first_event_perk_founderpitch",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "DataScienceClub_PromoCouponEngine",
            73,
            3,
            1.6,
            97.0,
            "PromoCouponEngine_FounderPitch_first_event_perk_Evt012"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_013",
            "org_member_rebate_volunteerdrive",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "AthleticsCouncil_PromoCouponEngine",
            92,
            4,
            1.75,
            96.0,
            "PromoCouponEngine_VolunteerDrive_org_member_rebate_Evt013"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_014",
            "blackout_vip_tier_cluborientation",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "FinTechForum_PromoCouponEngine",
            121,
            5,
            1.9,
            92.6,
            "PromoCouponEngine_ClubOrientation_blackout_vip_tier_Evt014"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_015",
            "stack_rule_guard_certificationexam",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "EntrepreneurCell_PromoCouponEngine",
            180,
            1,
            2.05,
            88.8,
            "PromoCouponEngine_CertificationExam_stack_rule_guard_Evt015"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_016",
            "sponsor_code_cap_techsymposium",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "RoboticsSociety_PromoCouponEngine",
            244,
            2,
            1.0,
            84.8,
            "PromoCouponEngine_TechSymposium_sponsor_code_cap_Evt016"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_017",
            "first_event_perk_culturalfest",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "DataScienceClub_PromoCouponEngine",
            308,
            3,
            1.15,
            79.8,
            "PromoCouponEngine_CulturalFest_first_event_perk_Evt017"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_018",
            "org_member_rebate_sportsleague",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "AthleticsCouncil_PromoCouponEngine",
            97,
            4,
            1.3,
            97.0,
            "PromoCouponEngine_SportsLeague_org_member_rebate_Evt018"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_019",
            "blackout_vip_tier_researchcolloquium",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "FinTechForum_PromoCouponEngine",
            116,
            5,
            1.45,
            96.0,
            "PromoCouponEngine_ResearchColloquium_blackout_vip_tier_Evt019"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_020",
            "stack_rule_guard_opensourceday",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "EntrepreneurCell_PromoCouponEngine",
            145,
            1,
            1.6,
            92.6,
            "PromoCouponEngine_OpenSourceDay_stack_rule_guard_Evt020"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_021",
            "sponsor_code_cap_keynoteplenary",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "RoboticsSociety_PromoCouponEngine",
            120,
            2,
            1.75,
            88.8,
            "PromoCouponEngine_KeynotePlenary_sponsor_code_cap_Evt021"
        ));
        return entries;
    }

    private static List<PromoCouponEnginePolicyRule> loadStageBetaPolicies() {
        List<PromoCouponEnginePolicyRule> entries = new ArrayList<>(22);
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_022",
            "first_event_perk_researchcolloquium",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "DesignCollective_PromoCouponEngine",
            244,
            3,
            1.9,
            81.0,
            "PromoCouponEngine_ResearchColloquium_first_event_perk_Evt022"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_023",
            "org_member_rebate_opensourceday",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "CloudNativeChapter_PromoCouponEngine",
            33,
            4,
            2.05,
            93.5,
            "PromoCouponEngine_OpenSourceDay_org_member_rebate_Evt023"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_024",
            "blackout_vip_tier_keynoteplenary",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "EngineeringGuild_PromoCouponEngine",
            52,
            5,
            1.0,
            97.0,
            "PromoCouponEngine_KeynotePlenary_blackout_vip_tier_Evt024"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_025",
            "stack_rule_guard_paneldebate",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "CyberDefenseLab_PromoCouponEngine",
            81,
            1,
            1.15,
            93.8,
            "PromoCouponEngine_PanelDebate_stack_rule_guard_Evt025"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_026",
            "sponsor_code_cap_campushackathon",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "DebateUnion_PromoCouponEngine",
            140,
            2,
            1.3,
            90.0,
            "PromoCouponEngine_CampusHackathon_sponsor_code_cap_Evt026"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_027",
            "first_event_perk_workshoplab",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "DesignCollective_PromoCouponEngine",
            204,
            3,
            1.45,
            86.0,
            "PromoCouponEngine_WorkshopLab_first_event_perk_Evt027"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_028",
            "org_member_rebate_careerexpo",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "CloudNativeChapter_PromoCouponEngine",
            268,
            4,
            1.6,
            81.0,
            "PromoCouponEngine_CareerExpo_org_member_rebate_Evt028"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_029",
            "blackout_vip_tier_alumnisummit",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "EngineeringGuild_PromoCouponEngine",
            57,
            5,
            1.75,
            93.5,
            "PromoCouponEngine_AlumniSummit_blackout_vip_tier_Evt029"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_030",
            "stack_rule_guard_founderpitch",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "CyberDefenseLab_PromoCouponEngine",
            76,
            1,
            1.9,
            97.0,
            "PromoCouponEngine_FounderPitch_stack_rule_guard_Evt030"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_031",
            "sponsor_code_cap_volunteerdrive",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "DebateUnion_PromoCouponEngine",
            105,
            2,
            2.05,
            93.8,
            "PromoCouponEngine_VolunteerDrive_sponsor_code_cap_Evt031"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_032",
            "first_event_perk_cluborientation",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "DesignCollective_PromoCouponEngine",
            164,
            3,
            1.0,
            90.0,
            "PromoCouponEngine_ClubOrientation_first_event_perk_Evt032"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_033",
            "org_member_rebate_certificationexam",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "CloudNativeChapter_PromoCouponEngine",
            228,
            4,
            1.15,
            86.0,
            "PromoCouponEngine_CertificationExam_org_member_rebate_Evt033"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_034",
            "blackout_vip_tier_techsymposium",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "EngineeringGuild_PromoCouponEngine",
            292,
            5,
            1.3,
            81.0,
            "PromoCouponEngine_TechSymposium_blackout_vip_tier_Evt034"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_035",
            "stack_rule_guard_culturalfest",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "CyberDefenseLab_PromoCouponEngine",
            81,
            1,
            1.45,
            93.5,
            "PromoCouponEngine_CulturalFest_stack_rule_guard_Evt035"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_036",
            "sponsor_code_cap_sportsleague",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "DebateUnion_PromoCouponEngine",
            100,
            2,
            1.6,
            97.0,
            "PromoCouponEngine_SportsLeague_sponsor_code_cap_Evt036"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_037",
            "first_event_perk_researchcolloquium",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "DesignCollective_PromoCouponEngine",
            129,
            3,
            1.75,
            93.8,
            "PromoCouponEngine_ResearchColloquium_first_event_perk_Evt037"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_038",
            "org_member_rebate_opensourceday",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "CloudNativeChapter_PromoCouponEngine",
            188,
            4,
            1.9,
            90.0,
            "PromoCouponEngine_OpenSourceDay_org_member_rebate_Evt038"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_039",
            "blackout_vip_tier_keynoteplenary",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "EngineeringGuild_PromoCouponEngine",
            252,
            5,
            2.05,
            86.0,
            "PromoCouponEngine_KeynotePlenary_blackout_vip_tier_Evt039"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_040",
            "stack_rule_guard_paneldebate",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "CyberDefenseLab_PromoCouponEngine",
            316,
            1,
            1.0,
            81.0,
            "PromoCouponEngine_PanelDebate_stack_rule_guard_Evt040"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_041",
            "sponsor_code_cap_campushackathon",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "DebateUnion_PromoCouponEngine",
            105,
            2,
            1.15,
            93.5,
            "PromoCouponEngine_CampusHackathon_sponsor_code_cap_Evt041"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_042",
            "first_event_perk_workshoplab",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "DesignCollective_PromoCouponEngine",
            40,
            3,
            1.3,
            97.0,
            "PromoCouponEngine_WorkshopLab_first_event_perk_Evt042"
        ));
        return entries;
    }

    private static List<PromoCouponEnginePolicyRule> loadStageGammaPolicies() {
        List<PromoCouponEnginePolicyRule> entries = new ArrayList<>(22);
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_043",
            "org_member_rebate_paneldebate",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "FinTechForum_PromoCouponEngine",
            124,
            4,
            1.45,
            91.2,
            "PromoCouponEngine_PanelDebate_org_member_rebate_Evt043"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_044",
            "blackout_vip_tier_campushackathon",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "EntrepreneurCell_PromoCouponEngine",
            188,
            5,
            1.6,
            87.2,
            "PromoCouponEngine_CampusHackathon_blackout_vip_tier_Evt044"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_045",
            "stack_rule_guard_workshoplab",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "RoboticsSociety_PromoCouponEngine",
            252,
            1,
            1.75,
            82.2,
            "PromoCouponEngine_WorkshopLab_stack_rule_guard_Evt045"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_046",
            "sponsor_code_cap_careerexpo",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "DataScienceClub_PromoCouponEngine",
            41,
            2,
            1.9,
            94.7,
            "PromoCouponEngine_CareerExpo_sponsor_code_cap_Evt046"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_047",
            "first_event_perk_alumnisummit",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "AthleticsCouncil_PromoCouponEngine",
            60,
            3,
            2.05,
            91.2,
            "PromoCouponEngine_AlumniSummit_first_event_perk_Evt047"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_048",
            "org_member_rebate_founderpitch",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "FinTechForum_PromoCouponEngine",
            89,
            4,
            1.0,
            95.0,
            "PromoCouponEngine_FounderPitch_org_member_rebate_Evt048"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_049",
            "blackout_vip_tier_volunteerdrive",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "EntrepreneurCell_PromoCouponEngine",
            148,
            5,
            1.15,
            91.2,
            "PromoCouponEngine_VolunteerDrive_blackout_vip_tier_Evt049"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_050",
            "stack_rule_guard_cluborientation",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "RoboticsSociety_PromoCouponEngine",
            212,
            1,
            1.3,
            87.2,
            "PromoCouponEngine_ClubOrientation_stack_rule_guard_Evt050"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_051",
            "sponsor_code_cap_certificationexam",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "DataScienceClub_PromoCouponEngine",
            276,
            2,
            1.45,
            82.2,
            "PromoCouponEngine_CertificationExam_sponsor_code_cap_Evt051"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_052",
            "first_event_perk_techsymposium",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "AthleticsCouncil_PromoCouponEngine",
            65,
            3,
            1.6,
            94.7,
            "PromoCouponEngine_TechSymposium_first_event_perk_Evt052"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_053",
            "org_member_rebate_culturalfest",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "FinTechForum_PromoCouponEngine",
            84,
            4,
            1.75,
            91.2,
            "PromoCouponEngine_CulturalFest_org_member_rebate_Evt053"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_054",
            "blackout_vip_tier_sportsleague",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "EntrepreneurCell_PromoCouponEngine",
            113,
            5,
            1.9,
            95.0,
            "PromoCouponEngine_SportsLeague_blackout_vip_tier_Evt054"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_055",
            "stack_rule_guard_researchcolloquium",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "RoboticsSociety_PromoCouponEngine",
            172,
            1,
            2.05,
            91.2,
            "PromoCouponEngine_ResearchColloquium_stack_rule_guard_Evt055"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_056",
            "sponsor_code_cap_opensourceday",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "DataScienceClub_PromoCouponEngine",
            236,
            2,
            1.0,
            87.2,
            "PromoCouponEngine_OpenSourceDay_sponsor_code_cap_Evt056"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_057",
            "first_event_perk_keynoteplenary",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "AthleticsCouncil_PromoCouponEngine",
            300,
            3,
            1.15,
            82.2,
            "PromoCouponEngine_KeynotePlenary_first_event_perk_Evt057"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_058",
            "org_member_rebate_paneldebate",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "FinTechForum_PromoCouponEngine",
            89,
            4,
            1.3,
            94.7,
            "PromoCouponEngine_PanelDebate_org_member_rebate_Evt058"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_059",
            "blackout_vip_tier_campushackathon",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "EntrepreneurCell_PromoCouponEngine",
            108,
            5,
            1.45,
            91.2,
            "PromoCouponEngine_CampusHackathon_blackout_vip_tier_Evt059"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_060",
            "stack_rule_guard_workshoplab",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "RoboticsSociety_PromoCouponEngine",
            137,
            1,
            1.6,
            95.0,
            "PromoCouponEngine_WorkshopLab_stack_rule_guard_Evt060"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_061",
            "sponsor_code_cap_careerexpo",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "DataScienceClub_PromoCouponEngine",
            196,
            2,
            1.75,
            91.2,
            "PromoCouponEngine_CareerExpo_sponsor_code_cap_Evt061"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_062",
            "first_event_perk_alumnisummit",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "AthleticsCouncil_PromoCouponEngine",
            260,
            3,
            1.9,
            87.2,
            "PromoCouponEngine_AlumniSummit_first_event_perk_Evt062"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_063",
            "org_member_rebate_founderpitch",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "FinTechForum_PromoCouponEngine",
            240,
            4,
            2.05,
            82.2,
            "PromoCouponEngine_FounderPitch_org_member_rebate_Evt063"
        ));
        return entries;
    }

    private static List<PromoCouponEnginePolicyRule> loadStageDeltaPolicies() {
        List<PromoCouponEnginePolicyRule> entries = new ArrayList<>(22);
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_064",
            "blackout_vip_tier_careerexpo",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "CyberDefenseLab_PromoCouponEngine",
            44,
            5,
            1.0,
            92.4,
            "PromoCouponEngine_CareerExpo_blackout_vip_tier_Evt064"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_065",
            "stack_rule_guard_alumnisummit",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "DebateUnion_PromoCouponEngine",
            73,
            1,
            1.15,
            89.0,
            "PromoCouponEngine_AlumniSummit_stack_rule_guard_Evt065"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_066",
            "sponsor_code_cap_founderpitch",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "DesignCollective_PromoCouponEngine",
            132,
            2,
            1.3,
            92.4,
            "PromoCouponEngine_FounderPitch_sponsor_code_cap_Evt066"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_067",
            "first_event_perk_volunteerdrive",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "CloudNativeChapter_PromoCouponEngine",
            196,
            3,
            1.45,
            88.4,
            "PromoCouponEngine_VolunteerDrive_first_event_perk_Evt067"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_068",
            "org_member_rebate_cluborientation",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "EngineeringGuild_PromoCouponEngine",
            260,
            4,
            1.6,
            83.4,
            "PromoCouponEngine_ClubOrientation_org_member_rebate_Evt068"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_069",
            "blackout_vip_tier_certificationexam",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "CyberDefenseLab_PromoCouponEngine",
            49,
            5,
            1.75,
            95.9,
            "PromoCouponEngine_CertificationExam_blackout_vip_tier_Evt069"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_070",
            "stack_rule_guard_techsymposium",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "DebateUnion_PromoCouponEngine",
            68,
            1,
            1.9,
            92.4,
            "PromoCouponEngine_TechSymposium_stack_rule_guard_Evt070"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_071",
            "sponsor_code_cap_culturalfest",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "DesignCollective_PromoCouponEngine",
            97,
            2,
            2.05,
            89.0,
            "PromoCouponEngine_CulturalFest_sponsor_code_cap_Evt071"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_072",
            "first_event_perk_sportsleague",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "CloudNativeChapter_PromoCouponEngine",
            156,
            3,
            1.0,
            92.4,
            "PromoCouponEngine_SportsLeague_first_event_perk_Evt072"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_073",
            "org_member_rebate_researchcolloquium",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "EngineeringGuild_PromoCouponEngine",
            220,
            4,
            1.15,
            88.4,
            "PromoCouponEngine_ResearchColloquium_org_member_rebate_Evt073"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_074",
            "blackout_vip_tier_opensourceday",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "CyberDefenseLab_PromoCouponEngine",
            284,
            5,
            1.3,
            83.4,
            "PromoCouponEngine_OpenSourceDay_blackout_vip_tier_Evt074"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_075",
            "stack_rule_guard_keynoteplenary",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "DebateUnion_PromoCouponEngine",
            73,
            1,
            1.45,
            95.9,
            "PromoCouponEngine_KeynotePlenary_stack_rule_guard_Evt075"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_076",
            "sponsor_code_cap_paneldebate",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "DesignCollective_PromoCouponEngine",
            92,
            2,
            1.6,
            92.4,
            "PromoCouponEngine_PanelDebate_sponsor_code_cap_Evt076"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_077",
            "first_event_perk_campushackathon",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "CloudNativeChapter_PromoCouponEngine",
            121,
            3,
            1.75,
            89.0,
            "PromoCouponEngine_CampusHackathon_first_event_perk_Evt077"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_078",
            "org_member_rebate_workshoplab",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "EngineeringGuild_PromoCouponEngine",
            180,
            4,
            1.9,
            92.4,
            "PromoCouponEngine_WorkshopLab_org_member_rebate_Evt078"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_079",
            "blackout_vip_tier_careerexpo",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "CyberDefenseLab_PromoCouponEngine",
            244,
            5,
            2.05,
            88.4,
            "PromoCouponEngine_CareerExpo_blackout_vip_tier_Evt079"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_080",
            "stack_rule_guard_alumnisummit",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "DebateUnion_PromoCouponEngine",
            308,
            1,
            1.0,
            83.4,
            "PromoCouponEngine_AlumniSummit_stack_rule_guard_Evt080"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_081",
            "sponsor_code_cap_founderpitch",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "DesignCollective_PromoCouponEngine",
            97,
            2,
            1.15,
            95.9,
            "PromoCouponEngine_FounderPitch_sponsor_code_cap_Evt081"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_082",
            "first_event_perk_volunteerdrive",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "CloudNativeChapter_PromoCouponEngine",
            116,
            3,
            1.3,
            92.4,
            "PromoCouponEngine_VolunteerDrive_first_event_perk_Evt082"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_083",
            "org_member_rebate_cluborientation",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "EngineeringGuild_PromoCouponEngine",
            145,
            4,
            1.45,
            89.0,
            "PromoCouponEngine_ClubOrientation_org_member_rebate_Evt083"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_084",
            "blackout_vip_tier_certificationexam",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "CyberDefenseLab_PromoCouponEngine",
            120,
            5,
            1.6,
            92.4,
            "PromoCouponEngine_CertificationExam_blackout_vip_tier_Evt084"
        ));
        return entries;
    }

    private static List<PromoCouponEnginePolicyRule> loadStageEpsilonPolicies() {
        List<PromoCouponEnginePolicyRule> entries = new ArrayList<>(22);
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_085",
            "stack_rule_guard_volunteerdrive",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "DataScienceClub_PromoCouponEngine",
            244,
            1,
            1.75,
            84.6,
            "PromoCouponEngine_VolunteerDrive_stack_rule_guard_Evt085"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_086",
            "sponsor_code_cap_cluborientation",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "AthleticsCouncil_PromoCouponEngine",
            33,
            2,
            1.9,
            97.0,
            "PromoCouponEngine_ClubOrientation_sponsor_code_cap_Evt086"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_087",
            "first_event_perk_certificationexam",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "FinTechForum_PromoCouponEngine",
            52,
            3,
            2.05,
            93.6,
            "PromoCouponEngine_CertificationExam_first_event_perk_Evt087"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_088",
            "org_member_rebate_techsymposium",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "EntrepreneurCell_PromoCouponEngine",
            81,
            4,
            1.0,
            90.2,
            "PromoCouponEngine_TechSymposium_org_member_rebate_Evt088"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_089",
            "blackout_vip_tier_culturalfest",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "RoboticsSociety_PromoCouponEngine",
            140,
            5,
            1.15,
            86.4,
            "PromoCouponEngine_CulturalFest_blackout_vip_tier_Evt089"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_090",
            "stack_rule_guard_sportsleague",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "DataScienceClub_PromoCouponEngine",
            204,
            1,
            1.3,
            89.6,
            "PromoCouponEngine_SportsLeague_stack_rule_guard_Evt090"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_091",
            "sponsor_code_cap_researchcolloquium",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "AthleticsCouncil_PromoCouponEngine",
            268,
            2,
            1.45,
            84.6,
            "PromoCouponEngine_ResearchColloquium_sponsor_code_cap_Evt091"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_092",
            "first_event_perk_opensourceday",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "FinTechForum_PromoCouponEngine",
            57,
            3,
            1.6,
            97.0,
            "PromoCouponEngine_OpenSourceDay_first_event_perk_Evt092"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_093",
            "org_member_rebate_keynoteplenary",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "EntrepreneurCell_PromoCouponEngine",
            76,
            4,
            1.75,
            93.6,
            "PromoCouponEngine_KeynotePlenary_org_member_rebate_Evt093"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_094",
            "blackout_vip_tier_paneldebate",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "RoboticsSociety_PromoCouponEngine",
            105,
            5,
            1.9,
            90.2,
            "PromoCouponEngine_PanelDebate_blackout_vip_tier_Evt094"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_095",
            "stack_rule_guard_campushackathon",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "DataScienceClub_PromoCouponEngine",
            164,
            1,
            2.05,
            86.4,
            "PromoCouponEngine_CampusHackathon_stack_rule_guard_Evt095"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_096",
            "sponsor_code_cap_workshoplab",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "AthleticsCouncil_PromoCouponEngine",
            228,
            2,
            1.0,
            89.6,
            "PromoCouponEngine_WorkshopLab_sponsor_code_cap_Evt096"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_097",
            "first_event_perk_careerexpo",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "FinTechForum_PromoCouponEngine",
            292,
            3,
            1.15,
            84.6,
            "PromoCouponEngine_CareerExpo_first_event_perk_Evt097"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_098",
            "org_member_rebate_alumnisummit",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "EntrepreneurCell_PromoCouponEngine",
            81,
            4,
            1.3,
            97.0,
            "PromoCouponEngine_AlumniSummit_org_member_rebate_Evt098"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_099",
            "blackout_vip_tier_founderpitch",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "RoboticsSociety_PromoCouponEngine",
            100,
            5,
            1.45,
            93.6,
            "PromoCouponEngine_FounderPitch_blackout_vip_tier_Evt099"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_100",
            "stack_rule_guard_volunteerdrive",
            "WS_FANOUT_SHARD_PROMOCOUPONENGINE",
            "DataScienceClub_PromoCouponEngine",
            129,
            1,
            1.6,
            90.2,
            "PromoCouponEngine_VolunteerDrive_stack_rule_guard_Evt100"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_sponsor_code_cap_101",
            "sponsor_code_cap_cluborientation",
            "BATCH_ASYNC_JOB_PROMOCOUPONENGINE",
            "AthleticsCouncil_PromoCouponEngine",
            188,
            2,
            1.75,
            86.4,
            "PromoCouponEngine_ClubOrientation_sponsor_code_cap_Evt101"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_first_event_perk_102",
            "first_event_perk_certificationexam",
            "SANDBOX_WEBHOOK_PROMOCOUPONENGINE",
            "FinTechForum_PromoCouponEngine",
            252,
            3,
            1.9,
            89.6,
            "PromoCouponEngine_CertificationExam_first_event_perk_Evt102"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_org_member_rebate_103",
            "org_member_rebate_techsymposium",
            "PDF_RENDER_POOL_PROMOCOUPONENGINE",
            "EntrepreneurCell_PromoCouponEngine",
            316,
            4,
            2.05,
            84.6,
            "PromoCouponEngine_TechSymposium_org_member_rebate_Evt103"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_blackout_vip_tier_104",
            "blackout_vip_tier_culturalfest",
            "TX_PESSIMISTIC_PROMOCOUPONENGINE",
            "RoboticsSociety_PromoCouponEngine",
            105,
            5,
            1.0,
            97.0,
            "PromoCouponEngine_CulturalFest_blackout_vip_tier_Evt104"
        ));
        entries.add(new PromoCouponEnginePolicyRule(
            "es_promo_coupon_engine_stack_rule_guard_105",
            "stack_rule_guard_sportsleague",
            "INDEX_COVERED_PROMOCOUPONENGINE",
            "DataScienceClub_PromoCouponEngine",
            40,
            1,
            1.15,
            93.6,
            "PromoCouponEngine_SportsLeague_stack_rule_guard_Evt105"
        ));
        return entries;
    }

    public double computePromoCouponEngineSponsorCodeCapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PromoCouponEngine.sponsor_code_cap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePromoCouponEngineFirstEventPerkSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PromoCouponEngine.first_event_perk");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePromoCouponEngineOrgMemberRebateSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PromoCouponEngine.org_member_rebate");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePromoCouponEngineBlackoutVipTierSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PromoCouponEngine.blackout_vip_tier");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePromoCouponEngineStackRuleGuardSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PromoCouponEngine.stack_rule_guard");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
