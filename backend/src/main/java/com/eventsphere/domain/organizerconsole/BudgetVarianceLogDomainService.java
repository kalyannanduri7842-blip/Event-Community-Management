package com.eventsphere.domain.organizerconsole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class BudgetVarianceLogDomainService {

    public record BudgetVarianceLogPolicyRule(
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

    public record BudgetVarianceLogAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<BudgetVarianceLogPolicyRule> violations
    ) {}

    private final Map<String, BudgetVarianceLogPolicyRule> policyCatalog = new LinkedHashMap<>();

    public BudgetVarianceLogDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<BudgetVarianceLogPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public BudgetVarianceLogAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<BudgetVarianceLogPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new BudgetVarianceLogAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<BudgetVarianceLogPolicyRule> loadStageAlphaPolicies() {
        List<BudgetVarianceLogPolicyRule> entries = new ArrayList<>(22);
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_001",
            "venue_av_commit_techsymposium",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "RoboticsSociety_BudgetVarianceLog",
            44,
            2,
            1.15,
            96.0,
            "BudgetVarianceLog_TechSymposium_venue_av_commit_Evt001"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_002",
            "catering_per_head_culturalfest",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "DataScienceClub_BudgetVarianceLog",
            73,
            3,
            1.3,
            92.6,
            "BudgetVarianceLog_CulturalFest_catering_per_head_Evt002"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_003",
            "swag_unit_cost_sportsleague",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "AthleticsCouncil_BudgetVarianceLog",
            132,
            4,
            1.45,
            88.8,
            "BudgetVarianceLog_SportsLeague_swag_unit_cost_Evt003"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_004",
            "break_even_tickets_researchcolloquium",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "FinTechForum_BudgetVarianceLog",
            196,
            5,
            1.6,
            84.8,
            "BudgetVarianceLog_ResearchColloquium_break_even_tickets_Evt004"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_005",
            "net_surplus_pct_opensourceday",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "EntrepreneurCell_BudgetVarianceLog",
            260,
            1,
            1.75,
            79.8,
            "BudgetVarianceLog_OpenSourceDay_net_surplus_pct_Evt005"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_006",
            "venue_av_commit_keynoteplenary",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "RoboticsSociety_BudgetVarianceLog",
            49,
            2,
            1.9,
            97.0,
            "BudgetVarianceLog_KeynotePlenary_venue_av_commit_Evt006"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_007",
            "catering_per_head_paneldebate",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "DataScienceClub_BudgetVarianceLog",
            68,
            3,
            2.05,
            96.0,
            "BudgetVarianceLog_PanelDebate_catering_per_head_Evt007"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_008",
            "swag_unit_cost_campushackathon",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "AthleticsCouncil_BudgetVarianceLog",
            97,
            4,
            1.0,
            92.6,
            "BudgetVarianceLog_CampusHackathon_swag_unit_cost_Evt008"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_009",
            "break_even_tickets_workshoplab",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "FinTechForum_BudgetVarianceLog",
            156,
            5,
            1.15,
            88.8,
            "BudgetVarianceLog_WorkshopLab_break_even_tickets_Evt009"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_010",
            "net_surplus_pct_careerexpo",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "EntrepreneurCell_BudgetVarianceLog",
            220,
            1,
            1.3,
            84.8,
            "BudgetVarianceLog_CareerExpo_net_surplus_pct_Evt010"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_011",
            "venue_av_commit_alumnisummit",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "RoboticsSociety_BudgetVarianceLog",
            284,
            2,
            1.45,
            79.8,
            "BudgetVarianceLog_AlumniSummit_venue_av_commit_Evt011"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_012",
            "catering_per_head_founderpitch",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "DataScienceClub_BudgetVarianceLog",
            73,
            3,
            1.6,
            97.0,
            "BudgetVarianceLog_FounderPitch_catering_per_head_Evt012"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_013",
            "swag_unit_cost_volunteerdrive",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "AthleticsCouncil_BudgetVarianceLog",
            92,
            4,
            1.75,
            96.0,
            "BudgetVarianceLog_VolunteerDrive_swag_unit_cost_Evt013"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_014",
            "break_even_tickets_cluborientation",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "FinTechForum_BudgetVarianceLog",
            121,
            5,
            1.9,
            92.6,
            "BudgetVarianceLog_ClubOrientation_break_even_tickets_Evt014"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_015",
            "net_surplus_pct_certificationexam",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "EntrepreneurCell_BudgetVarianceLog",
            180,
            1,
            2.05,
            88.8,
            "BudgetVarianceLog_CertificationExam_net_surplus_pct_Evt015"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_016",
            "venue_av_commit_techsymposium",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "RoboticsSociety_BudgetVarianceLog",
            244,
            2,
            1.0,
            84.8,
            "BudgetVarianceLog_TechSymposium_venue_av_commit_Evt016"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_017",
            "catering_per_head_culturalfest",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "DataScienceClub_BudgetVarianceLog",
            308,
            3,
            1.15,
            79.8,
            "BudgetVarianceLog_CulturalFest_catering_per_head_Evt017"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_018",
            "swag_unit_cost_sportsleague",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "AthleticsCouncil_BudgetVarianceLog",
            97,
            4,
            1.3,
            97.0,
            "BudgetVarianceLog_SportsLeague_swag_unit_cost_Evt018"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_019",
            "break_even_tickets_researchcolloquium",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "FinTechForum_BudgetVarianceLog",
            116,
            5,
            1.45,
            96.0,
            "BudgetVarianceLog_ResearchColloquium_break_even_tickets_Evt019"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_020",
            "net_surplus_pct_opensourceday",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "EntrepreneurCell_BudgetVarianceLog",
            145,
            1,
            1.6,
            92.6,
            "BudgetVarianceLog_OpenSourceDay_net_surplus_pct_Evt020"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_021",
            "venue_av_commit_keynoteplenary",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "RoboticsSociety_BudgetVarianceLog",
            120,
            2,
            1.75,
            88.8,
            "BudgetVarianceLog_KeynotePlenary_venue_av_commit_Evt021"
        ));
        return entries;
    }

    private static List<BudgetVarianceLogPolicyRule> loadStageBetaPolicies() {
        List<BudgetVarianceLogPolicyRule> entries = new ArrayList<>(22);
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_022",
            "catering_per_head_researchcolloquium",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "DesignCollective_BudgetVarianceLog",
            244,
            3,
            1.9,
            81.0,
            "BudgetVarianceLog_ResearchColloquium_catering_per_head_Evt022"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_023",
            "swag_unit_cost_opensourceday",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "CloudNativeChapter_BudgetVarianceLog",
            33,
            4,
            2.05,
            93.5,
            "BudgetVarianceLog_OpenSourceDay_swag_unit_cost_Evt023"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_024",
            "break_even_tickets_keynoteplenary",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "EngineeringGuild_BudgetVarianceLog",
            52,
            5,
            1.0,
            97.0,
            "BudgetVarianceLog_KeynotePlenary_break_even_tickets_Evt024"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_025",
            "net_surplus_pct_paneldebate",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "CyberDefenseLab_BudgetVarianceLog",
            81,
            1,
            1.15,
            93.8,
            "BudgetVarianceLog_PanelDebate_net_surplus_pct_Evt025"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_026",
            "venue_av_commit_campushackathon",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "DebateUnion_BudgetVarianceLog",
            140,
            2,
            1.3,
            90.0,
            "BudgetVarianceLog_CampusHackathon_venue_av_commit_Evt026"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_027",
            "catering_per_head_workshoplab",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "DesignCollective_BudgetVarianceLog",
            204,
            3,
            1.45,
            86.0,
            "BudgetVarianceLog_WorkshopLab_catering_per_head_Evt027"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_028",
            "swag_unit_cost_careerexpo",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "CloudNativeChapter_BudgetVarianceLog",
            268,
            4,
            1.6,
            81.0,
            "BudgetVarianceLog_CareerExpo_swag_unit_cost_Evt028"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_029",
            "break_even_tickets_alumnisummit",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "EngineeringGuild_BudgetVarianceLog",
            57,
            5,
            1.75,
            93.5,
            "BudgetVarianceLog_AlumniSummit_break_even_tickets_Evt029"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_030",
            "net_surplus_pct_founderpitch",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "CyberDefenseLab_BudgetVarianceLog",
            76,
            1,
            1.9,
            97.0,
            "BudgetVarianceLog_FounderPitch_net_surplus_pct_Evt030"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_031",
            "venue_av_commit_volunteerdrive",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "DebateUnion_BudgetVarianceLog",
            105,
            2,
            2.05,
            93.8,
            "BudgetVarianceLog_VolunteerDrive_venue_av_commit_Evt031"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_032",
            "catering_per_head_cluborientation",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "DesignCollective_BudgetVarianceLog",
            164,
            3,
            1.0,
            90.0,
            "BudgetVarianceLog_ClubOrientation_catering_per_head_Evt032"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_033",
            "swag_unit_cost_certificationexam",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "CloudNativeChapter_BudgetVarianceLog",
            228,
            4,
            1.15,
            86.0,
            "BudgetVarianceLog_CertificationExam_swag_unit_cost_Evt033"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_034",
            "break_even_tickets_techsymposium",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "EngineeringGuild_BudgetVarianceLog",
            292,
            5,
            1.3,
            81.0,
            "BudgetVarianceLog_TechSymposium_break_even_tickets_Evt034"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_035",
            "net_surplus_pct_culturalfest",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "CyberDefenseLab_BudgetVarianceLog",
            81,
            1,
            1.45,
            93.5,
            "BudgetVarianceLog_CulturalFest_net_surplus_pct_Evt035"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_036",
            "venue_av_commit_sportsleague",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "DebateUnion_BudgetVarianceLog",
            100,
            2,
            1.6,
            97.0,
            "BudgetVarianceLog_SportsLeague_venue_av_commit_Evt036"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_037",
            "catering_per_head_researchcolloquium",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "DesignCollective_BudgetVarianceLog",
            129,
            3,
            1.75,
            93.8,
            "BudgetVarianceLog_ResearchColloquium_catering_per_head_Evt037"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_038",
            "swag_unit_cost_opensourceday",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "CloudNativeChapter_BudgetVarianceLog",
            188,
            4,
            1.9,
            90.0,
            "BudgetVarianceLog_OpenSourceDay_swag_unit_cost_Evt038"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_039",
            "break_even_tickets_keynoteplenary",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "EngineeringGuild_BudgetVarianceLog",
            252,
            5,
            2.05,
            86.0,
            "BudgetVarianceLog_KeynotePlenary_break_even_tickets_Evt039"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_040",
            "net_surplus_pct_paneldebate",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "CyberDefenseLab_BudgetVarianceLog",
            316,
            1,
            1.0,
            81.0,
            "BudgetVarianceLog_PanelDebate_net_surplus_pct_Evt040"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_041",
            "venue_av_commit_campushackathon",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "DebateUnion_BudgetVarianceLog",
            105,
            2,
            1.15,
            93.5,
            "BudgetVarianceLog_CampusHackathon_venue_av_commit_Evt041"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_042",
            "catering_per_head_workshoplab",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "DesignCollective_BudgetVarianceLog",
            40,
            3,
            1.3,
            97.0,
            "BudgetVarianceLog_WorkshopLab_catering_per_head_Evt042"
        ));
        return entries;
    }

    private static List<BudgetVarianceLogPolicyRule> loadStageGammaPolicies() {
        List<BudgetVarianceLogPolicyRule> entries = new ArrayList<>(22);
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_043",
            "swag_unit_cost_paneldebate",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "FinTechForum_BudgetVarianceLog",
            124,
            4,
            1.45,
            91.2,
            "BudgetVarianceLog_PanelDebate_swag_unit_cost_Evt043"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_044",
            "break_even_tickets_campushackathon",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "EntrepreneurCell_BudgetVarianceLog",
            188,
            5,
            1.6,
            87.2,
            "BudgetVarianceLog_CampusHackathon_break_even_tickets_Evt044"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_045",
            "net_surplus_pct_workshoplab",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "RoboticsSociety_BudgetVarianceLog",
            252,
            1,
            1.75,
            82.2,
            "BudgetVarianceLog_WorkshopLab_net_surplus_pct_Evt045"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_046",
            "venue_av_commit_careerexpo",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "DataScienceClub_BudgetVarianceLog",
            41,
            2,
            1.9,
            94.7,
            "BudgetVarianceLog_CareerExpo_venue_av_commit_Evt046"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_047",
            "catering_per_head_alumnisummit",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "AthleticsCouncil_BudgetVarianceLog",
            60,
            3,
            2.05,
            91.2,
            "BudgetVarianceLog_AlumniSummit_catering_per_head_Evt047"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_048",
            "swag_unit_cost_founderpitch",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "FinTechForum_BudgetVarianceLog",
            89,
            4,
            1.0,
            95.0,
            "BudgetVarianceLog_FounderPitch_swag_unit_cost_Evt048"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_049",
            "break_even_tickets_volunteerdrive",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "EntrepreneurCell_BudgetVarianceLog",
            148,
            5,
            1.15,
            91.2,
            "BudgetVarianceLog_VolunteerDrive_break_even_tickets_Evt049"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_050",
            "net_surplus_pct_cluborientation",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "RoboticsSociety_BudgetVarianceLog",
            212,
            1,
            1.3,
            87.2,
            "BudgetVarianceLog_ClubOrientation_net_surplus_pct_Evt050"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_051",
            "venue_av_commit_certificationexam",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "DataScienceClub_BudgetVarianceLog",
            276,
            2,
            1.45,
            82.2,
            "BudgetVarianceLog_CertificationExam_venue_av_commit_Evt051"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_052",
            "catering_per_head_techsymposium",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "AthleticsCouncil_BudgetVarianceLog",
            65,
            3,
            1.6,
            94.7,
            "BudgetVarianceLog_TechSymposium_catering_per_head_Evt052"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_053",
            "swag_unit_cost_culturalfest",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "FinTechForum_BudgetVarianceLog",
            84,
            4,
            1.75,
            91.2,
            "BudgetVarianceLog_CulturalFest_swag_unit_cost_Evt053"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_054",
            "break_even_tickets_sportsleague",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "EntrepreneurCell_BudgetVarianceLog",
            113,
            5,
            1.9,
            95.0,
            "BudgetVarianceLog_SportsLeague_break_even_tickets_Evt054"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_055",
            "net_surplus_pct_researchcolloquium",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "RoboticsSociety_BudgetVarianceLog",
            172,
            1,
            2.05,
            91.2,
            "BudgetVarianceLog_ResearchColloquium_net_surplus_pct_Evt055"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_056",
            "venue_av_commit_opensourceday",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "DataScienceClub_BudgetVarianceLog",
            236,
            2,
            1.0,
            87.2,
            "BudgetVarianceLog_OpenSourceDay_venue_av_commit_Evt056"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_057",
            "catering_per_head_keynoteplenary",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "AthleticsCouncil_BudgetVarianceLog",
            300,
            3,
            1.15,
            82.2,
            "BudgetVarianceLog_KeynotePlenary_catering_per_head_Evt057"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_058",
            "swag_unit_cost_paneldebate",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "FinTechForum_BudgetVarianceLog",
            89,
            4,
            1.3,
            94.7,
            "BudgetVarianceLog_PanelDebate_swag_unit_cost_Evt058"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_059",
            "break_even_tickets_campushackathon",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "EntrepreneurCell_BudgetVarianceLog",
            108,
            5,
            1.45,
            91.2,
            "BudgetVarianceLog_CampusHackathon_break_even_tickets_Evt059"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_060",
            "net_surplus_pct_workshoplab",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "RoboticsSociety_BudgetVarianceLog",
            137,
            1,
            1.6,
            95.0,
            "BudgetVarianceLog_WorkshopLab_net_surplus_pct_Evt060"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_061",
            "venue_av_commit_careerexpo",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "DataScienceClub_BudgetVarianceLog",
            196,
            2,
            1.75,
            91.2,
            "BudgetVarianceLog_CareerExpo_venue_av_commit_Evt061"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_062",
            "catering_per_head_alumnisummit",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "AthleticsCouncil_BudgetVarianceLog",
            260,
            3,
            1.9,
            87.2,
            "BudgetVarianceLog_AlumniSummit_catering_per_head_Evt062"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_063",
            "swag_unit_cost_founderpitch",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "FinTechForum_BudgetVarianceLog",
            240,
            4,
            2.05,
            82.2,
            "BudgetVarianceLog_FounderPitch_swag_unit_cost_Evt063"
        ));
        return entries;
    }

    private static List<BudgetVarianceLogPolicyRule> loadStageDeltaPolicies() {
        List<BudgetVarianceLogPolicyRule> entries = new ArrayList<>(22);
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_064",
            "break_even_tickets_careerexpo",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "CyberDefenseLab_BudgetVarianceLog",
            44,
            5,
            1.0,
            92.4,
            "BudgetVarianceLog_CareerExpo_break_even_tickets_Evt064"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_065",
            "net_surplus_pct_alumnisummit",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "DebateUnion_BudgetVarianceLog",
            73,
            1,
            1.15,
            89.0,
            "BudgetVarianceLog_AlumniSummit_net_surplus_pct_Evt065"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_066",
            "venue_av_commit_founderpitch",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "DesignCollective_BudgetVarianceLog",
            132,
            2,
            1.3,
            92.4,
            "BudgetVarianceLog_FounderPitch_venue_av_commit_Evt066"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_067",
            "catering_per_head_volunteerdrive",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "CloudNativeChapter_BudgetVarianceLog",
            196,
            3,
            1.45,
            88.4,
            "BudgetVarianceLog_VolunteerDrive_catering_per_head_Evt067"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_068",
            "swag_unit_cost_cluborientation",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "EngineeringGuild_BudgetVarianceLog",
            260,
            4,
            1.6,
            83.4,
            "BudgetVarianceLog_ClubOrientation_swag_unit_cost_Evt068"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_069",
            "break_even_tickets_certificationexam",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "CyberDefenseLab_BudgetVarianceLog",
            49,
            5,
            1.75,
            95.9,
            "BudgetVarianceLog_CertificationExam_break_even_tickets_Evt069"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_070",
            "net_surplus_pct_techsymposium",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "DebateUnion_BudgetVarianceLog",
            68,
            1,
            1.9,
            92.4,
            "BudgetVarianceLog_TechSymposium_net_surplus_pct_Evt070"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_071",
            "venue_av_commit_culturalfest",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "DesignCollective_BudgetVarianceLog",
            97,
            2,
            2.05,
            89.0,
            "BudgetVarianceLog_CulturalFest_venue_av_commit_Evt071"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_072",
            "catering_per_head_sportsleague",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "CloudNativeChapter_BudgetVarianceLog",
            156,
            3,
            1.0,
            92.4,
            "BudgetVarianceLog_SportsLeague_catering_per_head_Evt072"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_073",
            "swag_unit_cost_researchcolloquium",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "EngineeringGuild_BudgetVarianceLog",
            220,
            4,
            1.15,
            88.4,
            "BudgetVarianceLog_ResearchColloquium_swag_unit_cost_Evt073"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_074",
            "break_even_tickets_opensourceday",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "CyberDefenseLab_BudgetVarianceLog",
            284,
            5,
            1.3,
            83.4,
            "BudgetVarianceLog_OpenSourceDay_break_even_tickets_Evt074"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_075",
            "net_surplus_pct_keynoteplenary",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "DebateUnion_BudgetVarianceLog",
            73,
            1,
            1.45,
            95.9,
            "BudgetVarianceLog_KeynotePlenary_net_surplus_pct_Evt075"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_076",
            "venue_av_commit_paneldebate",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "DesignCollective_BudgetVarianceLog",
            92,
            2,
            1.6,
            92.4,
            "BudgetVarianceLog_PanelDebate_venue_av_commit_Evt076"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_077",
            "catering_per_head_campushackathon",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "CloudNativeChapter_BudgetVarianceLog",
            121,
            3,
            1.75,
            89.0,
            "BudgetVarianceLog_CampusHackathon_catering_per_head_Evt077"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_078",
            "swag_unit_cost_workshoplab",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "EngineeringGuild_BudgetVarianceLog",
            180,
            4,
            1.9,
            92.4,
            "BudgetVarianceLog_WorkshopLab_swag_unit_cost_Evt078"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_079",
            "break_even_tickets_careerexpo",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "CyberDefenseLab_BudgetVarianceLog",
            244,
            5,
            2.05,
            88.4,
            "BudgetVarianceLog_CareerExpo_break_even_tickets_Evt079"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_080",
            "net_surplus_pct_alumnisummit",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "DebateUnion_BudgetVarianceLog",
            308,
            1,
            1.0,
            83.4,
            "BudgetVarianceLog_AlumniSummit_net_surplus_pct_Evt080"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_081",
            "venue_av_commit_founderpitch",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "DesignCollective_BudgetVarianceLog",
            97,
            2,
            1.15,
            95.9,
            "BudgetVarianceLog_FounderPitch_venue_av_commit_Evt081"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_082",
            "catering_per_head_volunteerdrive",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "CloudNativeChapter_BudgetVarianceLog",
            116,
            3,
            1.3,
            92.4,
            "BudgetVarianceLog_VolunteerDrive_catering_per_head_Evt082"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_083",
            "swag_unit_cost_cluborientation",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "EngineeringGuild_BudgetVarianceLog",
            145,
            4,
            1.45,
            89.0,
            "BudgetVarianceLog_ClubOrientation_swag_unit_cost_Evt083"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_084",
            "break_even_tickets_certificationexam",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "CyberDefenseLab_BudgetVarianceLog",
            120,
            5,
            1.6,
            92.4,
            "BudgetVarianceLog_CertificationExam_break_even_tickets_Evt084"
        ));
        return entries;
    }

    private static List<BudgetVarianceLogPolicyRule> loadStageEpsilonPolicies() {
        List<BudgetVarianceLogPolicyRule> entries = new ArrayList<>(22);
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_085",
            "net_surplus_pct_volunteerdrive",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "DataScienceClub_BudgetVarianceLog",
            244,
            1,
            1.75,
            84.6,
            "BudgetVarianceLog_VolunteerDrive_net_surplus_pct_Evt085"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_086",
            "venue_av_commit_cluborientation",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "AthleticsCouncil_BudgetVarianceLog",
            33,
            2,
            1.9,
            97.0,
            "BudgetVarianceLog_ClubOrientation_venue_av_commit_Evt086"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_087",
            "catering_per_head_certificationexam",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "FinTechForum_BudgetVarianceLog",
            52,
            3,
            2.05,
            93.6,
            "BudgetVarianceLog_CertificationExam_catering_per_head_Evt087"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_088",
            "swag_unit_cost_techsymposium",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "EntrepreneurCell_BudgetVarianceLog",
            81,
            4,
            1.0,
            90.2,
            "BudgetVarianceLog_TechSymposium_swag_unit_cost_Evt088"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_089",
            "break_even_tickets_culturalfest",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "RoboticsSociety_BudgetVarianceLog",
            140,
            5,
            1.15,
            86.4,
            "BudgetVarianceLog_CulturalFest_break_even_tickets_Evt089"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_090",
            "net_surplus_pct_sportsleague",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "DataScienceClub_BudgetVarianceLog",
            204,
            1,
            1.3,
            89.6,
            "BudgetVarianceLog_SportsLeague_net_surplus_pct_Evt090"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_091",
            "venue_av_commit_researchcolloquium",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "AthleticsCouncil_BudgetVarianceLog",
            268,
            2,
            1.45,
            84.6,
            "BudgetVarianceLog_ResearchColloquium_venue_av_commit_Evt091"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_092",
            "catering_per_head_opensourceday",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "FinTechForum_BudgetVarianceLog",
            57,
            3,
            1.6,
            97.0,
            "BudgetVarianceLog_OpenSourceDay_catering_per_head_Evt092"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_093",
            "swag_unit_cost_keynoteplenary",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "EntrepreneurCell_BudgetVarianceLog",
            76,
            4,
            1.75,
            93.6,
            "BudgetVarianceLog_KeynotePlenary_swag_unit_cost_Evt093"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_094",
            "break_even_tickets_paneldebate",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "RoboticsSociety_BudgetVarianceLog",
            105,
            5,
            1.9,
            90.2,
            "BudgetVarianceLog_PanelDebate_break_even_tickets_Evt094"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_095",
            "net_surplus_pct_campushackathon",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "DataScienceClub_BudgetVarianceLog",
            164,
            1,
            2.05,
            86.4,
            "BudgetVarianceLog_CampusHackathon_net_surplus_pct_Evt095"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_096",
            "venue_av_commit_workshoplab",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "AthleticsCouncil_BudgetVarianceLog",
            228,
            2,
            1.0,
            89.6,
            "BudgetVarianceLog_WorkshopLab_venue_av_commit_Evt096"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_097",
            "catering_per_head_careerexpo",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "FinTechForum_BudgetVarianceLog",
            292,
            3,
            1.15,
            84.6,
            "BudgetVarianceLog_CareerExpo_catering_per_head_Evt097"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_098",
            "swag_unit_cost_alumnisummit",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "EntrepreneurCell_BudgetVarianceLog",
            81,
            4,
            1.3,
            97.0,
            "BudgetVarianceLog_AlumniSummit_swag_unit_cost_Evt098"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_099",
            "break_even_tickets_founderpitch",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "RoboticsSociety_BudgetVarianceLog",
            100,
            5,
            1.45,
            93.6,
            "BudgetVarianceLog_FounderPitch_break_even_tickets_Evt099"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_100",
            "net_surplus_pct_volunteerdrive",
            "WS_FANOUT_SHARD_BUDGETVARIANCELOG",
            "DataScienceClub_BudgetVarianceLog",
            129,
            1,
            1.6,
            90.2,
            "BudgetVarianceLog_VolunteerDrive_net_surplus_pct_Evt100"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_venue_av_commit_101",
            "venue_av_commit_cluborientation",
            "BATCH_ASYNC_JOB_BUDGETVARIANCELOG",
            "AthleticsCouncil_BudgetVarianceLog",
            188,
            2,
            1.75,
            86.4,
            "BudgetVarianceLog_ClubOrientation_venue_av_commit_Evt101"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_catering_per_head_102",
            "catering_per_head_certificationexam",
            "SANDBOX_WEBHOOK_BUDGETVARIANCELOG",
            "FinTechForum_BudgetVarianceLog",
            252,
            3,
            1.9,
            89.6,
            "BudgetVarianceLog_CertificationExam_catering_per_head_Evt102"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_swag_unit_cost_103",
            "swag_unit_cost_techsymposium",
            "PDF_RENDER_POOL_BUDGETVARIANCELOG",
            "EntrepreneurCell_BudgetVarianceLog",
            316,
            4,
            2.05,
            84.6,
            "BudgetVarianceLog_TechSymposium_swag_unit_cost_Evt103"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_break_even_tickets_104",
            "break_even_tickets_culturalfest",
            "TX_PESSIMISTIC_BUDGETVARIANCELOG",
            "RoboticsSociety_BudgetVarianceLog",
            105,
            5,
            1.0,
            97.0,
            "BudgetVarianceLog_CulturalFest_break_even_tickets_Evt104"
        ));
        entries.add(new BudgetVarianceLogPolicyRule(
            "es_budget_variance_log_net_surplus_pct_105",
            "net_surplus_pct_sportsleague",
            "INDEX_COVERED_BUDGETVARIANCELOG",
            "DataScienceClub_BudgetVarianceLog",
            40,
            1,
            1.15,
            93.6,
            "BudgetVarianceLog_SportsLeague_net_surplus_pct_Evt105"
        ));
        return entries;
    }

    public double computeBudgetVarianceLogVenueAvCommitSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for BudgetVarianceLog.venue_av_commit");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeBudgetVarianceLogCateringPerHeadSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for BudgetVarianceLog.catering_per_head");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeBudgetVarianceLogSwagUnitCostSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for BudgetVarianceLog.swag_unit_cost");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeBudgetVarianceLogBreakEvenTicketsSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for BudgetVarianceLog.break_even_tickets");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeBudgetVarianceLogNetSurplusPctSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for BudgetVarianceLog.net_surplus_pct");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
