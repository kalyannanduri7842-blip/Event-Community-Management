package com.eventsphere.domain.reliabilitysre;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TelemetryCardinalityDomainService {

    public record TelemetryCardinalityPolicyRule(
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

    public record TelemetryCardinalityAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<TelemetryCardinalityPolicyRule> violations
    ) {}

    private final Map<String, TelemetryCardinalityPolicyRule> policyCatalog = new LinkedHashMap<>();

    public TelemetryCardinalityDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<TelemetryCardinalityPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public TelemetryCardinalityAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<TelemetryCardinalityPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new TelemetryCardinalityAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<TelemetryCardinalityPolicyRule> loadStageAlphaPolicies() {
        List<TelemetryCardinalityPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_001",
            "label_bound_100_techsymposium",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "RoboticsSociety_TelemetryCardinality",
            44,
            2,
            1.15,
            96.0,
            "TelemetryCardinality_TechSymposium_label_bound_100_Evt001"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_002",
            "quantile_p95_p99_culturalfest",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "DataScienceClub_TelemetryCardinality",
            73,
            3,
            1.3,
            92.6,
            "TelemetryCardinality_CulturalFest_quantile_p95_p99_Evt002"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_003",
            "span_sampling_pct_sportsleague",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "AthleticsCouncil_TelemetryCardinality",
            132,
            4,
            1.45,
            88.8,
            "TelemetryCardinality_SportsLeague_span_sampling_pct_Evt003"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_004",
            "pii_log_scrubber_researchcolloquium",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "FinTechForum_TelemetryCardinality",
            196,
            5,
            1.6,
            84.8,
            "TelemetryCardinality_ResearchColloquium_pii_log_scrubber_Evt004"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_005",
            "heap_gc_budget_opensourceday",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "EntrepreneurCell_TelemetryCardinality",
            260,
            1,
            1.75,
            79.8,
            "TelemetryCardinality_OpenSourceDay_heap_gc_budget_Evt005"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_006",
            "label_bound_100_keynoteplenary",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "RoboticsSociety_TelemetryCardinality",
            49,
            2,
            1.9,
            97.0,
            "TelemetryCardinality_KeynotePlenary_label_bound_100_Evt006"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_007",
            "quantile_p95_p99_paneldebate",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "DataScienceClub_TelemetryCardinality",
            68,
            3,
            2.05,
            96.0,
            "TelemetryCardinality_PanelDebate_quantile_p95_p99_Evt007"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_008",
            "span_sampling_pct_campushackathon",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "AthleticsCouncil_TelemetryCardinality",
            97,
            4,
            1.0,
            92.6,
            "TelemetryCardinality_CampusHackathon_span_sampling_pct_Evt008"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_009",
            "pii_log_scrubber_workshoplab",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "FinTechForum_TelemetryCardinality",
            156,
            5,
            1.15,
            88.8,
            "TelemetryCardinality_WorkshopLab_pii_log_scrubber_Evt009"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_010",
            "heap_gc_budget_careerexpo",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "EntrepreneurCell_TelemetryCardinality",
            220,
            1,
            1.3,
            84.8,
            "TelemetryCardinality_CareerExpo_heap_gc_budget_Evt010"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_011",
            "label_bound_100_alumnisummit",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "RoboticsSociety_TelemetryCardinality",
            284,
            2,
            1.45,
            79.8,
            "TelemetryCardinality_AlumniSummit_label_bound_100_Evt011"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_012",
            "quantile_p95_p99_founderpitch",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "DataScienceClub_TelemetryCardinality",
            73,
            3,
            1.6,
            97.0,
            "TelemetryCardinality_FounderPitch_quantile_p95_p99_Evt012"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_013",
            "span_sampling_pct_volunteerdrive",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "AthleticsCouncil_TelemetryCardinality",
            92,
            4,
            1.75,
            96.0,
            "TelemetryCardinality_VolunteerDrive_span_sampling_pct_Evt013"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_014",
            "pii_log_scrubber_cluborientation",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "FinTechForum_TelemetryCardinality",
            121,
            5,
            1.9,
            92.6,
            "TelemetryCardinality_ClubOrientation_pii_log_scrubber_Evt014"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_015",
            "heap_gc_budget_certificationexam",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "EntrepreneurCell_TelemetryCardinality",
            180,
            1,
            2.05,
            88.8,
            "TelemetryCardinality_CertificationExam_heap_gc_budget_Evt015"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_016",
            "label_bound_100_techsymposium",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "RoboticsSociety_TelemetryCardinality",
            244,
            2,
            1.0,
            84.8,
            "TelemetryCardinality_TechSymposium_label_bound_100_Evt016"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_017",
            "quantile_p95_p99_culturalfest",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "DataScienceClub_TelemetryCardinality",
            308,
            3,
            1.15,
            79.8,
            "TelemetryCardinality_CulturalFest_quantile_p95_p99_Evt017"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_018",
            "span_sampling_pct_sportsleague",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "AthleticsCouncil_TelemetryCardinality",
            97,
            4,
            1.3,
            97.0,
            "TelemetryCardinality_SportsLeague_span_sampling_pct_Evt018"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_019",
            "pii_log_scrubber_researchcolloquium",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "FinTechForum_TelemetryCardinality",
            116,
            5,
            1.45,
            96.0,
            "TelemetryCardinality_ResearchColloquium_pii_log_scrubber_Evt019"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_020",
            "heap_gc_budget_opensourceday",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "EntrepreneurCell_TelemetryCardinality",
            145,
            1,
            1.6,
            92.6,
            "TelemetryCardinality_OpenSourceDay_heap_gc_budget_Evt020"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_021",
            "label_bound_100_keynoteplenary",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "RoboticsSociety_TelemetryCardinality",
            120,
            2,
            1.75,
            88.8,
            "TelemetryCardinality_KeynotePlenary_label_bound_100_Evt021"
        ));
        return entries;
    }

    private static List<TelemetryCardinalityPolicyRule> loadStageBetaPolicies() {
        List<TelemetryCardinalityPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_022",
            "quantile_p95_p99_researchcolloquium",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "DesignCollective_TelemetryCardinality",
            244,
            3,
            1.9,
            81.0,
            "TelemetryCardinality_ResearchColloquium_quantile_p95_p99_Evt022"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_023",
            "span_sampling_pct_opensourceday",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "CloudNativeChapter_TelemetryCardinality",
            33,
            4,
            2.05,
            93.5,
            "TelemetryCardinality_OpenSourceDay_span_sampling_pct_Evt023"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_024",
            "pii_log_scrubber_keynoteplenary",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "EngineeringGuild_TelemetryCardinality",
            52,
            5,
            1.0,
            97.0,
            "TelemetryCardinality_KeynotePlenary_pii_log_scrubber_Evt024"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_025",
            "heap_gc_budget_paneldebate",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "CyberDefenseLab_TelemetryCardinality",
            81,
            1,
            1.15,
            93.8,
            "TelemetryCardinality_PanelDebate_heap_gc_budget_Evt025"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_026",
            "label_bound_100_campushackathon",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "DebateUnion_TelemetryCardinality",
            140,
            2,
            1.3,
            90.0,
            "TelemetryCardinality_CampusHackathon_label_bound_100_Evt026"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_027",
            "quantile_p95_p99_workshoplab",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "DesignCollective_TelemetryCardinality",
            204,
            3,
            1.45,
            86.0,
            "TelemetryCardinality_WorkshopLab_quantile_p95_p99_Evt027"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_028",
            "span_sampling_pct_careerexpo",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "CloudNativeChapter_TelemetryCardinality",
            268,
            4,
            1.6,
            81.0,
            "TelemetryCardinality_CareerExpo_span_sampling_pct_Evt028"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_029",
            "pii_log_scrubber_alumnisummit",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "EngineeringGuild_TelemetryCardinality",
            57,
            5,
            1.75,
            93.5,
            "TelemetryCardinality_AlumniSummit_pii_log_scrubber_Evt029"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_030",
            "heap_gc_budget_founderpitch",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "CyberDefenseLab_TelemetryCardinality",
            76,
            1,
            1.9,
            97.0,
            "TelemetryCardinality_FounderPitch_heap_gc_budget_Evt030"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_031",
            "label_bound_100_volunteerdrive",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "DebateUnion_TelemetryCardinality",
            105,
            2,
            2.05,
            93.8,
            "TelemetryCardinality_VolunteerDrive_label_bound_100_Evt031"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_032",
            "quantile_p95_p99_cluborientation",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "DesignCollective_TelemetryCardinality",
            164,
            3,
            1.0,
            90.0,
            "TelemetryCardinality_ClubOrientation_quantile_p95_p99_Evt032"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_033",
            "span_sampling_pct_certificationexam",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "CloudNativeChapter_TelemetryCardinality",
            228,
            4,
            1.15,
            86.0,
            "TelemetryCardinality_CertificationExam_span_sampling_pct_Evt033"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_034",
            "pii_log_scrubber_techsymposium",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "EngineeringGuild_TelemetryCardinality",
            292,
            5,
            1.3,
            81.0,
            "TelemetryCardinality_TechSymposium_pii_log_scrubber_Evt034"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_035",
            "heap_gc_budget_culturalfest",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "CyberDefenseLab_TelemetryCardinality",
            81,
            1,
            1.45,
            93.5,
            "TelemetryCardinality_CulturalFest_heap_gc_budget_Evt035"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_036",
            "label_bound_100_sportsleague",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "DebateUnion_TelemetryCardinality",
            100,
            2,
            1.6,
            97.0,
            "TelemetryCardinality_SportsLeague_label_bound_100_Evt036"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_037",
            "quantile_p95_p99_researchcolloquium",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "DesignCollective_TelemetryCardinality",
            129,
            3,
            1.75,
            93.8,
            "TelemetryCardinality_ResearchColloquium_quantile_p95_p99_Evt037"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_038",
            "span_sampling_pct_opensourceday",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "CloudNativeChapter_TelemetryCardinality",
            188,
            4,
            1.9,
            90.0,
            "TelemetryCardinality_OpenSourceDay_span_sampling_pct_Evt038"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_039",
            "pii_log_scrubber_keynoteplenary",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "EngineeringGuild_TelemetryCardinality",
            252,
            5,
            2.05,
            86.0,
            "TelemetryCardinality_KeynotePlenary_pii_log_scrubber_Evt039"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_040",
            "heap_gc_budget_paneldebate",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "CyberDefenseLab_TelemetryCardinality",
            316,
            1,
            1.0,
            81.0,
            "TelemetryCardinality_PanelDebate_heap_gc_budget_Evt040"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_041",
            "label_bound_100_campushackathon",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "DebateUnion_TelemetryCardinality",
            105,
            2,
            1.15,
            93.5,
            "TelemetryCardinality_CampusHackathon_label_bound_100_Evt041"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_042",
            "quantile_p95_p99_workshoplab",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "DesignCollective_TelemetryCardinality",
            40,
            3,
            1.3,
            97.0,
            "TelemetryCardinality_WorkshopLab_quantile_p95_p99_Evt042"
        ));
        return entries;
    }

    private static List<TelemetryCardinalityPolicyRule> loadStageGammaPolicies() {
        List<TelemetryCardinalityPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_043",
            "span_sampling_pct_paneldebate",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "FinTechForum_TelemetryCardinality",
            124,
            4,
            1.45,
            91.2,
            "TelemetryCardinality_PanelDebate_span_sampling_pct_Evt043"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_044",
            "pii_log_scrubber_campushackathon",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "EntrepreneurCell_TelemetryCardinality",
            188,
            5,
            1.6,
            87.2,
            "TelemetryCardinality_CampusHackathon_pii_log_scrubber_Evt044"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_045",
            "heap_gc_budget_workshoplab",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "RoboticsSociety_TelemetryCardinality",
            252,
            1,
            1.75,
            82.2,
            "TelemetryCardinality_WorkshopLab_heap_gc_budget_Evt045"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_046",
            "label_bound_100_careerexpo",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "DataScienceClub_TelemetryCardinality",
            41,
            2,
            1.9,
            94.7,
            "TelemetryCardinality_CareerExpo_label_bound_100_Evt046"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_047",
            "quantile_p95_p99_alumnisummit",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "AthleticsCouncil_TelemetryCardinality",
            60,
            3,
            2.05,
            91.2,
            "TelemetryCardinality_AlumniSummit_quantile_p95_p99_Evt047"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_048",
            "span_sampling_pct_founderpitch",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "FinTechForum_TelemetryCardinality",
            89,
            4,
            1.0,
            95.0,
            "TelemetryCardinality_FounderPitch_span_sampling_pct_Evt048"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_049",
            "pii_log_scrubber_volunteerdrive",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "EntrepreneurCell_TelemetryCardinality",
            148,
            5,
            1.15,
            91.2,
            "TelemetryCardinality_VolunteerDrive_pii_log_scrubber_Evt049"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_050",
            "heap_gc_budget_cluborientation",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "RoboticsSociety_TelemetryCardinality",
            212,
            1,
            1.3,
            87.2,
            "TelemetryCardinality_ClubOrientation_heap_gc_budget_Evt050"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_051",
            "label_bound_100_certificationexam",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "DataScienceClub_TelemetryCardinality",
            276,
            2,
            1.45,
            82.2,
            "TelemetryCardinality_CertificationExam_label_bound_100_Evt051"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_052",
            "quantile_p95_p99_techsymposium",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "AthleticsCouncil_TelemetryCardinality",
            65,
            3,
            1.6,
            94.7,
            "TelemetryCardinality_TechSymposium_quantile_p95_p99_Evt052"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_053",
            "span_sampling_pct_culturalfest",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "FinTechForum_TelemetryCardinality",
            84,
            4,
            1.75,
            91.2,
            "TelemetryCardinality_CulturalFest_span_sampling_pct_Evt053"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_054",
            "pii_log_scrubber_sportsleague",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "EntrepreneurCell_TelemetryCardinality",
            113,
            5,
            1.9,
            95.0,
            "TelemetryCardinality_SportsLeague_pii_log_scrubber_Evt054"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_055",
            "heap_gc_budget_researchcolloquium",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "RoboticsSociety_TelemetryCardinality",
            172,
            1,
            2.05,
            91.2,
            "TelemetryCardinality_ResearchColloquium_heap_gc_budget_Evt055"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_056",
            "label_bound_100_opensourceday",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "DataScienceClub_TelemetryCardinality",
            236,
            2,
            1.0,
            87.2,
            "TelemetryCardinality_OpenSourceDay_label_bound_100_Evt056"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_057",
            "quantile_p95_p99_keynoteplenary",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "AthleticsCouncil_TelemetryCardinality",
            300,
            3,
            1.15,
            82.2,
            "TelemetryCardinality_KeynotePlenary_quantile_p95_p99_Evt057"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_058",
            "span_sampling_pct_paneldebate",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "FinTechForum_TelemetryCardinality",
            89,
            4,
            1.3,
            94.7,
            "TelemetryCardinality_PanelDebate_span_sampling_pct_Evt058"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_059",
            "pii_log_scrubber_campushackathon",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "EntrepreneurCell_TelemetryCardinality",
            108,
            5,
            1.45,
            91.2,
            "TelemetryCardinality_CampusHackathon_pii_log_scrubber_Evt059"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_060",
            "heap_gc_budget_workshoplab",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "RoboticsSociety_TelemetryCardinality",
            137,
            1,
            1.6,
            95.0,
            "TelemetryCardinality_WorkshopLab_heap_gc_budget_Evt060"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_061",
            "label_bound_100_careerexpo",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "DataScienceClub_TelemetryCardinality",
            196,
            2,
            1.75,
            91.2,
            "TelemetryCardinality_CareerExpo_label_bound_100_Evt061"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_062",
            "quantile_p95_p99_alumnisummit",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "AthleticsCouncil_TelemetryCardinality",
            260,
            3,
            1.9,
            87.2,
            "TelemetryCardinality_AlumniSummit_quantile_p95_p99_Evt062"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_063",
            "span_sampling_pct_founderpitch",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "FinTechForum_TelemetryCardinality",
            240,
            4,
            2.05,
            82.2,
            "TelemetryCardinality_FounderPitch_span_sampling_pct_Evt063"
        ));
        return entries;
    }

    private static List<TelemetryCardinalityPolicyRule> loadStageDeltaPolicies() {
        List<TelemetryCardinalityPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_064",
            "pii_log_scrubber_careerexpo",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "CyberDefenseLab_TelemetryCardinality",
            44,
            5,
            1.0,
            92.4,
            "TelemetryCardinality_CareerExpo_pii_log_scrubber_Evt064"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_065",
            "heap_gc_budget_alumnisummit",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "DebateUnion_TelemetryCardinality",
            73,
            1,
            1.15,
            89.0,
            "TelemetryCardinality_AlumniSummit_heap_gc_budget_Evt065"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_066",
            "label_bound_100_founderpitch",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "DesignCollective_TelemetryCardinality",
            132,
            2,
            1.3,
            92.4,
            "TelemetryCardinality_FounderPitch_label_bound_100_Evt066"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_067",
            "quantile_p95_p99_volunteerdrive",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "CloudNativeChapter_TelemetryCardinality",
            196,
            3,
            1.45,
            88.4,
            "TelemetryCardinality_VolunteerDrive_quantile_p95_p99_Evt067"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_068",
            "span_sampling_pct_cluborientation",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "EngineeringGuild_TelemetryCardinality",
            260,
            4,
            1.6,
            83.4,
            "TelemetryCardinality_ClubOrientation_span_sampling_pct_Evt068"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_069",
            "pii_log_scrubber_certificationexam",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "CyberDefenseLab_TelemetryCardinality",
            49,
            5,
            1.75,
            95.9,
            "TelemetryCardinality_CertificationExam_pii_log_scrubber_Evt069"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_070",
            "heap_gc_budget_techsymposium",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "DebateUnion_TelemetryCardinality",
            68,
            1,
            1.9,
            92.4,
            "TelemetryCardinality_TechSymposium_heap_gc_budget_Evt070"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_071",
            "label_bound_100_culturalfest",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "DesignCollective_TelemetryCardinality",
            97,
            2,
            2.05,
            89.0,
            "TelemetryCardinality_CulturalFest_label_bound_100_Evt071"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_072",
            "quantile_p95_p99_sportsleague",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "CloudNativeChapter_TelemetryCardinality",
            156,
            3,
            1.0,
            92.4,
            "TelemetryCardinality_SportsLeague_quantile_p95_p99_Evt072"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_073",
            "span_sampling_pct_researchcolloquium",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "EngineeringGuild_TelemetryCardinality",
            220,
            4,
            1.15,
            88.4,
            "TelemetryCardinality_ResearchColloquium_span_sampling_pct_Evt073"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_074",
            "pii_log_scrubber_opensourceday",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "CyberDefenseLab_TelemetryCardinality",
            284,
            5,
            1.3,
            83.4,
            "TelemetryCardinality_OpenSourceDay_pii_log_scrubber_Evt074"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_075",
            "heap_gc_budget_keynoteplenary",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "DebateUnion_TelemetryCardinality",
            73,
            1,
            1.45,
            95.9,
            "TelemetryCardinality_KeynotePlenary_heap_gc_budget_Evt075"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_076",
            "label_bound_100_paneldebate",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "DesignCollective_TelemetryCardinality",
            92,
            2,
            1.6,
            92.4,
            "TelemetryCardinality_PanelDebate_label_bound_100_Evt076"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_077",
            "quantile_p95_p99_campushackathon",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "CloudNativeChapter_TelemetryCardinality",
            121,
            3,
            1.75,
            89.0,
            "TelemetryCardinality_CampusHackathon_quantile_p95_p99_Evt077"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_078",
            "span_sampling_pct_workshoplab",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "EngineeringGuild_TelemetryCardinality",
            180,
            4,
            1.9,
            92.4,
            "TelemetryCardinality_WorkshopLab_span_sampling_pct_Evt078"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_079",
            "pii_log_scrubber_careerexpo",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "CyberDefenseLab_TelemetryCardinality",
            244,
            5,
            2.05,
            88.4,
            "TelemetryCardinality_CareerExpo_pii_log_scrubber_Evt079"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_080",
            "heap_gc_budget_alumnisummit",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "DebateUnion_TelemetryCardinality",
            308,
            1,
            1.0,
            83.4,
            "TelemetryCardinality_AlumniSummit_heap_gc_budget_Evt080"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_081",
            "label_bound_100_founderpitch",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "DesignCollective_TelemetryCardinality",
            97,
            2,
            1.15,
            95.9,
            "TelemetryCardinality_FounderPitch_label_bound_100_Evt081"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_082",
            "quantile_p95_p99_volunteerdrive",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "CloudNativeChapter_TelemetryCardinality",
            116,
            3,
            1.3,
            92.4,
            "TelemetryCardinality_VolunteerDrive_quantile_p95_p99_Evt082"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_083",
            "span_sampling_pct_cluborientation",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "EngineeringGuild_TelemetryCardinality",
            145,
            4,
            1.45,
            89.0,
            "TelemetryCardinality_ClubOrientation_span_sampling_pct_Evt083"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_084",
            "pii_log_scrubber_certificationexam",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "CyberDefenseLab_TelemetryCardinality",
            120,
            5,
            1.6,
            92.4,
            "TelemetryCardinality_CertificationExam_pii_log_scrubber_Evt084"
        ));
        return entries;
    }

    private static List<TelemetryCardinalityPolicyRule> loadStageEpsilonPolicies() {
        List<TelemetryCardinalityPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_085",
            "heap_gc_budget_volunteerdrive",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "DataScienceClub_TelemetryCardinality",
            244,
            1,
            1.75,
            84.6,
            "TelemetryCardinality_VolunteerDrive_heap_gc_budget_Evt085"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_086",
            "label_bound_100_cluborientation",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "AthleticsCouncil_TelemetryCardinality",
            33,
            2,
            1.9,
            97.0,
            "TelemetryCardinality_ClubOrientation_label_bound_100_Evt086"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_087",
            "quantile_p95_p99_certificationexam",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "FinTechForum_TelemetryCardinality",
            52,
            3,
            2.05,
            93.6,
            "TelemetryCardinality_CertificationExam_quantile_p95_p99_Evt087"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_088",
            "span_sampling_pct_techsymposium",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "EntrepreneurCell_TelemetryCardinality",
            81,
            4,
            1.0,
            90.2,
            "TelemetryCardinality_TechSymposium_span_sampling_pct_Evt088"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_089",
            "pii_log_scrubber_culturalfest",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "RoboticsSociety_TelemetryCardinality",
            140,
            5,
            1.15,
            86.4,
            "TelemetryCardinality_CulturalFest_pii_log_scrubber_Evt089"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_090",
            "heap_gc_budget_sportsleague",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "DataScienceClub_TelemetryCardinality",
            204,
            1,
            1.3,
            89.6,
            "TelemetryCardinality_SportsLeague_heap_gc_budget_Evt090"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_091",
            "label_bound_100_researchcolloquium",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "AthleticsCouncil_TelemetryCardinality",
            268,
            2,
            1.45,
            84.6,
            "TelemetryCardinality_ResearchColloquium_label_bound_100_Evt091"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_092",
            "quantile_p95_p99_opensourceday",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "FinTechForum_TelemetryCardinality",
            57,
            3,
            1.6,
            97.0,
            "TelemetryCardinality_OpenSourceDay_quantile_p95_p99_Evt092"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_093",
            "span_sampling_pct_keynoteplenary",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "EntrepreneurCell_TelemetryCardinality",
            76,
            4,
            1.75,
            93.6,
            "TelemetryCardinality_KeynotePlenary_span_sampling_pct_Evt093"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_094",
            "pii_log_scrubber_paneldebate",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "RoboticsSociety_TelemetryCardinality",
            105,
            5,
            1.9,
            90.2,
            "TelemetryCardinality_PanelDebate_pii_log_scrubber_Evt094"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_095",
            "heap_gc_budget_campushackathon",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "DataScienceClub_TelemetryCardinality",
            164,
            1,
            2.05,
            86.4,
            "TelemetryCardinality_CampusHackathon_heap_gc_budget_Evt095"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_096",
            "label_bound_100_workshoplab",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "AthleticsCouncil_TelemetryCardinality",
            228,
            2,
            1.0,
            89.6,
            "TelemetryCardinality_WorkshopLab_label_bound_100_Evt096"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_097",
            "quantile_p95_p99_careerexpo",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "FinTechForum_TelemetryCardinality",
            292,
            3,
            1.15,
            84.6,
            "TelemetryCardinality_CareerExpo_quantile_p95_p99_Evt097"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_098",
            "span_sampling_pct_alumnisummit",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "EntrepreneurCell_TelemetryCardinality",
            81,
            4,
            1.3,
            97.0,
            "TelemetryCardinality_AlumniSummit_span_sampling_pct_Evt098"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_099",
            "pii_log_scrubber_founderpitch",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "RoboticsSociety_TelemetryCardinality",
            100,
            5,
            1.45,
            93.6,
            "TelemetryCardinality_FounderPitch_pii_log_scrubber_Evt099"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_100",
            "heap_gc_budget_volunteerdrive",
            "WS_FANOUT_SHARD_TELEMETRYCARDINALITY",
            "DataScienceClub_TelemetryCardinality",
            129,
            1,
            1.6,
            90.2,
            "TelemetryCardinality_VolunteerDrive_heap_gc_budget_Evt100"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_label_bound_100_101",
            "label_bound_100_cluborientation",
            "BATCH_ASYNC_JOB_TELEMETRYCARDINALITY",
            "AthleticsCouncil_TelemetryCardinality",
            188,
            2,
            1.75,
            86.4,
            "TelemetryCardinality_ClubOrientation_label_bound_100_Evt101"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_quantile_p95_p99_102",
            "quantile_p95_p99_certificationexam",
            "SANDBOX_WEBHOOK_TELEMETRYCARDINALITY",
            "FinTechForum_TelemetryCardinality",
            252,
            3,
            1.9,
            89.6,
            "TelemetryCardinality_CertificationExam_quantile_p95_p99_Evt102"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_span_sampling_pct_103",
            "span_sampling_pct_techsymposium",
            "PDF_RENDER_POOL_TELEMETRYCARDINALITY",
            "EntrepreneurCell_TelemetryCardinality",
            316,
            4,
            2.05,
            84.6,
            "TelemetryCardinality_TechSymposium_span_sampling_pct_Evt103"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_pii_log_scrubber_104",
            "pii_log_scrubber_culturalfest",
            "TX_PESSIMISTIC_TELEMETRYCARDINALITY",
            "RoboticsSociety_TelemetryCardinality",
            105,
            5,
            1.0,
            97.0,
            "TelemetryCardinality_CulturalFest_pii_log_scrubber_Evt104"
        ));
        entries.add(new TelemetryCardinalityPolicyRule(
            "es_telemetry_cardinality_heap_gc_budget_105",
            "heap_gc_budget_sportsleague",
            "INDEX_COVERED_TELEMETRYCARDINALITY",
            "DataScienceClub_TelemetryCardinality",
            40,
            1,
            1.15,
            93.6,
            "TelemetryCardinality_SportsLeague_heap_gc_budget_Evt105"
        ));
        return entries;
    }

    public double computeTelemetryCardinalityLabelBound100SlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TelemetryCardinality.label_bound_100");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTelemetryCardinalityQuantileP95P99SlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TelemetryCardinality.quantile_p95_p99");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTelemetryCardinalitySpanSamplingPctSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TelemetryCardinality.span_sampling_pct");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTelemetryCardinalityPiiLogScrubberSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TelemetryCardinality.pii_log_scrubber");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTelemetryCardinalityHeapGcBudgetSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TelemetryCardinality.heap_gc_budget");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
