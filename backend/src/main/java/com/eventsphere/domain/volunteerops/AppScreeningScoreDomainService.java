package com.eventsphere.domain.volunteerops;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AppScreeningScoreDomainService {

    public record AppScreeningScorePolicyRule(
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

    public record AppScreeningScoreAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<AppScreeningScorePolicyRule> violations
    ) {}

    private final Map<String, AppScreeningScorePolicyRule> policyCatalog = new LinkedHashMap<>();

    public AppScreeningScoreDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<AppScreeningScorePolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public AppScreeningScoreAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<AppScreeningScorePolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new AppScreeningScoreAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<AppScreeningScorePolicyRule> loadStageAlphaPolicies() {
        List<AppScreeningScorePolicyRule> entries = new ArrayList<>(22);
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_001",
            "availability_overlap_techsymposium",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "RoboticsSociety_AppScreeningScore",
            44,
            2,
            1.15,
            96.0,
            "AppScreeningScore_TechSymposium_availability_overlap_Evt001"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_002",
            "prior_fest_exp_culturalfest",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "DataScienceClub_AppScreeningScore",
            73,
            3,
            1.3,
            92.6,
            "AppScreeningScore_CulturalFest_prior_fest_exp_Evt002"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_003",
            "first_aid_bonus_sportsleague",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "AthleticsCouncil_AppScreeningScore",
            132,
            4,
            1.45,
            88.8,
            "AppScreeningScore_SportsLeague_first_aid_bonus_Evt003"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_004",
            "bilingual_credit_researchcolloquium",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "FinTechForum_AppScreeningScore",
            196,
            5,
            1.6,
            84.8,
            "AppScreeningScore_ResearchColloquium_bilingual_credit_Evt004"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_005",
            "waitlist_backfill_opensourceday",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "EntrepreneurCell_AppScreeningScore",
            260,
            1,
            1.75,
            79.8,
            "AppScreeningScore_OpenSourceDay_waitlist_backfill_Evt005"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_006",
            "availability_overlap_keynoteplenary",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "RoboticsSociety_AppScreeningScore",
            49,
            2,
            1.9,
            97.0,
            "AppScreeningScore_KeynotePlenary_availability_overlap_Evt006"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_007",
            "prior_fest_exp_paneldebate",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "DataScienceClub_AppScreeningScore",
            68,
            3,
            2.05,
            96.0,
            "AppScreeningScore_PanelDebate_prior_fest_exp_Evt007"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_008",
            "first_aid_bonus_campushackathon",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "AthleticsCouncil_AppScreeningScore",
            97,
            4,
            1.0,
            92.6,
            "AppScreeningScore_CampusHackathon_first_aid_bonus_Evt008"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_009",
            "bilingual_credit_workshoplab",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "FinTechForum_AppScreeningScore",
            156,
            5,
            1.15,
            88.8,
            "AppScreeningScore_WorkshopLab_bilingual_credit_Evt009"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_010",
            "waitlist_backfill_careerexpo",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "EntrepreneurCell_AppScreeningScore",
            220,
            1,
            1.3,
            84.8,
            "AppScreeningScore_CareerExpo_waitlist_backfill_Evt010"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_011",
            "availability_overlap_alumnisummit",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "RoboticsSociety_AppScreeningScore",
            284,
            2,
            1.45,
            79.8,
            "AppScreeningScore_AlumniSummit_availability_overlap_Evt011"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_012",
            "prior_fest_exp_founderpitch",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "DataScienceClub_AppScreeningScore",
            73,
            3,
            1.6,
            97.0,
            "AppScreeningScore_FounderPitch_prior_fest_exp_Evt012"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_013",
            "first_aid_bonus_volunteerdrive",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "AthleticsCouncil_AppScreeningScore",
            92,
            4,
            1.75,
            96.0,
            "AppScreeningScore_VolunteerDrive_first_aid_bonus_Evt013"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_014",
            "bilingual_credit_cluborientation",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "FinTechForum_AppScreeningScore",
            121,
            5,
            1.9,
            92.6,
            "AppScreeningScore_ClubOrientation_bilingual_credit_Evt014"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_015",
            "waitlist_backfill_certificationexam",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "EntrepreneurCell_AppScreeningScore",
            180,
            1,
            2.05,
            88.8,
            "AppScreeningScore_CertificationExam_waitlist_backfill_Evt015"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_016",
            "availability_overlap_techsymposium",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "RoboticsSociety_AppScreeningScore",
            244,
            2,
            1.0,
            84.8,
            "AppScreeningScore_TechSymposium_availability_overlap_Evt016"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_017",
            "prior_fest_exp_culturalfest",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "DataScienceClub_AppScreeningScore",
            308,
            3,
            1.15,
            79.8,
            "AppScreeningScore_CulturalFest_prior_fest_exp_Evt017"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_018",
            "first_aid_bonus_sportsleague",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "AthleticsCouncil_AppScreeningScore",
            97,
            4,
            1.3,
            97.0,
            "AppScreeningScore_SportsLeague_first_aid_bonus_Evt018"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_019",
            "bilingual_credit_researchcolloquium",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "FinTechForum_AppScreeningScore",
            116,
            5,
            1.45,
            96.0,
            "AppScreeningScore_ResearchColloquium_bilingual_credit_Evt019"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_020",
            "waitlist_backfill_opensourceday",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "EntrepreneurCell_AppScreeningScore",
            145,
            1,
            1.6,
            92.6,
            "AppScreeningScore_OpenSourceDay_waitlist_backfill_Evt020"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_021",
            "availability_overlap_keynoteplenary",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "RoboticsSociety_AppScreeningScore",
            120,
            2,
            1.75,
            88.8,
            "AppScreeningScore_KeynotePlenary_availability_overlap_Evt021"
        ));
        return entries;
    }

    private static List<AppScreeningScorePolicyRule> loadStageBetaPolicies() {
        List<AppScreeningScorePolicyRule> entries = new ArrayList<>(22);
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_022",
            "prior_fest_exp_researchcolloquium",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "DesignCollective_AppScreeningScore",
            244,
            3,
            1.9,
            81.0,
            "AppScreeningScore_ResearchColloquium_prior_fest_exp_Evt022"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_023",
            "first_aid_bonus_opensourceday",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "CloudNativeChapter_AppScreeningScore",
            33,
            4,
            2.05,
            93.5,
            "AppScreeningScore_OpenSourceDay_first_aid_bonus_Evt023"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_024",
            "bilingual_credit_keynoteplenary",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "EngineeringGuild_AppScreeningScore",
            52,
            5,
            1.0,
            97.0,
            "AppScreeningScore_KeynotePlenary_bilingual_credit_Evt024"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_025",
            "waitlist_backfill_paneldebate",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "CyberDefenseLab_AppScreeningScore",
            81,
            1,
            1.15,
            93.8,
            "AppScreeningScore_PanelDebate_waitlist_backfill_Evt025"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_026",
            "availability_overlap_campushackathon",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "DebateUnion_AppScreeningScore",
            140,
            2,
            1.3,
            90.0,
            "AppScreeningScore_CampusHackathon_availability_overlap_Evt026"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_027",
            "prior_fest_exp_workshoplab",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "DesignCollective_AppScreeningScore",
            204,
            3,
            1.45,
            86.0,
            "AppScreeningScore_WorkshopLab_prior_fest_exp_Evt027"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_028",
            "first_aid_bonus_careerexpo",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "CloudNativeChapter_AppScreeningScore",
            268,
            4,
            1.6,
            81.0,
            "AppScreeningScore_CareerExpo_first_aid_bonus_Evt028"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_029",
            "bilingual_credit_alumnisummit",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "EngineeringGuild_AppScreeningScore",
            57,
            5,
            1.75,
            93.5,
            "AppScreeningScore_AlumniSummit_bilingual_credit_Evt029"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_030",
            "waitlist_backfill_founderpitch",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "CyberDefenseLab_AppScreeningScore",
            76,
            1,
            1.9,
            97.0,
            "AppScreeningScore_FounderPitch_waitlist_backfill_Evt030"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_031",
            "availability_overlap_volunteerdrive",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "DebateUnion_AppScreeningScore",
            105,
            2,
            2.05,
            93.8,
            "AppScreeningScore_VolunteerDrive_availability_overlap_Evt031"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_032",
            "prior_fest_exp_cluborientation",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "DesignCollective_AppScreeningScore",
            164,
            3,
            1.0,
            90.0,
            "AppScreeningScore_ClubOrientation_prior_fest_exp_Evt032"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_033",
            "first_aid_bonus_certificationexam",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "CloudNativeChapter_AppScreeningScore",
            228,
            4,
            1.15,
            86.0,
            "AppScreeningScore_CertificationExam_first_aid_bonus_Evt033"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_034",
            "bilingual_credit_techsymposium",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "EngineeringGuild_AppScreeningScore",
            292,
            5,
            1.3,
            81.0,
            "AppScreeningScore_TechSymposium_bilingual_credit_Evt034"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_035",
            "waitlist_backfill_culturalfest",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "CyberDefenseLab_AppScreeningScore",
            81,
            1,
            1.45,
            93.5,
            "AppScreeningScore_CulturalFest_waitlist_backfill_Evt035"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_036",
            "availability_overlap_sportsleague",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "DebateUnion_AppScreeningScore",
            100,
            2,
            1.6,
            97.0,
            "AppScreeningScore_SportsLeague_availability_overlap_Evt036"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_037",
            "prior_fest_exp_researchcolloquium",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "DesignCollective_AppScreeningScore",
            129,
            3,
            1.75,
            93.8,
            "AppScreeningScore_ResearchColloquium_prior_fest_exp_Evt037"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_038",
            "first_aid_bonus_opensourceday",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "CloudNativeChapter_AppScreeningScore",
            188,
            4,
            1.9,
            90.0,
            "AppScreeningScore_OpenSourceDay_first_aid_bonus_Evt038"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_039",
            "bilingual_credit_keynoteplenary",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "EngineeringGuild_AppScreeningScore",
            252,
            5,
            2.05,
            86.0,
            "AppScreeningScore_KeynotePlenary_bilingual_credit_Evt039"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_040",
            "waitlist_backfill_paneldebate",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "CyberDefenseLab_AppScreeningScore",
            316,
            1,
            1.0,
            81.0,
            "AppScreeningScore_PanelDebate_waitlist_backfill_Evt040"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_041",
            "availability_overlap_campushackathon",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "DebateUnion_AppScreeningScore",
            105,
            2,
            1.15,
            93.5,
            "AppScreeningScore_CampusHackathon_availability_overlap_Evt041"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_042",
            "prior_fest_exp_workshoplab",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "DesignCollective_AppScreeningScore",
            40,
            3,
            1.3,
            97.0,
            "AppScreeningScore_WorkshopLab_prior_fest_exp_Evt042"
        ));
        return entries;
    }

    private static List<AppScreeningScorePolicyRule> loadStageGammaPolicies() {
        List<AppScreeningScorePolicyRule> entries = new ArrayList<>(22);
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_043",
            "first_aid_bonus_paneldebate",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "FinTechForum_AppScreeningScore",
            124,
            4,
            1.45,
            91.2,
            "AppScreeningScore_PanelDebate_first_aid_bonus_Evt043"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_044",
            "bilingual_credit_campushackathon",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "EntrepreneurCell_AppScreeningScore",
            188,
            5,
            1.6,
            87.2,
            "AppScreeningScore_CampusHackathon_bilingual_credit_Evt044"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_045",
            "waitlist_backfill_workshoplab",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "RoboticsSociety_AppScreeningScore",
            252,
            1,
            1.75,
            82.2,
            "AppScreeningScore_WorkshopLab_waitlist_backfill_Evt045"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_046",
            "availability_overlap_careerexpo",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "DataScienceClub_AppScreeningScore",
            41,
            2,
            1.9,
            94.7,
            "AppScreeningScore_CareerExpo_availability_overlap_Evt046"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_047",
            "prior_fest_exp_alumnisummit",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "AthleticsCouncil_AppScreeningScore",
            60,
            3,
            2.05,
            91.2,
            "AppScreeningScore_AlumniSummit_prior_fest_exp_Evt047"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_048",
            "first_aid_bonus_founderpitch",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "FinTechForum_AppScreeningScore",
            89,
            4,
            1.0,
            95.0,
            "AppScreeningScore_FounderPitch_first_aid_bonus_Evt048"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_049",
            "bilingual_credit_volunteerdrive",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "EntrepreneurCell_AppScreeningScore",
            148,
            5,
            1.15,
            91.2,
            "AppScreeningScore_VolunteerDrive_bilingual_credit_Evt049"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_050",
            "waitlist_backfill_cluborientation",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "RoboticsSociety_AppScreeningScore",
            212,
            1,
            1.3,
            87.2,
            "AppScreeningScore_ClubOrientation_waitlist_backfill_Evt050"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_051",
            "availability_overlap_certificationexam",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "DataScienceClub_AppScreeningScore",
            276,
            2,
            1.45,
            82.2,
            "AppScreeningScore_CertificationExam_availability_overlap_Evt051"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_052",
            "prior_fest_exp_techsymposium",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "AthleticsCouncil_AppScreeningScore",
            65,
            3,
            1.6,
            94.7,
            "AppScreeningScore_TechSymposium_prior_fest_exp_Evt052"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_053",
            "first_aid_bonus_culturalfest",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "FinTechForum_AppScreeningScore",
            84,
            4,
            1.75,
            91.2,
            "AppScreeningScore_CulturalFest_first_aid_bonus_Evt053"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_054",
            "bilingual_credit_sportsleague",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "EntrepreneurCell_AppScreeningScore",
            113,
            5,
            1.9,
            95.0,
            "AppScreeningScore_SportsLeague_bilingual_credit_Evt054"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_055",
            "waitlist_backfill_researchcolloquium",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "RoboticsSociety_AppScreeningScore",
            172,
            1,
            2.05,
            91.2,
            "AppScreeningScore_ResearchColloquium_waitlist_backfill_Evt055"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_056",
            "availability_overlap_opensourceday",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "DataScienceClub_AppScreeningScore",
            236,
            2,
            1.0,
            87.2,
            "AppScreeningScore_OpenSourceDay_availability_overlap_Evt056"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_057",
            "prior_fest_exp_keynoteplenary",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "AthleticsCouncil_AppScreeningScore",
            300,
            3,
            1.15,
            82.2,
            "AppScreeningScore_KeynotePlenary_prior_fest_exp_Evt057"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_058",
            "first_aid_bonus_paneldebate",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "FinTechForum_AppScreeningScore",
            89,
            4,
            1.3,
            94.7,
            "AppScreeningScore_PanelDebate_first_aid_bonus_Evt058"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_059",
            "bilingual_credit_campushackathon",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "EntrepreneurCell_AppScreeningScore",
            108,
            5,
            1.45,
            91.2,
            "AppScreeningScore_CampusHackathon_bilingual_credit_Evt059"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_060",
            "waitlist_backfill_workshoplab",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "RoboticsSociety_AppScreeningScore",
            137,
            1,
            1.6,
            95.0,
            "AppScreeningScore_WorkshopLab_waitlist_backfill_Evt060"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_061",
            "availability_overlap_careerexpo",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "DataScienceClub_AppScreeningScore",
            196,
            2,
            1.75,
            91.2,
            "AppScreeningScore_CareerExpo_availability_overlap_Evt061"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_062",
            "prior_fest_exp_alumnisummit",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "AthleticsCouncil_AppScreeningScore",
            260,
            3,
            1.9,
            87.2,
            "AppScreeningScore_AlumniSummit_prior_fest_exp_Evt062"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_063",
            "first_aid_bonus_founderpitch",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "FinTechForum_AppScreeningScore",
            240,
            4,
            2.05,
            82.2,
            "AppScreeningScore_FounderPitch_first_aid_bonus_Evt063"
        ));
        return entries;
    }

    private static List<AppScreeningScorePolicyRule> loadStageDeltaPolicies() {
        List<AppScreeningScorePolicyRule> entries = new ArrayList<>(22);
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_064",
            "bilingual_credit_careerexpo",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "CyberDefenseLab_AppScreeningScore",
            44,
            5,
            1.0,
            92.4,
            "AppScreeningScore_CareerExpo_bilingual_credit_Evt064"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_065",
            "waitlist_backfill_alumnisummit",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "DebateUnion_AppScreeningScore",
            73,
            1,
            1.15,
            89.0,
            "AppScreeningScore_AlumniSummit_waitlist_backfill_Evt065"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_066",
            "availability_overlap_founderpitch",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "DesignCollective_AppScreeningScore",
            132,
            2,
            1.3,
            92.4,
            "AppScreeningScore_FounderPitch_availability_overlap_Evt066"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_067",
            "prior_fest_exp_volunteerdrive",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "CloudNativeChapter_AppScreeningScore",
            196,
            3,
            1.45,
            88.4,
            "AppScreeningScore_VolunteerDrive_prior_fest_exp_Evt067"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_068",
            "first_aid_bonus_cluborientation",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "EngineeringGuild_AppScreeningScore",
            260,
            4,
            1.6,
            83.4,
            "AppScreeningScore_ClubOrientation_first_aid_bonus_Evt068"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_069",
            "bilingual_credit_certificationexam",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "CyberDefenseLab_AppScreeningScore",
            49,
            5,
            1.75,
            95.9,
            "AppScreeningScore_CertificationExam_bilingual_credit_Evt069"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_070",
            "waitlist_backfill_techsymposium",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "DebateUnion_AppScreeningScore",
            68,
            1,
            1.9,
            92.4,
            "AppScreeningScore_TechSymposium_waitlist_backfill_Evt070"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_071",
            "availability_overlap_culturalfest",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "DesignCollective_AppScreeningScore",
            97,
            2,
            2.05,
            89.0,
            "AppScreeningScore_CulturalFest_availability_overlap_Evt071"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_072",
            "prior_fest_exp_sportsleague",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "CloudNativeChapter_AppScreeningScore",
            156,
            3,
            1.0,
            92.4,
            "AppScreeningScore_SportsLeague_prior_fest_exp_Evt072"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_073",
            "first_aid_bonus_researchcolloquium",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "EngineeringGuild_AppScreeningScore",
            220,
            4,
            1.15,
            88.4,
            "AppScreeningScore_ResearchColloquium_first_aid_bonus_Evt073"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_074",
            "bilingual_credit_opensourceday",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "CyberDefenseLab_AppScreeningScore",
            284,
            5,
            1.3,
            83.4,
            "AppScreeningScore_OpenSourceDay_bilingual_credit_Evt074"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_075",
            "waitlist_backfill_keynoteplenary",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "DebateUnion_AppScreeningScore",
            73,
            1,
            1.45,
            95.9,
            "AppScreeningScore_KeynotePlenary_waitlist_backfill_Evt075"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_076",
            "availability_overlap_paneldebate",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "DesignCollective_AppScreeningScore",
            92,
            2,
            1.6,
            92.4,
            "AppScreeningScore_PanelDebate_availability_overlap_Evt076"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_077",
            "prior_fest_exp_campushackathon",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "CloudNativeChapter_AppScreeningScore",
            121,
            3,
            1.75,
            89.0,
            "AppScreeningScore_CampusHackathon_prior_fest_exp_Evt077"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_078",
            "first_aid_bonus_workshoplab",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "EngineeringGuild_AppScreeningScore",
            180,
            4,
            1.9,
            92.4,
            "AppScreeningScore_WorkshopLab_first_aid_bonus_Evt078"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_079",
            "bilingual_credit_careerexpo",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "CyberDefenseLab_AppScreeningScore",
            244,
            5,
            2.05,
            88.4,
            "AppScreeningScore_CareerExpo_bilingual_credit_Evt079"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_080",
            "waitlist_backfill_alumnisummit",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "DebateUnion_AppScreeningScore",
            308,
            1,
            1.0,
            83.4,
            "AppScreeningScore_AlumniSummit_waitlist_backfill_Evt080"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_081",
            "availability_overlap_founderpitch",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "DesignCollective_AppScreeningScore",
            97,
            2,
            1.15,
            95.9,
            "AppScreeningScore_FounderPitch_availability_overlap_Evt081"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_082",
            "prior_fest_exp_volunteerdrive",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "CloudNativeChapter_AppScreeningScore",
            116,
            3,
            1.3,
            92.4,
            "AppScreeningScore_VolunteerDrive_prior_fest_exp_Evt082"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_083",
            "first_aid_bonus_cluborientation",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "EngineeringGuild_AppScreeningScore",
            145,
            4,
            1.45,
            89.0,
            "AppScreeningScore_ClubOrientation_first_aid_bonus_Evt083"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_084",
            "bilingual_credit_certificationexam",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "CyberDefenseLab_AppScreeningScore",
            120,
            5,
            1.6,
            92.4,
            "AppScreeningScore_CertificationExam_bilingual_credit_Evt084"
        ));
        return entries;
    }

    private static List<AppScreeningScorePolicyRule> loadStageEpsilonPolicies() {
        List<AppScreeningScorePolicyRule> entries = new ArrayList<>(22);
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_085",
            "waitlist_backfill_volunteerdrive",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "DataScienceClub_AppScreeningScore",
            244,
            1,
            1.75,
            84.6,
            "AppScreeningScore_VolunteerDrive_waitlist_backfill_Evt085"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_086",
            "availability_overlap_cluborientation",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "AthleticsCouncil_AppScreeningScore",
            33,
            2,
            1.9,
            97.0,
            "AppScreeningScore_ClubOrientation_availability_overlap_Evt086"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_087",
            "prior_fest_exp_certificationexam",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "FinTechForum_AppScreeningScore",
            52,
            3,
            2.05,
            93.6,
            "AppScreeningScore_CertificationExam_prior_fest_exp_Evt087"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_088",
            "first_aid_bonus_techsymposium",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "EntrepreneurCell_AppScreeningScore",
            81,
            4,
            1.0,
            90.2,
            "AppScreeningScore_TechSymposium_first_aid_bonus_Evt088"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_089",
            "bilingual_credit_culturalfest",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "RoboticsSociety_AppScreeningScore",
            140,
            5,
            1.15,
            86.4,
            "AppScreeningScore_CulturalFest_bilingual_credit_Evt089"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_090",
            "waitlist_backfill_sportsleague",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "DataScienceClub_AppScreeningScore",
            204,
            1,
            1.3,
            89.6,
            "AppScreeningScore_SportsLeague_waitlist_backfill_Evt090"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_091",
            "availability_overlap_researchcolloquium",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "AthleticsCouncil_AppScreeningScore",
            268,
            2,
            1.45,
            84.6,
            "AppScreeningScore_ResearchColloquium_availability_overlap_Evt091"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_092",
            "prior_fest_exp_opensourceday",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "FinTechForum_AppScreeningScore",
            57,
            3,
            1.6,
            97.0,
            "AppScreeningScore_OpenSourceDay_prior_fest_exp_Evt092"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_093",
            "first_aid_bonus_keynoteplenary",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "EntrepreneurCell_AppScreeningScore",
            76,
            4,
            1.75,
            93.6,
            "AppScreeningScore_KeynotePlenary_first_aid_bonus_Evt093"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_094",
            "bilingual_credit_paneldebate",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "RoboticsSociety_AppScreeningScore",
            105,
            5,
            1.9,
            90.2,
            "AppScreeningScore_PanelDebate_bilingual_credit_Evt094"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_095",
            "waitlist_backfill_campushackathon",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "DataScienceClub_AppScreeningScore",
            164,
            1,
            2.05,
            86.4,
            "AppScreeningScore_CampusHackathon_waitlist_backfill_Evt095"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_096",
            "availability_overlap_workshoplab",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "AthleticsCouncil_AppScreeningScore",
            228,
            2,
            1.0,
            89.6,
            "AppScreeningScore_WorkshopLab_availability_overlap_Evt096"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_097",
            "prior_fest_exp_careerexpo",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "FinTechForum_AppScreeningScore",
            292,
            3,
            1.15,
            84.6,
            "AppScreeningScore_CareerExpo_prior_fest_exp_Evt097"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_098",
            "first_aid_bonus_alumnisummit",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "EntrepreneurCell_AppScreeningScore",
            81,
            4,
            1.3,
            97.0,
            "AppScreeningScore_AlumniSummit_first_aid_bonus_Evt098"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_099",
            "bilingual_credit_founderpitch",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "RoboticsSociety_AppScreeningScore",
            100,
            5,
            1.45,
            93.6,
            "AppScreeningScore_FounderPitch_bilingual_credit_Evt099"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_100",
            "waitlist_backfill_volunteerdrive",
            "WS_FANOUT_SHARD_APPSCREENINGSCORE",
            "DataScienceClub_AppScreeningScore",
            129,
            1,
            1.6,
            90.2,
            "AppScreeningScore_VolunteerDrive_waitlist_backfill_Evt100"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_availability_overlap_101",
            "availability_overlap_cluborientation",
            "BATCH_ASYNC_JOB_APPSCREENINGSCORE",
            "AthleticsCouncil_AppScreeningScore",
            188,
            2,
            1.75,
            86.4,
            "AppScreeningScore_ClubOrientation_availability_overlap_Evt101"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_prior_fest_exp_102",
            "prior_fest_exp_certificationexam",
            "SANDBOX_WEBHOOK_APPSCREENINGSCORE",
            "FinTechForum_AppScreeningScore",
            252,
            3,
            1.9,
            89.6,
            "AppScreeningScore_CertificationExam_prior_fest_exp_Evt102"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_first_aid_bonus_103",
            "first_aid_bonus_techsymposium",
            "PDF_RENDER_POOL_APPSCREENINGSCORE",
            "EntrepreneurCell_AppScreeningScore",
            316,
            4,
            2.05,
            84.6,
            "AppScreeningScore_TechSymposium_first_aid_bonus_Evt103"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_bilingual_credit_104",
            "bilingual_credit_culturalfest",
            "TX_PESSIMISTIC_APPSCREENINGSCORE",
            "RoboticsSociety_AppScreeningScore",
            105,
            5,
            1.0,
            97.0,
            "AppScreeningScore_CulturalFest_bilingual_credit_Evt104"
        ));
        entries.add(new AppScreeningScorePolicyRule(
            "es_app_screening_score_waitlist_backfill_105",
            "waitlist_backfill_sportsleague",
            "INDEX_COVERED_APPSCREENINGSCORE",
            "DataScienceClub_AppScreeningScore",
            40,
            1,
            1.15,
            93.6,
            "AppScreeningScore_SportsLeague_waitlist_backfill_Evt105"
        ));
        return entries;
    }

    public double computeAppScreeningScoreAvailabilityOverlapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AppScreeningScore.availability_overlap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAppScreeningScorePriorFestExpSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AppScreeningScore.prior_fest_exp");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAppScreeningScoreFirstAidBonusSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AppScreeningScore.first_aid_bonus");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAppScreeningScoreBilingualCreditSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AppScreeningScore.bilingual_credit");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAppScreeningScoreWaitlistBackfillSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AppScreeningScore.waitlist_backfill");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
