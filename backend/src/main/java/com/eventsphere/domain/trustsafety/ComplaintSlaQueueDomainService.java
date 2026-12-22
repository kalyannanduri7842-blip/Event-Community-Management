package com.eventsphere.domain.trustsafety;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ComplaintSlaQueueDomainService {

    public record ComplaintSlaQueuePolicyRule(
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

    public record ComplaintSlaQueueAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<ComplaintSlaQueuePolicyRule> violations
    ) {}

    private final Map<String, ComplaintSlaQueuePolicyRule> policyCatalog = new LinkedHashMap<>();

    public ComplaintSlaQueueDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<ComplaintSlaQueuePolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public ComplaintSlaQueueAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<ComplaintSlaQueuePolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new ComplaintSlaQueueAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<ComplaintSlaQueuePolicyRule> loadStageAlphaPolicies() {
        List<ComplaintSlaQueuePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_001",
            "severity_p0_harm_techsymposium",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "RoboticsSociety_ComplaintSlaQueue",
            44,
            2,
            1.15,
            96.0,
            "ComplaintSlaQueue_TechSymposium_severity_p0_harm_Evt001"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_002",
            "reporter_weight_culturalfest",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "DataScienceClub_ComplaintSlaQueue",
            73,
            3,
            1.3,
            92.6,
            "ComplaintSlaQueue_CulturalFest_reporter_weight_Evt002"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_003",
            "evidence_hash_pin_sportsleague",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "AthleticsCouncil_ComplaintSlaQueue",
            132,
            4,
            1.45,
            88.8,
            "ComplaintSlaQueue_SportsLeague_evidence_hash_pin_Evt003"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_004",
            "moderator_claim_researchcolloquium",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "FinTechForum_ComplaintSlaQueue",
            196,
            5,
            1.6,
            84.8,
            "ComplaintSlaQueue_ResearchColloquium_moderator_claim_Evt004"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_005",
            "freeze_threshold_opensourceday",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "EntrepreneurCell_ComplaintSlaQueue",
            260,
            1,
            1.75,
            79.8,
            "ComplaintSlaQueue_OpenSourceDay_freeze_threshold_Evt005"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_006",
            "severity_p0_harm_keynoteplenary",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "RoboticsSociety_ComplaintSlaQueue",
            49,
            2,
            1.9,
            97.0,
            "ComplaintSlaQueue_KeynotePlenary_severity_p0_harm_Evt006"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_007",
            "reporter_weight_paneldebate",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "DataScienceClub_ComplaintSlaQueue",
            68,
            3,
            2.05,
            96.0,
            "ComplaintSlaQueue_PanelDebate_reporter_weight_Evt007"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_008",
            "evidence_hash_pin_campushackathon",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "AthleticsCouncil_ComplaintSlaQueue",
            97,
            4,
            1.0,
            92.6,
            "ComplaintSlaQueue_CampusHackathon_evidence_hash_pin_Evt008"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_009",
            "moderator_claim_workshoplab",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "FinTechForum_ComplaintSlaQueue",
            156,
            5,
            1.15,
            88.8,
            "ComplaintSlaQueue_WorkshopLab_moderator_claim_Evt009"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_010",
            "freeze_threshold_careerexpo",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "EntrepreneurCell_ComplaintSlaQueue",
            220,
            1,
            1.3,
            84.8,
            "ComplaintSlaQueue_CareerExpo_freeze_threshold_Evt010"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_011",
            "severity_p0_harm_alumnisummit",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "RoboticsSociety_ComplaintSlaQueue",
            284,
            2,
            1.45,
            79.8,
            "ComplaintSlaQueue_AlumniSummit_severity_p0_harm_Evt011"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_012",
            "reporter_weight_founderpitch",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "DataScienceClub_ComplaintSlaQueue",
            73,
            3,
            1.6,
            97.0,
            "ComplaintSlaQueue_FounderPitch_reporter_weight_Evt012"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_013",
            "evidence_hash_pin_volunteerdrive",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "AthleticsCouncil_ComplaintSlaQueue",
            92,
            4,
            1.75,
            96.0,
            "ComplaintSlaQueue_VolunteerDrive_evidence_hash_pin_Evt013"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_014",
            "moderator_claim_cluborientation",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "FinTechForum_ComplaintSlaQueue",
            121,
            5,
            1.9,
            92.6,
            "ComplaintSlaQueue_ClubOrientation_moderator_claim_Evt014"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_015",
            "freeze_threshold_certificationexam",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "EntrepreneurCell_ComplaintSlaQueue",
            180,
            1,
            2.05,
            88.8,
            "ComplaintSlaQueue_CertificationExam_freeze_threshold_Evt015"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_016",
            "severity_p0_harm_techsymposium",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "RoboticsSociety_ComplaintSlaQueue",
            244,
            2,
            1.0,
            84.8,
            "ComplaintSlaQueue_TechSymposium_severity_p0_harm_Evt016"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_017",
            "reporter_weight_culturalfest",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "DataScienceClub_ComplaintSlaQueue",
            308,
            3,
            1.15,
            79.8,
            "ComplaintSlaQueue_CulturalFest_reporter_weight_Evt017"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_018",
            "evidence_hash_pin_sportsleague",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "AthleticsCouncil_ComplaintSlaQueue",
            97,
            4,
            1.3,
            97.0,
            "ComplaintSlaQueue_SportsLeague_evidence_hash_pin_Evt018"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_019",
            "moderator_claim_researchcolloquium",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "FinTechForum_ComplaintSlaQueue",
            116,
            5,
            1.45,
            96.0,
            "ComplaintSlaQueue_ResearchColloquium_moderator_claim_Evt019"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_020",
            "freeze_threshold_opensourceday",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "EntrepreneurCell_ComplaintSlaQueue",
            145,
            1,
            1.6,
            92.6,
            "ComplaintSlaQueue_OpenSourceDay_freeze_threshold_Evt020"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_021",
            "severity_p0_harm_keynoteplenary",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "RoboticsSociety_ComplaintSlaQueue",
            120,
            2,
            1.75,
            88.8,
            "ComplaintSlaQueue_KeynotePlenary_severity_p0_harm_Evt021"
        ));
        return entries;
    }

    private static List<ComplaintSlaQueuePolicyRule> loadStageBetaPolicies() {
        List<ComplaintSlaQueuePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_022",
            "reporter_weight_researchcolloquium",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "DesignCollective_ComplaintSlaQueue",
            244,
            3,
            1.9,
            81.0,
            "ComplaintSlaQueue_ResearchColloquium_reporter_weight_Evt022"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_023",
            "evidence_hash_pin_opensourceday",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "CloudNativeChapter_ComplaintSlaQueue",
            33,
            4,
            2.05,
            93.5,
            "ComplaintSlaQueue_OpenSourceDay_evidence_hash_pin_Evt023"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_024",
            "moderator_claim_keynoteplenary",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "EngineeringGuild_ComplaintSlaQueue",
            52,
            5,
            1.0,
            97.0,
            "ComplaintSlaQueue_KeynotePlenary_moderator_claim_Evt024"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_025",
            "freeze_threshold_paneldebate",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "CyberDefenseLab_ComplaintSlaQueue",
            81,
            1,
            1.15,
            93.8,
            "ComplaintSlaQueue_PanelDebate_freeze_threshold_Evt025"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_026",
            "severity_p0_harm_campushackathon",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "DebateUnion_ComplaintSlaQueue",
            140,
            2,
            1.3,
            90.0,
            "ComplaintSlaQueue_CampusHackathon_severity_p0_harm_Evt026"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_027",
            "reporter_weight_workshoplab",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "DesignCollective_ComplaintSlaQueue",
            204,
            3,
            1.45,
            86.0,
            "ComplaintSlaQueue_WorkshopLab_reporter_weight_Evt027"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_028",
            "evidence_hash_pin_careerexpo",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "CloudNativeChapter_ComplaintSlaQueue",
            268,
            4,
            1.6,
            81.0,
            "ComplaintSlaQueue_CareerExpo_evidence_hash_pin_Evt028"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_029",
            "moderator_claim_alumnisummit",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "EngineeringGuild_ComplaintSlaQueue",
            57,
            5,
            1.75,
            93.5,
            "ComplaintSlaQueue_AlumniSummit_moderator_claim_Evt029"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_030",
            "freeze_threshold_founderpitch",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "CyberDefenseLab_ComplaintSlaQueue",
            76,
            1,
            1.9,
            97.0,
            "ComplaintSlaQueue_FounderPitch_freeze_threshold_Evt030"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_031",
            "severity_p0_harm_volunteerdrive",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "DebateUnion_ComplaintSlaQueue",
            105,
            2,
            2.05,
            93.8,
            "ComplaintSlaQueue_VolunteerDrive_severity_p0_harm_Evt031"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_032",
            "reporter_weight_cluborientation",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "DesignCollective_ComplaintSlaQueue",
            164,
            3,
            1.0,
            90.0,
            "ComplaintSlaQueue_ClubOrientation_reporter_weight_Evt032"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_033",
            "evidence_hash_pin_certificationexam",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "CloudNativeChapter_ComplaintSlaQueue",
            228,
            4,
            1.15,
            86.0,
            "ComplaintSlaQueue_CertificationExam_evidence_hash_pin_Evt033"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_034",
            "moderator_claim_techsymposium",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "EngineeringGuild_ComplaintSlaQueue",
            292,
            5,
            1.3,
            81.0,
            "ComplaintSlaQueue_TechSymposium_moderator_claim_Evt034"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_035",
            "freeze_threshold_culturalfest",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "CyberDefenseLab_ComplaintSlaQueue",
            81,
            1,
            1.45,
            93.5,
            "ComplaintSlaQueue_CulturalFest_freeze_threshold_Evt035"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_036",
            "severity_p0_harm_sportsleague",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "DebateUnion_ComplaintSlaQueue",
            100,
            2,
            1.6,
            97.0,
            "ComplaintSlaQueue_SportsLeague_severity_p0_harm_Evt036"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_037",
            "reporter_weight_researchcolloquium",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "DesignCollective_ComplaintSlaQueue",
            129,
            3,
            1.75,
            93.8,
            "ComplaintSlaQueue_ResearchColloquium_reporter_weight_Evt037"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_038",
            "evidence_hash_pin_opensourceday",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "CloudNativeChapter_ComplaintSlaQueue",
            188,
            4,
            1.9,
            90.0,
            "ComplaintSlaQueue_OpenSourceDay_evidence_hash_pin_Evt038"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_039",
            "moderator_claim_keynoteplenary",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "EngineeringGuild_ComplaintSlaQueue",
            252,
            5,
            2.05,
            86.0,
            "ComplaintSlaQueue_KeynotePlenary_moderator_claim_Evt039"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_040",
            "freeze_threshold_paneldebate",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "CyberDefenseLab_ComplaintSlaQueue",
            316,
            1,
            1.0,
            81.0,
            "ComplaintSlaQueue_PanelDebate_freeze_threshold_Evt040"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_041",
            "severity_p0_harm_campushackathon",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "DebateUnion_ComplaintSlaQueue",
            105,
            2,
            1.15,
            93.5,
            "ComplaintSlaQueue_CampusHackathon_severity_p0_harm_Evt041"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_042",
            "reporter_weight_workshoplab",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "DesignCollective_ComplaintSlaQueue",
            40,
            3,
            1.3,
            97.0,
            "ComplaintSlaQueue_WorkshopLab_reporter_weight_Evt042"
        ));
        return entries;
    }

    private static List<ComplaintSlaQueuePolicyRule> loadStageGammaPolicies() {
        List<ComplaintSlaQueuePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_043",
            "evidence_hash_pin_paneldebate",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "FinTechForum_ComplaintSlaQueue",
            124,
            4,
            1.45,
            91.2,
            "ComplaintSlaQueue_PanelDebate_evidence_hash_pin_Evt043"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_044",
            "moderator_claim_campushackathon",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "EntrepreneurCell_ComplaintSlaQueue",
            188,
            5,
            1.6,
            87.2,
            "ComplaintSlaQueue_CampusHackathon_moderator_claim_Evt044"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_045",
            "freeze_threshold_workshoplab",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "RoboticsSociety_ComplaintSlaQueue",
            252,
            1,
            1.75,
            82.2,
            "ComplaintSlaQueue_WorkshopLab_freeze_threshold_Evt045"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_046",
            "severity_p0_harm_careerexpo",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "DataScienceClub_ComplaintSlaQueue",
            41,
            2,
            1.9,
            94.7,
            "ComplaintSlaQueue_CareerExpo_severity_p0_harm_Evt046"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_047",
            "reporter_weight_alumnisummit",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "AthleticsCouncil_ComplaintSlaQueue",
            60,
            3,
            2.05,
            91.2,
            "ComplaintSlaQueue_AlumniSummit_reporter_weight_Evt047"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_048",
            "evidence_hash_pin_founderpitch",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "FinTechForum_ComplaintSlaQueue",
            89,
            4,
            1.0,
            95.0,
            "ComplaintSlaQueue_FounderPitch_evidence_hash_pin_Evt048"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_049",
            "moderator_claim_volunteerdrive",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "EntrepreneurCell_ComplaintSlaQueue",
            148,
            5,
            1.15,
            91.2,
            "ComplaintSlaQueue_VolunteerDrive_moderator_claim_Evt049"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_050",
            "freeze_threshold_cluborientation",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "RoboticsSociety_ComplaintSlaQueue",
            212,
            1,
            1.3,
            87.2,
            "ComplaintSlaQueue_ClubOrientation_freeze_threshold_Evt050"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_051",
            "severity_p0_harm_certificationexam",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "DataScienceClub_ComplaintSlaQueue",
            276,
            2,
            1.45,
            82.2,
            "ComplaintSlaQueue_CertificationExam_severity_p0_harm_Evt051"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_052",
            "reporter_weight_techsymposium",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "AthleticsCouncil_ComplaintSlaQueue",
            65,
            3,
            1.6,
            94.7,
            "ComplaintSlaQueue_TechSymposium_reporter_weight_Evt052"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_053",
            "evidence_hash_pin_culturalfest",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "FinTechForum_ComplaintSlaQueue",
            84,
            4,
            1.75,
            91.2,
            "ComplaintSlaQueue_CulturalFest_evidence_hash_pin_Evt053"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_054",
            "moderator_claim_sportsleague",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "EntrepreneurCell_ComplaintSlaQueue",
            113,
            5,
            1.9,
            95.0,
            "ComplaintSlaQueue_SportsLeague_moderator_claim_Evt054"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_055",
            "freeze_threshold_researchcolloquium",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "RoboticsSociety_ComplaintSlaQueue",
            172,
            1,
            2.05,
            91.2,
            "ComplaintSlaQueue_ResearchColloquium_freeze_threshold_Evt055"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_056",
            "severity_p0_harm_opensourceday",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "DataScienceClub_ComplaintSlaQueue",
            236,
            2,
            1.0,
            87.2,
            "ComplaintSlaQueue_OpenSourceDay_severity_p0_harm_Evt056"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_057",
            "reporter_weight_keynoteplenary",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "AthleticsCouncil_ComplaintSlaQueue",
            300,
            3,
            1.15,
            82.2,
            "ComplaintSlaQueue_KeynotePlenary_reporter_weight_Evt057"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_058",
            "evidence_hash_pin_paneldebate",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "FinTechForum_ComplaintSlaQueue",
            89,
            4,
            1.3,
            94.7,
            "ComplaintSlaQueue_PanelDebate_evidence_hash_pin_Evt058"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_059",
            "moderator_claim_campushackathon",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "EntrepreneurCell_ComplaintSlaQueue",
            108,
            5,
            1.45,
            91.2,
            "ComplaintSlaQueue_CampusHackathon_moderator_claim_Evt059"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_060",
            "freeze_threshold_workshoplab",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "RoboticsSociety_ComplaintSlaQueue",
            137,
            1,
            1.6,
            95.0,
            "ComplaintSlaQueue_WorkshopLab_freeze_threshold_Evt060"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_061",
            "severity_p0_harm_careerexpo",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "DataScienceClub_ComplaintSlaQueue",
            196,
            2,
            1.75,
            91.2,
            "ComplaintSlaQueue_CareerExpo_severity_p0_harm_Evt061"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_062",
            "reporter_weight_alumnisummit",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "AthleticsCouncil_ComplaintSlaQueue",
            260,
            3,
            1.9,
            87.2,
            "ComplaintSlaQueue_AlumniSummit_reporter_weight_Evt062"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_063",
            "evidence_hash_pin_founderpitch",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "FinTechForum_ComplaintSlaQueue",
            240,
            4,
            2.05,
            82.2,
            "ComplaintSlaQueue_FounderPitch_evidence_hash_pin_Evt063"
        ));
        return entries;
    }

    private static List<ComplaintSlaQueuePolicyRule> loadStageDeltaPolicies() {
        List<ComplaintSlaQueuePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_064",
            "moderator_claim_careerexpo",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "CyberDefenseLab_ComplaintSlaQueue",
            44,
            5,
            1.0,
            92.4,
            "ComplaintSlaQueue_CareerExpo_moderator_claim_Evt064"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_065",
            "freeze_threshold_alumnisummit",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "DebateUnion_ComplaintSlaQueue",
            73,
            1,
            1.15,
            89.0,
            "ComplaintSlaQueue_AlumniSummit_freeze_threshold_Evt065"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_066",
            "severity_p0_harm_founderpitch",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "DesignCollective_ComplaintSlaQueue",
            132,
            2,
            1.3,
            92.4,
            "ComplaintSlaQueue_FounderPitch_severity_p0_harm_Evt066"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_067",
            "reporter_weight_volunteerdrive",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "CloudNativeChapter_ComplaintSlaQueue",
            196,
            3,
            1.45,
            88.4,
            "ComplaintSlaQueue_VolunteerDrive_reporter_weight_Evt067"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_068",
            "evidence_hash_pin_cluborientation",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "EngineeringGuild_ComplaintSlaQueue",
            260,
            4,
            1.6,
            83.4,
            "ComplaintSlaQueue_ClubOrientation_evidence_hash_pin_Evt068"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_069",
            "moderator_claim_certificationexam",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "CyberDefenseLab_ComplaintSlaQueue",
            49,
            5,
            1.75,
            95.9,
            "ComplaintSlaQueue_CertificationExam_moderator_claim_Evt069"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_070",
            "freeze_threshold_techsymposium",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "DebateUnion_ComplaintSlaQueue",
            68,
            1,
            1.9,
            92.4,
            "ComplaintSlaQueue_TechSymposium_freeze_threshold_Evt070"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_071",
            "severity_p0_harm_culturalfest",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "DesignCollective_ComplaintSlaQueue",
            97,
            2,
            2.05,
            89.0,
            "ComplaintSlaQueue_CulturalFest_severity_p0_harm_Evt071"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_072",
            "reporter_weight_sportsleague",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "CloudNativeChapter_ComplaintSlaQueue",
            156,
            3,
            1.0,
            92.4,
            "ComplaintSlaQueue_SportsLeague_reporter_weight_Evt072"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_073",
            "evidence_hash_pin_researchcolloquium",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "EngineeringGuild_ComplaintSlaQueue",
            220,
            4,
            1.15,
            88.4,
            "ComplaintSlaQueue_ResearchColloquium_evidence_hash_pin_Evt073"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_074",
            "moderator_claim_opensourceday",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "CyberDefenseLab_ComplaintSlaQueue",
            284,
            5,
            1.3,
            83.4,
            "ComplaintSlaQueue_OpenSourceDay_moderator_claim_Evt074"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_075",
            "freeze_threshold_keynoteplenary",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "DebateUnion_ComplaintSlaQueue",
            73,
            1,
            1.45,
            95.9,
            "ComplaintSlaQueue_KeynotePlenary_freeze_threshold_Evt075"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_076",
            "severity_p0_harm_paneldebate",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "DesignCollective_ComplaintSlaQueue",
            92,
            2,
            1.6,
            92.4,
            "ComplaintSlaQueue_PanelDebate_severity_p0_harm_Evt076"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_077",
            "reporter_weight_campushackathon",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "CloudNativeChapter_ComplaintSlaQueue",
            121,
            3,
            1.75,
            89.0,
            "ComplaintSlaQueue_CampusHackathon_reporter_weight_Evt077"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_078",
            "evidence_hash_pin_workshoplab",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "EngineeringGuild_ComplaintSlaQueue",
            180,
            4,
            1.9,
            92.4,
            "ComplaintSlaQueue_WorkshopLab_evidence_hash_pin_Evt078"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_079",
            "moderator_claim_careerexpo",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "CyberDefenseLab_ComplaintSlaQueue",
            244,
            5,
            2.05,
            88.4,
            "ComplaintSlaQueue_CareerExpo_moderator_claim_Evt079"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_080",
            "freeze_threshold_alumnisummit",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "DebateUnion_ComplaintSlaQueue",
            308,
            1,
            1.0,
            83.4,
            "ComplaintSlaQueue_AlumniSummit_freeze_threshold_Evt080"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_081",
            "severity_p0_harm_founderpitch",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "DesignCollective_ComplaintSlaQueue",
            97,
            2,
            1.15,
            95.9,
            "ComplaintSlaQueue_FounderPitch_severity_p0_harm_Evt081"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_082",
            "reporter_weight_volunteerdrive",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "CloudNativeChapter_ComplaintSlaQueue",
            116,
            3,
            1.3,
            92.4,
            "ComplaintSlaQueue_VolunteerDrive_reporter_weight_Evt082"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_083",
            "evidence_hash_pin_cluborientation",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "EngineeringGuild_ComplaintSlaQueue",
            145,
            4,
            1.45,
            89.0,
            "ComplaintSlaQueue_ClubOrientation_evidence_hash_pin_Evt083"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_084",
            "moderator_claim_certificationexam",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "CyberDefenseLab_ComplaintSlaQueue",
            120,
            5,
            1.6,
            92.4,
            "ComplaintSlaQueue_CertificationExam_moderator_claim_Evt084"
        ));
        return entries;
    }

    private static List<ComplaintSlaQueuePolicyRule> loadStageEpsilonPolicies() {
        List<ComplaintSlaQueuePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_085",
            "freeze_threshold_volunteerdrive",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "DataScienceClub_ComplaintSlaQueue",
            244,
            1,
            1.75,
            84.6,
            "ComplaintSlaQueue_VolunteerDrive_freeze_threshold_Evt085"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_086",
            "severity_p0_harm_cluborientation",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "AthleticsCouncil_ComplaintSlaQueue",
            33,
            2,
            1.9,
            97.0,
            "ComplaintSlaQueue_ClubOrientation_severity_p0_harm_Evt086"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_087",
            "reporter_weight_certificationexam",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "FinTechForum_ComplaintSlaQueue",
            52,
            3,
            2.05,
            93.6,
            "ComplaintSlaQueue_CertificationExam_reporter_weight_Evt087"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_088",
            "evidence_hash_pin_techsymposium",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "EntrepreneurCell_ComplaintSlaQueue",
            81,
            4,
            1.0,
            90.2,
            "ComplaintSlaQueue_TechSymposium_evidence_hash_pin_Evt088"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_089",
            "moderator_claim_culturalfest",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "RoboticsSociety_ComplaintSlaQueue",
            140,
            5,
            1.15,
            86.4,
            "ComplaintSlaQueue_CulturalFest_moderator_claim_Evt089"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_090",
            "freeze_threshold_sportsleague",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "DataScienceClub_ComplaintSlaQueue",
            204,
            1,
            1.3,
            89.6,
            "ComplaintSlaQueue_SportsLeague_freeze_threshold_Evt090"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_091",
            "severity_p0_harm_researchcolloquium",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "AthleticsCouncil_ComplaintSlaQueue",
            268,
            2,
            1.45,
            84.6,
            "ComplaintSlaQueue_ResearchColloquium_severity_p0_harm_Evt091"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_092",
            "reporter_weight_opensourceday",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "FinTechForum_ComplaintSlaQueue",
            57,
            3,
            1.6,
            97.0,
            "ComplaintSlaQueue_OpenSourceDay_reporter_weight_Evt092"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_093",
            "evidence_hash_pin_keynoteplenary",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "EntrepreneurCell_ComplaintSlaQueue",
            76,
            4,
            1.75,
            93.6,
            "ComplaintSlaQueue_KeynotePlenary_evidence_hash_pin_Evt093"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_094",
            "moderator_claim_paneldebate",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "RoboticsSociety_ComplaintSlaQueue",
            105,
            5,
            1.9,
            90.2,
            "ComplaintSlaQueue_PanelDebate_moderator_claim_Evt094"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_095",
            "freeze_threshold_campushackathon",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "DataScienceClub_ComplaintSlaQueue",
            164,
            1,
            2.05,
            86.4,
            "ComplaintSlaQueue_CampusHackathon_freeze_threshold_Evt095"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_096",
            "severity_p0_harm_workshoplab",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "AthleticsCouncil_ComplaintSlaQueue",
            228,
            2,
            1.0,
            89.6,
            "ComplaintSlaQueue_WorkshopLab_severity_p0_harm_Evt096"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_097",
            "reporter_weight_careerexpo",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "FinTechForum_ComplaintSlaQueue",
            292,
            3,
            1.15,
            84.6,
            "ComplaintSlaQueue_CareerExpo_reporter_weight_Evt097"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_098",
            "evidence_hash_pin_alumnisummit",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "EntrepreneurCell_ComplaintSlaQueue",
            81,
            4,
            1.3,
            97.0,
            "ComplaintSlaQueue_AlumniSummit_evidence_hash_pin_Evt098"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_099",
            "moderator_claim_founderpitch",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "RoboticsSociety_ComplaintSlaQueue",
            100,
            5,
            1.45,
            93.6,
            "ComplaintSlaQueue_FounderPitch_moderator_claim_Evt099"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_100",
            "freeze_threshold_volunteerdrive",
            "WS_FANOUT_SHARD_COMPLAINTSLAQUEUE",
            "DataScienceClub_ComplaintSlaQueue",
            129,
            1,
            1.6,
            90.2,
            "ComplaintSlaQueue_VolunteerDrive_freeze_threshold_Evt100"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_severity_p0_harm_101",
            "severity_p0_harm_cluborientation",
            "BATCH_ASYNC_JOB_COMPLAINTSLAQUEUE",
            "AthleticsCouncil_ComplaintSlaQueue",
            188,
            2,
            1.75,
            86.4,
            "ComplaintSlaQueue_ClubOrientation_severity_p0_harm_Evt101"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_reporter_weight_102",
            "reporter_weight_certificationexam",
            "SANDBOX_WEBHOOK_COMPLAINTSLAQUEUE",
            "FinTechForum_ComplaintSlaQueue",
            252,
            3,
            1.9,
            89.6,
            "ComplaintSlaQueue_CertificationExam_reporter_weight_Evt102"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_evidence_hash_pin_103",
            "evidence_hash_pin_techsymposium",
            "PDF_RENDER_POOL_COMPLAINTSLAQUEUE",
            "EntrepreneurCell_ComplaintSlaQueue",
            316,
            4,
            2.05,
            84.6,
            "ComplaintSlaQueue_TechSymposium_evidence_hash_pin_Evt103"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_moderator_claim_104",
            "moderator_claim_culturalfest",
            "TX_PESSIMISTIC_COMPLAINTSLAQUEUE",
            "RoboticsSociety_ComplaintSlaQueue",
            105,
            5,
            1.0,
            97.0,
            "ComplaintSlaQueue_CulturalFest_moderator_claim_Evt104"
        ));
        entries.add(new ComplaintSlaQueuePolicyRule(
            "es_complaint_sla_queue_freeze_threshold_105",
            "freeze_threshold_sportsleague",
            "INDEX_COVERED_COMPLAINTSLAQUEUE",
            "DataScienceClub_ComplaintSlaQueue",
            40,
            1,
            1.15,
            93.6,
            "ComplaintSlaQueue_SportsLeague_freeze_threshold_Evt105"
        ));
        return entries;
    }

    public double computeComplaintSlaQueueSeverityP0HarmSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ComplaintSlaQueue.severity_p0_harm");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeComplaintSlaQueueReporterWeightSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ComplaintSlaQueue.reporter_weight");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeComplaintSlaQueueEvidenceHashPinSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ComplaintSlaQueue.evidence_hash_pin");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeComplaintSlaQueueModeratorClaimSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ComplaintSlaQueue.moderator_claim");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeComplaintSlaQueueFreezeThresholdSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ComplaintSlaQueue.freeze_threshold");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
