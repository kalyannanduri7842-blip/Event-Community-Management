package com.eventsphere.domain.revenueanalytics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class RegistrationFunnelDomainService {

    public record RegistrationFunnelPolicyRule(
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

    public record RegistrationFunnelAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<RegistrationFunnelPolicyRule> violations
    ) {}

    private final Map<String, RegistrationFunnelPolicyRule> policyCatalog = new LinkedHashMap<>();

    public RegistrationFunnelDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<RegistrationFunnelPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public RegistrationFunnelAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<RegistrationFunnelPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new RegistrationFunnelAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<RegistrationFunnelPolicyRule> loadStageAlphaPolicies() {
        List<RegistrationFunnelPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_001",
            "view_to_start_pct_techsymposium",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "RoboticsSociety_RegistrationFunnel",
            44,
            2,
            1.15,
            96.0,
            "RegistrationFunnel_TechSymposium_view_to_start_pct_Evt001"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_002",
            "cart_abandon_rate_culturalfest",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "DataScienceClub_RegistrationFunnel",
            73,
            3,
            1.3,
            92.6,
            "RegistrationFunnel_CulturalFest_cart_abandon_rate_Evt002"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_003",
            "payment_drop_step_sportsleague",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "AthleticsCouncil_RegistrationFunnel",
            132,
            4,
            1.45,
            88.8,
            "RegistrationFunnel_SportsLeague_payment_drop_step_Evt003"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_004",
            "utm_source_roas_researchcolloquium",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "FinTechForum_RegistrationFunnel",
            196,
            5,
            1.6,
            84.8,
            "RegistrationFunnel_ResearchColloquium_utm_source_roas_Evt004"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_005",
            "cohort_split_opensourceday",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "EntrepreneurCell_RegistrationFunnel",
            260,
            1,
            1.75,
            79.8,
            "RegistrationFunnel_OpenSourceDay_cohort_split_Evt005"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_006",
            "view_to_start_pct_keynoteplenary",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "RoboticsSociety_RegistrationFunnel",
            49,
            2,
            1.9,
            97.0,
            "RegistrationFunnel_KeynotePlenary_view_to_start_pct_Evt006"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_007",
            "cart_abandon_rate_paneldebate",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "DataScienceClub_RegistrationFunnel",
            68,
            3,
            2.05,
            96.0,
            "RegistrationFunnel_PanelDebate_cart_abandon_rate_Evt007"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_008",
            "payment_drop_step_campushackathon",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "AthleticsCouncil_RegistrationFunnel",
            97,
            4,
            1.0,
            92.6,
            "RegistrationFunnel_CampusHackathon_payment_drop_step_Evt008"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_009",
            "utm_source_roas_workshoplab",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "FinTechForum_RegistrationFunnel",
            156,
            5,
            1.15,
            88.8,
            "RegistrationFunnel_WorkshopLab_utm_source_roas_Evt009"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_010",
            "cohort_split_careerexpo",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "EntrepreneurCell_RegistrationFunnel",
            220,
            1,
            1.3,
            84.8,
            "RegistrationFunnel_CareerExpo_cohort_split_Evt010"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_011",
            "view_to_start_pct_alumnisummit",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "RoboticsSociety_RegistrationFunnel",
            284,
            2,
            1.45,
            79.8,
            "RegistrationFunnel_AlumniSummit_view_to_start_pct_Evt011"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_012",
            "cart_abandon_rate_founderpitch",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "DataScienceClub_RegistrationFunnel",
            73,
            3,
            1.6,
            97.0,
            "RegistrationFunnel_FounderPitch_cart_abandon_rate_Evt012"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_013",
            "payment_drop_step_volunteerdrive",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "AthleticsCouncil_RegistrationFunnel",
            92,
            4,
            1.75,
            96.0,
            "RegistrationFunnel_VolunteerDrive_payment_drop_step_Evt013"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_014",
            "utm_source_roas_cluborientation",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "FinTechForum_RegistrationFunnel",
            121,
            5,
            1.9,
            92.6,
            "RegistrationFunnel_ClubOrientation_utm_source_roas_Evt014"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_015",
            "cohort_split_certificationexam",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "EntrepreneurCell_RegistrationFunnel",
            180,
            1,
            2.05,
            88.8,
            "RegistrationFunnel_CertificationExam_cohort_split_Evt015"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_016",
            "view_to_start_pct_techsymposium",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "RoboticsSociety_RegistrationFunnel",
            244,
            2,
            1.0,
            84.8,
            "RegistrationFunnel_TechSymposium_view_to_start_pct_Evt016"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_017",
            "cart_abandon_rate_culturalfest",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "DataScienceClub_RegistrationFunnel",
            308,
            3,
            1.15,
            79.8,
            "RegistrationFunnel_CulturalFest_cart_abandon_rate_Evt017"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_018",
            "payment_drop_step_sportsleague",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "AthleticsCouncil_RegistrationFunnel",
            97,
            4,
            1.3,
            97.0,
            "RegistrationFunnel_SportsLeague_payment_drop_step_Evt018"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_019",
            "utm_source_roas_researchcolloquium",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "FinTechForum_RegistrationFunnel",
            116,
            5,
            1.45,
            96.0,
            "RegistrationFunnel_ResearchColloquium_utm_source_roas_Evt019"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_020",
            "cohort_split_opensourceday",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "EntrepreneurCell_RegistrationFunnel",
            145,
            1,
            1.6,
            92.6,
            "RegistrationFunnel_OpenSourceDay_cohort_split_Evt020"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_021",
            "view_to_start_pct_keynoteplenary",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "RoboticsSociety_RegistrationFunnel",
            120,
            2,
            1.75,
            88.8,
            "RegistrationFunnel_KeynotePlenary_view_to_start_pct_Evt021"
        ));
        return entries;
    }

    private static List<RegistrationFunnelPolicyRule> loadStageBetaPolicies() {
        List<RegistrationFunnelPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_022",
            "cart_abandon_rate_researchcolloquium",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "DesignCollective_RegistrationFunnel",
            244,
            3,
            1.9,
            81.0,
            "RegistrationFunnel_ResearchColloquium_cart_abandon_rate_Evt022"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_023",
            "payment_drop_step_opensourceday",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "CloudNativeChapter_RegistrationFunnel",
            33,
            4,
            2.05,
            93.5,
            "RegistrationFunnel_OpenSourceDay_payment_drop_step_Evt023"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_024",
            "utm_source_roas_keynoteplenary",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "EngineeringGuild_RegistrationFunnel",
            52,
            5,
            1.0,
            97.0,
            "RegistrationFunnel_KeynotePlenary_utm_source_roas_Evt024"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_025",
            "cohort_split_paneldebate",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "CyberDefenseLab_RegistrationFunnel",
            81,
            1,
            1.15,
            93.8,
            "RegistrationFunnel_PanelDebate_cohort_split_Evt025"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_026",
            "view_to_start_pct_campushackathon",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "DebateUnion_RegistrationFunnel",
            140,
            2,
            1.3,
            90.0,
            "RegistrationFunnel_CampusHackathon_view_to_start_pct_Evt026"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_027",
            "cart_abandon_rate_workshoplab",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "DesignCollective_RegistrationFunnel",
            204,
            3,
            1.45,
            86.0,
            "RegistrationFunnel_WorkshopLab_cart_abandon_rate_Evt027"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_028",
            "payment_drop_step_careerexpo",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "CloudNativeChapter_RegistrationFunnel",
            268,
            4,
            1.6,
            81.0,
            "RegistrationFunnel_CareerExpo_payment_drop_step_Evt028"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_029",
            "utm_source_roas_alumnisummit",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "EngineeringGuild_RegistrationFunnel",
            57,
            5,
            1.75,
            93.5,
            "RegistrationFunnel_AlumniSummit_utm_source_roas_Evt029"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_030",
            "cohort_split_founderpitch",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "CyberDefenseLab_RegistrationFunnel",
            76,
            1,
            1.9,
            97.0,
            "RegistrationFunnel_FounderPitch_cohort_split_Evt030"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_031",
            "view_to_start_pct_volunteerdrive",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "DebateUnion_RegistrationFunnel",
            105,
            2,
            2.05,
            93.8,
            "RegistrationFunnel_VolunteerDrive_view_to_start_pct_Evt031"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_032",
            "cart_abandon_rate_cluborientation",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "DesignCollective_RegistrationFunnel",
            164,
            3,
            1.0,
            90.0,
            "RegistrationFunnel_ClubOrientation_cart_abandon_rate_Evt032"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_033",
            "payment_drop_step_certificationexam",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "CloudNativeChapter_RegistrationFunnel",
            228,
            4,
            1.15,
            86.0,
            "RegistrationFunnel_CertificationExam_payment_drop_step_Evt033"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_034",
            "utm_source_roas_techsymposium",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "EngineeringGuild_RegistrationFunnel",
            292,
            5,
            1.3,
            81.0,
            "RegistrationFunnel_TechSymposium_utm_source_roas_Evt034"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_035",
            "cohort_split_culturalfest",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "CyberDefenseLab_RegistrationFunnel",
            81,
            1,
            1.45,
            93.5,
            "RegistrationFunnel_CulturalFest_cohort_split_Evt035"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_036",
            "view_to_start_pct_sportsleague",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "DebateUnion_RegistrationFunnel",
            100,
            2,
            1.6,
            97.0,
            "RegistrationFunnel_SportsLeague_view_to_start_pct_Evt036"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_037",
            "cart_abandon_rate_researchcolloquium",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "DesignCollective_RegistrationFunnel",
            129,
            3,
            1.75,
            93.8,
            "RegistrationFunnel_ResearchColloquium_cart_abandon_rate_Evt037"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_038",
            "payment_drop_step_opensourceday",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "CloudNativeChapter_RegistrationFunnel",
            188,
            4,
            1.9,
            90.0,
            "RegistrationFunnel_OpenSourceDay_payment_drop_step_Evt038"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_039",
            "utm_source_roas_keynoteplenary",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "EngineeringGuild_RegistrationFunnel",
            252,
            5,
            2.05,
            86.0,
            "RegistrationFunnel_KeynotePlenary_utm_source_roas_Evt039"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_040",
            "cohort_split_paneldebate",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "CyberDefenseLab_RegistrationFunnel",
            316,
            1,
            1.0,
            81.0,
            "RegistrationFunnel_PanelDebate_cohort_split_Evt040"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_041",
            "view_to_start_pct_campushackathon",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "DebateUnion_RegistrationFunnel",
            105,
            2,
            1.15,
            93.5,
            "RegistrationFunnel_CampusHackathon_view_to_start_pct_Evt041"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_042",
            "cart_abandon_rate_workshoplab",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "DesignCollective_RegistrationFunnel",
            40,
            3,
            1.3,
            97.0,
            "RegistrationFunnel_WorkshopLab_cart_abandon_rate_Evt042"
        ));
        return entries;
    }

    private static List<RegistrationFunnelPolicyRule> loadStageGammaPolicies() {
        List<RegistrationFunnelPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_043",
            "payment_drop_step_paneldebate",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "FinTechForum_RegistrationFunnel",
            124,
            4,
            1.45,
            91.2,
            "RegistrationFunnel_PanelDebate_payment_drop_step_Evt043"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_044",
            "utm_source_roas_campushackathon",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "EntrepreneurCell_RegistrationFunnel",
            188,
            5,
            1.6,
            87.2,
            "RegistrationFunnel_CampusHackathon_utm_source_roas_Evt044"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_045",
            "cohort_split_workshoplab",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "RoboticsSociety_RegistrationFunnel",
            252,
            1,
            1.75,
            82.2,
            "RegistrationFunnel_WorkshopLab_cohort_split_Evt045"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_046",
            "view_to_start_pct_careerexpo",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "DataScienceClub_RegistrationFunnel",
            41,
            2,
            1.9,
            94.7,
            "RegistrationFunnel_CareerExpo_view_to_start_pct_Evt046"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_047",
            "cart_abandon_rate_alumnisummit",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "AthleticsCouncil_RegistrationFunnel",
            60,
            3,
            2.05,
            91.2,
            "RegistrationFunnel_AlumniSummit_cart_abandon_rate_Evt047"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_048",
            "payment_drop_step_founderpitch",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "FinTechForum_RegistrationFunnel",
            89,
            4,
            1.0,
            95.0,
            "RegistrationFunnel_FounderPitch_payment_drop_step_Evt048"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_049",
            "utm_source_roas_volunteerdrive",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "EntrepreneurCell_RegistrationFunnel",
            148,
            5,
            1.15,
            91.2,
            "RegistrationFunnel_VolunteerDrive_utm_source_roas_Evt049"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_050",
            "cohort_split_cluborientation",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "RoboticsSociety_RegistrationFunnel",
            212,
            1,
            1.3,
            87.2,
            "RegistrationFunnel_ClubOrientation_cohort_split_Evt050"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_051",
            "view_to_start_pct_certificationexam",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "DataScienceClub_RegistrationFunnel",
            276,
            2,
            1.45,
            82.2,
            "RegistrationFunnel_CertificationExam_view_to_start_pct_Evt051"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_052",
            "cart_abandon_rate_techsymposium",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "AthleticsCouncil_RegistrationFunnel",
            65,
            3,
            1.6,
            94.7,
            "RegistrationFunnel_TechSymposium_cart_abandon_rate_Evt052"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_053",
            "payment_drop_step_culturalfest",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "FinTechForum_RegistrationFunnel",
            84,
            4,
            1.75,
            91.2,
            "RegistrationFunnel_CulturalFest_payment_drop_step_Evt053"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_054",
            "utm_source_roas_sportsleague",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "EntrepreneurCell_RegistrationFunnel",
            113,
            5,
            1.9,
            95.0,
            "RegistrationFunnel_SportsLeague_utm_source_roas_Evt054"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_055",
            "cohort_split_researchcolloquium",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "RoboticsSociety_RegistrationFunnel",
            172,
            1,
            2.05,
            91.2,
            "RegistrationFunnel_ResearchColloquium_cohort_split_Evt055"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_056",
            "view_to_start_pct_opensourceday",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "DataScienceClub_RegistrationFunnel",
            236,
            2,
            1.0,
            87.2,
            "RegistrationFunnel_OpenSourceDay_view_to_start_pct_Evt056"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_057",
            "cart_abandon_rate_keynoteplenary",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "AthleticsCouncil_RegistrationFunnel",
            300,
            3,
            1.15,
            82.2,
            "RegistrationFunnel_KeynotePlenary_cart_abandon_rate_Evt057"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_058",
            "payment_drop_step_paneldebate",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "FinTechForum_RegistrationFunnel",
            89,
            4,
            1.3,
            94.7,
            "RegistrationFunnel_PanelDebate_payment_drop_step_Evt058"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_059",
            "utm_source_roas_campushackathon",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "EntrepreneurCell_RegistrationFunnel",
            108,
            5,
            1.45,
            91.2,
            "RegistrationFunnel_CampusHackathon_utm_source_roas_Evt059"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_060",
            "cohort_split_workshoplab",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "RoboticsSociety_RegistrationFunnel",
            137,
            1,
            1.6,
            95.0,
            "RegistrationFunnel_WorkshopLab_cohort_split_Evt060"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_061",
            "view_to_start_pct_careerexpo",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "DataScienceClub_RegistrationFunnel",
            196,
            2,
            1.75,
            91.2,
            "RegistrationFunnel_CareerExpo_view_to_start_pct_Evt061"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_062",
            "cart_abandon_rate_alumnisummit",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "AthleticsCouncil_RegistrationFunnel",
            260,
            3,
            1.9,
            87.2,
            "RegistrationFunnel_AlumniSummit_cart_abandon_rate_Evt062"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_063",
            "payment_drop_step_founderpitch",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "FinTechForum_RegistrationFunnel",
            240,
            4,
            2.05,
            82.2,
            "RegistrationFunnel_FounderPitch_payment_drop_step_Evt063"
        ));
        return entries;
    }

    private static List<RegistrationFunnelPolicyRule> loadStageDeltaPolicies() {
        List<RegistrationFunnelPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_064",
            "utm_source_roas_careerexpo",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "CyberDefenseLab_RegistrationFunnel",
            44,
            5,
            1.0,
            92.4,
            "RegistrationFunnel_CareerExpo_utm_source_roas_Evt064"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_065",
            "cohort_split_alumnisummit",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "DebateUnion_RegistrationFunnel",
            73,
            1,
            1.15,
            89.0,
            "RegistrationFunnel_AlumniSummit_cohort_split_Evt065"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_066",
            "view_to_start_pct_founderpitch",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "DesignCollective_RegistrationFunnel",
            132,
            2,
            1.3,
            92.4,
            "RegistrationFunnel_FounderPitch_view_to_start_pct_Evt066"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_067",
            "cart_abandon_rate_volunteerdrive",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "CloudNativeChapter_RegistrationFunnel",
            196,
            3,
            1.45,
            88.4,
            "RegistrationFunnel_VolunteerDrive_cart_abandon_rate_Evt067"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_068",
            "payment_drop_step_cluborientation",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "EngineeringGuild_RegistrationFunnel",
            260,
            4,
            1.6,
            83.4,
            "RegistrationFunnel_ClubOrientation_payment_drop_step_Evt068"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_069",
            "utm_source_roas_certificationexam",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "CyberDefenseLab_RegistrationFunnel",
            49,
            5,
            1.75,
            95.9,
            "RegistrationFunnel_CertificationExam_utm_source_roas_Evt069"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_070",
            "cohort_split_techsymposium",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "DebateUnion_RegistrationFunnel",
            68,
            1,
            1.9,
            92.4,
            "RegistrationFunnel_TechSymposium_cohort_split_Evt070"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_071",
            "view_to_start_pct_culturalfest",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "DesignCollective_RegistrationFunnel",
            97,
            2,
            2.05,
            89.0,
            "RegistrationFunnel_CulturalFest_view_to_start_pct_Evt071"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_072",
            "cart_abandon_rate_sportsleague",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "CloudNativeChapter_RegistrationFunnel",
            156,
            3,
            1.0,
            92.4,
            "RegistrationFunnel_SportsLeague_cart_abandon_rate_Evt072"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_073",
            "payment_drop_step_researchcolloquium",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "EngineeringGuild_RegistrationFunnel",
            220,
            4,
            1.15,
            88.4,
            "RegistrationFunnel_ResearchColloquium_payment_drop_step_Evt073"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_074",
            "utm_source_roas_opensourceday",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "CyberDefenseLab_RegistrationFunnel",
            284,
            5,
            1.3,
            83.4,
            "RegistrationFunnel_OpenSourceDay_utm_source_roas_Evt074"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_075",
            "cohort_split_keynoteplenary",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "DebateUnion_RegistrationFunnel",
            73,
            1,
            1.45,
            95.9,
            "RegistrationFunnel_KeynotePlenary_cohort_split_Evt075"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_076",
            "view_to_start_pct_paneldebate",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "DesignCollective_RegistrationFunnel",
            92,
            2,
            1.6,
            92.4,
            "RegistrationFunnel_PanelDebate_view_to_start_pct_Evt076"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_077",
            "cart_abandon_rate_campushackathon",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "CloudNativeChapter_RegistrationFunnel",
            121,
            3,
            1.75,
            89.0,
            "RegistrationFunnel_CampusHackathon_cart_abandon_rate_Evt077"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_078",
            "payment_drop_step_workshoplab",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "EngineeringGuild_RegistrationFunnel",
            180,
            4,
            1.9,
            92.4,
            "RegistrationFunnel_WorkshopLab_payment_drop_step_Evt078"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_079",
            "utm_source_roas_careerexpo",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "CyberDefenseLab_RegistrationFunnel",
            244,
            5,
            2.05,
            88.4,
            "RegistrationFunnel_CareerExpo_utm_source_roas_Evt079"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_080",
            "cohort_split_alumnisummit",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "DebateUnion_RegistrationFunnel",
            308,
            1,
            1.0,
            83.4,
            "RegistrationFunnel_AlumniSummit_cohort_split_Evt080"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_081",
            "view_to_start_pct_founderpitch",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "DesignCollective_RegistrationFunnel",
            97,
            2,
            1.15,
            95.9,
            "RegistrationFunnel_FounderPitch_view_to_start_pct_Evt081"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_082",
            "cart_abandon_rate_volunteerdrive",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "CloudNativeChapter_RegistrationFunnel",
            116,
            3,
            1.3,
            92.4,
            "RegistrationFunnel_VolunteerDrive_cart_abandon_rate_Evt082"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_083",
            "payment_drop_step_cluborientation",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "EngineeringGuild_RegistrationFunnel",
            145,
            4,
            1.45,
            89.0,
            "RegistrationFunnel_ClubOrientation_payment_drop_step_Evt083"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_084",
            "utm_source_roas_certificationexam",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "CyberDefenseLab_RegistrationFunnel",
            120,
            5,
            1.6,
            92.4,
            "RegistrationFunnel_CertificationExam_utm_source_roas_Evt084"
        ));
        return entries;
    }

    private static List<RegistrationFunnelPolicyRule> loadStageEpsilonPolicies() {
        List<RegistrationFunnelPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_085",
            "cohort_split_volunteerdrive",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "DataScienceClub_RegistrationFunnel",
            244,
            1,
            1.75,
            84.6,
            "RegistrationFunnel_VolunteerDrive_cohort_split_Evt085"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_086",
            "view_to_start_pct_cluborientation",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "AthleticsCouncil_RegistrationFunnel",
            33,
            2,
            1.9,
            97.0,
            "RegistrationFunnel_ClubOrientation_view_to_start_pct_Evt086"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_087",
            "cart_abandon_rate_certificationexam",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "FinTechForum_RegistrationFunnel",
            52,
            3,
            2.05,
            93.6,
            "RegistrationFunnel_CertificationExam_cart_abandon_rate_Evt087"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_088",
            "payment_drop_step_techsymposium",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "EntrepreneurCell_RegistrationFunnel",
            81,
            4,
            1.0,
            90.2,
            "RegistrationFunnel_TechSymposium_payment_drop_step_Evt088"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_089",
            "utm_source_roas_culturalfest",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "RoboticsSociety_RegistrationFunnel",
            140,
            5,
            1.15,
            86.4,
            "RegistrationFunnel_CulturalFest_utm_source_roas_Evt089"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_090",
            "cohort_split_sportsleague",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "DataScienceClub_RegistrationFunnel",
            204,
            1,
            1.3,
            89.6,
            "RegistrationFunnel_SportsLeague_cohort_split_Evt090"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_091",
            "view_to_start_pct_researchcolloquium",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "AthleticsCouncil_RegistrationFunnel",
            268,
            2,
            1.45,
            84.6,
            "RegistrationFunnel_ResearchColloquium_view_to_start_pct_Evt091"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_092",
            "cart_abandon_rate_opensourceday",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "FinTechForum_RegistrationFunnel",
            57,
            3,
            1.6,
            97.0,
            "RegistrationFunnel_OpenSourceDay_cart_abandon_rate_Evt092"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_093",
            "payment_drop_step_keynoteplenary",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "EntrepreneurCell_RegistrationFunnel",
            76,
            4,
            1.75,
            93.6,
            "RegistrationFunnel_KeynotePlenary_payment_drop_step_Evt093"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_094",
            "utm_source_roas_paneldebate",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "RoboticsSociety_RegistrationFunnel",
            105,
            5,
            1.9,
            90.2,
            "RegistrationFunnel_PanelDebate_utm_source_roas_Evt094"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_095",
            "cohort_split_campushackathon",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "DataScienceClub_RegistrationFunnel",
            164,
            1,
            2.05,
            86.4,
            "RegistrationFunnel_CampusHackathon_cohort_split_Evt095"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_096",
            "view_to_start_pct_workshoplab",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "AthleticsCouncil_RegistrationFunnel",
            228,
            2,
            1.0,
            89.6,
            "RegistrationFunnel_WorkshopLab_view_to_start_pct_Evt096"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_097",
            "cart_abandon_rate_careerexpo",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "FinTechForum_RegistrationFunnel",
            292,
            3,
            1.15,
            84.6,
            "RegistrationFunnel_CareerExpo_cart_abandon_rate_Evt097"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_098",
            "payment_drop_step_alumnisummit",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "EntrepreneurCell_RegistrationFunnel",
            81,
            4,
            1.3,
            97.0,
            "RegistrationFunnel_AlumniSummit_payment_drop_step_Evt098"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_099",
            "utm_source_roas_founderpitch",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "RoboticsSociety_RegistrationFunnel",
            100,
            5,
            1.45,
            93.6,
            "RegistrationFunnel_FounderPitch_utm_source_roas_Evt099"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_100",
            "cohort_split_volunteerdrive",
            "WS_FANOUT_SHARD_REGISTRATIONFUNNEL",
            "DataScienceClub_RegistrationFunnel",
            129,
            1,
            1.6,
            90.2,
            "RegistrationFunnel_VolunteerDrive_cohort_split_Evt100"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_view_to_start_pct_101",
            "view_to_start_pct_cluborientation",
            "BATCH_ASYNC_JOB_REGISTRATIONFUNNEL",
            "AthleticsCouncil_RegistrationFunnel",
            188,
            2,
            1.75,
            86.4,
            "RegistrationFunnel_ClubOrientation_view_to_start_pct_Evt101"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cart_abandon_rate_102",
            "cart_abandon_rate_certificationexam",
            "SANDBOX_WEBHOOK_REGISTRATIONFUNNEL",
            "FinTechForum_RegistrationFunnel",
            252,
            3,
            1.9,
            89.6,
            "RegistrationFunnel_CertificationExam_cart_abandon_rate_Evt102"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_payment_drop_step_103",
            "payment_drop_step_techsymposium",
            "PDF_RENDER_POOL_REGISTRATIONFUNNEL",
            "EntrepreneurCell_RegistrationFunnel",
            316,
            4,
            2.05,
            84.6,
            "RegistrationFunnel_TechSymposium_payment_drop_step_Evt103"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_utm_source_roas_104",
            "utm_source_roas_culturalfest",
            "TX_PESSIMISTIC_REGISTRATIONFUNNEL",
            "RoboticsSociety_RegistrationFunnel",
            105,
            5,
            1.0,
            97.0,
            "RegistrationFunnel_CulturalFest_utm_source_roas_Evt104"
        ));
        entries.add(new RegistrationFunnelPolicyRule(
            "es_registration_funnel_cohort_split_105",
            "cohort_split_sportsleague",
            "INDEX_COVERED_REGISTRATIONFUNNEL",
            "DataScienceClub_RegistrationFunnel",
            40,
            1,
            1.15,
            93.6,
            "RegistrationFunnel_SportsLeague_cohort_split_Evt105"
        ));
        return entries;
    }

    public double computeRegistrationFunnelViewToStartPctSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RegistrationFunnel.view_to_start_pct");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRegistrationFunnelCartAbandonRateSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RegistrationFunnel.cart_abandon_rate");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRegistrationFunnelPaymentDropStepSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RegistrationFunnel.payment_drop_step");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRegistrationFunnelUtmSourceRoasSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RegistrationFunnel.utm_source_roas");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRegistrationFunnelCohortSplitSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RegistrationFunnel.cohort_split");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
