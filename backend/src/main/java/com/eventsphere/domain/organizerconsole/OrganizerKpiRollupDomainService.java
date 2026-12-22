package com.eventsphere.domain.organizerconsole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class OrganizerKpiRollupDomainService {

    public record OrganizerKpiRollupPolicyRule(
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

    public record OrganizerKpiRollupAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<OrganizerKpiRollupPolicyRule> violations
    ) {}

    private final Map<String, OrganizerKpiRollupPolicyRule> policyCatalog = new LinkedHashMap<>();

    public OrganizerKpiRollupDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<OrganizerKpiRollupPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public OrganizerKpiRollupAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<OrganizerKpiRollupPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new OrganizerKpiRollupAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<OrganizerKpiRollupPolicyRule> loadStageAlphaPolicies() {
        List<OrganizerKpiRollupPolicyRule> entries = new ArrayList<>(22);
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_001",
            "gross_net_rev_techsymposium",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "RoboticsSociety_OrganizerKpiRollup",
            44,
            2,
            1.15,
            96.0,
            "OrganizerKpiRollup_TechSymposium_gross_net_rev_Evt001"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_002",
            "active_vs_past_culturalfest",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "DataScienceClub_OrganizerKpiRollup",
            73,
            3,
            1.3,
            92.6,
            "OrganizerKpiRollup_CulturalFest_active_vs_past_Evt002"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_003",
            "checkin_pct_live_sportsleague",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "AthleticsCouncil_OrganizerKpiRollup",
            132,
            4,
            1.45,
            88.8,
            "OrganizerKpiRollup_SportsLeague_checkin_pct_live_Evt003"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_004",
            "volunteer_fulfill_researchcolloquium",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "FinTechForum_OrganizerKpiRollup",
            196,
            5,
            1.6,
            84.8,
            "OrganizerKpiRollup_ResearchColloquium_volunteer_fulfill_Evt004"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_005",
            "csat_nps_mean_opensourceday",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "EntrepreneurCell_OrganizerKpiRollup",
            260,
            1,
            1.75,
            79.8,
            "OrganizerKpiRollup_OpenSourceDay_csat_nps_mean_Evt005"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_006",
            "gross_net_rev_keynoteplenary",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "RoboticsSociety_OrganizerKpiRollup",
            49,
            2,
            1.9,
            97.0,
            "OrganizerKpiRollup_KeynotePlenary_gross_net_rev_Evt006"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_007",
            "active_vs_past_paneldebate",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "DataScienceClub_OrganizerKpiRollup",
            68,
            3,
            2.05,
            96.0,
            "OrganizerKpiRollup_PanelDebate_active_vs_past_Evt007"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_008",
            "checkin_pct_live_campushackathon",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "AthleticsCouncil_OrganizerKpiRollup",
            97,
            4,
            1.0,
            92.6,
            "OrganizerKpiRollup_CampusHackathon_checkin_pct_live_Evt008"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_009",
            "volunteer_fulfill_workshoplab",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "FinTechForum_OrganizerKpiRollup",
            156,
            5,
            1.15,
            88.8,
            "OrganizerKpiRollup_WorkshopLab_volunteer_fulfill_Evt009"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_010",
            "csat_nps_mean_careerexpo",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "EntrepreneurCell_OrganizerKpiRollup",
            220,
            1,
            1.3,
            84.8,
            "OrganizerKpiRollup_CareerExpo_csat_nps_mean_Evt010"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_011",
            "gross_net_rev_alumnisummit",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "RoboticsSociety_OrganizerKpiRollup",
            284,
            2,
            1.45,
            79.8,
            "OrganizerKpiRollup_AlumniSummit_gross_net_rev_Evt011"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_012",
            "active_vs_past_founderpitch",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "DataScienceClub_OrganizerKpiRollup",
            73,
            3,
            1.6,
            97.0,
            "OrganizerKpiRollup_FounderPitch_active_vs_past_Evt012"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_013",
            "checkin_pct_live_volunteerdrive",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "AthleticsCouncil_OrganizerKpiRollup",
            92,
            4,
            1.75,
            96.0,
            "OrganizerKpiRollup_VolunteerDrive_checkin_pct_live_Evt013"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_014",
            "volunteer_fulfill_cluborientation",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "FinTechForum_OrganizerKpiRollup",
            121,
            5,
            1.9,
            92.6,
            "OrganizerKpiRollup_ClubOrientation_volunteer_fulfill_Evt014"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_015",
            "csat_nps_mean_certificationexam",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "EntrepreneurCell_OrganizerKpiRollup",
            180,
            1,
            2.05,
            88.8,
            "OrganizerKpiRollup_CertificationExam_csat_nps_mean_Evt015"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_016",
            "gross_net_rev_techsymposium",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "RoboticsSociety_OrganizerKpiRollup",
            244,
            2,
            1.0,
            84.8,
            "OrganizerKpiRollup_TechSymposium_gross_net_rev_Evt016"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_017",
            "active_vs_past_culturalfest",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "DataScienceClub_OrganizerKpiRollup",
            308,
            3,
            1.15,
            79.8,
            "OrganizerKpiRollup_CulturalFest_active_vs_past_Evt017"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_018",
            "checkin_pct_live_sportsleague",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "AthleticsCouncil_OrganizerKpiRollup",
            97,
            4,
            1.3,
            97.0,
            "OrganizerKpiRollup_SportsLeague_checkin_pct_live_Evt018"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_019",
            "volunteer_fulfill_researchcolloquium",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "FinTechForum_OrganizerKpiRollup",
            116,
            5,
            1.45,
            96.0,
            "OrganizerKpiRollup_ResearchColloquium_volunteer_fulfill_Evt019"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_020",
            "csat_nps_mean_opensourceday",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "EntrepreneurCell_OrganizerKpiRollup",
            145,
            1,
            1.6,
            92.6,
            "OrganizerKpiRollup_OpenSourceDay_csat_nps_mean_Evt020"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_021",
            "gross_net_rev_keynoteplenary",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "RoboticsSociety_OrganizerKpiRollup",
            120,
            2,
            1.75,
            88.8,
            "OrganizerKpiRollup_KeynotePlenary_gross_net_rev_Evt021"
        ));
        return entries;
    }

    private static List<OrganizerKpiRollupPolicyRule> loadStageBetaPolicies() {
        List<OrganizerKpiRollupPolicyRule> entries = new ArrayList<>(22);
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_022",
            "active_vs_past_researchcolloquium",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "DesignCollective_OrganizerKpiRollup",
            244,
            3,
            1.9,
            81.0,
            "OrganizerKpiRollup_ResearchColloquium_active_vs_past_Evt022"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_023",
            "checkin_pct_live_opensourceday",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "CloudNativeChapter_OrganizerKpiRollup",
            33,
            4,
            2.05,
            93.5,
            "OrganizerKpiRollup_OpenSourceDay_checkin_pct_live_Evt023"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_024",
            "volunteer_fulfill_keynoteplenary",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "EngineeringGuild_OrganizerKpiRollup",
            52,
            5,
            1.0,
            97.0,
            "OrganizerKpiRollup_KeynotePlenary_volunteer_fulfill_Evt024"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_025",
            "csat_nps_mean_paneldebate",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "CyberDefenseLab_OrganizerKpiRollup",
            81,
            1,
            1.15,
            93.8,
            "OrganizerKpiRollup_PanelDebate_csat_nps_mean_Evt025"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_026",
            "gross_net_rev_campushackathon",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "DebateUnion_OrganizerKpiRollup",
            140,
            2,
            1.3,
            90.0,
            "OrganizerKpiRollup_CampusHackathon_gross_net_rev_Evt026"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_027",
            "active_vs_past_workshoplab",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "DesignCollective_OrganizerKpiRollup",
            204,
            3,
            1.45,
            86.0,
            "OrganizerKpiRollup_WorkshopLab_active_vs_past_Evt027"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_028",
            "checkin_pct_live_careerexpo",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "CloudNativeChapter_OrganizerKpiRollup",
            268,
            4,
            1.6,
            81.0,
            "OrganizerKpiRollup_CareerExpo_checkin_pct_live_Evt028"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_029",
            "volunteer_fulfill_alumnisummit",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "EngineeringGuild_OrganizerKpiRollup",
            57,
            5,
            1.75,
            93.5,
            "OrganizerKpiRollup_AlumniSummit_volunteer_fulfill_Evt029"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_030",
            "csat_nps_mean_founderpitch",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "CyberDefenseLab_OrganizerKpiRollup",
            76,
            1,
            1.9,
            97.0,
            "OrganizerKpiRollup_FounderPitch_csat_nps_mean_Evt030"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_031",
            "gross_net_rev_volunteerdrive",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "DebateUnion_OrganizerKpiRollup",
            105,
            2,
            2.05,
            93.8,
            "OrganizerKpiRollup_VolunteerDrive_gross_net_rev_Evt031"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_032",
            "active_vs_past_cluborientation",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "DesignCollective_OrganizerKpiRollup",
            164,
            3,
            1.0,
            90.0,
            "OrganizerKpiRollup_ClubOrientation_active_vs_past_Evt032"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_033",
            "checkin_pct_live_certificationexam",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "CloudNativeChapter_OrganizerKpiRollup",
            228,
            4,
            1.15,
            86.0,
            "OrganizerKpiRollup_CertificationExam_checkin_pct_live_Evt033"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_034",
            "volunteer_fulfill_techsymposium",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "EngineeringGuild_OrganizerKpiRollup",
            292,
            5,
            1.3,
            81.0,
            "OrganizerKpiRollup_TechSymposium_volunteer_fulfill_Evt034"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_035",
            "csat_nps_mean_culturalfest",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "CyberDefenseLab_OrganizerKpiRollup",
            81,
            1,
            1.45,
            93.5,
            "OrganizerKpiRollup_CulturalFest_csat_nps_mean_Evt035"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_036",
            "gross_net_rev_sportsleague",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "DebateUnion_OrganizerKpiRollup",
            100,
            2,
            1.6,
            97.0,
            "OrganizerKpiRollup_SportsLeague_gross_net_rev_Evt036"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_037",
            "active_vs_past_researchcolloquium",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "DesignCollective_OrganizerKpiRollup",
            129,
            3,
            1.75,
            93.8,
            "OrganizerKpiRollup_ResearchColloquium_active_vs_past_Evt037"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_038",
            "checkin_pct_live_opensourceday",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "CloudNativeChapter_OrganizerKpiRollup",
            188,
            4,
            1.9,
            90.0,
            "OrganizerKpiRollup_OpenSourceDay_checkin_pct_live_Evt038"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_039",
            "volunteer_fulfill_keynoteplenary",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "EngineeringGuild_OrganizerKpiRollup",
            252,
            5,
            2.05,
            86.0,
            "OrganizerKpiRollup_KeynotePlenary_volunteer_fulfill_Evt039"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_040",
            "csat_nps_mean_paneldebate",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "CyberDefenseLab_OrganizerKpiRollup",
            316,
            1,
            1.0,
            81.0,
            "OrganizerKpiRollup_PanelDebate_csat_nps_mean_Evt040"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_041",
            "gross_net_rev_campushackathon",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "DebateUnion_OrganizerKpiRollup",
            105,
            2,
            1.15,
            93.5,
            "OrganizerKpiRollup_CampusHackathon_gross_net_rev_Evt041"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_042",
            "active_vs_past_workshoplab",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "DesignCollective_OrganizerKpiRollup",
            40,
            3,
            1.3,
            97.0,
            "OrganizerKpiRollup_WorkshopLab_active_vs_past_Evt042"
        ));
        return entries;
    }

    private static List<OrganizerKpiRollupPolicyRule> loadStageGammaPolicies() {
        List<OrganizerKpiRollupPolicyRule> entries = new ArrayList<>(22);
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_043",
            "checkin_pct_live_paneldebate",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "FinTechForum_OrganizerKpiRollup",
            124,
            4,
            1.45,
            91.2,
            "OrganizerKpiRollup_PanelDebate_checkin_pct_live_Evt043"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_044",
            "volunteer_fulfill_campushackathon",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "EntrepreneurCell_OrganizerKpiRollup",
            188,
            5,
            1.6,
            87.2,
            "OrganizerKpiRollup_CampusHackathon_volunteer_fulfill_Evt044"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_045",
            "csat_nps_mean_workshoplab",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "RoboticsSociety_OrganizerKpiRollup",
            252,
            1,
            1.75,
            82.2,
            "OrganizerKpiRollup_WorkshopLab_csat_nps_mean_Evt045"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_046",
            "gross_net_rev_careerexpo",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "DataScienceClub_OrganizerKpiRollup",
            41,
            2,
            1.9,
            94.7,
            "OrganizerKpiRollup_CareerExpo_gross_net_rev_Evt046"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_047",
            "active_vs_past_alumnisummit",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "AthleticsCouncil_OrganizerKpiRollup",
            60,
            3,
            2.05,
            91.2,
            "OrganizerKpiRollup_AlumniSummit_active_vs_past_Evt047"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_048",
            "checkin_pct_live_founderpitch",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "FinTechForum_OrganizerKpiRollup",
            89,
            4,
            1.0,
            95.0,
            "OrganizerKpiRollup_FounderPitch_checkin_pct_live_Evt048"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_049",
            "volunteer_fulfill_volunteerdrive",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "EntrepreneurCell_OrganizerKpiRollup",
            148,
            5,
            1.15,
            91.2,
            "OrganizerKpiRollup_VolunteerDrive_volunteer_fulfill_Evt049"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_050",
            "csat_nps_mean_cluborientation",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "RoboticsSociety_OrganizerKpiRollup",
            212,
            1,
            1.3,
            87.2,
            "OrganizerKpiRollup_ClubOrientation_csat_nps_mean_Evt050"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_051",
            "gross_net_rev_certificationexam",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "DataScienceClub_OrganizerKpiRollup",
            276,
            2,
            1.45,
            82.2,
            "OrganizerKpiRollup_CertificationExam_gross_net_rev_Evt051"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_052",
            "active_vs_past_techsymposium",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "AthleticsCouncil_OrganizerKpiRollup",
            65,
            3,
            1.6,
            94.7,
            "OrganizerKpiRollup_TechSymposium_active_vs_past_Evt052"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_053",
            "checkin_pct_live_culturalfest",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "FinTechForum_OrganizerKpiRollup",
            84,
            4,
            1.75,
            91.2,
            "OrganizerKpiRollup_CulturalFest_checkin_pct_live_Evt053"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_054",
            "volunteer_fulfill_sportsleague",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "EntrepreneurCell_OrganizerKpiRollup",
            113,
            5,
            1.9,
            95.0,
            "OrganizerKpiRollup_SportsLeague_volunteer_fulfill_Evt054"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_055",
            "csat_nps_mean_researchcolloquium",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "RoboticsSociety_OrganizerKpiRollup",
            172,
            1,
            2.05,
            91.2,
            "OrganizerKpiRollup_ResearchColloquium_csat_nps_mean_Evt055"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_056",
            "gross_net_rev_opensourceday",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "DataScienceClub_OrganizerKpiRollup",
            236,
            2,
            1.0,
            87.2,
            "OrganizerKpiRollup_OpenSourceDay_gross_net_rev_Evt056"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_057",
            "active_vs_past_keynoteplenary",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "AthleticsCouncil_OrganizerKpiRollup",
            300,
            3,
            1.15,
            82.2,
            "OrganizerKpiRollup_KeynotePlenary_active_vs_past_Evt057"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_058",
            "checkin_pct_live_paneldebate",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "FinTechForum_OrganizerKpiRollup",
            89,
            4,
            1.3,
            94.7,
            "OrganizerKpiRollup_PanelDebate_checkin_pct_live_Evt058"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_059",
            "volunteer_fulfill_campushackathon",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "EntrepreneurCell_OrganizerKpiRollup",
            108,
            5,
            1.45,
            91.2,
            "OrganizerKpiRollup_CampusHackathon_volunteer_fulfill_Evt059"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_060",
            "csat_nps_mean_workshoplab",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "RoboticsSociety_OrganizerKpiRollup",
            137,
            1,
            1.6,
            95.0,
            "OrganizerKpiRollup_WorkshopLab_csat_nps_mean_Evt060"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_061",
            "gross_net_rev_careerexpo",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "DataScienceClub_OrganizerKpiRollup",
            196,
            2,
            1.75,
            91.2,
            "OrganizerKpiRollup_CareerExpo_gross_net_rev_Evt061"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_062",
            "active_vs_past_alumnisummit",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "AthleticsCouncil_OrganizerKpiRollup",
            260,
            3,
            1.9,
            87.2,
            "OrganizerKpiRollup_AlumniSummit_active_vs_past_Evt062"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_063",
            "checkin_pct_live_founderpitch",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "FinTechForum_OrganizerKpiRollup",
            240,
            4,
            2.05,
            82.2,
            "OrganizerKpiRollup_FounderPitch_checkin_pct_live_Evt063"
        ));
        return entries;
    }

    private static List<OrganizerKpiRollupPolicyRule> loadStageDeltaPolicies() {
        List<OrganizerKpiRollupPolicyRule> entries = new ArrayList<>(22);
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_064",
            "volunteer_fulfill_careerexpo",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "CyberDefenseLab_OrganizerKpiRollup",
            44,
            5,
            1.0,
            92.4,
            "OrganizerKpiRollup_CareerExpo_volunteer_fulfill_Evt064"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_065",
            "csat_nps_mean_alumnisummit",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "DebateUnion_OrganizerKpiRollup",
            73,
            1,
            1.15,
            89.0,
            "OrganizerKpiRollup_AlumniSummit_csat_nps_mean_Evt065"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_066",
            "gross_net_rev_founderpitch",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "DesignCollective_OrganizerKpiRollup",
            132,
            2,
            1.3,
            92.4,
            "OrganizerKpiRollup_FounderPitch_gross_net_rev_Evt066"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_067",
            "active_vs_past_volunteerdrive",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "CloudNativeChapter_OrganizerKpiRollup",
            196,
            3,
            1.45,
            88.4,
            "OrganizerKpiRollup_VolunteerDrive_active_vs_past_Evt067"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_068",
            "checkin_pct_live_cluborientation",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "EngineeringGuild_OrganizerKpiRollup",
            260,
            4,
            1.6,
            83.4,
            "OrganizerKpiRollup_ClubOrientation_checkin_pct_live_Evt068"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_069",
            "volunteer_fulfill_certificationexam",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "CyberDefenseLab_OrganizerKpiRollup",
            49,
            5,
            1.75,
            95.9,
            "OrganizerKpiRollup_CertificationExam_volunteer_fulfill_Evt069"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_070",
            "csat_nps_mean_techsymposium",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "DebateUnion_OrganizerKpiRollup",
            68,
            1,
            1.9,
            92.4,
            "OrganizerKpiRollup_TechSymposium_csat_nps_mean_Evt070"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_071",
            "gross_net_rev_culturalfest",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "DesignCollective_OrganizerKpiRollup",
            97,
            2,
            2.05,
            89.0,
            "OrganizerKpiRollup_CulturalFest_gross_net_rev_Evt071"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_072",
            "active_vs_past_sportsleague",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "CloudNativeChapter_OrganizerKpiRollup",
            156,
            3,
            1.0,
            92.4,
            "OrganizerKpiRollup_SportsLeague_active_vs_past_Evt072"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_073",
            "checkin_pct_live_researchcolloquium",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "EngineeringGuild_OrganizerKpiRollup",
            220,
            4,
            1.15,
            88.4,
            "OrganizerKpiRollup_ResearchColloquium_checkin_pct_live_Evt073"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_074",
            "volunteer_fulfill_opensourceday",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "CyberDefenseLab_OrganizerKpiRollup",
            284,
            5,
            1.3,
            83.4,
            "OrganizerKpiRollup_OpenSourceDay_volunteer_fulfill_Evt074"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_075",
            "csat_nps_mean_keynoteplenary",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "DebateUnion_OrganizerKpiRollup",
            73,
            1,
            1.45,
            95.9,
            "OrganizerKpiRollup_KeynotePlenary_csat_nps_mean_Evt075"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_076",
            "gross_net_rev_paneldebate",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "DesignCollective_OrganizerKpiRollup",
            92,
            2,
            1.6,
            92.4,
            "OrganizerKpiRollup_PanelDebate_gross_net_rev_Evt076"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_077",
            "active_vs_past_campushackathon",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "CloudNativeChapter_OrganizerKpiRollup",
            121,
            3,
            1.75,
            89.0,
            "OrganizerKpiRollup_CampusHackathon_active_vs_past_Evt077"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_078",
            "checkin_pct_live_workshoplab",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "EngineeringGuild_OrganizerKpiRollup",
            180,
            4,
            1.9,
            92.4,
            "OrganizerKpiRollup_WorkshopLab_checkin_pct_live_Evt078"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_079",
            "volunteer_fulfill_careerexpo",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "CyberDefenseLab_OrganizerKpiRollup",
            244,
            5,
            2.05,
            88.4,
            "OrganizerKpiRollup_CareerExpo_volunteer_fulfill_Evt079"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_080",
            "csat_nps_mean_alumnisummit",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "DebateUnion_OrganizerKpiRollup",
            308,
            1,
            1.0,
            83.4,
            "OrganizerKpiRollup_AlumniSummit_csat_nps_mean_Evt080"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_081",
            "gross_net_rev_founderpitch",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "DesignCollective_OrganizerKpiRollup",
            97,
            2,
            1.15,
            95.9,
            "OrganizerKpiRollup_FounderPitch_gross_net_rev_Evt081"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_082",
            "active_vs_past_volunteerdrive",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "CloudNativeChapter_OrganizerKpiRollup",
            116,
            3,
            1.3,
            92.4,
            "OrganizerKpiRollup_VolunteerDrive_active_vs_past_Evt082"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_083",
            "checkin_pct_live_cluborientation",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "EngineeringGuild_OrganizerKpiRollup",
            145,
            4,
            1.45,
            89.0,
            "OrganizerKpiRollup_ClubOrientation_checkin_pct_live_Evt083"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_084",
            "volunteer_fulfill_certificationexam",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "CyberDefenseLab_OrganizerKpiRollup",
            120,
            5,
            1.6,
            92.4,
            "OrganizerKpiRollup_CertificationExam_volunteer_fulfill_Evt084"
        ));
        return entries;
    }

    private static List<OrganizerKpiRollupPolicyRule> loadStageEpsilonPolicies() {
        List<OrganizerKpiRollupPolicyRule> entries = new ArrayList<>(22);
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_085",
            "csat_nps_mean_volunteerdrive",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "DataScienceClub_OrganizerKpiRollup",
            244,
            1,
            1.75,
            84.6,
            "OrganizerKpiRollup_VolunteerDrive_csat_nps_mean_Evt085"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_086",
            "gross_net_rev_cluborientation",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "AthleticsCouncil_OrganizerKpiRollup",
            33,
            2,
            1.9,
            97.0,
            "OrganizerKpiRollup_ClubOrientation_gross_net_rev_Evt086"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_087",
            "active_vs_past_certificationexam",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "FinTechForum_OrganizerKpiRollup",
            52,
            3,
            2.05,
            93.6,
            "OrganizerKpiRollup_CertificationExam_active_vs_past_Evt087"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_088",
            "checkin_pct_live_techsymposium",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "EntrepreneurCell_OrganizerKpiRollup",
            81,
            4,
            1.0,
            90.2,
            "OrganizerKpiRollup_TechSymposium_checkin_pct_live_Evt088"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_089",
            "volunteer_fulfill_culturalfest",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "RoboticsSociety_OrganizerKpiRollup",
            140,
            5,
            1.15,
            86.4,
            "OrganizerKpiRollup_CulturalFest_volunteer_fulfill_Evt089"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_090",
            "csat_nps_mean_sportsleague",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "DataScienceClub_OrganizerKpiRollup",
            204,
            1,
            1.3,
            89.6,
            "OrganizerKpiRollup_SportsLeague_csat_nps_mean_Evt090"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_091",
            "gross_net_rev_researchcolloquium",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "AthleticsCouncil_OrganizerKpiRollup",
            268,
            2,
            1.45,
            84.6,
            "OrganizerKpiRollup_ResearchColloquium_gross_net_rev_Evt091"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_092",
            "active_vs_past_opensourceday",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "FinTechForum_OrganizerKpiRollup",
            57,
            3,
            1.6,
            97.0,
            "OrganizerKpiRollup_OpenSourceDay_active_vs_past_Evt092"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_093",
            "checkin_pct_live_keynoteplenary",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "EntrepreneurCell_OrganizerKpiRollup",
            76,
            4,
            1.75,
            93.6,
            "OrganizerKpiRollup_KeynotePlenary_checkin_pct_live_Evt093"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_094",
            "volunteer_fulfill_paneldebate",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "RoboticsSociety_OrganizerKpiRollup",
            105,
            5,
            1.9,
            90.2,
            "OrganizerKpiRollup_PanelDebate_volunteer_fulfill_Evt094"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_095",
            "csat_nps_mean_campushackathon",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "DataScienceClub_OrganizerKpiRollup",
            164,
            1,
            2.05,
            86.4,
            "OrganizerKpiRollup_CampusHackathon_csat_nps_mean_Evt095"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_096",
            "gross_net_rev_workshoplab",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "AthleticsCouncil_OrganizerKpiRollup",
            228,
            2,
            1.0,
            89.6,
            "OrganizerKpiRollup_WorkshopLab_gross_net_rev_Evt096"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_097",
            "active_vs_past_careerexpo",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "FinTechForum_OrganizerKpiRollup",
            292,
            3,
            1.15,
            84.6,
            "OrganizerKpiRollup_CareerExpo_active_vs_past_Evt097"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_098",
            "checkin_pct_live_alumnisummit",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "EntrepreneurCell_OrganizerKpiRollup",
            81,
            4,
            1.3,
            97.0,
            "OrganizerKpiRollup_AlumniSummit_checkin_pct_live_Evt098"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_099",
            "volunteer_fulfill_founderpitch",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "RoboticsSociety_OrganizerKpiRollup",
            100,
            5,
            1.45,
            93.6,
            "OrganizerKpiRollup_FounderPitch_volunteer_fulfill_Evt099"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_100",
            "csat_nps_mean_volunteerdrive",
            "WS_FANOUT_SHARD_ORGANIZERKPIROLLUP",
            "DataScienceClub_OrganizerKpiRollup",
            129,
            1,
            1.6,
            90.2,
            "OrganizerKpiRollup_VolunteerDrive_csat_nps_mean_Evt100"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_gross_net_rev_101",
            "gross_net_rev_cluborientation",
            "BATCH_ASYNC_JOB_ORGANIZERKPIROLLUP",
            "AthleticsCouncil_OrganizerKpiRollup",
            188,
            2,
            1.75,
            86.4,
            "OrganizerKpiRollup_ClubOrientation_gross_net_rev_Evt101"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_active_vs_past_102",
            "active_vs_past_certificationexam",
            "SANDBOX_WEBHOOK_ORGANIZERKPIROLLUP",
            "FinTechForum_OrganizerKpiRollup",
            252,
            3,
            1.9,
            89.6,
            "OrganizerKpiRollup_CertificationExam_active_vs_past_Evt102"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_checkin_pct_live_103",
            "checkin_pct_live_techsymposium",
            "PDF_RENDER_POOL_ORGANIZERKPIROLLUP",
            "EntrepreneurCell_OrganizerKpiRollup",
            316,
            4,
            2.05,
            84.6,
            "OrganizerKpiRollup_TechSymposium_checkin_pct_live_Evt103"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_volunteer_fulfill_104",
            "volunteer_fulfill_culturalfest",
            "TX_PESSIMISTIC_ORGANIZERKPIROLLUP",
            "RoboticsSociety_OrganizerKpiRollup",
            105,
            5,
            1.0,
            97.0,
            "OrganizerKpiRollup_CulturalFest_volunteer_fulfill_Evt104"
        ));
        entries.add(new OrganizerKpiRollupPolicyRule(
            "es_organizer_kpi_rollup_csat_nps_mean_105",
            "csat_nps_mean_sportsleague",
            "INDEX_COVERED_ORGANIZERKPIROLLUP",
            "DataScienceClub_OrganizerKpiRollup",
            40,
            1,
            1.15,
            93.6,
            "OrganizerKpiRollup_SportsLeague_csat_nps_mean_Evt105"
        ));
        return entries;
    }

    public double computeOrganizerKpiRollupGrossNetRevSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for OrganizerKpiRollup.gross_net_rev");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeOrganizerKpiRollupActiveVsPastSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for OrganizerKpiRollup.active_vs_past");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeOrganizerKpiRollupCheckinPctLiveSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for OrganizerKpiRollup.checkin_pct_live");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeOrganizerKpiRollupVolunteerFulfillSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for OrganizerKpiRollup.volunteer_fulfill");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeOrganizerKpiRollupCsatNpsMeanSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for OrganizerKpiRollup.csat_nps_mean");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
