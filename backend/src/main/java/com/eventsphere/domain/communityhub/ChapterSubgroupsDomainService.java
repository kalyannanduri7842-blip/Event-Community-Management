package com.eventsphere.domain.communityhub;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ChapterSubgroupsDomainService {

    public record ChapterSubgroupsPolicyRule(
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

    public record ChapterSubgroupsAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<ChapterSubgroupsPolicyRule> violations
    ) {}

    private final Map<String, ChapterSubgroupsPolicyRule> policyCatalog = new LinkedHashMap<>();

    public ChapterSubgroupsDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<ChapterSubgroupsPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public ChapterSubgroupsAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<ChapterSubgroupsPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new ChapterSubgroupsAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<ChapterSubgroupsPolicyRule> loadStageAlphaPolicies() {
        List<ChapterSubgroupsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_001",
            "guild_permission_techsymposium",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "RoboticsSociety_ChapterSubgroups",
            44,
            2,
            1.15,
            96.0,
            "ChapterSubgroups_TechSymposium_guild_permission_Evt001"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_002",
            "project_squad_cap_culturalfest",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "DataScienceClub_ChapterSubgroups",
            73,
            3,
            1.3,
            92.6,
            "ChapterSubgroups_CulturalFest_project_squad_cap_Evt002"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_003",
            "treasury_split_sportsleague",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "AthleticsCouncil_ChapterSubgroups",
            132,
            4,
            1.45,
            88.8,
            "ChapterSubgroups_SportsLeague_treasury_split_Evt003"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_004",
            "mentorship_pair_researchcolloquium",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "FinTechForum_ChapterSubgroups",
            196,
            5,
            1.6,
            84.8,
            "ChapterSubgroups_ResearchColloquium_mentorship_pair_Evt004"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_005",
            "handbook_version_opensourceday",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "EntrepreneurCell_ChapterSubgroups",
            260,
            1,
            1.75,
            79.8,
            "ChapterSubgroups_OpenSourceDay_handbook_version_Evt005"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_006",
            "guild_permission_keynoteplenary",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "RoboticsSociety_ChapterSubgroups",
            49,
            2,
            1.9,
            97.0,
            "ChapterSubgroups_KeynotePlenary_guild_permission_Evt006"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_007",
            "project_squad_cap_paneldebate",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "DataScienceClub_ChapterSubgroups",
            68,
            3,
            2.05,
            96.0,
            "ChapterSubgroups_PanelDebate_project_squad_cap_Evt007"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_008",
            "treasury_split_campushackathon",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "AthleticsCouncil_ChapterSubgroups",
            97,
            4,
            1.0,
            92.6,
            "ChapterSubgroups_CampusHackathon_treasury_split_Evt008"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_009",
            "mentorship_pair_workshoplab",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "FinTechForum_ChapterSubgroups",
            156,
            5,
            1.15,
            88.8,
            "ChapterSubgroups_WorkshopLab_mentorship_pair_Evt009"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_010",
            "handbook_version_careerexpo",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "EntrepreneurCell_ChapterSubgroups",
            220,
            1,
            1.3,
            84.8,
            "ChapterSubgroups_CareerExpo_handbook_version_Evt010"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_011",
            "guild_permission_alumnisummit",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "RoboticsSociety_ChapterSubgroups",
            284,
            2,
            1.45,
            79.8,
            "ChapterSubgroups_AlumniSummit_guild_permission_Evt011"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_012",
            "project_squad_cap_founderpitch",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "DataScienceClub_ChapterSubgroups",
            73,
            3,
            1.6,
            97.0,
            "ChapterSubgroups_FounderPitch_project_squad_cap_Evt012"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_013",
            "treasury_split_volunteerdrive",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "AthleticsCouncil_ChapterSubgroups",
            92,
            4,
            1.75,
            96.0,
            "ChapterSubgroups_VolunteerDrive_treasury_split_Evt013"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_014",
            "mentorship_pair_cluborientation",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "FinTechForum_ChapterSubgroups",
            121,
            5,
            1.9,
            92.6,
            "ChapterSubgroups_ClubOrientation_mentorship_pair_Evt014"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_015",
            "handbook_version_certificationexam",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "EntrepreneurCell_ChapterSubgroups",
            180,
            1,
            2.05,
            88.8,
            "ChapterSubgroups_CertificationExam_handbook_version_Evt015"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_016",
            "guild_permission_techsymposium",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "RoboticsSociety_ChapterSubgroups",
            244,
            2,
            1.0,
            84.8,
            "ChapterSubgroups_TechSymposium_guild_permission_Evt016"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_017",
            "project_squad_cap_culturalfest",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "DataScienceClub_ChapterSubgroups",
            308,
            3,
            1.15,
            79.8,
            "ChapterSubgroups_CulturalFest_project_squad_cap_Evt017"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_018",
            "treasury_split_sportsleague",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "AthleticsCouncil_ChapterSubgroups",
            97,
            4,
            1.3,
            97.0,
            "ChapterSubgroups_SportsLeague_treasury_split_Evt018"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_019",
            "mentorship_pair_researchcolloquium",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "FinTechForum_ChapterSubgroups",
            116,
            5,
            1.45,
            96.0,
            "ChapterSubgroups_ResearchColloquium_mentorship_pair_Evt019"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_020",
            "handbook_version_opensourceday",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "EntrepreneurCell_ChapterSubgroups",
            145,
            1,
            1.6,
            92.6,
            "ChapterSubgroups_OpenSourceDay_handbook_version_Evt020"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_021",
            "guild_permission_keynoteplenary",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "RoboticsSociety_ChapterSubgroups",
            120,
            2,
            1.75,
            88.8,
            "ChapterSubgroups_KeynotePlenary_guild_permission_Evt021"
        ));
        return entries;
    }

    private static List<ChapterSubgroupsPolicyRule> loadStageBetaPolicies() {
        List<ChapterSubgroupsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_022",
            "project_squad_cap_researchcolloquium",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "DesignCollective_ChapterSubgroups",
            244,
            3,
            1.9,
            81.0,
            "ChapterSubgroups_ResearchColloquium_project_squad_cap_Evt022"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_023",
            "treasury_split_opensourceday",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "CloudNativeChapter_ChapterSubgroups",
            33,
            4,
            2.05,
            93.5,
            "ChapterSubgroups_OpenSourceDay_treasury_split_Evt023"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_024",
            "mentorship_pair_keynoteplenary",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "EngineeringGuild_ChapterSubgroups",
            52,
            5,
            1.0,
            97.0,
            "ChapterSubgroups_KeynotePlenary_mentorship_pair_Evt024"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_025",
            "handbook_version_paneldebate",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "CyberDefenseLab_ChapterSubgroups",
            81,
            1,
            1.15,
            93.8,
            "ChapterSubgroups_PanelDebate_handbook_version_Evt025"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_026",
            "guild_permission_campushackathon",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "DebateUnion_ChapterSubgroups",
            140,
            2,
            1.3,
            90.0,
            "ChapterSubgroups_CampusHackathon_guild_permission_Evt026"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_027",
            "project_squad_cap_workshoplab",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "DesignCollective_ChapterSubgroups",
            204,
            3,
            1.45,
            86.0,
            "ChapterSubgroups_WorkshopLab_project_squad_cap_Evt027"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_028",
            "treasury_split_careerexpo",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "CloudNativeChapter_ChapterSubgroups",
            268,
            4,
            1.6,
            81.0,
            "ChapterSubgroups_CareerExpo_treasury_split_Evt028"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_029",
            "mentorship_pair_alumnisummit",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "EngineeringGuild_ChapterSubgroups",
            57,
            5,
            1.75,
            93.5,
            "ChapterSubgroups_AlumniSummit_mentorship_pair_Evt029"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_030",
            "handbook_version_founderpitch",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "CyberDefenseLab_ChapterSubgroups",
            76,
            1,
            1.9,
            97.0,
            "ChapterSubgroups_FounderPitch_handbook_version_Evt030"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_031",
            "guild_permission_volunteerdrive",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "DebateUnion_ChapterSubgroups",
            105,
            2,
            2.05,
            93.8,
            "ChapterSubgroups_VolunteerDrive_guild_permission_Evt031"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_032",
            "project_squad_cap_cluborientation",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "DesignCollective_ChapterSubgroups",
            164,
            3,
            1.0,
            90.0,
            "ChapterSubgroups_ClubOrientation_project_squad_cap_Evt032"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_033",
            "treasury_split_certificationexam",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "CloudNativeChapter_ChapterSubgroups",
            228,
            4,
            1.15,
            86.0,
            "ChapterSubgroups_CertificationExam_treasury_split_Evt033"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_034",
            "mentorship_pair_techsymposium",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "EngineeringGuild_ChapterSubgroups",
            292,
            5,
            1.3,
            81.0,
            "ChapterSubgroups_TechSymposium_mentorship_pair_Evt034"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_035",
            "handbook_version_culturalfest",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "CyberDefenseLab_ChapterSubgroups",
            81,
            1,
            1.45,
            93.5,
            "ChapterSubgroups_CulturalFest_handbook_version_Evt035"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_036",
            "guild_permission_sportsleague",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "DebateUnion_ChapterSubgroups",
            100,
            2,
            1.6,
            97.0,
            "ChapterSubgroups_SportsLeague_guild_permission_Evt036"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_037",
            "project_squad_cap_researchcolloquium",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "DesignCollective_ChapterSubgroups",
            129,
            3,
            1.75,
            93.8,
            "ChapterSubgroups_ResearchColloquium_project_squad_cap_Evt037"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_038",
            "treasury_split_opensourceday",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "CloudNativeChapter_ChapterSubgroups",
            188,
            4,
            1.9,
            90.0,
            "ChapterSubgroups_OpenSourceDay_treasury_split_Evt038"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_039",
            "mentorship_pair_keynoteplenary",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "EngineeringGuild_ChapterSubgroups",
            252,
            5,
            2.05,
            86.0,
            "ChapterSubgroups_KeynotePlenary_mentorship_pair_Evt039"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_040",
            "handbook_version_paneldebate",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "CyberDefenseLab_ChapterSubgroups",
            316,
            1,
            1.0,
            81.0,
            "ChapterSubgroups_PanelDebate_handbook_version_Evt040"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_041",
            "guild_permission_campushackathon",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "DebateUnion_ChapterSubgroups",
            105,
            2,
            1.15,
            93.5,
            "ChapterSubgroups_CampusHackathon_guild_permission_Evt041"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_042",
            "project_squad_cap_workshoplab",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "DesignCollective_ChapterSubgroups",
            40,
            3,
            1.3,
            97.0,
            "ChapterSubgroups_WorkshopLab_project_squad_cap_Evt042"
        ));
        return entries;
    }

    private static List<ChapterSubgroupsPolicyRule> loadStageGammaPolicies() {
        List<ChapterSubgroupsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_043",
            "treasury_split_paneldebate",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "FinTechForum_ChapterSubgroups",
            124,
            4,
            1.45,
            91.2,
            "ChapterSubgroups_PanelDebate_treasury_split_Evt043"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_044",
            "mentorship_pair_campushackathon",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "EntrepreneurCell_ChapterSubgroups",
            188,
            5,
            1.6,
            87.2,
            "ChapterSubgroups_CampusHackathon_mentorship_pair_Evt044"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_045",
            "handbook_version_workshoplab",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "RoboticsSociety_ChapterSubgroups",
            252,
            1,
            1.75,
            82.2,
            "ChapterSubgroups_WorkshopLab_handbook_version_Evt045"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_046",
            "guild_permission_careerexpo",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "DataScienceClub_ChapterSubgroups",
            41,
            2,
            1.9,
            94.7,
            "ChapterSubgroups_CareerExpo_guild_permission_Evt046"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_047",
            "project_squad_cap_alumnisummit",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "AthleticsCouncil_ChapterSubgroups",
            60,
            3,
            2.05,
            91.2,
            "ChapterSubgroups_AlumniSummit_project_squad_cap_Evt047"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_048",
            "treasury_split_founderpitch",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "FinTechForum_ChapterSubgroups",
            89,
            4,
            1.0,
            95.0,
            "ChapterSubgroups_FounderPitch_treasury_split_Evt048"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_049",
            "mentorship_pair_volunteerdrive",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "EntrepreneurCell_ChapterSubgroups",
            148,
            5,
            1.15,
            91.2,
            "ChapterSubgroups_VolunteerDrive_mentorship_pair_Evt049"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_050",
            "handbook_version_cluborientation",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "RoboticsSociety_ChapterSubgroups",
            212,
            1,
            1.3,
            87.2,
            "ChapterSubgroups_ClubOrientation_handbook_version_Evt050"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_051",
            "guild_permission_certificationexam",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "DataScienceClub_ChapterSubgroups",
            276,
            2,
            1.45,
            82.2,
            "ChapterSubgroups_CertificationExam_guild_permission_Evt051"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_052",
            "project_squad_cap_techsymposium",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "AthleticsCouncil_ChapterSubgroups",
            65,
            3,
            1.6,
            94.7,
            "ChapterSubgroups_TechSymposium_project_squad_cap_Evt052"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_053",
            "treasury_split_culturalfest",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "FinTechForum_ChapterSubgroups",
            84,
            4,
            1.75,
            91.2,
            "ChapterSubgroups_CulturalFest_treasury_split_Evt053"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_054",
            "mentorship_pair_sportsleague",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "EntrepreneurCell_ChapterSubgroups",
            113,
            5,
            1.9,
            95.0,
            "ChapterSubgroups_SportsLeague_mentorship_pair_Evt054"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_055",
            "handbook_version_researchcolloquium",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "RoboticsSociety_ChapterSubgroups",
            172,
            1,
            2.05,
            91.2,
            "ChapterSubgroups_ResearchColloquium_handbook_version_Evt055"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_056",
            "guild_permission_opensourceday",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "DataScienceClub_ChapterSubgroups",
            236,
            2,
            1.0,
            87.2,
            "ChapterSubgroups_OpenSourceDay_guild_permission_Evt056"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_057",
            "project_squad_cap_keynoteplenary",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "AthleticsCouncil_ChapterSubgroups",
            300,
            3,
            1.15,
            82.2,
            "ChapterSubgroups_KeynotePlenary_project_squad_cap_Evt057"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_058",
            "treasury_split_paneldebate",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "FinTechForum_ChapterSubgroups",
            89,
            4,
            1.3,
            94.7,
            "ChapterSubgroups_PanelDebate_treasury_split_Evt058"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_059",
            "mentorship_pair_campushackathon",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "EntrepreneurCell_ChapterSubgroups",
            108,
            5,
            1.45,
            91.2,
            "ChapterSubgroups_CampusHackathon_mentorship_pair_Evt059"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_060",
            "handbook_version_workshoplab",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "RoboticsSociety_ChapterSubgroups",
            137,
            1,
            1.6,
            95.0,
            "ChapterSubgroups_WorkshopLab_handbook_version_Evt060"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_061",
            "guild_permission_careerexpo",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "DataScienceClub_ChapterSubgroups",
            196,
            2,
            1.75,
            91.2,
            "ChapterSubgroups_CareerExpo_guild_permission_Evt061"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_062",
            "project_squad_cap_alumnisummit",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "AthleticsCouncil_ChapterSubgroups",
            260,
            3,
            1.9,
            87.2,
            "ChapterSubgroups_AlumniSummit_project_squad_cap_Evt062"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_063",
            "treasury_split_founderpitch",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "FinTechForum_ChapterSubgroups",
            240,
            4,
            2.05,
            82.2,
            "ChapterSubgroups_FounderPitch_treasury_split_Evt063"
        ));
        return entries;
    }

    private static List<ChapterSubgroupsPolicyRule> loadStageDeltaPolicies() {
        List<ChapterSubgroupsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_064",
            "mentorship_pair_careerexpo",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "CyberDefenseLab_ChapterSubgroups",
            44,
            5,
            1.0,
            92.4,
            "ChapterSubgroups_CareerExpo_mentorship_pair_Evt064"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_065",
            "handbook_version_alumnisummit",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "DebateUnion_ChapterSubgroups",
            73,
            1,
            1.15,
            89.0,
            "ChapterSubgroups_AlumniSummit_handbook_version_Evt065"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_066",
            "guild_permission_founderpitch",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "DesignCollective_ChapterSubgroups",
            132,
            2,
            1.3,
            92.4,
            "ChapterSubgroups_FounderPitch_guild_permission_Evt066"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_067",
            "project_squad_cap_volunteerdrive",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "CloudNativeChapter_ChapterSubgroups",
            196,
            3,
            1.45,
            88.4,
            "ChapterSubgroups_VolunteerDrive_project_squad_cap_Evt067"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_068",
            "treasury_split_cluborientation",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "EngineeringGuild_ChapterSubgroups",
            260,
            4,
            1.6,
            83.4,
            "ChapterSubgroups_ClubOrientation_treasury_split_Evt068"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_069",
            "mentorship_pair_certificationexam",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "CyberDefenseLab_ChapterSubgroups",
            49,
            5,
            1.75,
            95.9,
            "ChapterSubgroups_CertificationExam_mentorship_pair_Evt069"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_070",
            "handbook_version_techsymposium",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "DebateUnion_ChapterSubgroups",
            68,
            1,
            1.9,
            92.4,
            "ChapterSubgroups_TechSymposium_handbook_version_Evt070"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_071",
            "guild_permission_culturalfest",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "DesignCollective_ChapterSubgroups",
            97,
            2,
            2.05,
            89.0,
            "ChapterSubgroups_CulturalFest_guild_permission_Evt071"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_072",
            "project_squad_cap_sportsleague",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "CloudNativeChapter_ChapterSubgroups",
            156,
            3,
            1.0,
            92.4,
            "ChapterSubgroups_SportsLeague_project_squad_cap_Evt072"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_073",
            "treasury_split_researchcolloquium",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "EngineeringGuild_ChapterSubgroups",
            220,
            4,
            1.15,
            88.4,
            "ChapterSubgroups_ResearchColloquium_treasury_split_Evt073"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_074",
            "mentorship_pair_opensourceday",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "CyberDefenseLab_ChapterSubgroups",
            284,
            5,
            1.3,
            83.4,
            "ChapterSubgroups_OpenSourceDay_mentorship_pair_Evt074"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_075",
            "handbook_version_keynoteplenary",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "DebateUnion_ChapterSubgroups",
            73,
            1,
            1.45,
            95.9,
            "ChapterSubgroups_KeynotePlenary_handbook_version_Evt075"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_076",
            "guild_permission_paneldebate",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "DesignCollective_ChapterSubgroups",
            92,
            2,
            1.6,
            92.4,
            "ChapterSubgroups_PanelDebate_guild_permission_Evt076"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_077",
            "project_squad_cap_campushackathon",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "CloudNativeChapter_ChapterSubgroups",
            121,
            3,
            1.75,
            89.0,
            "ChapterSubgroups_CampusHackathon_project_squad_cap_Evt077"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_078",
            "treasury_split_workshoplab",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "EngineeringGuild_ChapterSubgroups",
            180,
            4,
            1.9,
            92.4,
            "ChapterSubgroups_WorkshopLab_treasury_split_Evt078"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_079",
            "mentorship_pair_careerexpo",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "CyberDefenseLab_ChapterSubgroups",
            244,
            5,
            2.05,
            88.4,
            "ChapterSubgroups_CareerExpo_mentorship_pair_Evt079"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_080",
            "handbook_version_alumnisummit",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "DebateUnion_ChapterSubgroups",
            308,
            1,
            1.0,
            83.4,
            "ChapterSubgroups_AlumniSummit_handbook_version_Evt080"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_081",
            "guild_permission_founderpitch",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "DesignCollective_ChapterSubgroups",
            97,
            2,
            1.15,
            95.9,
            "ChapterSubgroups_FounderPitch_guild_permission_Evt081"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_082",
            "project_squad_cap_volunteerdrive",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "CloudNativeChapter_ChapterSubgroups",
            116,
            3,
            1.3,
            92.4,
            "ChapterSubgroups_VolunteerDrive_project_squad_cap_Evt082"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_083",
            "treasury_split_cluborientation",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "EngineeringGuild_ChapterSubgroups",
            145,
            4,
            1.45,
            89.0,
            "ChapterSubgroups_ClubOrientation_treasury_split_Evt083"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_084",
            "mentorship_pair_certificationexam",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "CyberDefenseLab_ChapterSubgroups",
            120,
            5,
            1.6,
            92.4,
            "ChapterSubgroups_CertificationExam_mentorship_pair_Evt084"
        ));
        return entries;
    }

    private static List<ChapterSubgroupsPolicyRule> loadStageEpsilonPolicies() {
        List<ChapterSubgroupsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_085",
            "handbook_version_volunteerdrive",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "DataScienceClub_ChapterSubgroups",
            244,
            1,
            1.75,
            84.6,
            "ChapterSubgroups_VolunteerDrive_handbook_version_Evt085"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_086",
            "guild_permission_cluborientation",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "AthleticsCouncil_ChapterSubgroups",
            33,
            2,
            1.9,
            97.0,
            "ChapterSubgroups_ClubOrientation_guild_permission_Evt086"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_087",
            "project_squad_cap_certificationexam",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "FinTechForum_ChapterSubgroups",
            52,
            3,
            2.05,
            93.6,
            "ChapterSubgroups_CertificationExam_project_squad_cap_Evt087"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_088",
            "treasury_split_techsymposium",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "EntrepreneurCell_ChapterSubgroups",
            81,
            4,
            1.0,
            90.2,
            "ChapterSubgroups_TechSymposium_treasury_split_Evt088"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_089",
            "mentorship_pair_culturalfest",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "RoboticsSociety_ChapterSubgroups",
            140,
            5,
            1.15,
            86.4,
            "ChapterSubgroups_CulturalFest_mentorship_pair_Evt089"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_090",
            "handbook_version_sportsleague",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "DataScienceClub_ChapterSubgroups",
            204,
            1,
            1.3,
            89.6,
            "ChapterSubgroups_SportsLeague_handbook_version_Evt090"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_091",
            "guild_permission_researchcolloquium",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "AthleticsCouncil_ChapterSubgroups",
            268,
            2,
            1.45,
            84.6,
            "ChapterSubgroups_ResearchColloquium_guild_permission_Evt091"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_092",
            "project_squad_cap_opensourceday",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "FinTechForum_ChapterSubgroups",
            57,
            3,
            1.6,
            97.0,
            "ChapterSubgroups_OpenSourceDay_project_squad_cap_Evt092"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_093",
            "treasury_split_keynoteplenary",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "EntrepreneurCell_ChapterSubgroups",
            76,
            4,
            1.75,
            93.6,
            "ChapterSubgroups_KeynotePlenary_treasury_split_Evt093"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_094",
            "mentorship_pair_paneldebate",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "RoboticsSociety_ChapterSubgroups",
            105,
            5,
            1.9,
            90.2,
            "ChapterSubgroups_PanelDebate_mentorship_pair_Evt094"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_095",
            "handbook_version_campushackathon",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "DataScienceClub_ChapterSubgroups",
            164,
            1,
            2.05,
            86.4,
            "ChapterSubgroups_CampusHackathon_handbook_version_Evt095"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_096",
            "guild_permission_workshoplab",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "AthleticsCouncil_ChapterSubgroups",
            228,
            2,
            1.0,
            89.6,
            "ChapterSubgroups_WorkshopLab_guild_permission_Evt096"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_097",
            "project_squad_cap_careerexpo",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "FinTechForum_ChapterSubgroups",
            292,
            3,
            1.15,
            84.6,
            "ChapterSubgroups_CareerExpo_project_squad_cap_Evt097"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_098",
            "treasury_split_alumnisummit",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "EntrepreneurCell_ChapterSubgroups",
            81,
            4,
            1.3,
            97.0,
            "ChapterSubgroups_AlumniSummit_treasury_split_Evt098"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_099",
            "mentorship_pair_founderpitch",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "RoboticsSociety_ChapterSubgroups",
            100,
            5,
            1.45,
            93.6,
            "ChapterSubgroups_FounderPitch_mentorship_pair_Evt099"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_100",
            "handbook_version_volunteerdrive",
            "WS_FANOUT_SHARD_CHAPTERSUBGROUPS",
            "DataScienceClub_ChapterSubgroups",
            129,
            1,
            1.6,
            90.2,
            "ChapterSubgroups_VolunteerDrive_handbook_version_Evt100"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_guild_permission_101",
            "guild_permission_cluborientation",
            "BATCH_ASYNC_JOB_CHAPTERSUBGROUPS",
            "AthleticsCouncil_ChapterSubgroups",
            188,
            2,
            1.75,
            86.4,
            "ChapterSubgroups_ClubOrientation_guild_permission_Evt101"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_project_squad_cap_102",
            "project_squad_cap_certificationexam",
            "SANDBOX_WEBHOOK_CHAPTERSUBGROUPS",
            "FinTechForum_ChapterSubgroups",
            252,
            3,
            1.9,
            89.6,
            "ChapterSubgroups_CertificationExam_project_squad_cap_Evt102"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_treasury_split_103",
            "treasury_split_techsymposium",
            "PDF_RENDER_POOL_CHAPTERSUBGROUPS",
            "EntrepreneurCell_ChapterSubgroups",
            316,
            4,
            2.05,
            84.6,
            "ChapterSubgroups_TechSymposium_treasury_split_Evt103"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_mentorship_pair_104",
            "mentorship_pair_culturalfest",
            "TX_PESSIMISTIC_CHAPTERSUBGROUPS",
            "RoboticsSociety_ChapterSubgroups",
            105,
            5,
            1.0,
            97.0,
            "ChapterSubgroups_CulturalFest_mentorship_pair_Evt104"
        ));
        entries.add(new ChapterSubgroupsPolicyRule(
            "es_chapter_subgroups_handbook_version_105",
            "handbook_version_sportsleague",
            "INDEX_COVERED_CHAPTERSUBGROUPS",
            "DataScienceClub_ChapterSubgroups",
            40,
            1,
            1.15,
            93.6,
            "ChapterSubgroups_SportsLeague_handbook_version_Evt105"
        ));
        return entries;
    }

    public double computeChapterSubgroupsGuildPermissionSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ChapterSubgroups.guild_permission");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeChapterSubgroupsProjectSquadCapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ChapterSubgroups.project_squad_cap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeChapterSubgroupsTreasurySplitSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ChapterSubgroups.treasury_split");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeChapterSubgroupsMentorshipPairSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ChapterSubgroups.mentorship_pair");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeChapterSubgroupsHandbookVersionSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ChapterSubgroups.handbook_version");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
