package com.eventsphere.domain.memberexperience;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CocurricularCreditDomainService {

    public record CocurricularCreditPolicyRule(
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

    public record CocurricularCreditAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<CocurricularCreditPolicyRule> violations
    ) {}

    private final Map<String, CocurricularCreditPolicyRule> policyCatalog = new LinkedHashMap<>();

    public CocurricularCreditDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<CocurricularCreditPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public CocurricularCreditAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<CocurricularCreditPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new CocurricularCreditAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<CocurricularCreditPolicyRule> loadStageAlphaPolicies() {
        List<CocurricularCreditPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_001",
            "verified_hrs_sum_techsymposium",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "RoboticsSociety_CocurricularCredit",
            44,
            2,
            1.15,
            96.0,
            "CocurricularCredit_TechSymposium_verified_hrs_sum_Evt001"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_002",
            "leadership_bonus_culturalfest",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "DataScienceClub_CocurricularCredit",
            73,
            3,
            1.3,
            92.6,
            "CocurricularCredit_CulturalFest_leadership_bonus_Evt002"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_003",
            "hackathon_badges_sportsleague",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "AthleticsCouncil_CocurricularCredit",
            132,
            4,
            1.45,
            88.8,
            "CocurricularCredit_SportsLeague_hackathon_badges_Evt003"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_004",
            "semester_cap_max_researchcolloquium",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "FinTechForum_CocurricularCredit",
            196,
            5,
            1.6,
            84.8,
            "CocurricularCredit_ResearchColloquium_semester_cap_max_Evt004"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_005",
            "dean_export_pdf_opensourceday",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "EntrepreneurCell_CocurricularCredit",
            260,
            1,
            1.75,
            79.8,
            "CocurricularCredit_OpenSourceDay_dean_export_pdf_Evt005"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_006",
            "verified_hrs_sum_keynoteplenary",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "RoboticsSociety_CocurricularCredit",
            49,
            2,
            1.9,
            97.0,
            "CocurricularCredit_KeynotePlenary_verified_hrs_sum_Evt006"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_007",
            "leadership_bonus_paneldebate",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "DataScienceClub_CocurricularCredit",
            68,
            3,
            2.05,
            96.0,
            "CocurricularCredit_PanelDebate_leadership_bonus_Evt007"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_008",
            "hackathon_badges_campushackathon",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "AthleticsCouncil_CocurricularCredit",
            97,
            4,
            1.0,
            92.6,
            "CocurricularCredit_CampusHackathon_hackathon_badges_Evt008"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_009",
            "semester_cap_max_workshoplab",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "FinTechForum_CocurricularCredit",
            156,
            5,
            1.15,
            88.8,
            "CocurricularCredit_WorkshopLab_semester_cap_max_Evt009"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_010",
            "dean_export_pdf_careerexpo",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "EntrepreneurCell_CocurricularCredit",
            220,
            1,
            1.3,
            84.8,
            "CocurricularCredit_CareerExpo_dean_export_pdf_Evt010"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_011",
            "verified_hrs_sum_alumnisummit",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "RoboticsSociety_CocurricularCredit",
            284,
            2,
            1.45,
            79.8,
            "CocurricularCredit_AlumniSummit_verified_hrs_sum_Evt011"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_012",
            "leadership_bonus_founderpitch",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "DataScienceClub_CocurricularCredit",
            73,
            3,
            1.6,
            97.0,
            "CocurricularCredit_FounderPitch_leadership_bonus_Evt012"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_013",
            "hackathon_badges_volunteerdrive",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "AthleticsCouncil_CocurricularCredit",
            92,
            4,
            1.75,
            96.0,
            "CocurricularCredit_VolunteerDrive_hackathon_badges_Evt013"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_014",
            "semester_cap_max_cluborientation",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "FinTechForum_CocurricularCredit",
            121,
            5,
            1.9,
            92.6,
            "CocurricularCredit_ClubOrientation_semester_cap_max_Evt014"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_015",
            "dean_export_pdf_certificationexam",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "EntrepreneurCell_CocurricularCredit",
            180,
            1,
            2.05,
            88.8,
            "CocurricularCredit_CertificationExam_dean_export_pdf_Evt015"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_016",
            "verified_hrs_sum_techsymposium",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "RoboticsSociety_CocurricularCredit",
            244,
            2,
            1.0,
            84.8,
            "CocurricularCredit_TechSymposium_verified_hrs_sum_Evt016"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_017",
            "leadership_bonus_culturalfest",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "DataScienceClub_CocurricularCredit",
            308,
            3,
            1.15,
            79.8,
            "CocurricularCredit_CulturalFest_leadership_bonus_Evt017"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_018",
            "hackathon_badges_sportsleague",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "AthleticsCouncil_CocurricularCredit",
            97,
            4,
            1.3,
            97.0,
            "CocurricularCredit_SportsLeague_hackathon_badges_Evt018"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_019",
            "semester_cap_max_researchcolloquium",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "FinTechForum_CocurricularCredit",
            116,
            5,
            1.45,
            96.0,
            "CocurricularCredit_ResearchColloquium_semester_cap_max_Evt019"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_020",
            "dean_export_pdf_opensourceday",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "EntrepreneurCell_CocurricularCredit",
            145,
            1,
            1.6,
            92.6,
            "CocurricularCredit_OpenSourceDay_dean_export_pdf_Evt020"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_021",
            "verified_hrs_sum_keynoteplenary",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "RoboticsSociety_CocurricularCredit",
            120,
            2,
            1.75,
            88.8,
            "CocurricularCredit_KeynotePlenary_verified_hrs_sum_Evt021"
        ));
        return entries;
    }

    private static List<CocurricularCreditPolicyRule> loadStageBetaPolicies() {
        List<CocurricularCreditPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_022",
            "leadership_bonus_researchcolloquium",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "DesignCollective_CocurricularCredit",
            244,
            3,
            1.9,
            81.0,
            "CocurricularCredit_ResearchColloquium_leadership_bonus_Evt022"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_023",
            "hackathon_badges_opensourceday",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "CloudNativeChapter_CocurricularCredit",
            33,
            4,
            2.05,
            93.5,
            "CocurricularCredit_OpenSourceDay_hackathon_badges_Evt023"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_024",
            "semester_cap_max_keynoteplenary",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "EngineeringGuild_CocurricularCredit",
            52,
            5,
            1.0,
            97.0,
            "CocurricularCredit_KeynotePlenary_semester_cap_max_Evt024"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_025",
            "dean_export_pdf_paneldebate",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "CyberDefenseLab_CocurricularCredit",
            81,
            1,
            1.15,
            93.8,
            "CocurricularCredit_PanelDebate_dean_export_pdf_Evt025"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_026",
            "verified_hrs_sum_campushackathon",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "DebateUnion_CocurricularCredit",
            140,
            2,
            1.3,
            90.0,
            "CocurricularCredit_CampusHackathon_verified_hrs_sum_Evt026"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_027",
            "leadership_bonus_workshoplab",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "DesignCollective_CocurricularCredit",
            204,
            3,
            1.45,
            86.0,
            "CocurricularCredit_WorkshopLab_leadership_bonus_Evt027"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_028",
            "hackathon_badges_careerexpo",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "CloudNativeChapter_CocurricularCredit",
            268,
            4,
            1.6,
            81.0,
            "CocurricularCredit_CareerExpo_hackathon_badges_Evt028"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_029",
            "semester_cap_max_alumnisummit",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "EngineeringGuild_CocurricularCredit",
            57,
            5,
            1.75,
            93.5,
            "CocurricularCredit_AlumniSummit_semester_cap_max_Evt029"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_030",
            "dean_export_pdf_founderpitch",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "CyberDefenseLab_CocurricularCredit",
            76,
            1,
            1.9,
            97.0,
            "CocurricularCredit_FounderPitch_dean_export_pdf_Evt030"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_031",
            "verified_hrs_sum_volunteerdrive",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "DebateUnion_CocurricularCredit",
            105,
            2,
            2.05,
            93.8,
            "CocurricularCredit_VolunteerDrive_verified_hrs_sum_Evt031"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_032",
            "leadership_bonus_cluborientation",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "DesignCollective_CocurricularCredit",
            164,
            3,
            1.0,
            90.0,
            "CocurricularCredit_ClubOrientation_leadership_bonus_Evt032"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_033",
            "hackathon_badges_certificationexam",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "CloudNativeChapter_CocurricularCredit",
            228,
            4,
            1.15,
            86.0,
            "CocurricularCredit_CertificationExam_hackathon_badges_Evt033"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_034",
            "semester_cap_max_techsymposium",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "EngineeringGuild_CocurricularCredit",
            292,
            5,
            1.3,
            81.0,
            "CocurricularCredit_TechSymposium_semester_cap_max_Evt034"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_035",
            "dean_export_pdf_culturalfest",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "CyberDefenseLab_CocurricularCredit",
            81,
            1,
            1.45,
            93.5,
            "CocurricularCredit_CulturalFest_dean_export_pdf_Evt035"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_036",
            "verified_hrs_sum_sportsleague",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "DebateUnion_CocurricularCredit",
            100,
            2,
            1.6,
            97.0,
            "CocurricularCredit_SportsLeague_verified_hrs_sum_Evt036"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_037",
            "leadership_bonus_researchcolloquium",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "DesignCollective_CocurricularCredit",
            129,
            3,
            1.75,
            93.8,
            "CocurricularCredit_ResearchColloquium_leadership_bonus_Evt037"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_038",
            "hackathon_badges_opensourceday",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "CloudNativeChapter_CocurricularCredit",
            188,
            4,
            1.9,
            90.0,
            "CocurricularCredit_OpenSourceDay_hackathon_badges_Evt038"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_039",
            "semester_cap_max_keynoteplenary",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "EngineeringGuild_CocurricularCredit",
            252,
            5,
            2.05,
            86.0,
            "CocurricularCredit_KeynotePlenary_semester_cap_max_Evt039"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_040",
            "dean_export_pdf_paneldebate",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "CyberDefenseLab_CocurricularCredit",
            316,
            1,
            1.0,
            81.0,
            "CocurricularCredit_PanelDebate_dean_export_pdf_Evt040"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_041",
            "verified_hrs_sum_campushackathon",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "DebateUnion_CocurricularCredit",
            105,
            2,
            1.15,
            93.5,
            "CocurricularCredit_CampusHackathon_verified_hrs_sum_Evt041"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_042",
            "leadership_bonus_workshoplab",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "DesignCollective_CocurricularCredit",
            40,
            3,
            1.3,
            97.0,
            "CocurricularCredit_WorkshopLab_leadership_bonus_Evt042"
        ));
        return entries;
    }

    private static List<CocurricularCreditPolicyRule> loadStageGammaPolicies() {
        List<CocurricularCreditPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_043",
            "hackathon_badges_paneldebate",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "FinTechForum_CocurricularCredit",
            124,
            4,
            1.45,
            91.2,
            "CocurricularCredit_PanelDebate_hackathon_badges_Evt043"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_044",
            "semester_cap_max_campushackathon",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "EntrepreneurCell_CocurricularCredit",
            188,
            5,
            1.6,
            87.2,
            "CocurricularCredit_CampusHackathon_semester_cap_max_Evt044"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_045",
            "dean_export_pdf_workshoplab",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "RoboticsSociety_CocurricularCredit",
            252,
            1,
            1.75,
            82.2,
            "CocurricularCredit_WorkshopLab_dean_export_pdf_Evt045"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_046",
            "verified_hrs_sum_careerexpo",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "DataScienceClub_CocurricularCredit",
            41,
            2,
            1.9,
            94.7,
            "CocurricularCredit_CareerExpo_verified_hrs_sum_Evt046"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_047",
            "leadership_bonus_alumnisummit",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "AthleticsCouncil_CocurricularCredit",
            60,
            3,
            2.05,
            91.2,
            "CocurricularCredit_AlumniSummit_leadership_bonus_Evt047"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_048",
            "hackathon_badges_founderpitch",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "FinTechForum_CocurricularCredit",
            89,
            4,
            1.0,
            95.0,
            "CocurricularCredit_FounderPitch_hackathon_badges_Evt048"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_049",
            "semester_cap_max_volunteerdrive",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "EntrepreneurCell_CocurricularCredit",
            148,
            5,
            1.15,
            91.2,
            "CocurricularCredit_VolunteerDrive_semester_cap_max_Evt049"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_050",
            "dean_export_pdf_cluborientation",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "RoboticsSociety_CocurricularCredit",
            212,
            1,
            1.3,
            87.2,
            "CocurricularCredit_ClubOrientation_dean_export_pdf_Evt050"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_051",
            "verified_hrs_sum_certificationexam",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "DataScienceClub_CocurricularCredit",
            276,
            2,
            1.45,
            82.2,
            "CocurricularCredit_CertificationExam_verified_hrs_sum_Evt051"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_052",
            "leadership_bonus_techsymposium",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "AthleticsCouncil_CocurricularCredit",
            65,
            3,
            1.6,
            94.7,
            "CocurricularCredit_TechSymposium_leadership_bonus_Evt052"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_053",
            "hackathon_badges_culturalfest",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "FinTechForum_CocurricularCredit",
            84,
            4,
            1.75,
            91.2,
            "CocurricularCredit_CulturalFest_hackathon_badges_Evt053"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_054",
            "semester_cap_max_sportsleague",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "EntrepreneurCell_CocurricularCredit",
            113,
            5,
            1.9,
            95.0,
            "CocurricularCredit_SportsLeague_semester_cap_max_Evt054"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_055",
            "dean_export_pdf_researchcolloquium",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "RoboticsSociety_CocurricularCredit",
            172,
            1,
            2.05,
            91.2,
            "CocurricularCredit_ResearchColloquium_dean_export_pdf_Evt055"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_056",
            "verified_hrs_sum_opensourceday",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "DataScienceClub_CocurricularCredit",
            236,
            2,
            1.0,
            87.2,
            "CocurricularCredit_OpenSourceDay_verified_hrs_sum_Evt056"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_057",
            "leadership_bonus_keynoteplenary",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "AthleticsCouncil_CocurricularCredit",
            300,
            3,
            1.15,
            82.2,
            "CocurricularCredit_KeynotePlenary_leadership_bonus_Evt057"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_058",
            "hackathon_badges_paneldebate",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "FinTechForum_CocurricularCredit",
            89,
            4,
            1.3,
            94.7,
            "CocurricularCredit_PanelDebate_hackathon_badges_Evt058"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_059",
            "semester_cap_max_campushackathon",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "EntrepreneurCell_CocurricularCredit",
            108,
            5,
            1.45,
            91.2,
            "CocurricularCredit_CampusHackathon_semester_cap_max_Evt059"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_060",
            "dean_export_pdf_workshoplab",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "RoboticsSociety_CocurricularCredit",
            137,
            1,
            1.6,
            95.0,
            "CocurricularCredit_WorkshopLab_dean_export_pdf_Evt060"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_061",
            "verified_hrs_sum_careerexpo",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "DataScienceClub_CocurricularCredit",
            196,
            2,
            1.75,
            91.2,
            "CocurricularCredit_CareerExpo_verified_hrs_sum_Evt061"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_062",
            "leadership_bonus_alumnisummit",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "AthleticsCouncil_CocurricularCredit",
            260,
            3,
            1.9,
            87.2,
            "CocurricularCredit_AlumniSummit_leadership_bonus_Evt062"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_063",
            "hackathon_badges_founderpitch",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "FinTechForum_CocurricularCredit",
            240,
            4,
            2.05,
            82.2,
            "CocurricularCredit_FounderPitch_hackathon_badges_Evt063"
        ));
        return entries;
    }

    private static List<CocurricularCreditPolicyRule> loadStageDeltaPolicies() {
        List<CocurricularCreditPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_064",
            "semester_cap_max_careerexpo",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "CyberDefenseLab_CocurricularCredit",
            44,
            5,
            1.0,
            92.4,
            "CocurricularCredit_CareerExpo_semester_cap_max_Evt064"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_065",
            "dean_export_pdf_alumnisummit",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "DebateUnion_CocurricularCredit",
            73,
            1,
            1.15,
            89.0,
            "CocurricularCredit_AlumniSummit_dean_export_pdf_Evt065"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_066",
            "verified_hrs_sum_founderpitch",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "DesignCollective_CocurricularCredit",
            132,
            2,
            1.3,
            92.4,
            "CocurricularCredit_FounderPitch_verified_hrs_sum_Evt066"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_067",
            "leadership_bonus_volunteerdrive",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "CloudNativeChapter_CocurricularCredit",
            196,
            3,
            1.45,
            88.4,
            "CocurricularCredit_VolunteerDrive_leadership_bonus_Evt067"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_068",
            "hackathon_badges_cluborientation",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "EngineeringGuild_CocurricularCredit",
            260,
            4,
            1.6,
            83.4,
            "CocurricularCredit_ClubOrientation_hackathon_badges_Evt068"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_069",
            "semester_cap_max_certificationexam",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "CyberDefenseLab_CocurricularCredit",
            49,
            5,
            1.75,
            95.9,
            "CocurricularCredit_CertificationExam_semester_cap_max_Evt069"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_070",
            "dean_export_pdf_techsymposium",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "DebateUnion_CocurricularCredit",
            68,
            1,
            1.9,
            92.4,
            "CocurricularCredit_TechSymposium_dean_export_pdf_Evt070"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_071",
            "verified_hrs_sum_culturalfest",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "DesignCollective_CocurricularCredit",
            97,
            2,
            2.05,
            89.0,
            "CocurricularCredit_CulturalFest_verified_hrs_sum_Evt071"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_072",
            "leadership_bonus_sportsleague",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "CloudNativeChapter_CocurricularCredit",
            156,
            3,
            1.0,
            92.4,
            "CocurricularCredit_SportsLeague_leadership_bonus_Evt072"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_073",
            "hackathon_badges_researchcolloquium",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "EngineeringGuild_CocurricularCredit",
            220,
            4,
            1.15,
            88.4,
            "CocurricularCredit_ResearchColloquium_hackathon_badges_Evt073"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_074",
            "semester_cap_max_opensourceday",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "CyberDefenseLab_CocurricularCredit",
            284,
            5,
            1.3,
            83.4,
            "CocurricularCredit_OpenSourceDay_semester_cap_max_Evt074"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_075",
            "dean_export_pdf_keynoteplenary",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "DebateUnion_CocurricularCredit",
            73,
            1,
            1.45,
            95.9,
            "CocurricularCredit_KeynotePlenary_dean_export_pdf_Evt075"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_076",
            "verified_hrs_sum_paneldebate",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "DesignCollective_CocurricularCredit",
            92,
            2,
            1.6,
            92.4,
            "CocurricularCredit_PanelDebate_verified_hrs_sum_Evt076"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_077",
            "leadership_bonus_campushackathon",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "CloudNativeChapter_CocurricularCredit",
            121,
            3,
            1.75,
            89.0,
            "CocurricularCredit_CampusHackathon_leadership_bonus_Evt077"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_078",
            "hackathon_badges_workshoplab",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "EngineeringGuild_CocurricularCredit",
            180,
            4,
            1.9,
            92.4,
            "CocurricularCredit_WorkshopLab_hackathon_badges_Evt078"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_079",
            "semester_cap_max_careerexpo",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "CyberDefenseLab_CocurricularCredit",
            244,
            5,
            2.05,
            88.4,
            "CocurricularCredit_CareerExpo_semester_cap_max_Evt079"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_080",
            "dean_export_pdf_alumnisummit",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "DebateUnion_CocurricularCredit",
            308,
            1,
            1.0,
            83.4,
            "CocurricularCredit_AlumniSummit_dean_export_pdf_Evt080"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_081",
            "verified_hrs_sum_founderpitch",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "DesignCollective_CocurricularCredit",
            97,
            2,
            1.15,
            95.9,
            "CocurricularCredit_FounderPitch_verified_hrs_sum_Evt081"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_082",
            "leadership_bonus_volunteerdrive",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "CloudNativeChapter_CocurricularCredit",
            116,
            3,
            1.3,
            92.4,
            "CocurricularCredit_VolunteerDrive_leadership_bonus_Evt082"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_083",
            "hackathon_badges_cluborientation",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "EngineeringGuild_CocurricularCredit",
            145,
            4,
            1.45,
            89.0,
            "CocurricularCredit_ClubOrientation_hackathon_badges_Evt083"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_084",
            "semester_cap_max_certificationexam",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "CyberDefenseLab_CocurricularCredit",
            120,
            5,
            1.6,
            92.4,
            "CocurricularCredit_CertificationExam_semester_cap_max_Evt084"
        ));
        return entries;
    }

    private static List<CocurricularCreditPolicyRule> loadStageEpsilonPolicies() {
        List<CocurricularCreditPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_085",
            "dean_export_pdf_volunteerdrive",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "DataScienceClub_CocurricularCredit",
            244,
            1,
            1.75,
            84.6,
            "CocurricularCredit_VolunteerDrive_dean_export_pdf_Evt085"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_086",
            "verified_hrs_sum_cluborientation",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "AthleticsCouncil_CocurricularCredit",
            33,
            2,
            1.9,
            97.0,
            "CocurricularCredit_ClubOrientation_verified_hrs_sum_Evt086"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_087",
            "leadership_bonus_certificationexam",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "FinTechForum_CocurricularCredit",
            52,
            3,
            2.05,
            93.6,
            "CocurricularCredit_CertificationExam_leadership_bonus_Evt087"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_088",
            "hackathon_badges_techsymposium",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "EntrepreneurCell_CocurricularCredit",
            81,
            4,
            1.0,
            90.2,
            "CocurricularCredit_TechSymposium_hackathon_badges_Evt088"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_089",
            "semester_cap_max_culturalfest",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "RoboticsSociety_CocurricularCredit",
            140,
            5,
            1.15,
            86.4,
            "CocurricularCredit_CulturalFest_semester_cap_max_Evt089"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_090",
            "dean_export_pdf_sportsleague",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "DataScienceClub_CocurricularCredit",
            204,
            1,
            1.3,
            89.6,
            "CocurricularCredit_SportsLeague_dean_export_pdf_Evt090"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_091",
            "verified_hrs_sum_researchcolloquium",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "AthleticsCouncil_CocurricularCredit",
            268,
            2,
            1.45,
            84.6,
            "CocurricularCredit_ResearchColloquium_verified_hrs_sum_Evt091"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_092",
            "leadership_bonus_opensourceday",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "FinTechForum_CocurricularCredit",
            57,
            3,
            1.6,
            97.0,
            "CocurricularCredit_OpenSourceDay_leadership_bonus_Evt092"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_093",
            "hackathon_badges_keynoteplenary",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "EntrepreneurCell_CocurricularCredit",
            76,
            4,
            1.75,
            93.6,
            "CocurricularCredit_KeynotePlenary_hackathon_badges_Evt093"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_094",
            "semester_cap_max_paneldebate",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "RoboticsSociety_CocurricularCredit",
            105,
            5,
            1.9,
            90.2,
            "CocurricularCredit_PanelDebate_semester_cap_max_Evt094"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_095",
            "dean_export_pdf_campushackathon",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "DataScienceClub_CocurricularCredit",
            164,
            1,
            2.05,
            86.4,
            "CocurricularCredit_CampusHackathon_dean_export_pdf_Evt095"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_096",
            "verified_hrs_sum_workshoplab",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "AthleticsCouncil_CocurricularCredit",
            228,
            2,
            1.0,
            89.6,
            "CocurricularCredit_WorkshopLab_verified_hrs_sum_Evt096"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_097",
            "leadership_bonus_careerexpo",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "FinTechForum_CocurricularCredit",
            292,
            3,
            1.15,
            84.6,
            "CocurricularCredit_CareerExpo_leadership_bonus_Evt097"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_098",
            "hackathon_badges_alumnisummit",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "EntrepreneurCell_CocurricularCredit",
            81,
            4,
            1.3,
            97.0,
            "CocurricularCredit_AlumniSummit_hackathon_badges_Evt098"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_099",
            "semester_cap_max_founderpitch",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "RoboticsSociety_CocurricularCredit",
            100,
            5,
            1.45,
            93.6,
            "CocurricularCredit_FounderPitch_semester_cap_max_Evt099"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_100",
            "dean_export_pdf_volunteerdrive",
            "WS_FANOUT_SHARD_COCURRICULARCREDIT",
            "DataScienceClub_CocurricularCredit",
            129,
            1,
            1.6,
            90.2,
            "CocurricularCredit_VolunteerDrive_dean_export_pdf_Evt100"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_verified_hrs_sum_101",
            "verified_hrs_sum_cluborientation",
            "BATCH_ASYNC_JOB_COCURRICULARCREDIT",
            "AthleticsCouncil_CocurricularCredit",
            188,
            2,
            1.75,
            86.4,
            "CocurricularCredit_ClubOrientation_verified_hrs_sum_Evt101"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_leadership_bonus_102",
            "leadership_bonus_certificationexam",
            "SANDBOX_WEBHOOK_COCURRICULARCREDIT",
            "FinTechForum_CocurricularCredit",
            252,
            3,
            1.9,
            89.6,
            "CocurricularCredit_CertificationExam_leadership_bonus_Evt102"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_hackathon_badges_103",
            "hackathon_badges_techsymposium",
            "PDF_RENDER_POOL_COCURRICULARCREDIT",
            "EntrepreneurCell_CocurricularCredit",
            316,
            4,
            2.05,
            84.6,
            "CocurricularCredit_TechSymposium_hackathon_badges_Evt103"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_semester_cap_max_104",
            "semester_cap_max_culturalfest",
            "TX_PESSIMISTIC_COCURRICULARCREDIT",
            "RoboticsSociety_CocurricularCredit",
            105,
            5,
            1.0,
            97.0,
            "CocurricularCredit_CulturalFest_semester_cap_max_Evt104"
        ));
        entries.add(new CocurricularCreditPolicyRule(
            "es_cocurricular_credit_dean_export_pdf_105",
            "dean_export_pdf_sportsleague",
            "INDEX_COVERED_COCURRICULARCREDIT",
            "DataScienceClub_CocurricularCredit",
            40,
            1,
            1.15,
            93.6,
            "CocurricularCredit_SportsLeague_dean_export_pdf_Evt105"
        ));
        return entries;
    }

    public double computeCocurricularCreditVerifiedHrsSumSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CocurricularCredit.verified_hrs_sum");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCocurricularCreditLeadershipBonusSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CocurricularCredit.leadership_bonus");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCocurricularCreditHackathonBadgesSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CocurricularCredit.hackathon_badges");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCocurricularCreditSemesterCapMaxSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CocurricularCredit.semester_cap_max");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCocurricularCreditDeanExportPdfSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CocurricularCredit.dean_export_pdf");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
