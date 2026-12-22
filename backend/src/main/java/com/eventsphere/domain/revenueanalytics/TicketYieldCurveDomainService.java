package com.eventsphere.domain.revenueanalytics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TicketYieldCurveDomainService {

    public record TicketYieldCurvePolicyRule(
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

    public record TicketYieldCurveAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<TicketYieldCurvePolicyRule> violations
    ) {}

    private final Map<String, TicketYieldCurvePolicyRule> policyCatalog = new LinkedHashMap<>();

    public TicketYieldCurveDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<TicketYieldCurvePolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public TicketYieldCurveAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<TicketYieldCurvePolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new TicketYieldCurveAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<TicketYieldCurvePolicyRule> loadStageAlphaPolicies() {
        List<TicketYieldCurvePolicyRule> entries = new ArrayList<>(22);
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_001",
            "sellout_velocity_techsymposium",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "RoboticsSociety_TicketYieldCurve",
            44,
            2,
            1.15,
            96.0,
            "TicketYieldCurve_TechSymposium_sellout_velocity_Evt001"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_002",
            "tier_cannibal_check_culturalfest",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "DataScienceClub_TicketYieldCurve",
            73,
            3,
            1.3,
            92.6,
            "TicketYieldCurve_CulturalFest_tier_cannibal_check_Evt002"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_003",
            "price_elasticity_sportsleague",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "AthleticsCouncil_TicketYieldCurve",
            132,
            4,
            1.45,
            88.8,
            "TicketYieldCurve_SportsLeague_price_elasticity_Evt003"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_004",
            "comp_dilution_pct_researchcolloquium",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "FinTechForum_TicketYieldCurve",
            196,
            5,
            1.6,
            84.8,
            "TicketYieldCurve_ResearchColloquium_comp_dilution_pct_Evt004"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_005",
            "rev_per_seat_opensourceday",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "EntrepreneurCell_TicketYieldCurve",
            260,
            1,
            1.75,
            79.8,
            "TicketYieldCurve_OpenSourceDay_rev_per_seat_Evt005"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_006",
            "sellout_velocity_keynoteplenary",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "RoboticsSociety_TicketYieldCurve",
            49,
            2,
            1.9,
            97.0,
            "TicketYieldCurve_KeynotePlenary_sellout_velocity_Evt006"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_007",
            "tier_cannibal_check_paneldebate",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "DataScienceClub_TicketYieldCurve",
            68,
            3,
            2.05,
            96.0,
            "TicketYieldCurve_PanelDebate_tier_cannibal_check_Evt007"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_008",
            "price_elasticity_campushackathon",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "AthleticsCouncil_TicketYieldCurve",
            97,
            4,
            1.0,
            92.6,
            "TicketYieldCurve_CampusHackathon_price_elasticity_Evt008"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_009",
            "comp_dilution_pct_workshoplab",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "FinTechForum_TicketYieldCurve",
            156,
            5,
            1.15,
            88.8,
            "TicketYieldCurve_WorkshopLab_comp_dilution_pct_Evt009"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_010",
            "rev_per_seat_careerexpo",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "EntrepreneurCell_TicketYieldCurve",
            220,
            1,
            1.3,
            84.8,
            "TicketYieldCurve_CareerExpo_rev_per_seat_Evt010"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_011",
            "sellout_velocity_alumnisummit",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "RoboticsSociety_TicketYieldCurve",
            284,
            2,
            1.45,
            79.8,
            "TicketYieldCurve_AlumniSummit_sellout_velocity_Evt011"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_012",
            "tier_cannibal_check_founderpitch",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "DataScienceClub_TicketYieldCurve",
            73,
            3,
            1.6,
            97.0,
            "TicketYieldCurve_FounderPitch_tier_cannibal_check_Evt012"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_013",
            "price_elasticity_volunteerdrive",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "AthleticsCouncil_TicketYieldCurve",
            92,
            4,
            1.75,
            96.0,
            "TicketYieldCurve_VolunteerDrive_price_elasticity_Evt013"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_014",
            "comp_dilution_pct_cluborientation",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "FinTechForum_TicketYieldCurve",
            121,
            5,
            1.9,
            92.6,
            "TicketYieldCurve_ClubOrientation_comp_dilution_pct_Evt014"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_015",
            "rev_per_seat_certificationexam",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "EntrepreneurCell_TicketYieldCurve",
            180,
            1,
            2.05,
            88.8,
            "TicketYieldCurve_CertificationExam_rev_per_seat_Evt015"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_016",
            "sellout_velocity_techsymposium",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "RoboticsSociety_TicketYieldCurve",
            244,
            2,
            1.0,
            84.8,
            "TicketYieldCurve_TechSymposium_sellout_velocity_Evt016"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_017",
            "tier_cannibal_check_culturalfest",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "DataScienceClub_TicketYieldCurve",
            308,
            3,
            1.15,
            79.8,
            "TicketYieldCurve_CulturalFest_tier_cannibal_check_Evt017"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_018",
            "price_elasticity_sportsleague",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "AthleticsCouncil_TicketYieldCurve",
            97,
            4,
            1.3,
            97.0,
            "TicketYieldCurve_SportsLeague_price_elasticity_Evt018"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_019",
            "comp_dilution_pct_researchcolloquium",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "FinTechForum_TicketYieldCurve",
            116,
            5,
            1.45,
            96.0,
            "TicketYieldCurve_ResearchColloquium_comp_dilution_pct_Evt019"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_020",
            "rev_per_seat_opensourceday",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "EntrepreneurCell_TicketYieldCurve",
            145,
            1,
            1.6,
            92.6,
            "TicketYieldCurve_OpenSourceDay_rev_per_seat_Evt020"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_021",
            "sellout_velocity_keynoteplenary",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "RoboticsSociety_TicketYieldCurve",
            120,
            2,
            1.75,
            88.8,
            "TicketYieldCurve_KeynotePlenary_sellout_velocity_Evt021"
        ));
        return entries;
    }

    private static List<TicketYieldCurvePolicyRule> loadStageBetaPolicies() {
        List<TicketYieldCurvePolicyRule> entries = new ArrayList<>(22);
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_022",
            "tier_cannibal_check_researchcolloquium",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "DesignCollective_TicketYieldCurve",
            244,
            3,
            1.9,
            81.0,
            "TicketYieldCurve_ResearchColloquium_tier_cannibal_check_Evt022"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_023",
            "price_elasticity_opensourceday",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "CloudNativeChapter_TicketYieldCurve",
            33,
            4,
            2.05,
            93.5,
            "TicketYieldCurve_OpenSourceDay_price_elasticity_Evt023"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_024",
            "comp_dilution_pct_keynoteplenary",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "EngineeringGuild_TicketYieldCurve",
            52,
            5,
            1.0,
            97.0,
            "TicketYieldCurve_KeynotePlenary_comp_dilution_pct_Evt024"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_025",
            "rev_per_seat_paneldebate",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "CyberDefenseLab_TicketYieldCurve",
            81,
            1,
            1.15,
            93.8,
            "TicketYieldCurve_PanelDebate_rev_per_seat_Evt025"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_026",
            "sellout_velocity_campushackathon",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "DebateUnion_TicketYieldCurve",
            140,
            2,
            1.3,
            90.0,
            "TicketYieldCurve_CampusHackathon_sellout_velocity_Evt026"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_027",
            "tier_cannibal_check_workshoplab",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "DesignCollective_TicketYieldCurve",
            204,
            3,
            1.45,
            86.0,
            "TicketYieldCurve_WorkshopLab_tier_cannibal_check_Evt027"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_028",
            "price_elasticity_careerexpo",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "CloudNativeChapter_TicketYieldCurve",
            268,
            4,
            1.6,
            81.0,
            "TicketYieldCurve_CareerExpo_price_elasticity_Evt028"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_029",
            "comp_dilution_pct_alumnisummit",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "EngineeringGuild_TicketYieldCurve",
            57,
            5,
            1.75,
            93.5,
            "TicketYieldCurve_AlumniSummit_comp_dilution_pct_Evt029"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_030",
            "rev_per_seat_founderpitch",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "CyberDefenseLab_TicketYieldCurve",
            76,
            1,
            1.9,
            97.0,
            "TicketYieldCurve_FounderPitch_rev_per_seat_Evt030"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_031",
            "sellout_velocity_volunteerdrive",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "DebateUnion_TicketYieldCurve",
            105,
            2,
            2.05,
            93.8,
            "TicketYieldCurve_VolunteerDrive_sellout_velocity_Evt031"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_032",
            "tier_cannibal_check_cluborientation",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "DesignCollective_TicketYieldCurve",
            164,
            3,
            1.0,
            90.0,
            "TicketYieldCurve_ClubOrientation_tier_cannibal_check_Evt032"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_033",
            "price_elasticity_certificationexam",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "CloudNativeChapter_TicketYieldCurve",
            228,
            4,
            1.15,
            86.0,
            "TicketYieldCurve_CertificationExam_price_elasticity_Evt033"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_034",
            "comp_dilution_pct_techsymposium",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "EngineeringGuild_TicketYieldCurve",
            292,
            5,
            1.3,
            81.0,
            "TicketYieldCurve_TechSymposium_comp_dilution_pct_Evt034"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_035",
            "rev_per_seat_culturalfest",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "CyberDefenseLab_TicketYieldCurve",
            81,
            1,
            1.45,
            93.5,
            "TicketYieldCurve_CulturalFest_rev_per_seat_Evt035"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_036",
            "sellout_velocity_sportsleague",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "DebateUnion_TicketYieldCurve",
            100,
            2,
            1.6,
            97.0,
            "TicketYieldCurve_SportsLeague_sellout_velocity_Evt036"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_037",
            "tier_cannibal_check_researchcolloquium",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "DesignCollective_TicketYieldCurve",
            129,
            3,
            1.75,
            93.8,
            "TicketYieldCurve_ResearchColloquium_tier_cannibal_check_Evt037"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_038",
            "price_elasticity_opensourceday",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "CloudNativeChapter_TicketYieldCurve",
            188,
            4,
            1.9,
            90.0,
            "TicketYieldCurve_OpenSourceDay_price_elasticity_Evt038"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_039",
            "comp_dilution_pct_keynoteplenary",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "EngineeringGuild_TicketYieldCurve",
            252,
            5,
            2.05,
            86.0,
            "TicketYieldCurve_KeynotePlenary_comp_dilution_pct_Evt039"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_040",
            "rev_per_seat_paneldebate",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "CyberDefenseLab_TicketYieldCurve",
            316,
            1,
            1.0,
            81.0,
            "TicketYieldCurve_PanelDebate_rev_per_seat_Evt040"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_041",
            "sellout_velocity_campushackathon",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "DebateUnion_TicketYieldCurve",
            105,
            2,
            1.15,
            93.5,
            "TicketYieldCurve_CampusHackathon_sellout_velocity_Evt041"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_042",
            "tier_cannibal_check_workshoplab",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "DesignCollective_TicketYieldCurve",
            40,
            3,
            1.3,
            97.0,
            "TicketYieldCurve_WorkshopLab_tier_cannibal_check_Evt042"
        ));
        return entries;
    }

    private static List<TicketYieldCurvePolicyRule> loadStageGammaPolicies() {
        List<TicketYieldCurvePolicyRule> entries = new ArrayList<>(22);
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_043",
            "price_elasticity_paneldebate",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "FinTechForum_TicketYieldCurve",
            124,
            4,
            1.45,
            91.2,
            "TicketYieldCurve_PanelDebate_price_elasticity_Evt043"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_044",
            "comp_dilution_pct_campushackathon",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "EntrepreneurCell_TicketYieldCurve",
            188,
            5,
            1.6,
            87.2,
            "TicketYieldCurve_CampusHackathon_comp_dilution_pct_Evt044"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_045",
            "rev_per_seat_workshoplab",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "RoboticsSociety_TicketYieldCurve",
            252,
            1,
            1.75,
            82.2,
            "TicketYieldCurve_WorkshopLab_rev_per_seat_Evt045"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_046",
            "sellout_velocity_careerexpo",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "DataScienceClub_TicketYieldCurve",
            41,
            2,
            1.9,
            94.7,
            "TicketYieldCurve_CareerExpo_sellout_velocity_Evt046"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_047",
            "tier_cannibal_check_alumnisummit",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "AthleticsCouncil_TicketYieldCurve",
            60,
            3,
            2.05,
            91.2,
            "TicketYieldCurve_AlumniSummit_tier_cannibal_check_Evt047"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_048",
            "price_elasticity_founderpitch",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "FinTechForum_TicketYieldCurve",
            89,
            4,
            1.0,
            95.0,
            "TicketYieldCurve_FounderPitch_price_elasticity_Evt048"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_049",
            "comp_dilution_pct_volunteerdrive",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "EntrepreneurCell_TicketYieldCurve",
            148,
            5,
            1.15,
            91.2,
            "TicketYieldCurve_VolunteerDrive_comp_dilution_pct_Evt049"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_050",
            "rev_per_seat_cluborientation",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "RoboticsSociety_TicketYieldCurve",
            212,
            1,
            1.3,
            87.2,
            "TicketYieldCurve_ClubOrientation_rev_per_seat_Evt050"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_051",
            "sellout_velocity_certificationexam",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "DataScienceClub_TicketYieldCurve",
            276,
            2,
            1.45,
            82.2,
            "TicketYieldCurve_CertificationExam_sellout_velocity_Evt051"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_052",
            "tier_cannibal_check_techsymposium",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "AthleticsCouncil_TicketYieldCurve",
            65,
            3,
            1.6,
            94.7,
            "TicketYieldCurve_TechSymposium_tier_cannibal_check_Evt052"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_053",
            "price_elasticity_culturalfest",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "FinTechForum_TicketYieldCurve",
            84,
            4,
            1.75,
            91.2,
            "TicketYieldCurve_CulturalFest_price_elasticity_Evt053"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_054",
            "comp_dilution_pct_sportsleague",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "EntrepreneurCell_TicketYieldCurve",
            113,
            5,
            1.9,
            95.0,
            "TicketYieldCurve_SportsLeague_comp_dilution_pct_Evt054"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_055",
            "rev_per_seat_researchcolloquium",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "RoboticsSociety_TicketYieldCurve",
            172,
            1,
            2.05,
            91.2,
            "TicketYieldCurve_ResearchColloquium_rev_per_seat_Evt055"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_056",
            "sellout_velocity_opensourceday",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "DataScienceClub_TicketYieldCurve",
            236,
            2,
            1.0,
            87.2,
            "TicketYieldCurve_OpenSourceDay_sellout_velocity_Evt056"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_057",
            "tier_cannibal_check_keynoteplenary",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "AthleticsCouncil_TicketYieldCurve",
            300,
            3,
            1.15,
            82.2,
            "TicketYieldCurve_KeynotePlenary_tier_cannibal_check_Evt057"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_058",
            "price_elasticity_paneldebate",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "FinTechForum_TicketYieldCurve",
            89,
            4,
            1.3,
            94.7,
            "TicketYieldCurve_PanelDebate_price_elasticity_Evt058"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_059",
            "comp_dilution_pct_campushackathon",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "EntrepreneurCell_TicketYieldCurve",
            108,
            5,
            1.45,
            91.2,
            "TicketYieldCurve_CampusHackathon_comp_dilution_pct_Evt059"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_060",
            "rev_per_seat_workshoplab",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "RoboticsSociety_TicketYieldCurve",
            137,
            1,
            1.6,
            95.0,
            "TicketYieldCurve_WorkshopLab_rev_per_seat_Evt060"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_061",
            "sellout_velocity_careerexpo",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "DataScienceClub_TicketYieldCurve",
            196,
            2,
            1.75,
            91.2,
            "TicketYieldCurve_CareerExpo_sellout_velocity_Evt061"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_062",
            "tier_cannibal_check_alumnisummit",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "AthleticsCouncil_TicketYieldCurve",
            260,
            3,
            1.9,
            87.2,
            "TicketYieldCurve_AlumniSummit_tier_cannibal_check_Evt062"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_063",
            "price_elasticity_founderpitch",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "FinTechForum_TicketYieldCurve",
            240,
            4,
            2.05,
            82.2,
            "TicketYieldCurve_FounderPitch_price_elasticity_Evt063"
        ));
        return entries;
    }

    private static List<TicketYieldCurvePolicyRule> loadStageDeltaPolicies() {
        List<TicketYieldCurvePolicyRule> entries = new ArrayList<>(22);
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_064",
            "comp_dilution_pct_careerexpo",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "CyberDefenseLab_TicketYieldCurve",
            44,
            5,
            1.0,
            92.4,
            "TicketYieldCurve_CareerExpo_comp_dilution_pct_Evt064"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_065",
            "rev_per_seat_alumnisummit",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "DebateUnion_TicketYieldCurve",
            73,
            1,
            1.15,
            89.0,
            "TicketYieldCurve_AlumniSummit_rev_per_seat_Evt065"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_066",
            "sellout_velocity_founderpitch",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "DesignCollective_TicketYieldCurve",
            132,
            2,
            1.3,
            92.4,
            "TicketYieldCurve_FounderPitch_sellout_velocity_Evt066"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_067",
            "tier_cannibal_check_volunteerdrive",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "CloudNativeChapter_TicketYieldCurve",
            196,
            3,
            1.45,
            88.4,
            "TicketYieldCurve_VolunteerDrive_tier_cannibal_check_Evt067"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_068",
            "price_elasticity_cluborientation",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "EngineeringGuild_TicketYieldCurve",
            260,
            4,
            1.6,
            83.4,
            "TicketYieldCurve_ClubOrientation_price_elasticity_Evt068"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_069",
            "comp_dilution_pct_certificationexam",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "CyberDefenseLab_TicketYieldCurve",
            49,
            5,
            1.75,
            95.9,
            "TicketYieldCurve_CertificationExam_comp_dilution_pct_Evt069"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_070",
            "rev_per_seat_techsymposium",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "DebateUnion_TicketYieldCurve",
            68,
            1,
            1.9,
            92.4,
            "TicketYieldCurve_TechSymposium_rev_per_seat_Evt070"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_071",
            "sellout_velocity_culturalfest",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "DesignCollective_TicketYieldCurve",
            97,
            2,
            2.05,
            89.0,
            "TicketYieldCurve_CulturalFest_sellout_velocity_Evt071"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_072",
            "tier_cannibal_check_sportsleague",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "CloudNativeChapter_TicketYieldCurve",
            156,
            3,
            1.0,
            92.4,
            "TicketYieldCurve_SportsLeague_tier_cannibal_check_Evt072"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_073",
            "price_elasticity_researchcolloquium",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "EngineeringGuild_TicketYieldCurve",
            220,
            4,
            1.15,
            88.4,
            "TicketYieldCurve_ResearchColloquium_price_elasticity_Evt073"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_074",
            "comp_dilution_pct_opensourceday",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "CyberDefenseLab_TicketYieldCurve",
            284,
            5,
            1.3,
            83.4,
            "TicketYieldCurve_OpenSourceDay_comp_dilution_pct_Evt074"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_075",
            "rev_per_seat_keynoteplenary",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "DebateUnion_TicketYieldCurve",
            73,
            1,
            1.45,
            95.9,
            "TicketYieldCurve_KeynotePlenary_rev_per_seat_Evt075"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_076",
            "sellout_velocity_paneldebate",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "DesignCollective_TicketYieldCurve",
            92,
            2,
            1.6,
            92.4,
            "TicketYieldCurve_PanelDebate_sellout_velocity_Evt076"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_077",
            "tier_cannibal_check_campushackathon",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "CloudNativeChapter_TicketYieldCurve",
            121,
            3,
            1.75,
            89.0,
            "TicketYieldCurve_CampusHackathon_tier_cannibal_check_Evt077"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_078",
            "price_elasticity_workshoplab",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "EngineeringGuild_TicketYieldCurve",
            180,
            4,
            1.9,
            92.4,
            "TicketYieldCurve_WorkshopLab_price_elasticity_Evt078"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_079",
            "comp_dilution_pct_careerexpo",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "CyberDefenseLab_TicketYieldCurve",
            244,
            5,
            2.05,
            88.4,
            "TicketYieldCurve_CareerExpo_comp_dilution_pct_Evt079"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_080",
            "rev_per_seat_alumnisummit",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "DebateUnion_TicketYieldCurve",
            308,
            1,
            1.0,
            83.4,
            "TicketYieldCurve_AlumniSummit_rev_per_seat_Evt080"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_081",
            "sellout_velocity_founderpitch",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "DesignCollective_TicketYieldCurve",
            97,
            2,
            1.15,
            95.9,
            "TicketYieldCurve_FounderPitch_sellout_velocity_Evt081"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_082",
            "tier_cannibal_check_volunteerdrive",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "CloudNativeChapter_TicketYieldCurve",
            116,
            3,
            1.3,
            92.4,
            "TicketYieldCurve_VolunteerDrive_tier_cannibal_check_Evt082"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_083",
            "price_elasticity_cluborientation",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "EngineeringGuild_TicketYieldCurve",
            145,
            4,
            1.45,
            89.0,
            "TicketYieldCurve_ClubOrientation_price_elasticity_Evt083"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_084",
            "comp_dilution_pct_certificationexam",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "CyberDefenseLab_TicketYieldCurve",
            120,
            5,
            1.6,
            92.4,
            "TicketYieldCurve_CertificationExam_comp_dilution_pct_Evt084"
        ));
        return entries;
    }

    private static List<TicketYieldCurvePolicyRule> loadStageEpsilonPolicies() {
        List<TicketYieldCurvePolicyRule> entries = new ArrayList<>(22);
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_085",
            "rev_per_seat_volunteerdrive",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "DataScienceClub_TicketYieldCurve",
            244,
            1,
            1.75,
            84.6,
            "TicketYieldCurve_VolunteerDrive_rev_per_seat_Evt085"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_086",
            "sellout_velocity_cluborientation",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "AthleticsCouncil_TicketYieldCurve",
            33,
            2,
            1.9,
            97.0,
            "TicketYieldCurve_ClubOrientation_sellout_velocity_Evt086"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_087",
            "tier_cannibal_check_certificationexam",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "FinTechForum_TicketYieldCurve",
            52,
            3,
            2.05,
            93.6,
            "TicketYieldCurve_CertificationExam_tier_cannibal_check_Evt087"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_088",
            "price_elasticity_techsymposium",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "EntrepreneurCell_TicketYieldCurve",
            81,
            4,
            1.0,
            90.2,
            "TicketYieldCurve_TechSymposium_price_elasticity_Evt088"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_089",
            "comp_dilution_pct_culturalfest",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "RoboticsSociety_TicketYieldCurve",
            140,
            5,
            1.15,
            86.4,
            "TicketYieldCurve_CulturalFest_comp_dilution_pct_Evt089"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_090",
            "rev_per_seat_sportsleague",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "DataScienceClub_TicketYieldCurve",
            204,
            1,
            1.3,
            89.6,
            "TicketYieldCurve_SportsLeague_rev_per_seat_Evt090"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_091",
            "sellout_velocity_researchcolloquium",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "AthleticsCouncil_TicketYieldCurve",
            268,
            2,
            1.45,
            84.6,
            "TicketYieldCurve_ResearchColloquium_sellout_velocity_Evt091"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_092",
            "tier_cannibal_check_opensourceday",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "FinTechForum_TicketYieldCurve",
            57,
            3,
            1.6,
            97.0,
            "TicketYieldCurve_OpenSourceDay_tier_cannibal_check_Evt092"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_093",
            "price_elasticity_keynoteplenary",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "EntrepreneurCell_TicketYieldCurve",
            76,
            4,
            1.75,
            93.6,
            "TicketYieldCurve_KeynotePlenary_price_elasticity_Evt093"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_094",
            "comp_dilution_pct_paneldebate",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "RoboticsSociety_TicketYieldCurve",
            105,
            5,
            1.9,
            90.2,
            "TicketYieldCurve_PanelDebate_comp_dilution_pct_Evt094"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_095",
            "rev_per_seat_campushackathon",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "DataScienceClub_TicketYieldCurve",
            164,
            1,
            2.05,
            86.4,
            "TicketYieldCurve_CampusHackathon_rev_per_seat_Evt095"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_096",
            "sellout_velocity_workshoplab",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "AthleticsCouncil_TicketYieldCurve",
            228,
            2,
            1.0,
            89.6,
            "TicketYieldCurve_WorkshopLab_sellout_velocity_Evt096"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_097",
            "tier_cannibal_check_careerexpo",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "FinTechForum_TicketYieldCurve",
            292,
            3,
            1.15,
            84.6,
            "TicketYieldCurve_CareerExpo_tier_cannibal_check_Evt097"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_098",
            "price_elasticity_alumnisummit",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "EntrepreneurCell_TicketYieldCurve",
            81,
            4,
            1.3,
            97.0,
            "TicketYieldCurve_AlumniSummit_price_elasticity_Evt098"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_099",
            "comp_dilution_pct_founderpitch",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "RoboticsSociety_TicketYieldCurve",
            100,
            5,
            1.45,
            93.6,
            "TicketYieldCurve_FounderPitch_comp_dilution_pct_Evt099"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_100",
            "rev_per_seat_volunteerdrive",
            "WS_FANOUT_SHARD_TICKETYIELDCURVE",
            "DataScienceClub_TicketYieldCurve",
            129,
            1,
            1.6,
            90.2,
            "TicketYieldCurve_VolunteerDrive_rev_per_seat_Evt100"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_sellout_velocity_101",
            "sellout_velocity_cluborientation",
            "BATCH_ASYNC_JOB_TICKETYIELDCURVE",
            "AthleticsCouncil_TicketYieldCurve",
            188,
            2,
            1.75,
            86.4,
            "TicketYieldCurve_ClubOrientation_sellout_velocity_Evt101"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_tier_cannibal_check_102",
            "tier_cannibal_check_certificationexam",
            "SANDBOX_WEBHOOK_TICKETYIELDCURVE",
            "FinTechForum_TicketYieldCurve",
            252,
            3,
            1.9,
            89.6,
            "TicketYieldCurve_CertificationExam_tier_cannibal_check_Evt102"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_price_elasticity_103",
            "price_elasticity_techsymposium",
            "PDF_RENDER_POOL_TICKETYIELDCURVE",
            "EntrepreneurCell_TicketYieldCurve",
            316,
            4,
            2.05,
            84.6,
            "TicketYieldCurve_TechSymposium_price_elasticity_Evt103"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_comp_dilution_pct_104",
            "comp_dilution_pct_culturalfest",
            "TX_PESSIMISTIC_TICKETYIELDCURVE",
            "RoboticsSociety_TicketYieldCurve",
            105,
            5,
            1.0,
            97.0,
            "TicketYieldCurve_CulturalFest_comp_dilution_pct_Evt104"
        ));
        entries.add(new TicketYieldCurvePolicyRule(
            "es_ticket_yield_curve_rev_per_seat_105",
            "rev_per_seat_sportsleague",
            "INDEX_COVERED_TICKETYIELDCURVE",
            "DataScienceClub_TicketYieldCurve",
            40,
            1,
            1.15,
            93.6,
            "TicketYieldCurve_SportsLeague_rev_per_seat_Evt105"
        ));
        return entries;
    }

    public double computeTicketYieldCurveSelloutVelocitySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TicketYieldCurve.sellout_velocity");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTicketYieldCurveTierCannibalCheckSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TicketYieldCurve.tier_cannibal_check");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTicketYieldCurvePriceElasticitySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TicketYieldCurve.price_elasticity");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTicketYieldCurveCompDilutionPctSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TicketYieldCurve.comp_dilution_pct");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTicketYieldCurveRevPerSeatSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TicketYieldCurve.rev_per_seat");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
