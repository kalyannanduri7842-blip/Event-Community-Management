package com.eventsphere.domain.trustsafety;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CodeOfConductGateDomainService {

    public record CodeOfConductGatePolicyRule(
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

    public record CodeOfConductGateAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<CodeOfConductGatePolicyRule> violations
    ) {}

    private final Map<String, CodeOfConductGatePolicyRule> policyCatalog = new LinkedHashMap<>();

    public CodeOfConductGateDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<CodeOfConductGatePolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public CodeOfConductGateAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<CodeOfConductGatePolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new CodeOfConductGateAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<CodeOfConductGatePolicyRule> loadStageAlphaPolicies() {
        List<CodeOfConductGatePolicyRule> entries = new ArrayList<>(22);
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_001",
            "pledge_version_ack_techsymposium",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "RoboticsSociety_CodeOfConductGate",
            44,
            2,
            1.15,
            96.0,
            "CodeOfConductGate_TechSymposium_pledge_version_ack_Evt001"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_002",
            "warning_cooldown_culturalfest",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "DataScienceClub_CodeOfConductGate",
            73,
            3,
            1.3,
            92.6,
            "CodeOfConductGate_CulturalFest_warning_cooldown_Evt002"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_003",
            "ban_appeal_board_sportsleague",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "AthleticsCouncil_CodeOfConductGate",
            132,
            4,
            1.45,
            88.8,
            "CodeOfConductGate_SportsLeague_ban_appeal_board_Evt003"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_004",
            "cross_club_sync_researchcolloquium",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "FinTechForum_CodeOfConductGate",
            196,
            5,
            1.6,
            84.8,
            "CodeOfConductGate_ResearchColloquium_cross_club_sync_Evt004"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_005",
            "anonymized_stat_opensourceday",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "EntrepreneurCell_CodeOfConductGate",
            260,
            1,
            1.75,
            79.8,
            "CodeOfConductGate_OpenSourceDay_anonymized_stat_Evt005"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_006",
            "pledge_version_ack_keynoteplenary",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "RoboticsSociety_CodeOfConductGate",
            49,
            2,
            1.9,
            97.0,
            "CodeOfConductGate_KeynotePlenary_pledge_version_ack_Evt006"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_007",
            "warning_cooldown_paneldebate",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "DataScienceClub_CodeOfConductGate",
            68,
            3,
            2.05,
            96.0,
            "CodeOfConductGate_PanelDebate_warning_cooldown_Evt007"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_008",
            "ban_appeal_board_campushackathon",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "AthleticsCouncil_CodeOfConductGate",
            97,
            4,
            1.0,
            92.6,
            "CodeOfConductGate_CampusHackathon_ban_appeal_board_Evt008"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_009",
            "cross_club_sync_workshoplab",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "FinTechForum_CodeOfConductGate",
            156,
            5,
            1.15,
            88.8,
            "CodeOfConductGate_WorkshopLab_cross_club_sync_Evt009"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_010",
            "anonymized_stat_careerexpo",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "EntrepreneurCell_CodeOfConductGate",
            220,
            1,
            1.3,
            84.8,
            "CodeOfConductGate_CareerExpo_anonymized_stat_Evt010"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_011",
            "pledge_version_ack_alumnisummit",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "RoboticsSociety_CodeOfConductGate",
            284,
            2,
            1.45,
            79.8,
            "CodeOfConductGate_AlumniSummit_pledge_version_ack_Evt011"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_012",
            "warning_cooldown_founderpitch",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "DataScienceClub_CodeOfConductGate",
            73,
            3,
            1.6,
            97.0,
            "CodeOfConductGate_FounderPitch_warning_cooldown_Evt012"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_013",
            "ban_appeal_board_volunteerdrive",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "AthleticsCouncil_CodeOfConductGate",
            92,
            4,
            1.75,
            96.0,
            "CodeOfConductGate_VolunteerDrive_ban_appeal_board_Evt013"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_014",
            "cross_club_sync_cluborientation",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "FinTechForum_CodeOfConductGate",
            121,
            5,
            1.9,
            92.6,
            "CodeOfConductGate_ClubOrientation_cross_club_sync_Evt014"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_015",
            "anonymized_stat_certificationexam",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "EntrepreneurCell_CodeOfConductGate",
            180,
            1,
            2.05,
            88.8,
            "CodeOfConductGate_CertificationExam_anonymized_stat_Evt015"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_016",
            "pledge_version_ack_techsymposium",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "RoboticsSociety_CodeOfConductGate",
            244,
            2,
            1.0,
            84.8,
            "CodeOfConductGate_TechSymposium_pledge_version_ack_Evt016"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_017",
            "warning_cooldown_culturalfest",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "DataScienceClub_CodeOfConductGate",
            308,
            3,
            1.15,
            79.8,
            "CodeOfConductGate_CulturalFest_warning_cooldown_Evt017"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_018",
            "ban_appeal_board_sportsleague",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "AthleticsCouncil_CodeOfConductGate",
            97,
            4,
            1.3,
            97.0,
            "CodeOfConductGate_SportsLeague_ban_appeal_board_Evt018"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_019",
            "cross_club_sync_researchcolloquium",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "FinTechForum_CodeOfConductGate",
            116,
            5,
            1.45,
            96.0,
            "CodeOfConductGate_ResearchColloquium_cross_club_sync_Evt019"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_020",
            "anonymized_stat_opensourceday",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "EntrepreneurCell_CodeOfConductGate",
            145,
            1,
            1.6,
            92.6,
            "CodeOfConductGate_OpenSourceDay_anonymized_stat_Evt020"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_021",
            "pledge_version_ack_keynoteplenary",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "RoboticsSociety_CodeOfConductGate",
            120,
            2,
            1.75,
            88.8,
            "CodeOfConductGate_KeynotePlenary_pledge_version_ack_Evt021"
        ));
        return entries;
    }

    private static List<CodeOfConductGatePolicyRule> loadStageBetaPolicies() {
        List<CodeOfConductGatePolicyRule> entries = new ArrayList<>(22);
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_022",
            "warning_cooldown_researchcolloquium",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "DesignCollective_CodeOfConductGate",
            244,
            3,
            1.9,
            81.0,
            "CodeOfConductGate_ResearchColloquium_warning_cooldown_Evt022"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_023",
            "ban_appeal_board_opensourceday",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "CloudNativeChapter_CodeOfConductGate",
            33,
            4,
            2.05,
            93.5,
            "CodeOfConductGate_OpenSourceDay_ban_appeal_board_Evt023"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_024",
            "cross_club_sync_keynoteplenary",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "EngineeringGuild_CodeOfConductGate",
            52,
            5,
            1.0,
            97.0,
            "CodeOfConductGate_KeynotePlenary_cross_club_sync_Evt024"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_025",
            "anonymized_stat_paneldebate",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "CyberDefenseLab_CodeOfConductGate",
            81,
            1,
            1.15,
            93.8,
            "CodeOfConductGate_PanelDebate_anonymized_stat_Evt025"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_026",
            "pledge_version_ack_campushackathon",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "DebateUnion_CodeOfConductGate",
            140,
            2,
            1.3,
            90.0,
            "CodeOfConductGate_CampusHackathon_pledge_version_ack_Evt026"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_027",
            "warning_cooldown_workshoplab",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "DesignCollective_CodeOfConductGate",
            204,
            3,
            1.45,
            86.0,
            "CodeOfConductGate_WorkshopLab_warning_cooldown_Evt027"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_028",
            "ban_appeal_board_careerexpo",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "CloudNativeChapter_CodeOfConductGate",
            268,
            4,
            1.6,
            81.0,
            "CodeOfConductGate_CareerExpo_ban_appeal_board_Evt028"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_029",
            "cross_club_sync_alumnisummit",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "EngineeringGuild_CodeOfConductGate",
            57,
            5,
            1.75,
            93.5,
            "CodeOfConductGate_AlumniSummit_cross_club_sync_Evt029"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_030",
            "anonymized_stat_founderpitch",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "CyberDefenseLab_CodeOfConductGate",
            76,
            1,
            1.9,
            97.0,
            "CodeOfConductGate_FounderPitch_anonymized_stat_Evt030"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_031",
            "pledge_version_ack_volunteerdrive",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "DebateUnion_CodeOfConductGate",
            105,
            2,
            2.05,
            93.8,
            "CodeOfConductGate_VolunteerDrive_pledge_version_ack_Evt031"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_032",
            "warning_cooldown_cluborientation",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "DesignCollective_CodeOfConductGate",
            164,
            3,
            1.0,
            90.0,
            "CodeOfConductGate_ClubOrientation_warning_cooldown_Evt032"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_033",
            "ban_appeal_board_certificationexam",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "CloudNativeChapter_CodeOfConductGate",
            228,
            4,
            1.15,
            86.0,
            "CodeOfConductGate_CertificationExam_ban_appeal_board_Evt033"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_034",
            "cross_club_sync_techsymposium",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "EngineeringGuild_CodeOfConductGate",
            292,
            5,
            1.3,
            81.0,
            "CodeOfConductGate_TechSymposium_cross_club_sync_Evt034"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_035",
            "anonymized_stat_culturalfest",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "CyberDefenseLab_CodeOfConductGate",
            81,
            1,
            1.45,
            93.5,
            "CodeOfConductGate_CulturalFest_anonymized_stat_Evt035"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_036",
            "pledge_version_ack_sportsleague",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "DebateUnion_CodeOfConductGate",
            100,
            2,
            1.6,
            97.0,
            "CodeOfConductGate_SportsLeague_pledge_version_ack_Evt036"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_037",
            "warning_cooldown_researchcolloquium",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "DesignCollective_CodeOfConductGate",
            129,
            3,
            1.75,
            93.8,
            "CodeOfConductGate_ResearchColloquium_warning_cooldown_Evt037"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_038",
            "ban_appeal_board_opensourceday",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "CloudNativeChapter_CodeOfConductGate",
            188,
            4,
            1.9,
            90.0,
            "CodeOfConductGate_OpenSourceDay_ban_appeal_board_Evt038"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_039",
            "cross_club_sync_keynoteplenary",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "EngineeringGuild_CodeOfConductGate",
            252,
            5,
            2.05,
            86.0,
            "CodeOfConductGate_KeynotePlenary_cross_club_sync_Evt039"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_040",
            "anonymized_stat_paneldebate",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "CyberDefenseLab_CodeOfConductGate",
            316,
            1,
            1.0,
            81.0,
            "CodeOfConductGate_PanelDebate_anonymized_stat_Evt040"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_041",
            "pledge_version_ack_campushackathon",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "DebateUnion_CodeOfConductGate",
            105,
            2,
            1.15,
            93.5,
            "CodeOfConductGate_CampusHackathon_pledge_version_ack_Evt041"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_042",
            "warning_cooldown_workshoplab",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "DesignCollective_CodeOfConductGate",
            40,
            3,
            1.3,
            97.0,
            "CodeOfConductGate_WorkshopLab_warning_cooldown_Evt042"
        ));
        return entries;
    }

    private static List<CodeOfConductGatePolicyRule> loadStageGammaPolicies() {
        List<CodeOfConductGatePolicyRule> entries = new ArrayList<>(22);
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_043",
            "ban_appeal_board_paneldebate",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "FinTechForum_CodeOfConductGate",
            124,
            4,
            1.45,
            91.2,
            "CodeOfConductGate_PanelDebate_ban_appeal_board_Evt043"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_044",
            "cross_club_sync_campushackathon",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "EntrepreneurCell_CodeOfConductGate",
            188,
            5,
            1.6,
            87.2,
            "CodeOfConductGate_CampusHackathon_cross_club_sync_Evt044"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_045",
            "anonymized_stat_workshoplab",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "RoboticsSociety_CodeOfConductGate",
            252,
            1,
            1.75,
            82.2,
            "CodeOfConductGate_WorkshopLab_anonymized_stat_Evt045"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_046",
            "pledge_version_ack_careerexpo",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "DataScienceClub_CodeOfConductGate",
            41,
            2,
            1.9,
            94.7,
            "CodeOfConductGate_CareerExpo_pledge_version_ack_Evt046"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_047",
            "warning_cooldown_alumnisummit",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "AthleticsCouncil_CodeOfConductGate",
            60,
            3,
            2.05,
            91.2,
            "CodeOfConductGate_AlumniSummit_warning_cooldown_Evt047"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_048",
            "ban_appeal_board_founderpitch",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "FinTechForum_CodeOfConductGate",
            89,
            4,
            1.0,
            95.0,
            "CodeOfConductGate_FounderPitch_ban_appeal_board_Evt048"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_049",
            "cross_club_sync_volunteerdrive",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "EntrepreneurCell_CodeOfConductGate",
            148,
            5,
            1.15,
            91.2,
            "CodeOfConductGate_VolunteerDrive_cross_club_sync_Evt049"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_050",
            "anonymized_stat_cluborientation",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "RoboticsSociety_CodeOfConductGate",
            212,
            1,
            1.3,
            87.2,
            "CodeOfConductGate_ClubOrientation_anonymized_stat_Evt050"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_051",
            "pledge_version_ack_certificationexam",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "DataScienceClub_CodeOfConductGate",
            276,
            2,
            1.45,
            82.2,
            "CodeOfConductGate_CertificationExam_pledge_version_ack_Evt051"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_052",
            "warning_cooldown_techsymposium",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "AthleticsCouncil_CodeOfConductGate",
            65,
            3,
            1.6,
            94.7,
            "CodeOfConductGate_TechSymposium_warning_cooldown_Evt052"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_053",
            "ban_appeal_board_culturalfest",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "FinTechForum_CodeOfConductGate",
            84,
            4,
            1.75,
            91.2,
            "CodeOfConductGate_CulturalFest_ban_appeal_board_Evt053"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_054",
            "cross_club_sync_sportsleague",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "EntrepreneurCell_CodeOfConductGate",
            113,
            5,
            1.9,
            95.0,
            "CodeOfConductGate_SportsLeague_cross_club_sync_Evt054"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_055",
            "anonymized_stat_researchcolloquium",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "RoboticsSociety_CodeOfConductGate",
            172,
            1,
            2.05,
            91.2,
            "CodeOfConductGate_ResearchColloquium_anonymized_stat_Evt055"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_056",
            "pledge_version_ack_opensourceday",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "DataScienceClub_CodeOfConductGate",
            236,
            2,
            1.0,
            87.2,
            "CodeOfConductGate_OpenSourceDay_pledge_version_ack_Evt056"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_057",
            "warning_cooldown_keynoteplenary",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "AthleticsCouncil_CodeOfConductGate",
            300,
            3,
            1.15,
            82.2,
            "CodeOfConductGate_KeynotePlenary_warning_cooldown_Evt057"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_058",
            "ban_appeal_board_paneldebate",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "FinTechForum_CodeOfConductGate",
            89,
            4,
            1.3,
            94.7,
            "CodeOfConductGate_PanelDebate_ban_appeal_board_Evt058"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_059",
            "cross_club_sync_campushackathon",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "EntrepreneurCell_CodeOfConductGate",
            108,
            5,
            1.45,
            91.2,
            "CodeOfConductGate_CampusHackathon_cross_club_sync_Evt059"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_060",
            "anonymized_stat_workshoplab",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "RoboticsSociety_CodeOfConductGate",
            137,
            1,
            1.6,
            95.0,
            "CodeOfConductGate_WorkshopLab_anonymized_stat_Evt060"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_061",
            "pledge_version_ack_careerexpo",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "DataScienceClub_CodeOfConductGate",
            196,
            2,
            1.75,
            91.2,
            "CodeOfConductGate_CareerExpo_pledge_version_ack_Evt061"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_062",
            "warning_cooldown_alumnisummit",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "AthleticsCouncil_CodeOfConductGate",
            260,
            3,
            1.9,
            87.2,
            "CodeOfConductGate_AlumniSummit_warning_cooldown_Evt062"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_063",
            "ban_appeal_board_founderpitch",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "FinTechForum_CodeOfConductGate",
            240,
            4,
            2.05,
            82.2,
            "CodeOfConductGate_FounderPitch_ban_appeal_board_Evt063"
        ));
        return entries;
    }

    private static List<CodeOfConductGatePolicyRule> loadStageDeltaPolicies() {
        List<CodeOfConductGatePolicyRule> entries = new ArrayList<>(22);
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_064",
            "cross_club_sync_careerexpo",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "CyberDefenseLab_CodeOfConductGate",
            44,
            5,
            1.0,
            92.4,
            "CodeOfConductGate_CareerExpo_cross_club_sync_Evt064"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_065",
            "anonymized_stat_alumnisummit",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "DebateUnion_CodeOfConductGate",
            73,
            1,
            1.15,
            89.0,
            "CodeOfConductGate_AlumniSummit_anonymized_stat_Evt065"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_066",
            "pledge_version_ack_founderpitch",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "DesignCollective_CodeOfConductGate",
            132,
            2,
            1.3,
            92.4,
            "CodeOfConductGate_FounderPitch_pledge_version_ack_Evt066"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_067",
            "warning_cooldown_volunteerdrive",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "CloudNativeChapter_CodeOfConductGate",
            196,
            3,
            1.45,
            88.4,
            "CodeOfConductGate_VolunteerDrive_warning_cooldown_Evt067"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_068",
            "ban_appeal_board_cluborientation",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "EngineeringGuild_CodeOfConductGate",
            260,
            4,
            1.6,
            83.4,
            "CodeOfConductGate_ClubOrientation_ban_appeal_board_Evt068"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_069",
            "cross_club_sync_certificationexam",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "CyberDefenseLab_CodeOfConductGate",
            49,
            5,
            1.75,
            95.9,
            "CodeOfConductGate_CertificationExam_cross_club_sync_Evt069"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_070",
            "anonymized_stat_techsymposium",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "DebateUnion_CodeOfConductGate",
            68,
            1,
            1.9,
            92.4,
            "CodeOfConductGate_TechSymposium_anonymized_stat_Evt070"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_071",
            "pledge_version_ack_culturalfest",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "DesignCollective_CodeOfConductGate",
            97,
            2,
            2.05,
            89.0,
            "CodeOfConductGate_CulturalFest_pledge_version_ack_Evt071"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_072",
            "warning_cooldown_sportsleague",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "CloudNativeChapter_CodeOfConductGate",
            156,
            3,
            1.0,
            92.4,
            "CodeOfConductGate_SportsLeague_warning_cooldown_Evt072"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_073",
            "ban_appeal_board_researchcolloquium",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "EngineeringGuild_CodeOfConductGate",
            220,
            4,
            1.15,
            88.4,
            "CodeOfConductGate_ResearchColloquium_ban_appeal_board_Evt073"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_074",
            "cross_club_sync_opensourceday",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "CyberDefenseLab_CodeOfConductGate",
            284,
            5,
            1.3,
            83.4,
            "CodeOfConductGate_OpenSourceDay_cross_club_sync_Evt074"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_075",
            "anonymized_stat_keynoteplenary",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "DebateUnion_CodeOfConductGate",
            73,
            1,
            1.45,
            95.9,
            "CodeOfConductGate_KeynotePlenary_anonymized_stat_Evt075"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_076",
            "pledge_version_ack_paneldebate",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "DesignCollective_CodeOfConductGate",
            92,
            2,
            1.6,
            92.4,
            "CodeOfConductGate_PanelDebate_pledge_version_ack_Evt076"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_077",
            "warning_cooldown_campushackathon",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "CloudNativeChapter_CodeOfConductGate",
            121,
            3,
            1.75,
            89.0,
            "CodeOfConductGate_CampusHackathon_warning_cooldown_Evt077"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_078",
            "ban_appeal_board_workshoplab",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "EngineeringGuild_CodeOfConductGate",
            180,
            4,
            1.9,
            92.4,
            "CodeOfConductGate_WorkshopLab_ban_appeal_board_Evt078"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_079",
            "cross_club_sync_careerexpo",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "CyberDefenseLab_CodeOfConductGate",
            244,
            5,
            2.05,
            88.4,
            "CodeOfConductGate_CareerExpo_cross_club_sync_Evt079"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_080",
            "anonymized_stat_alumnisummit",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "DebateUnion_CodeOfConductGate",
            308,
            1,
            1.0,
            83.4,
            "CodeOfConductGate_AlumniSummit_anonymized_stat_Evt080"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_081",
            "pledge_version_ack_founderpitch",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "DesignCollective_CodeOfConductGate",
            97,
            2,
            1.15,
            95.9,
            "CodeOfConductGate_FounderPitch_pledge_version_ack_Evt081"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_082",
            "warning_cooldown_volunteerdrive",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "CloudNativeChapter_CodeOfConductGate",
            116,
            3,
            1.3,
            92.4,
            "CodeOfConductGate_VolunteerDrive_warning_cooldown_Evt082"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_083",
            "ban_appeal_board_cluborientation",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "EngineeringGuild_CodeOfConductGate",
            145,
            4,
            1.45,
            89.0,
            "CodeOfConductGate_ClubOrientation_ban_appeal_board_Evt083"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_084",
            "cross_club_sync_certificationexam",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "CyberDefenseLab_CodeOfConductGate",
            120,
            5,
            1.6,
            92.4,
            "CodeOfConductGate_CertificationExam_cross_club_sync_Evt084"
        ));
        return entries;
    }

    private static List<CodeOfConductGatePolicyRule> loadStageEpsilonPolicies() {
        List<CodeOfConductGatePolicyRule> entries = new ArrayList<>(22);
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_085",
            "anonymized_stat_volunteerdrive",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "DataScienceClub_CodeOfConductGate",
            244,
            1,
            1.75,
            84.6,
            "CodeOfConductGate_VolunteerDrive_anonymized_stat_Evt085"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_086",
            "pledge_version_ack_cluborientation",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "AthleticsCouncil_CodeOfConductGate",
            33,
            2,
            1.9,
            97.0,
            "CodeOfConductGate_ClubOrientation_pledge_version_ack_Evt086"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_087",
            "warning_cooldown_certificationexam",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "FinTechForum_CodeOfConductGate",
            52,
            3,
            2.05,
            93.6,
            "CodeOfConductGate_CertificationExam_warning_cooldown_Evt087"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_088",
            "ban_appeal_board_techsymposium",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "EntrepreneurCell_CodeOfConductGate",
            81,
            4,
            1.0,
            90.2,
            "CodeOfConductGate_TechSymposium_ban_appeal_board_Evt088"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_089",
            "cross_club_sync_culturalfest",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "RoboticsSociety_CodeOfConductGate",
            140,
            5,
            1.15,
            86.4,
            "CodeOfConductGate_CulturalFest_cross_club_sync_Evt089"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_090",
            "anonymized_stat_sportsleague",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "DataScienceClub_CodeOfConductGate",
            204,
            1,
            1.3,
            89.6,
            "CodeOfConductGate_SportsLeague_anonymized_stat_Evt090"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_091",
            "pledge_version_ack_researchcolloquium",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "AthleticsCouncil_CodeOfConductGate",
            268,
            2,
            1.45,
            84.6,
            "CodeOfConductGate_ResearchColloquium_pledge_version_ack_Evt091"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_092",
            "warning_cooldown_opensourceday",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "FinTechForum_CodeOfConductGate",
            57,
            3,
            1.6,
            97.0,
            "CodeOfConductGate_OpenSourceDay_warning_cooldown_Evt092"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_093",
            "ban_appeal_board_keynoteplenary",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "EntrepreneurCell_CodeOfConductGate",
            76,
            4,
            1.75,
            93.6,
            "CodeOfConductGate_KeynotePlenary_ban_appeal_board_Evt093"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_094",
            "cross_club_sync_paneldebate",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "RoboticsSociety_CodeOfConductGate",
            105,
            5,
            1.9,
            90.2,
            "CodeOfConductGate_PanelDebate_cross_club_sync_Evt094"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_095",
            "anonymized_stat_campushackathon",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "DataScienceClub_CodeOfConductGate",
            164,
            1,
            2.05,
            86.4,
            "CodeOfConductGate_CampusHackathon_anonymized_stat_Evt095"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_096",
            "pledge_version_ack_workshoplab",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "AthleticsCouncil_CodeOfConductGate",
            228,
            2,
            1.0,
            89.6,
            "CodeOfConductGate_WorkshopLab_pledge_version_ack_Evt096"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_097",
            "warning_cooldown_careerexpo",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "FinTechForum_CodeOfConductGate",
            292,
            3,
            1.15,
            84.6,
            "CodeOfConductGate_CareerExpo_warning_cooldown_Evt097"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_098",
            "ban_appeal_board_alumnisummit",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "EntrepreneurCell_CodeOfConductGate",
            81,
            4,
            1.3,
            97.0,
            "CodeOfConductGate_AlumniSummit_ban_appeal_board_Evt098"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_099",
            "cross_club_sync_founderpitch",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "RoboticsSociety_CodeOfConductGate",
            100,
            5,
            1.45,
            93.6,
            "CodeOfConductGate_FounderPitch_cross_club_sync_Evt099"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_100",
            "anonymized_stat_volunteerdrive",
            "WS_FANOUT_SHARD_CODEOFCONDUCTGATE",
            "DataScienceClub_CodeOfConductGate",
            129,
            1,
            1.6,
            90.2,
            "CodeOfConductGate_VolunteerDrive_anonymized_stat_Evt100"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_pledge_version_ack_101",
            "pledge_version_ack_cluborientation",
            "BATCH_ASYNC_JOB_CODEOFCONDUCTGATE",
            "AthleticsCouncil_CodeOfConductGate",
            188,
            2,
            1.75,
            86.4,
            "CodeOfConductGate_ClubOrientation_pledge_version_ack_Evt101"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_warning_cooldown_102",
            "warning_cooldown_certificationexam",
            "SANDBOX_WEBHOOK_CODEOFCONDUCTGATE",
            "FinTechForum_CodeOfConductGate",
            252,
            3,
            1.9,
            89.6,
            "CodeOfConductGate_CertificationExam_warning_cooldown_Evt102"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_ban_appeal_board_103",
            "ban_appeal_board_techsymposium",
            "PDF_RENDER_POOL_CODEOFCONDUCTGATE",
            "EntrepreneurCell_CodeOfConductGate",
            316,
            4,
            2.05,
            84.6,
            "CodeOfConductGate_TechSymposium_ban_appeal_board_Evt103"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_cross_club_sync_104",
            "cross_club_sync_culturalfest",
            "TX_PESSIMISTIC_CODEOFCONDUCTGATE",
            "RoboticsSociety_CodeOfConductGate",
            105,
            5,
            1.0,
            97.0,
            "CodeOfConductGate_CulturalFest_cross_club_sync_Evt104"
        ));
        entries.add(new CodeOfConductGatePolicyRule(
            "es_code_of_conduct_gate_anonymized_stat_105",
            "anonymized_stat_sportsleague",
            "INDEX_COVERED_CODEOFCONDUCTGATE",
            "DataScienceClub_CodeOfConductGate",
            40,
            1,
            1.15,
            93.6,
            "CodeOfConductGate_SportsLeague_anonymized_stat_Evt105"
        ));
        return entries;
    }

    public double computeCodeOfConductGatePledgeVersionAckSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CodeOfConductGate.pledge_version_ack");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCodeOfConductGateWarningCooldownSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CodeOfConductGate.warning_cooldown");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCodeOfConductGateBanAppealBoardSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CodeOfConductGate.ban_appeal_board");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCodeOfConductGateCrossClubSyncSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CodeOfConductGate.cross_club_sync");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCodeOfConductGateAnonymizedStatSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CodeOfConductGate.anonymized_stat");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
