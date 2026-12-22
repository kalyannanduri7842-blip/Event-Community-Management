package com.eventsphere.domain.platformsecurity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class QuerySortWhitelistDomainService {

    public record QuerySortWhitelistPolicyRule(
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

    public record QuerySortWhitelistAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<QuerySortWhitelistPolicyRule> violations
    ) {}

    private final Map<String, QuerySortWhitelistPolicyRule> policyCatalog = new LinkedHashMap<>();

    public QuerySortWhitelistDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<QuerySortWhitelistPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public QuerySortWhitelistAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<QuerySortWhitelistPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new QuerySortWhitelistAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<QuerySortWhitelistPolicyRule> loadStageAlphaPolicies() {
        List<QuerySortWhitelistPolicyRule> entries = new ArrayList<>(22);
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_001",
            "field_enum_bind_techsymposium",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "RoboticsSociety_QuerySortWhitelist",
            44,
            2,
            1.15,
            96.0,
            "QuerySortWhitelist_TechSymposium_field_enum_bind_Evt001"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_002",
            "max_page_size_100_culturalfest",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "DataScienceClub_QuerySortWhitelist",
            73,
            3,
            1.3,
            92.6,
            "QuerySortWhitelist_CulturalFest_max_page_size_100_Evt002"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_003",
            "regex_redos_guard_sportsleague",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "AthleticsCouncil_QuerySortWhitelist",
            132,
            4,
            1.45,
            88.8,
            "QuerySortWhitelist_SportsLeague_regex_redos_guard_Evt003"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_004",
            "like_wildcard_esc_researchcolloquium",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "FinTechForum_QuerySortWhitelist",
            196,
            5,
            1.6,
            84.8,
            "QuerySortWhitelist_ResearchColloquium_like_wildcard_esc_Evt004"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_005",
            "tenant_scope_req_opensourceday",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "EntrepreneurCell_QuerySortWhitelist",
            260,
            1,
            1.75,
            79.8,
            "QuerySortWhitelist_OpenSourceDay_tenant_scope_req_Evt005"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_006",
            "field_enum_bind_keynoteplenary",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "RoboticsSociety_QuerySortWhitelist",
            49,
            2,
            1.9,
            97.0,
            "QuerySortWhitelist_KeynotePlenary_field_enum_bind_Evt006"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_007",
            "max_page_size_100_paneldebate",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "DataScienceClub_QuerySortWhitelist",
            68,
            3,
            2.05,
            96.0,
            "QuerySortWhitelist_PanelDebate_max_page_size_100_Evt007"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_008",
            "regex_redos_guard_campushackathon",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "AthleticsCouncil_QuerySortWhitelist",
            97,
            4,
            1.0,
            92.6,
            "QuerySortWhitelist_CampusHackathon_regex_redos_guard_Evt008"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_009",
            "like_wildcard_esc_workshoplab",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "FinTechForum_QuerySortWhitelist",
            156,
            5,
            1.15,
            88.8,
            "QuerySortWhitelist_WorkshopLab_like_wildcard_esc_Evt009"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_010",
            "tenant_scope_req_careerexpo",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "EntrepreneurCell_QuerySortWhitelist",
            220,
            1,
            1.3,
            84.8,
            "QuerySortWhitelist_CareerExpo_tenant_scope_req_Evt010"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_011",
            "field_enum_bind_alumnisummit",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "RoboticsSociety_QuerySortWhitelist",
            284,
            2,
            1.45,
            79.8,
            "QuerySortWhitelist_AlumniSummit_field_enum_bind_Evt011"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_012",
            "max_page_size_100_founderpitch",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "DataScienceClub_QuerySortWhitelist",
            73,
            3,
            1.6,
            97.0,
            "QuerySortWhitelist_FounderPitch_max_page_size_100_Evt012"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_013",
            "regex_redos_guard_volunteerdrive",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "AthleticsCouncil_QuerySortWhitelist",
            92,
            4,
            1.75,
            96.0,
            "QuerySortWhitelist_VolunteerDrive_regex_redos_guard_Evt013"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_014",
            "like_wildcard_esc_cluborientation",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "FinTechForum_QuerySortWhitelist",
            121,
            5,
            1.9,
            92.6,
            "QuerySortWhitelist_ClubOrientation_like_wildcard_esc_Evt014"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_015",
            "tenant_scope_req_certificationexam",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "EntrepreneurCell_QuerySortWhitelist",
            180,
            1,
            2.05,
            88.8,
            "QuerySortWhitelist_CertificationExam_tenant_scope_req_Evt015"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_016",
            "field_enum_bind_techsymposium",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "RoboticsSociety_QuerySortWhitelist",
            244,
            2,
            1.0,
            84.8,
            "QuerySortWhitelist_TechSymposium_field_enum_bind_Evt016"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_017",
            "max_page_size_100_culturalfest",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "DataScienceClub_QuerySortWhitelist",
            308,
            3,
            1.15,
            79.8,
            "QuerySortWhitelist_CulturalFest_max_page_size_100_Evt017"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_018",
            "regex_redos_guard_sportsleague",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "AthleticsCouncil_QuerySortWhitelist",
            97,
            4,
            1.3,
            97.0,
            "QuerySortWhitelist_SportsLeague_regex_redos_guard_Evt018"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_019",
            "like_wildcard_esc_researchcolloquium",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "FinTechForum_QuerySortWhitelist",
            116,
            5,
            1.45,
            96.0,
            "QuerySortWhitelist_ResearchColloquium_like_wildcard_esc_Evt019"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_020",
            "tenant_scope_req_opensourceday",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "EntrepreneurCell_QuerySortWhitelist",
            145,
            1,
            1.6,
            92.6,
            "QuerySortWhitelist_OpenSourceDay_tenant_scope_req_Evt020"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_021",
            "field_enum_bind_keynoteplenary",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "RoboticsSociety_QuerySortWhitelist",
            120,
            2,
            1.75,
            88.8,
            "QuerySortWhitelist_KeynotePlenary_field_enum_bind_Evt021"
        ));
        return entries;
    }

    private static List<QuerySortWhitelistPolicyRule> loadStageBetaPolicies() {
        List<QuerySortWhitelistPolicyRule> entries = new ArrayList<>(22);
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_022",
            "max_page_size_100_researchcolloquium",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "DesignCollective_QuerySortWhitelist",
            244,
            3,
            1.9,
            81.0,
            "QuerySortWhitelist_ResearchColloquium_max_page_size_100_Evt022"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_023",
            "regex_redos_guard_opensourceday",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "CloudNativeChapter_QuerySortWhitelist",
            33,
            4,
            2.05,
            93.5,
            "QuerySortWhitelist_OpenSourceDay_regex_redos_guard_Evt023"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_024",
            "like_wildcard_esc_keynoteplenary",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "EngineeringGuild_QuerySortWhitelist",
            52,
            5,
            1.0,
            97.0,
            "QuerySortWhitelist_KeynotePlenary_like_wildcard_esc_Evt024"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_025",
            "tenant_scope_req_paneldebate",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "CyberDefenseLab_QuerySortWhitelist",
            81,
            1,
            1.15,
            93.8,
            "QuerySortWhitelist_PanelDebate_tenant_scope_req_Evt025"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_026",
            "field_enum_bind_campushackathon",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "DebateUnion_QuerySortWhitelist",
            140,
            2,
            1.3,
            90.0,
            "QuerySortWhitelist_CampusHackathon_field_enum_bind_Evt026"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_027",
            "max_page_size_100_workshoplab",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "DesignCollective_QuerySortWhitelist",
            204,
            3,
            1.45,
            86.0,
            "QuerySortWhitelist_WorkshopLab_max_page_size_100_Evt027"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_028",
            "regex_redos_guard_careerexpo",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "CloudNativeChapter_QuerySortWhitelist",
            268,
            4,
            1.6,
            81.0,
            "QuerySortWhitelist_CareerExpo_regex_redos_guard_Evt028"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_029",
            "like_wildcard_esc_alumnisummit",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "EngineeringGuild_QuerySortWhitelist",
            57,
            5,
            1.75,
            93.5,
            "QuerySortWhitelist_AlumniSummit_like_wildcard_esc_Evt029"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_030",
            "tenant_scope_req_founderpitch",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "CyberDefenseLab_QuerySortWhitelist",
            76,
            1,
            1.9,
            97.0,
            "QuerySortWhitelist_FounderPitch_tenant_scope_req_Evt030"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_031",
            "field_enum_bind_volunteerdrive",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "DebateUnion_QuerySortWhitelist",
            105,
            2,
            2.05,
            93.8,
            "QuerySortWhitelist_VolunteerDrive_field_enum_bind_Evt031"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_032",
            "max_page_size_100_cluborientation",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "DesignCollective_QuerySortWhitelist",
            164,
            3,
            1.0,
            90.0,
            "QuerySortWhitelist_ClubOrientation_max_page_size_100_Evt032"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_033",
            "regex_redos_guard_certificationexam",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "CloudNativeChapter_QuerySortWhitelist",
            228,
            4,
            1.15,
            86.0,
            "QuerySortWhitelist_CertificationExam_regex_redos_guard_Evt033"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_034",
            "like_wildcard_esc_techsymposium",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "EngineeringGuild_QuerySortWhitelist",
            292,
            5,
            1.3,
            81.0,
            "QuerySortWhitelist_TechSymposium_like_wildcard_esc_Evt034"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_035",
            "tenant_scope_req_culturalfest",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "CyberDefenseLab_QuerySortWhitelist",
            81,
            1,
            1.45,
            93.5,
            "QuerySortWhitelist_CulturalFest_tenant_scope_req_Evt035"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_036",
            "field_enum_bind_sportsleague",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "DebateUnion_QuerySortWhitelist",
            100,
            2,
            1.6,
            97.0,
            "QuerySortWhitelist_SportsLeague_field_enum_bind_Evt036"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_037",
            "max_page_size_100_researchcolloquium",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "DesignCollective_QuerySortWhitelist",
            129,
            3,
            1.75,
            93.8,
            "QuerySortWhitelist_ResearchColloquium_max_page_size_100_Evt037"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_038",
            "regex_redos_guard_opensourceday",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "CloudNativeChapter_QuerySortWhitelist",
            188,
            4,
            1.9,
            90.0,
            "QuerySortWhitelist_OpenSourceDay_regex_redos_guard_Evt038"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_039",
            "like_wildcard_esc_keynoteplenary",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "EngineeringGuild_QuerySortWhitelist",
            252,
            5,
            2.05,
            86.0,
            "QuerySortWhitelist_KeynotePlenary_like_wildcard_esc_Evt039"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_040",
            "tenant_scope_req_paneldebate",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "CyberDefenseLab_QuerySortWhitelist",
            316,
            1,
            1.0,
            81.0,
            "QuerySortWhitelist_PanelDebate_tenant_scope_req_Evt040"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_041",
            "field_enum_bind_campushackathon",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "DebateUnion_QuerySortWhitelist",
            105,
            2,
            1.15,
            93.5,
            "QuerySortWhitelist_CampusHackathon_field_enum_bind_Evt041"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_042",
            "max_page_size_100_workshoplab",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "DesignCollective_QuerySortWhitelist",
            40,
            3,
            1.3,
            97.0,
            "QuerySortWhitelist_WorkshopLab_max_page_size_100_Evt042"
        ));
        return entries;
    }

    private static List<QuerySortWhitelistPolicyRule> loadStageGammaPolicies() {
        List<QuerySortWhitelistPolicyRule> entries = new ArrayList<>(22);
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_043",
            "regex_redos_guard_paneldebate",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "FinTechForum_QuerySortWhitelist",
            124,
            4,
            1.45,
            91.2,
            "QuerySortWhitelist_PanelDebate_regex_redos_guard_Evt043"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_044",
            "like_wildcard_esc_campushackathon",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "EntrepreneurCell_QuerySortWhitelist",
            188,
            5,
            1.6,
            87.2,
            "QuerySortWhitelist_CampusHackathon_like_wildcard_esc_Evt044"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_045",
            "tenant_scope_req_workshoplab",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "RoboticsSociety_QuerySortWhitelist",
            252,
            1,
            1.75,
            82.2,
            "QuerySortWhitelist_WorkshopLab_tenant_scope_req_Evt045"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_046",
            "field_enum_bind_careerexpo",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "DataScienceClub_QuerySortWhitelist",
            41,
            2,
            1.9,
            94.7,
            "QuerySortWhitelist_CareerExpo_field_enum_bind_Evt046"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_047",
            "max_page_size_100_alumnisummit",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "AthleticsCouncil_QuerySortWhitelist",
            60,
            3,
            2.05,
            91.2,
            "QuerySortWhitelist_AlumniSummit_max_page_size_100_Evt047"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_048",
            "regex_redos_guard_founderpitch",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "FinTechForum_QuerySortWhitelist",
            89,
            4,
            1.0,
            95.0,
            "QuerySortWhitelist_FounderPitch_regex_redos_guard_Evt048"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_049",
            "like_wildcard_esc_volunteerdrive",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "EntrepreneurCell_QuerySortWhitelist",
            148,
            5,
            1.15,
            91.2,
            "QuerySortWhitelist_VolunteerDrive_like_wildcard_esc_Evt049"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_050",
            "tenant_scope_req_cluborientation",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "RoboticsSociety_QuerySortWhitelist",
            212,
            1,
            1.3,
            87.2,
            "QuerySortWhitelist_ClubOrientation_tenant_scope_req_Evt050"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_051",
            "field_enum_bind_certificationexam",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "DataScienceClub_QuerySortWhitelist",
            276,
            2,
            1.45,
            82.2,
            "QuerySortWhitelist_CertificationExam_field_enum_bind_Evt051"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_052",
            "max_page_size_100_techsymposium",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "AthleticsCouncil_QuerySortWhitelist",
            65,
            3,
            1.6,
            94.7,
            "QuerySortWhitelist_TechSymposium_max_page_size_100_Evt052"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_053",
            "regex_redos_guard_culturalfest",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "FinTechForum_QuerySortWhitelist",
            84,
            4,
            1.75,
            91.2,
            "QuerySortWhitelist_CulturalFest_regex_redos_guard_Evt053"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_054",
            "like_wildcard_esc_sportsleague",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "EntrepreneurCell_QuerySortWhitelist",
            113,
            5,
            1.9,
            95.0,
            "QuerySortWhitelist_SportsLeague_like_wildcard_esc_Evt054"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_055",
            "tenant_scope_req_researchcolloquium",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "RoboticsSociety_QuerySortWhitelist",
            172,
            1,
            2.05,
            91.2,
            "QuerySortWhitelist_ResearchColloquium_tenant_scope_req_Evt055"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_056",
            "field_enum_bind_opensourceday",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "DataScienceClub_QuerySortWhitelist",
            236,
            2,
            1.0,
            87.2,
            "QuerySortWhitelist_OpenSourceDay_field_enum_bind_Evt056"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_057",
            "max_page_size_100_keynoteplenary",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "AthleticsCouncil_QuerySortWhitelist",
            300,
            3,
            1.15,
            82.2,
            "QuerySortWhitelist_KeynotePlenary_max_page_size_100_Evt057"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_058",
            "regex_redos_guard_paneldebate",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "FinTechForum_QuerySortWhitelist",
            89,
            4,
            1.3,
            94.7,
            "QuerySortWhitelist_PanelDebate_regex_redos_guard_Evt058"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_059",
            "like_wildcard_esc_campushackathon",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "EntrepreneurCell_QuerySortWhitelist",
            108,
            5,
            1.45,
            91.2,
            "QuerySortWhitelist_CampusHackathon_like_wildcard_esc_Evt059"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_060",
            "tenant_scope_req_workshoplab",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "RoboticsSociety_QuerySortWhitelist",
            137,
            1,
            1.6,
            95.0,
            "QuerySortWhitelist_WorkshopLab_tenant_scope_req_Evt060"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_061",
            "field_enum_bind_careerexpo",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "DataScienceClub_QuerySortWhitelist",
            196,
            2,
            1.75,
            91.2,
            "QuerySortWhitelist_CareerExpo_field_enum_bind_Evt061"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_062",
            "max_page_size_100_alumnisummit",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "AthleticsCouncil_QuerySortWhitelist",
            260,
            3,
            1.9,
            87.2,
            "QuerySortWhitelist_AlumniSummit_max_page_size_100_Evt062"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_063",
            "regex_redos_guard_founderpitch",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "FinTechForum_QuerySortWhitelist",
            240,
            4,
            2.05,
            82.2,
            "QuerySortWhitelist_FounderPitch_regex_redos_guard_Evt063"
        ));
        return entries;
    }

    private static List<QuerySortWhitelistPolicyRule> loadStageDeltaPolicies() {
        List<QuerySortWhitelistPolicyRule> entries = new ArrayList<>(22);
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_064",
            "like_wildcard_esc_careerexpo",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "CyberDefenseLab_QuerySortWhitelist",
            44,
            5,
            1.0,
            92.4,
            "QuerySortWhitelist_CareerExpo_like_wildcard_esc_Evt064"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_065",
            "tenant_scope_req_alumnisummit",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "DebateUnion_QuerySortWhitelist",
            73,
            1,
            1.15,
            89.0,
            "QuerySortWhitelist_AlumniSummit_tenant_scope_req_Evt065"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_066",
            "field_enum_bind_founderpitch",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "DesignCollective_QuerySortWhitelist",
            132,
            2,
            1.3,
            92.4,
            "QuerySortWhitelist_FounderPitch_field_enum_bind_Evt066"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_067",
            "max_page_size_100_volunteerdrive",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "CloudNativeChapter_QuerySortWhitelist",
            196,
            3,
            1.45,
            88.4,
            "QuerySortWhitelist_VolunteerDrive_max_page_size_100_Evt067"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_068",
            "regex_redos_guard_cluborientation",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "EngineeringGuild_QuerySortWhitelist",
            260,
            4,
            1.6,
            83.4,
            "QuerySortWhitelist_ClubOrientation_regex_redos_guard_Evt068"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_069",
            "like_wildcard_esc_certificationexam",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "CyberDefenseLab_QuerySortWhitelist",
            49,
            5,
            1.75,
            95.9,
            "QuerySortWhitelist_CertificationExam_like_wildcard_esc_Evt069"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_070",
            "tenant_scope_req_techsymposium",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "DebateUnion_QuerySortWhitelist",
            68,
            1,
            1.9,
            92.4,
            "QuerySortWhitelist_TechSymposium_tenant_scope_req_Evt070"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_071",
            "field_enum_bind_culturalfest",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "DesignCollective_QuerySortWhitelist",
            97,
            2,
            2.05,
            89.0,
            "QuerySortWhitelist_CulturalFest_field_enum_bind_Evt071"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_072",
            "max_page_size_100_sportsleague",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "CloudNativeChapter_QuerySortWhitelist",
            156,
            3,
            1.0,
            92.4,
            "QuerySortWhitelist_SportsLeague_max_page_size_100_Evt072"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_073",
            "regex_redos_guard_researchcolloquium",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "EngineeringGuild_QuerySortWhitelist",
            220,
            4,
            1.15,
            88.4,
            "QuerySortWhitelist_ResearchColloquium_regex_redos_guard_Evt073"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_074",
            "like_wildcard_esc_opensourceday",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "CyberDefenseLab_QuerySortWhitelist",
            284,
            5,
            1.3,
            83.4,
            "QuerySortWhitelist_OpenSourceDay_like_wildcard_esc_Evt074"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_075",
            "tenant_scope_req_keynoteplenary",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "DebateUnion_QuerySortWhitelist",
            73,
            1,
            1.45,
            95.9,
            "QuerySortWhitelist_KeynotePlenary_tenant_scope_req_Evt075"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_076",
            "field_enum_bind_paneldebate",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "DesignCollective_QuerySortWhitelist",
            92,
            2,
            1.6,
            92.4,
            "QuerySortWhitelist_PanelDebate_field_enum_bind_Evt076"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_077",
            "max_page_size_100_campushackathon",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "CloudNativeChapter_QuerySortWhitelist",
            121,
            3,
            1.75,
            89.0,
            "QuerySortWhitelist_CampusHackathon_max_page_size_100_Evt077"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_078",
            "regex_redos_guard_workshoplab",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "EngineeringGuild_QuerySortWhitelist",
            180,
            4,
            1.9,
            92.4,
            "QuerySortWhitelist_WorkshopLab_regex_redos_guard_Evt078"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_079",
            "like_wildcard_esc_careerexpo",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "CyberDefenseLab_QuerySortWhitelist",
            244,
            5,
            2.05,
            88.4,
            "QuerySortWhitelist_CareerExpo_like_wildcard_esc_Evt079"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_080",
            "tenant_scope_req_alumnisummit",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "DebateUnion_QuerySortWhitelist",
            308,
            1,
            1.0,
            83.4,
            "QuerySortWhitelist_AlumniSummit_tenant_scope_req_Evt080"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_081",
            "field_enum_bind_founderpitch",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "DesignCollective_QuerySortWhitelist",
            97,
            2,
            1.15,
            95.9,
            "QuerySortWhitelist_FounderPitch_field_enum_bind_Evt081"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_082",
            "max_page_size_100_volunteerdrive",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "CloudNativeChapter_QuerySortWhitelist",
            116,
            3,
            1.3,
            92.4,
            "QuerySortWhitelist_VolunteerDrive_max_page_size_100_Evt082"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_083",
            "regex_redos_guard_cluborientation",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "EngineeringGuild_QuerySortWhitelist",
            145,
            4,
            1.45,
            89.0,
            "QuerySortWhitelist_ClubOrientation_regex_redos_guard_Evt083"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_084",
            "like_wildcard_esc_certificationexam",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "CyberDefenseLab_QuerySortWhitelist",
            120,
            5,
            1.6,
            92.4,
            "QuerySortWhitelist_CertificationExam_like_wildcard_esc_Evt084"
        ));
        return entries;
    }

    private static List<QuerySortWhitelistPolicyRule> loadStageEpsilonPolicies() {
        List<QuerySortWhitelistPolicyRule> entries = new ArrayList<>(22);
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_085",
            "tenant_scope_req_volunteerdrive",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "DataScienceClub_QuerySortWhitelist",
            244,
            1,
            1.75,
            84.6,
            "QuerySortWhitelist_VolunteerDrive_tenant_scope_req_Evt085"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_086",
            "field_enum_bind_cluborientation",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "AthleticsCouncil_QuerySortWhitelist",
            33,
            2,
            1.9,
            97.0,
            "QuerySortWhitelist_ClubOrientation_field_enum_bind_Evt086"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_087",
            "max_page_size_100_certificationexam",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "FinTechForum_QuerySortWhitelist",
            52,
            3,
            2.05,
            93.6,
            "QuerySortWhitelist_CertificationExam_max_page_size_100_Evt087"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_088",
            "regex_redos_guard_techsymposium",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "EntrepreneurCell_QuerySortWhitelist",
            81,
            4,
            1.0,
            90.2,
            "QuerySortWhitelist_TechSymposium_regex_redos_guard_Evt088"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_089",
            "like_wildcard_esc_culturalfest",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "RoboticsSociety_QuerySortWhitelist",
            140,
            5,
            1.15,
            86.4,
            "QuerySortWhitelist_CulturalFest_like_wildcard_esc_Evt089"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_090",
            "tenant_scope_req_sportsleague",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "DataScienceClub_QuerySortWhitelist",
            204,
            1,
            1.3,
            89.6,
            "QuerySortWhitelist_SportsLeague_tenant_scope_req_Evt090"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_091",
            "field_enum_bind_researchcolloquium",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "AthleticsCouncil_QuerySortWhitelist",
            268,
            2,
            1.45,
            84.6,
            "QuerySortWhitelist_ResearchColloquium_field_enum_bind_Evt091"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_092",
            "max_page_size_100_opensourceday",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "FinTechForum_QuerySortWhitelist",
            57,
            3,
            1.6,
            97.0,
            "QuerySortWhitelist_OpenSourceDay_max_page_size_100_Evt092"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_093",
            "regex_redos_guard_keynoteplenary",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "EntrepreneurCell_QuerySortWhitelist",
            76,
            4,
            1.75,
            93.6,
            "QuerySortWhitelist_KeynotePlenary_regex_redos_guard_Evt093"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_094",
            "like_wildcard_esc_paneldebate",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "RoboticsSociety_QuerySortWhitelist",
            105,
            5,
            1.9,
            90.2,
            "QuerySortWhitelist_PanelDebate_like_wildcard_esc_Evt094"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_095",
            "tenant_scope_req_campushackathon",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "DataScienceClub_QuerySortWhitelist",
            164,
            1,
            2.05,
            86.4,
            "QuerySortWhitelist_CampusHackathon_tenant_scope_req_Evt095"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_096",
            "field_enum_bind_workshoplab",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "AthleticsCouncil_QuerySortWhitelist",
            228,
            2,
            1.0,
            89.6,
            "QuerySortWhitelist_WorkshopLab_field_enum_bind_Evt096"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_097",
            "max_page_size_100_careerexpo",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "FinTechForum_QuerySortWhitelist",
            292,
            3,
            1.15,
            84.6,
            "QuerySortWhitelist_CareerExpo_max_page_size_100_Evt097"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_098",
            "regex_redos_guard_alumnisummit",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "EntrepreneurCell_QuerySortWhitelist",
            81,
            4,
            1.3,
            97.0,
            "QuerySortWhitelist_AlumniSummit_regex_redos_guard_Evt098"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_099",
            "like_wildcard_esc_founderpitch",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "RoboticsSociety_QuerySortWhitelist",
            100,
            5,
            1.45,
            93.6,
            "QuerySortWhitelist_FounderPitch_like_wildcard_esc_Evt099"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_100",
            "tenant_scope_req_volunteerdrive",
            "WS_FANOUT_SHARD_QUERYSORTWHITELIST",
            "DataScienceClub_QuerySortWhitelist",
            129,
            1,
            1.6,
            90.2,
            "QuerySortWhitelist_VolunteerDrive_tenant_scope_req_Evt100"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_field_enum_bind_101",
            "field_enum_bind_cluborientation",
            "BATCH_ASYNC_JOB_QUERYSORTWHITELIST",
            "AthleticsCouncil_QuerySortWhitelist",
            188,
            2,
            1.75,
            86.4,
            "QuerySortWhitelist_ClubOrientation_field_enum_bind_Evt101"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_max_page_size_100_102",
            "max_page_size_100_certificationexam",
            "SANDBOX_WEBHOOK_QUERYSORTWHITELIST",
            "FinTechForum_QuerySortWhitelist",
            252,
            3,
            1.9,
            89.6,
            "QuerySortWhitelist_CertificationExam_max_page_size_100_Evt102"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_regex_redos_guard_103",
            "regex_redos_guard_techsymposium",
            "PDF_RENDER_POOL_QUERYSORTWHITELIST",
            "EntrepreneurCell_QuerySortWhitelist",
            316,
            4,
            2.05,
            84.6,
            "QuerySortWhitelist_TechSymposium_regex_redos_guard_Evt103"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_like_wildcard_esc_104",
            "like_wildcard_esc_culturalfest",
            "TX_PESSIMISTIC_QUERYSORTWHITELIST",
            "RoboticsSociety_QuerySortWhitelist",
            105,
            5,
            1.0,
            97.0,
            "QuerySortWhitelist_CulturalFest_like_wildcard_esc_Evt104"
        ));
        entries.add(new QuerySortWhitelistPolicyRule(
            "es_query_sort_whitelist_tenant_scope_req_105",
            "tenant_scope_req_sportsleague",
            "INDEX_COVERED_QUERYSORTWHITELIST",
            "DataScienceClub_QuerySortWhitelist",
            40,
            1,
            1.15,
            93.6,
            "QuerySortWhitelist_SportsLeague_tenant_scope_req_Evt105"
        ));
        return entries;
    }

    public double computeQuerySortWhitelistFieldEnumBindSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for QuerySortWhitelist.field_enum_bind");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeQuerySortWhitelistMaxPageSize100SlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for QuerySortWhitelist.max_page_size_100");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeQuerySortWhitelistRegexRedosGuardSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for QuerySortWhitelist.regex_redos_guard");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeQuerySortWhitelistLikeWildcardEscSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for QuerySortWhitelist.like_wildcard_esc");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeQuerySortWhitelistTenantScopeReqSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for QuerySortWhitelist.tenant_scope_req");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
