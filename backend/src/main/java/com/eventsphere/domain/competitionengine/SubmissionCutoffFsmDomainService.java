package com.eventsphere.domain.competitionengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionCutoffFsmDomainService {

    public record SubmissionCutoffFsmPolicyRule(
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

    public record SubmissionCutoffFsmAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<SubmissionCutoffFsmPolicyRule> violations
    ) {}

    private final Map<String, SubmissionCutoffFsmPolicyRule> policyCatalog = new LinkedHashMap<>();

    public SubmissionCutoffFsmDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<SubmissionCutoffFsmPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public SubmissionCutoffFsmAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<SubmissionCutoffFsmPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new SubmissionCutoffFsmAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<SubmissionCutoffFsmPolicyRule> loadStageAlphaPolicies() {
        List<SubmissionCutoffFsmPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_001",
            "devpost_zip_hash_techsymposium",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "RoboticsSociety_SubmissionCutoffFsm",
            44,
            2,
            1.15,
            96.0,
            "SubmissionCutoffFsm_TechSymposium_devpost_zip_hash_Evt001"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_002",
            "demo_video_dur_culturalfest",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "DataScienceClub_SubmissionCutoffFsm",
            73,
            3,
            1.3,
            92.6,
            "SubmissionCutoffFsm_CulturalFest_demo_video_dur_Evt002"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_003",
            "late_grace_5m_sportsleague",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "AthleticsCouncil_SubmissionCutoffFsm",
            132,
            4,
            1.45,
            88.8,
            "SubmissionCutoffFsm_SportsLeague_late_grace_5m_Evt003"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_004",
            "readme_check_ok_researchcolloquium",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "FinTechForum_SubmissionCutoffFsm",
            196,
            5,
            1.6,
            84.8,
            "SubmissionCutoffFsm_ResearchColloquium_readme_check_ok_Evt004"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_005",
            "plagiarism_flag_opensourceday",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "EntrepreneurCell_SubmissionCutoffFsm",
            260,
            1,
            1.75,
            79.8,
            "SubmissionCutoffFsm_OpenSourceDay_plagiarism_flag_Evt005"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_006",
            "devpost_zip_hash_keynoteplenary",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "RoboticsSociety_SubmissionCutoffFsm",
            49,
            2,
            1.9,
            97.0,
            "SubmissionCutoffFsm_KeynotePlenary_devpost_zip_hash_Evt006"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_007",
            "demo_video_dur_paneldebate",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "DataScienceClub_SubmissionCutoffFsm",
            68,
            3,
            2.05,
            96.0,
            "SubmissionCutoffFsm_PanelDebate_demo_video_dur_Evt007"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_008",
            "late_grace_5m_campushackathon",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "AthleticsCouncil_SubmissionCutoffFsm",
            97,
            4,
            1.0,
            92.6,
            "SubmissionCutoffFsm_CampusHackathon_late_grace_5m_Evt008"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_009",
            "readme_check_ok_workshoplab",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "FinTechForum_SubmissionCutoffFsm",
            156,
            5,
            1.15,
            88.8,
            "SubmissionCutoffFsm_WorkshopLab_readme_check_ok_Evt009"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_010",
            "plagiarism_flag_careerexpo",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "EntrepreneurCell_SubmissionCutoffFsm",
            220,
            1,
            1.3,
            84.8,
            "SubmissionCutoffFsm_CareerExpo_plagiarism_flag_Evt010"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_011",
            "devpost_zip_hash_alumnisummit",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "RoboticsSociety_SubmissionCutoffFsm",
            284,
            2,
            1.45,
            79.8,
            "SubmissionCutoffFsm_AlumniSummit_devpost_zip_hash_Evt011"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_012",
            "demo_video_dur_founderpitch",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "DataScienceClub_SubmissionCutoffFsm",
            73,
            3,
            1.6,
            97.0,
            "SubmissionCutoffFsm_FounderPitch_demo_video_dur_Evt012"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_013",
            "late_grace_5m_volunteerdrive",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "AthleticsCouncil_SubmissionCutoffFsm",
            92,
            4,
            1.75,
            96.0,
            "SubmissionCutoffFsm_VolunteerDrive_late_grace_5m_Evt013"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_014",
            "readme_check_ok_cluborientation",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "FinTechForum_SubmissionCutoffFsm",
            121,
            5,
            1.9,
            92.6,
            "SubmissionCutoffFsm_ClubOrientation_readme_check_ok_Evt014"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_015",
            "plagiarism_flag_certificationexam",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "EntrepreneurCell_SubmissionCutoffFsm",
            180,
            1,
            2.05,
            88.8,
            "SubmissionCutoffFsm_CertificationExam_plagiarism_flag_Evt015"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_016",
            "devpost_zip_hash_techsymposium",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "RoboticsSociety_SubmissionCutoffFsm",
            244,
            2,
            1.0,
            84.8,
            "SubmissionCutoffFsm_TechSymposium_devpost_zip_hash_Evt016"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_017",
            "demo_video_dur_culturalfest",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "DataScienceClub_SubmissionCutoffFsm",
            308,
            3,
            1.15,
            79.8,
            "SubmissionCutoffFsm_CulturalFest_demo_video_dur_Evt017"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_018",
            "late_grace_5m_sportsleague",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "AthleticsCouncil_SubmissionCutoffFsm",
            97,
            4,
            1.3,
            97.0,
            "SubmissionCutoffFsm_SportsLeague_late_grace_5m_Evt018"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_019",
            "readme_check_ok_researchcolloquium",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "FinTechForum_SubmissionCutoffFsm",
            116,
            5,
            1.45,
            96.0,
            "SubmissionCutoffFsm_ResearchColloquium_readme_check_ok_Evt019"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_020",
            "plagiarism_flag_opensourceday",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "EntrepreneurCell_SubmissionCutoffFsm",
            145,
            1,
            1.6,
            92.6,
            "SubmissionCutoffFsm_OpenSourceDay_plagiarism_flag_Evt020"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_021",
            "devpost_zip_hash_keynoteplenary",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "RoboticsSociety_SubmissionCutoffFsm",
            120,
            2,
            1.75,
            88.8,
            "SubmissionCutoffFsm_KeynotePlenary_devpost_zip_hash_Evt021"
        ));
        return entries;
    }

    private static List<SubmissionCutoffFsmPolicyRule> loadStageBetaPolicies() {
        List<SubmissionCutoffFsmPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_022",
            "demo_video_dur_researchcolloquium",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "DesignCollective_SubmissionCutoffFsm",
            244,
            3,
            1.9,
            81.0,
            "SubmissionCutoffFsm_ResearchColloquium_demo_video_dur_Evt022"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_023",
            "late_grace_5m_opensourceday",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "CloudNativeChapter_SubmissionCutoffFsm",
            33,
            4,
            2.05,
            93.5,
            "SubmissionCutoffFsm_OpenSourceDay_late_grace_5m_Evt023"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_024",
            "readme_check_ok_keynoteplenary",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "EngineeringGuild_SubmissionCutoffFsm",
            52,
            5,
            1.0,
            97.0,
            "SubmissionCutoffFsm_KeynotePlenary_readme_check_ok_Evt024"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_025",
            "plagiarism_flag_paneldebate",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "CyberDefenseLab_SubmissionCutoffFsm",
            81,
            1,
            1.15,
            93.8,
            "SubmissionCutoffFsm_PanelDebate_plagiarism_flag_Evt025"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_026",
            "devpost_zip_hash_campushackathon",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "DebateUnion_SubmissionCutoffFsm",
            140,
            2,
            1.3,
            90.0,
            "SubmissionCutoffFsm_CampusHackathon_devpost_zip_hash_Evt026"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_027",
            "demo_video_dur_workshoplab",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "DesignCollective_SubmissionCutoffFsm",
            204,
            3,
            1.45,
            86.0,
            "SubmissionCutoffFsm_WorkshopLab_demo_video_dur_Evt027"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_028",
            "late_grace_5m_careerexpo",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "CloudNativeChapter_SubmissionCutoffFsm",
            268,
            4,
            1.6,
            81.0,
            "SubmissionCutoffFsm_CareerExpo_late_grace_5m_Evt028"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_029",
            "readme_check_ok_alumnisummit",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "EngineeringGuild_SubmissionCutoffFsm",
            57,
            5,
            1.75,
            93.5,
            "SubmissionCutoffFsm_AlumniSummit_readme_check_ok_Evt029"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_030",
            "plagiarism_flag_founderpitch",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "CyberDefenseLab_SubmissionCutoffFsm",
            76,
            1,
            1.9,
            97.0,
            "SubmissionCutoffFsm_FounderPitch_plagiarism_flag_Evt030"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_031",
            "devpost_zip_hash_volunteerdrive",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "DebateUnion_SubmissionCutoffFsm",
            105,
            2,
            2.05,
            93.8,
            "SubmissionCutoffFsm_VolunteerDrive_devpost_zip_hash_Evt031"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_032",
            "demo_video_dur_cluborientation",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "DesignCollective_SubmissionCutoffFsm",
            164,
            3,
            1.0,
            90.0,
            "SubmissionCutoffFsm_ClubOrientation_demo_video_dur_Evt032"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_033",
            "late_grace_5m_certificationexam",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "CloudNativeChapter_SubmissionCutoffFsm",
            228,
            4,
            1.15,
            86.0,
            "SubmissionCutoffFsm_CertificationExam_late_grace_5m_Evt033"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_034",
            "readme_check_ok_techsymposium",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "EngineeringGuild_SubmissionCutoffFsm",
            292,
            5,
            1.3,
            81.0,
            "SubmissionCutoffFsm_TechSymposium_readme_check_ok_Evt034"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_035",
            "plagiarism_flag_culturalfest",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "CyberDefenseLab_SubmissionCutoffFsm",
            81,
            1,
            1.45,
            93.5,
            "SubmissionCutoffFsm_CulturalFest_plagiarism_flag_Evt035"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_036",
            "devpost_zip_hash_sportsleague",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "DebateUnion_SubmissionCutoffFsm",
            100,
            2,
            1.6,
            97.0,
            "SubmissionCutoffFsm_SportsLeague_devpost_zip_hash_Evt036"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_037",
            "demo_video_dur_researchcolloquium",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "DesignCollective_SubmissionCutoffFsm",
            129,
            3,
            1.75,
            93.8,
            "SubmissionCutoffFsm_ResearchColloquium_demo_video_dur_Evt037"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_038",
            "late_grace_5m_opensourceday",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "CloudNativeChapter_SubmissionCutoffFsm",
            188,
            4,
            1.9,
            90.0,
            "SubmissionCutoffFsm_OpenSourceDay_late_grace_5m_Evt038"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_039",
            "readme_check_ok_keynoteplenary",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "EngineeringGuild_SubmissionCutoffFsm",
            252,
            5,
            2.05,
            86.0,
            "SubmissionCutoffFsm_KeynotePlenary_readme_check_ok_Evt039"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_040",
            "plagiarism_flag_paneldebate",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "CyberDefenseLab_SubmissionCutoffFsm",
            316,
            1,
            1.0,
            81.0,
            "SubmissionCutoffFsm_PanelDebate_plagiarism_flag_Evt040"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_041",
            "devpost_zip_hash_campushackathon",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "DebateUnion_SubmissionCutoffFsm",
            105,
            2,
            1.15,
            93.5,
            "SubmissionCutoffFsm_CampusHackathon_devpost_zip_hash_Evt041"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_042",
            "demo_video_dur_workshoplab",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "DesignCollective_SubmissionCutoffFsm",
            40,
            3,
            1.3,
            97.0,
            "SubmissionCutoffFsm_WorkshopLab_demo_video_dur_Evt042"
        ));
        return entries;
    }

    private static List<SubmissionCutoffFsmPolicyRule> loadStageGammaPolicies() {
        List<SubmissionCutoffFsmPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_043",
            "late_grace_5m_paneldebate",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "FinTechForum_SubmissionCutoffFsm",
            124,
            4,
            1.45,
            91.2,
            "SubmissionCutoffFsm_PanelDebate_late_grace_5m_Evt043"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_044",
            "readme_check_ok_campushackathon",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "EntrepreneurCell_SubmissionCutoffFsm",
            188,
            5,
            1.6,
            87.2,
            "SubmissionCutoffFsm_CampusHackathon_readme_check_ok_Evt044"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_045",
            "plagiarism_flag_workshoplab",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "RoboticsSociety_SubmissionCutoffFsm",
            252,
            1,
            1.75,
            82.2,
            "SubmissionCutoffFsm_WorkshopLab_plagiarism_flag_Evt045"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_046",
            "devpost_zip_hash_careerexpo",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "DataScienceClub_SubmissionCutoffFsm",
            41,
            2,
            1.9,
            94.7,
            "SubmissionCutoffFsm_CareerExpo_devpost_zip_hash_Evt046"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_047",
            "demo_video_dur_alumnisummit",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "AthleticsCouncil_SubmissionCutoffFsm",
            60,
            3,
            2.05,
            91.2,
            "SubmissionCutoffFsm_AlumniSummit_demo_video_dur_Evt047"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_048",
            "late_grace_5m_founderpitch",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "FinTechForum_SubmissionCutoffFsm",
            89,
            4,
            1.0,
            95.0,
            "SubmissionCutoffFsm_FounderPitch_late_grace_5m_Evt048"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_049",
            "readme_check_ok_volunteerdrive",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "EntrepreneurCell_SubmissionCutoffFsm",
            148,
            5,
            1.15,
            91.2,
            "SubmissionCutoffFsm_VolunteerDrive_readme_check_ok_Evt049"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_050",
            "plagiarism_flag_cluborientation",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "RoboticsSociety_SubmissionCutoffFsm",
            212,
            1,
            1.3,
            87.2,
            "SubmissionCutoffFsm_ClubOrientation_plagiarism_flag_Evt050"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_051",
            "devpost_zip_hash_certificationexam",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "DataScienceClub_SubmissionCutoffFsm",
            276,
            2,
            1.45,
            82.2,
            "SubmissionCutoffFsm_CertificationExam_devpost_zip_hash_Evt051"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_052",
            "demo_video_dur_techsymposium",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "AthleticsCouncil_SubmissionCutoffFsm",
            65,
            3,
            1.6,
            94.7,
            "SubmissionCutoffFsm_TechSymposium_demo_video_dur_Evt052"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_053",
            "late_grace_5m_culturalfest",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "FinTechForum_SubmissionCutoffFsm",
            84,
            4,
            1.75,
            91.2,
            "SubmissionCutoffFsm_CulturalFest_late_grace_5m_Evt053"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_054",
            "readme_check_ok_sportsleague",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "EntrepreneurCell_SubmissionCutoffFsm",
            113,
            5,
            1.9,
            95.0,
            "SubmissionCutoffFsm_SportsLeague_readme_check_ok_Evt054"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_055",
            "plagiarism_flag_researchcolloquium",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "RoboticsSociety_SubmissionCutoffFsm",
            172,
            1,
            2.05,
            91.2,
            "SubmissionCutoffFsm_ResearchColloquium_plagiarism_flag_Evt055"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_056",
            "devpost_zip_hash_opensourceday",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "DataScienceClub_SubmissionCutoffFsm",
            236,
            2,
            1.0,
            87.2,
            "SubmissionCutoffFsm_OpenSourceDay_devpost_zip_hash_Evt056"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_057",
            "demo_video_dur_keynoteplenary",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "AthleticsCouncil_SubmissionCutoffFsm",
            300,
            3,
            1.15,
            82.2,
            "SubmissionCutoffFsm_KeynotePlenary_demo_video_dur_Evt057"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_058",
            "late_grace_5m_paneldebate",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "FinTechForum_SubmissionCutoffFsm",
            89,
            4,
            1.3,
            94.7,
            "SubmissionCutoffFsm_PanelDebate_late_grace_5m_Evt058"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_059",
            "readme_check_ok_campushackathon",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "EntrepreneurCell_SubmissionCutoffFsm",
            108,
            5,
            1.45,
            91.2,
            "SubmissionCutoffFsm_CampusHackathon_readme_check_ok_Evt059"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_060",
            "plagiarism_flag_workshoplab",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "RoboticsSociety_SubmissionCutoffFsm",
            137,
            1,
            1.6,
            95.0,
            "SubmissionCutoffFsm_WorkshopLab_plagiarism_flag_Evt060"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_061",
            "devpost_zip_hash_careerexpo",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "DataScienceClub_SubmissionCutoffFsm",
            196,
            2,
            1.75,
            91.2,
            "SubmissionCutoffFsm_CareerExpo_devpost_zip_hash_Evt061"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_062",
            "demo_video_dur_alumnisummit",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "AthleticsCouncil_SubmissionCutoffFsm",
            260,
            3,
            1.9,
            87.2,
            "SubmissionCutoffFsm_AlumniSummit_demo_video_dur_Evt062"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_063",
            "late_grace_5m_founderpitch",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "FinTechForum_SubmissionCutoffFsm",
            240,
            4,
            2.05,
            82.2,
            "SubmissionCutoffFsm_FounderPitch_late_grace_5m_Evt063"
        ));
        return entries;
    }

    private static List<SubmissionCutoffFsmPolicyRule> loadStageDeltaPolicies() {
        List<SubmissionCutoffFsmPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_064",
            "readme_check_ok_careerexpo",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "CyberDefenseLab_SubmissionCutoffFsm",
            44,
            5,
            1.0,
            92.4,
            "SubmissionCutoffFsm_CareerExpo_readme_check_ok_Evt064"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_065",
            "plagiarism_flag_alumnisummit",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "DebateUnion_SubmissionCutoffFsm",
            73,
            1,
            1.15,
            89.0,
            "SubmissionCutoffFsm_AlumniSummit_plagiarism_flag_Evt065"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_066",
            "devpost_zip_hash_founderpitch",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "DesignCollective_SubmissionCutoffFsm",
            132,
            2,
            1.3,
            92.4,
            "SubmissionCutoffFsm_FounderPitch_devpost_zip_hash_Evt066"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_067",
            "demo_video_dur_volunteerdrive",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "CloudNativeChapter_SubmissionCutoffFsm",
            196,
            3,
            1.45,
            88.4,
            "SubmissionCutoffFsm_VolunteerDrive_demo_video_dur_Evt067"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_068",
            "late_grace_5m_cluborientation",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "EngineeringGuild_SubmissionCutoffFsm",
            260,
            4,
            1.6,
            83.4,
            "SubmissionCutoffFsm_ClubOrientation_late_grace_5m_Evt068"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_069",
            "readme_check_ok_certificationexam",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "CyberDefenseLab_SubmissionCutoffFsm",
            49,
            5,
            1.75,
            95.9,
            "SubmissionCutoffFsm_CertificationExam_readme_check_ok_Evt069"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_070",
            "plagiarism_flag_techsymposium",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "DebateUnion_SubmissionCutoffFsm",
            68,
            1,
            1.9,
            92.4,
            "SubmissionCutoffFsm_TechSymposium_plagiarism_flag_Evt070"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_071",
            "devpost_zip_hash_culturalfest",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "DesignCollective_SubmissionCutoffFsm",
            97,
            2,
            2.05,
            89.0,
            "SubmissionCutoffFsm_CulturalFest_devpost_zip_hash_Evt071"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_072",
            "demo_video_dur_sportsleague",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "CloudNativeChapter_SubmissionCutoffFsm",
            156,
            3,
            1.0,
            92.4,
            "SubmissionCutoffFsm_SportsLeague_demo_video_dur_Evt072"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_073",
            "late_grace_5m_researchcolloquium",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "EngineeringGuild_SubmissionCutoffFsm",
            220,
            4,
            1.15,
            88.4,
            "SubmissionCutoffFsm_ResearchColloquium_late_grace_5m_Evt073"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_074",
            "readme_check_ok_opensourceday",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "CyberDefenseLab_SubmissionCutoffFsm",
            284,
            5,
            1.3,
            83.4,
            "SubmissionCutoffFsm_OpenSourceDay_readme_check_ok_Evt074"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_075",
            "plagiarism_flag_keynoteplenary",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "DebateUnion_SubmissionCutoffFsm",
            73,
            1,
            1.45,
            95.9,
            "SubmissionCutoffFsm_KeynotePlenary_plagiarism_flag_Evt075"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_076",
            "devpost_zip_hash_paneldebate",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "DesignCollective_SubmissionCutoffFsm",
            92,
            2,
            1.6,
            92.4,
            "SubmissionCutoffFsm_PanelDebate_devpost_zip_hash_Evt076"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_077",
            "demo_video_dur_campushackathon",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "CloudNativeChapter_SubmissionCutoffFsm",
            121,
            3,
            1.75,
            89.0,
            "SubmissionCutoffFsm_CampusHackathon_demo_video_dur_Evt077"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_078",
            "late_grace_5m_workshoplab",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "EngineeringGuild_SubmissionCutoffFsm",
            180,
            4,
            1.9,
            92.4,
            "SubmissionCutoffFsm_WorkshopLab_late_grace_5m_Evt078"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_079",
            "readme_check_ok_careerexpo",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "CyberDefenseLab_SubmissionCutoffFsm",
            244,
            5,
            2.05,
            88.4,
            "SubmissionCutoffFsm_CareerExpo_readme_check_ok_Evt079"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_080",
            "plagiarism_flag_alumnisummit",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "DebateUnion_SubmissionCutoffFsm",
            308,
            1,
            1.0,
            83.4,
            "SubmissionCutoffFsm_AlumniSummit_plagiarism_flag_Evt080"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_081",
            "devpost_zip_hash_founderpitch",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "DesignCollective_SubmissionCutoffFsm",
            97,
            2,
            1.15,
            95.9,
            "SubmissionCutoffFsm_FounderPitch_devpost_zip_hash_Evt081"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_082",
            "demo_video_dur_volunteerdrive",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "CloudNativeChapter_SubmissionCutoffFsm",
            116,
            3,
            1.3,
            92.4,
            "SubmissionCutoffFsm_VolunteerDrive_demo_video_dur_Evt082"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_083",
            "late_grace_5m_cluborientation",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "EngineeringGuild_SubmissionCutoffFsm",
            145,
            4,
            1.45,
            89.0,
            "SubmissionCutoffFsm_ClubOrientation_late_grace_5m_Evt083"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_084",
            "readme_check_ok_certificationexam",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "CyberDefenseLab_SubmissionCutoffFsm",
            120,
            5,
            1.6,
            92.4,
            "SubmissionCutoffFsm_CertificationExam_readme_check_ok_Evt084"
        ));
        return entries;
    }

    private static List<SubmissionCutoffFsmPolicyRule> loadStageEpsilonPolicies() {
        List<SubmissionCutoffFsmPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_085",
            "plagiarism_flag_volunteerdrive",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "DataScienceClub_SubmissionCutoffFsm",
            244,
            1,
            1.75,
            84.6,
            "SubmissionCutoffFsm_VolunteerDrive_plagiarism_flag_Evt085"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_086",
            "devpost_zip_hash_cluborientation",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "AthleticsCouncil_SubmissionCutoffFsm",
            33,
            2,
            1.9,
            97.0,
            "SubmissionCutoffFsm_ClubOrientation_devpost_zip_hash_Evt086"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_087",
            "demo_video_dur_certificationexam",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "FinTechForum_SubmissionCutoffFsm",
            52,
            3,
            2.05,
            93.6,
            "SubmissionCutoffFsm_CertificationExam_demo_video_dur_Evt087"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_088",
            "late_grace_5m_techsymposium",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "EntrepreneurCell_SubmissionCutoffFsm",
            81,
            4,
            1.0,
            90.2,
            "SubmissionCutoffFsm_TechSymposium_late_grace_5m_Evt088"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_089",
            "readme_check_ok_culturalfest",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "RoboticsSociety_SubmissionCutoffFsm",
            140,
            5,
            1.15,
            86.4,
            "SubmissionCutoffFsm_CulturalFest_readme_check_ok_Evt089"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_090",
            "plagiarism_flag_sportsleague",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "DataScienceClub_SubmissionCutoffFsm",
            204,
            1,
            1.3,
            89.6,
            "SubmissionCutoffFsm_SportsLeague_plagiarism_flag_Evt090"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_091",
            "devpost_zip_hash_researchcolloquium",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "AthleticsCouncil_SubmissionCutoffFsm",
            268,
            2,
            1.45,
            84.6,
            "SubmissionCutoffFsm_ResearchColloquium_devpost_zip_hash_Evt091"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_092",
            "demo_video_dur_opensourceday",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "FinTechForum_SubmissionCutoffFsm",
            57,
            3,
            1.6,
            97.0,
            "SubmissionCutoffFsm_OpenSourceDay_demo_video_dur_Evt092"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_093",
            "late_grace_5m_keynoteplenary",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "EntrepreneurCell_SubmissionCutoffFsm",
            76,
            4,
            1.75,
            93.6,
            "SubmissionCutoffFsm_KeynotePlenary_late_grace_5m_Evt093"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_094",
            "readme_check_ok_paneldebate",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "RoboticsSociety_SubmissionCutoffFsm",
            105,
            5,
            1.9,
            90.2,
            "SubmissionCutoffFsm_PanelDebate_readme_check_ok_Evt094"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_095",
            "plagiarism_flag_campushackathon",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "DataScienceClub_SubmissionCutoffFsm",
            164,
            1,
            2.05,
            86.4,
            "SubmissionCutoffFsm_CampusHackathon_plagiarism_flag_Evt095"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_096",
            "devpost_zip_hash_workshoplab",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "AthleticsCouncil_SubmissionCutoffFsm",
            228,
            2,
            1.0,
            89.6,
            "SubmissionCutoffFsm_WorkshopLab_devpost_zip_hash_Evt096"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_097",
            "demo_video_dur_careerexpo",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "FinTechForum_SubmissionCutoffFsm",
            292,
            3,
            1.15,
            84.6,
            "SubmissionCutoffFsm_CareerExpo_demo_video_dur_Evt097"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_098",
            "late_grace_5m_alumnisummit",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "EntrepreneurCell_SubmissionCutoffFsm",
            81,
            4,
            1.3,
            97.0,
            "SubmissionCutoffFsm_AlumniSummit_late_grace_5m_Evt098"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_099",
            "readme_check_ok_founderpitch",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "RoboticsSociety_SubmissionCutoffFsm",
            100,
            5,
            1.45,
            93.6,
            "SubmissionCutoffFsm_FounderPitch_readme_check_ok_Evt099"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_100",
            "plagiarism_flag_volunteerdrive",
            "WS_FANOUT_SHARD_SUBMISSIONCUTOFFFSM",
            "DataScienceClub_SubmissionCutoffFsm",
            129,
            1,
            1.6,
            90.2,
            "SubmissionCutoffFsm_VolunteerDrive_plagiarism_flag_Evt100"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_devpost_zip_hash_101",
            "devpost_zip_hash_cluborientation",
            "BATCH_ASYNC_JOB_SUBMISSIONCUTOFFFSM",
            "AthleticsCouncil_SubmissionCutoffFsm",
            188,
            2,
            1.75,
            86.4,
            "SubmissionCutoffFsm_ClubOrientation_devpost_zip_hash_Evt101"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_demo_video_dur_102",
            "demo_video_dur_certificationexam",
            "SANDBOX_WEBHOOK_SUBMISSIONCUTOFFFSM",
            "FinTechForum_SubmissionCutoffFsm",
            252,
            3,
            1.9,
            89.6,
            "SubmissionCutoffFsm_CertificationExam_demo_video_dur_Evt102"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_late_grace_5m_103",
            "late_grace_5m_techsymposium",
            "PDF_RENDER_POOL_SUBMISSIONCUTOFFFSM",
            "EntrepreneurCell_SubmissionCutoffFsm",
            316,
            4,
            2.05,
            84.6,
            "SubmissionCutoffFsm_TechSymposium_late_grace_5m_Evt103"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_readme_check_ok_104",
            "readme_check_ok_culturalfest",
            "TX_PESSIMISTIC_SUBMISSIONCUTOFFFSM",
            "RoboticsSociety_SubmissionCutoffFsm",
            105,
            5,
            1.0,
            97.0,
            "SubmissionCutoffFsm_CulturalFest_readme_check_ok_Evt104"
        ));
        entries.add(new SubmissionCutoffFsmPolicyRule(
            "es_submission_cutoff_fsm_plagiarism_flag_105",
            "plagiarism_flag_sportsleague",
            "INDEX_COVERED_SUBMISSIONCUTOFFFSM",
            "DataScienceClub_SubmissionCutoffFsm",
            40,
            1,
            1.15,
            93.6,
            "SubmissionCutoffFsm_SportsLeague_plagiarism_flag_Evt105"
        ));
        return entries;
    }

    public double computeSubmissionCutoffFsmDevpostZipHashSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SubmissionCutoffFsm.devpost_zip_hash");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSubmissionCutoffFsmDemoVideoDurSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SubmissionCutoffFsm.demo_video_dur");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSubmissionCutoffFsmLateGrace5mSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SubmissionCutoffFsm.late_grace_5m");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSubmissionCutoffFsmReadmeCheckOkSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SubmissionCutoffFsm.readme_check_ok");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSubmissionCutoffFsmPlagiarismFlagSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SubmissionCutoffFsm.plagiarism_flag");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
