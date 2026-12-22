package com.eventsphere.domain.platformgovernance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TenantQuotaGuardDomainService {

    public record TenantQuotaGuardPolicyRule(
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

    public record TenantQuotaGuardAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<TenantQuotaGuardPolicyRule> violations
    ) {}

    private final Map<String, TenantQuotaGuardPolicyRule> policyCatalog = new LinkedHashMap<>();

    public TenantQuotaGuardDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<TenantQuotaGuardPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public TenantQuotaGuardAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<TenantQuotaGuardPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new TenantQuotaGuardAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<TenantQuotaGuardPolicyRule> loadStageAlphaPolicies() {
        List<TenantQuotaGuardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_001",
            "monthly_event_cap_techsymposium",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "RoboticsSociety_TenantQuotaGuard",
            44,
            2,
            1.15,
            96.0,
            "TenantQuotaGuard_TechSymposium_monthly_event_cap_Evt001"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_002",
            "sms_credit_pool_culturalfest",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "DataScienceClub_TenantQuotaGuard",
            73,
            3,
            1.3,
            92.6,
            "TenantQuotaGuard_CulturalFest_sms_credit_pool_Evt002"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_003",
            "storage_poster_gb_sportsleague",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "AthleticsCouncil_TenantQuotaGuard",
            132,
            4,
            1.45,
            88.8,
            "TenantQuotaGuard_SportsLeague_storage_poster_gb_Evt003"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_004",
            "webhook_burst_cap_researchcolloquium",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "FinTechForum_TenantQuotaGuard",
            196,
            5,
            1.6,
            84.8,
            "TenantQuotaGuard_ResearchColloquium_webhook_burst_cap_Evt004"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_005",
            "tier_upgrade_hint_opensourceday",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "EntrepreneurCell_TenantQuotaGuard",
            260,
            1,
            1.75,
            79.8,
            "TenantQuotaGuard_OpenSourceDay_tier_upgrade_hint_Evt005"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_006",
            "monthly_event_cap_keynoteplenary",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "RoboticsSociety_TenantQuotaGuard",
            49,
            2,
            1.9,
            97.0,
            "TenantQuotaGuard_KeynotePlenary_monthly_event_cap_Evt006"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_007",
            "sms_credit_pool_paneldebate",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "DataScienceClub_TenantQuotaGuard",
            68,
            3,
            2.05,
            96.0,
            "TenantQuotaGuard_PanelDebate_sms_credit_pool_Evt007"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_008",
            "storage_poster_gb_campushackathon",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "AthleticsCouncil_TenantQuotaGuard",
            97,
            4,
            1.0,
            92.6,
            "TenantQuotaGuard_CampusHackathon_storage_poster_gb_Evt008"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_009",
            "webhook_burst_cap_workshoplab",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "FinTechForum_TenantQuotaGuard",
            156,
            5,
            1.15,
            88.8,
            "TenantQuotaGuard_WorkshopLab_webhook_burst_cap_Evt009"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_010",
            "tier_upgrade_hint_careerexpo",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "EntrepreneurCell_TenantQuotaGuard",
            220,
            1,
            1.3,
            84.8,
            "TenantQuotaGuard_CareerExpo_tier_upgrade_hint_Evt010"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_011",
            "monthly_event_cap_alumnisummit",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "RoboticsSociety_TenantQuotaGuard",
            284,
            2,
            1.45,
            79.8,
            "TenantQuotaGuard_AlumniSummit_monthly_event_cap_Evt011"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_012",
            "sms_credit_pool_founderpitch",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "DataScienceClub_TenantQuotaGuard",
            73,
            3,
            1.6,
            97.0,
            "TenantQuotaGuard_FounderPitch_sms_credit_pool_Evt012"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_013",
            "storage_poster_gb_volunteerdrive",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "AthleticsCouncil_TenantQuotaGuard",
            92,
            4,
            1.75,
            96.0,
            "TenantQuotaGuard_VolunteerDrive_storage_poster_gb_Evt013"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_014",
            "webhook_burst_cap_cluborientation",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "FinTechForum_TenantQuotaGuard",
            121,
            5,
            1.9,
            92.6,
            "TenantQuotaGuard_ClubOrientation_webhook_burst_cap_Evt014"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_015",
            "tier_upgrade_hint_certificationexam",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "EntrepreneurCell_TenantQuotaGuard",
            180,
            1,
            2.05,
            88.8,
            "TenantQuotaGuard_CertificationExam_tier_upgrade_hint_Evt015"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_016",
            "monthly_event_cap_techsymposium",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "RoboticsSociety_TenantQuotaGuard",
            244,
            2,
            1.0,
            84.8,
            "TenantQuotaGuard_TechSymposium_monthly_event_cap_Evt016"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_017",
            "sms_credit_pool_culturalfest",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "DataScienceClub_TenantQuotaGuard",
            308,
            3,
            1.15,
            79.8,
            "TenantQuotaGuard_CulturalFest_sms_credit_pool_Evt017"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_018",
            "storage_poster_gb_sportsleague",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "AthleticsCouncil_TenantQuotaGuard",
            97,
            4,
            1.3,
            97.0,
            "TenantQuotaGuard_SportsLeague_storage_poster_gb_Evt018"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_019",
            "webhook_burst_cap_researchcolloquium",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "FinTechForum_TenantQuotaGuard",
            116,
            5,
            1.45,
            96.0,
            "TenantQuotaGuard_ResearchColloquium_webhook_burst_cap_Evt019"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_020",
            "tier_upgrade_hint_opensourceday",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "EntrepreneurCell_TenantQuotaGuard",
            145,
            1,
            1.6,
            92.6,
            "TenantQuotaGuard_OpenSourceDay_tier_upgrade_hint_Evt020"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_021",
            "monthly_event_cap_keynoteplenary",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "RoboticsSociety_TenantQuotaGuard",
            120,
            2,
            1.75,
            88.8,
            "TenantQuotaGuard_KeynotePlenary_monthly_event_cap_Evt021"
        ));
        return entries;
    }

    private static List<TenantQuotaGuardPolicyRule> loadStageBetaPolicies() {
        List<TenantQuotaGuardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_022",
            "sms_credit_pool_researchcolloquium",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "DesignCollective_TenantQuotaGuard",
            244,
            3,
            1.9,
            81.0,
            "TenantQuotaGuard_ResearchColloquium_sms_credit_pool_Evt022"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_023",
            "storage_poster_gb_opensourceday",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "CloudNativeChapter_TenantQuotaGuard",
            33,
            4,
            2.05,
            93.5,
            "TenantQuotaGuard_OpenSourceDay_storage_poster_gb_Evt023"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_024",
            "webhook_burst_cap_keynoteplenary",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "EngineeringGuild_TenantQuotaGuard",
            52,
            5,
            1.0,
            97.0,
            "TenantQuotaGuard_KeynotePlenary_webhook_burst_cap_Evt024"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_025",
            "tier_upgrade_hint_paneldebate",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "CyberDefenseLab_TenantQuotaGuard",
            81,
            1,
            1.15,
            93.8,
            "TenantQuotaGuard_PanelDebate_tier_upgrade_hint_Evt025"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_026",
            "monthly_event_cap_campushackathon",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "DebateUnion_TenantQuotaGuard",
            140,
            2,
            1.3,
            90.0,
            "TenantQuotaGuard_CampusHackathon_monthly_event_cap_Evt026"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_027",
            "sms_credit_pool_workshoplab",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "DesignCollective_TenantQuotaGuard",
            204,
            3,
            1.45,
            86.0,
            "TenantQuotaGuard_WorkshopLab_sms_credit_pool_Evt027"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_028",
            "storage_poster_gb_careerexpo",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "CloudNativeChapter_TenantQuotaGuard",
            268,
            4,
            1.6,
            81.0,
            "TenantQuotaGuard_CareerExpo_storage_poster_gb_Evt028"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_029",
            "webhook_burst_cap_alumnisummit",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "EngineeringGuild_TenantQuotaGuard",
            57,
            5,
            1.75,
            93.5,
            "TenantQuotaGuard_AlumniSummit_webhook_burst_cap_Evt029"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_030",
            "tier_upgrade_hint_founderpitch",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "CyberDefenseLab_TenantQuotaGuard",
            76,
            1,
            1.9,
            97.0,
            "TenantQuotaGuard_FounderPitch_tier_upgrade_hint_Evt030"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_031",
            "monthly_event_cap_volunteerdrive",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "DebateUnion_TenantQuotaGuard",
            105,
            2,
            2.05,
            93.8,
            "TenantQuotaGuard_VolunteerDrive_monthly_event_cap_Evt031"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_032",
            "sms_credit_pool_cluborientation",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "DesignCollective_TenantQuotaGuard",
            164,
            3,
            1.0,
            90.0,
            "TenantQuotaGuard_ClubOrientation_sms_credit_pool_Evt032"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_033",
            "storage_poster_gb_certificationexam",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "CloudNativeChapter_TenantQuotaGuard",
            228,
            4,
            1.15,
            86.0,
            "TenantQuotaGuard_CertificationExam_storage_poster_gb_Evt033"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_034",
            "webhook_burst_cap_techsymposium",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "EngineeringGuild_TenantQuotaGuard",
            292,
            5,
            1.3,
            81.0,
            "TenantQuotaGuard_TechSymposium_webhook_burst_cap_Evt034"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_035",
            "tier_upgrade_hint_culturalfest",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "CyberDefenseLab_TenantQuotaGuard",
            81,
            1,
            1.45,
            93.5,
            "TenantQuotaGuard_CulturalFest_tier_upgrade_hint_Evt035"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_036",
            "monthly_event_cap_sportsleague",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "DebateUnion_TenantQuotaGuard",
            100,
            2,
            1.6,
            97.0,
            "TenantQuotaGuard_SportsLeague_monthly_event_cap_Evt036"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_037",
            "sms_credit_pool_researchcolloquium",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "DesignCollective_TenantQuotaGuard",
            129,
            3,
            1.75,
            93.8,
            "TenantQuotaGuard_ResearchColloquium_sms_credit_pool_Evt037"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_038",
            "storage_poster_gb_opensourceday",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "CloudNativeChapter_TenantQuotaGuard",
            188,
            4,
            1.9,
            90.0,
            "TenantQuotaGuard_OpenSourceDay_storage_poster_gb_Evt038"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_039",
            "webhook_burst_cap_keynoteplenary",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "EngineeringGuild_TenantQuotaGuard",
            252,
            5,
            2.05,
            86.0,
            "TenantQuotaGuard_KeynotePlenary_webhook_burst_cap_Evt039"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_040",
            "tier_upgrade_hint_paneldebate",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "CyberDefenseLab_TenantQuotaGuard",
            316,
            1,
            1.0,
            81.0,
            "TenantQuotaGuard_PanelDebate_tier_upgrade_hint_Evt040"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_041",
            "monthly_event_cap_campushackathon",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "DebateUnion_TenantQuotaGuard",
            105,
            2,
            1.15,
            93.5,
            "TenantQuotaGuard_CampusHackathon_monthly_event_cap_Evt041"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_042",
            "sms_credit_pool_workshoplab",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "DesignCollective_TenantQuotaGuard",
            40,
            3,
            1.3,
            97.0,
            "TenantQuotaGuard_WorkshopLab_sms_credit_pool_Evt042"
        ));
        return entries;
    }

    private static List<TenantQuotaGuardPolicyRule> loadStageGammaPolicies() {
        List<TenantQuotaGuardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_043",
            "storage_poster_gb_paneldebate",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "FinTechForum_TenantQuotaGuard",
            124,
            4,
            1.45,
            91.2,
            "TenantQuotaGuard_PanelDebate_storage_poster_gb_Evt043"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_044",
            "webhook_burst_cap_campushackathon",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "EntrepreneurCell_TenantQuotaGuard",
            188,
            5,
            1.6,
            87.2,
            "TenantQuotaGuard_CampusHackathon_webhook_burst_cap_Evt044"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_045",
            "tier_upgrade_hint_workshoplab",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "RoboticsSociety_TenantQuotaGuard",
            252,
            1,
            1.75,
            82.2,
            "TenantQuotaGuard_WorkshopLab_tier_upgrade_hint_Evt045"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_046",
            "monthly_event_cap_careerexpo",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "DataScienceClub_TenantQuotaGuard",
            41,
            2,
            1.9,
            94.7,
            "TenantQuotaGuard_CareerExpo_monthly_event_cap_Evt046"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_047",
            "sms_credit_pool_alumnisummit",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "AthleticsCouncil_TenantQuotaGuard",
            60,
            3,
            2.05,
            91.2,
            "TenantQuotaGuard_AlumniSummit_sms_credit_pool_Evt047"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_048",
            "storage_poster_gb_founderpitch",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "FinTechForum_TenantQuotaGuard",
            89,
            4,
            1.0,
            95.0,
            "TenantQuotaGuard_FounderPitch_storage_poster_gb_Evt048"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_049",
            "webhook_burst_cap_volunteerdrive",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "EntrepreneurCell_TenantQuotaGuard",
            148,
            5,
            1.15,
            91.2,
            "TenantQuotaGuard_VolunteerDrive_webhook_burst_cap_Evt049"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_050",
            "tier_upgrade_hint_cluborientation",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "RoboticsSociety_TenantQuotaGuard",
            212,
            1,
            1.3,
            87.2,
            "TenantQuotaGuard_ClubOrientation_tier_upgrade_hint_Evt050"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_051",
            "monthly_event_cap_certificationexam",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "DataScienceClub_TenantQuotaGuard",
            276,
            2,
            1.45,
            82.2,
            "TenantQuotaGuard_CertificationExam_monthly_event_cap_Evt051"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_052",
            "sms_credit_pool_techsymposium",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "AthleticsCouncil_TenantQuotaGuard",
            65,
            3,
            1.6,
            94.7,
            "TenantQuotaGuard_TechSymposium_sms_credit_pool_Evt052"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_053",
            "storage_poster_gb_culturalfest",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "FinTechForum_TenantQuotaGuard",
            84,
            4,
            1.75,
            91.2,
            "TenantQuotaGuard_CulturalFest_storage_poster_gb_Evt053"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_054",
            "webhook_burst_cap_sportsleague",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "EntrepreneurCell_TenantQuotaGuard",
            113,
            5,
            1.9,
            95.0,
            "TenantQuotaGuard_SportsLeague_webhook_burst_cap_Evt054"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_055",
            "tier_upgrade_hint_researchcolloquium",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "RoboticsSociety_TenantQuotaGuard",
            172,
            1,
            2.05,
            91.2,
            "TenantQuotaGuard_ResearchColloquium_tier_upgrade_hint_Evt055"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_056",
            "monthly_event_cap_opensourceday",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "DataScienceClub_TenantQuotaGuard",
            236,
            2,
            1.0,
            87.2,
            "TenantQuotaGuard_OpenSourceDay_monthly_event_cap_Evt056"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_057",
            "sms_credit_pool_keynoteplenary",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "AthleticsCouncil_TenantQuotaGuard",
            300,
            3,
            1.15,
            82.2,
            "TenantQuotaGuard_KeynotePlenary_sms_credit_pool_Evt057"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_058",
            "storage_poster_gb_paneldebate",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "FinTechForum_TenantQuotaGuard",
            89,
            4,
            1.3,
            94.7,
            "TenantQuotaGuard_PanelDebate_storage_poster_gb_Evt058"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_059",
            "webhook_burst_cap_campushackathon",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "EntrepreneurCell_TenantQuotaGuard",
            108,
            5,
            1.45,
            91.2,
            "TenantQuotaGuard_CampusHackathon_webhook_burst_cap_Evt059"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_060",
            "tier_upgrade_hint_workshoplab",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "RoboticsSociety_TenantQuotaGuard",
            137,
            1,
            1.6,
            95.0,
            "TenantQuotaGuard_WorkshopLab_tier_upgrade_hint_Evt060"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_061",
            "monthly_event_cap_careerexpo",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "DataScienceClub_TenantQuotaGuard",
            196,
            2,
            1.75,
            91.2,
            "TenantQuotaGuard_CareerExpo_monthly_event_cap_Evt061"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_062",
            "sms_credit_pool_alumnisummit",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "AthleticsCouncil_TenantQuotaGuard",
            260,
            3,
            1.9,
            87.2,
            "TenantQuotaGuard_AlumniSummit_sms_credit_pool_Evt062"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_063",
            "storage_poster_gb_founderpitch",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "FinTechForum_TenantQuotaGuard",
            240,
            4,
            2.05,
            82.2,
            "TenantQuotaGuard_FounderPitch_storage_poster_gb_Evt063"
        ));
        return entries;
    }

    private static List<TenantQuotaGuardPolicyRule> loadStageDeltaPolicies() {
        List<TenantQuotaGuardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_064",
            "webhook_burst_cap_careerexpo",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "CyberDefenseLab_TenantQuotaGuard",
            44,
            5,
            1.0,
            92.4,
            "TenantQuotaGuard_CareerExpo_webhook_burst_cap_Evt064"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_065",
            "tier_upgrade_hint_alumnisummit",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "DebateUnion_TenantQuotaGuard",
            73,
            1,
            1.15,
            89.0,
            "TenantQuotaGuard_AlumniSummit_tier_upgrade_hint_Evt065"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_066",
            "monthly_event_cap_founderpitch",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "DesignCollective_TenantQuotaGuard",
            132,
            2,
            1.3,
            92.4,
            "TenantQuotaGuard_FounderPitch_monthly_event_cap_Evt066"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_067",
            "sms_credit_pool_volunteerdrive",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "CloudNativeChapter_TenantQuotaGuard",
            196,
            3,
            1.45,
            88.4,
            "TenantQuotaGuard_VolunteerDrive_sms_credit_pool_Evt067"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_068",
            "storage_poster_gb_cluborientation",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "EngineeringGuild_TenantQuotaGuard",
            260,
            4,
            1.6,
            83.4,
            "TenantQuotaGuard_ClubOrientation_storage_poster_gb_Evt068"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_069",
            "webhook_burst_cap_certificationexam",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "CyberDefenseLab_TenantQuotaGuard",
            49,
            5,
            1.75,
            95.9,
            "TenantQuotaGuard_CertificationExam_webhook_burst_cap_Evt069"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_070",
            "tier_upgrade_hint_techsymposium",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "DebateUnion_TenantQuotaGuard",
            68,
            1,
            1.9,
            92.4,
            "TenantQuotaGuard_TechSymposium_tier_upgrade_hint_Evt070"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_071",
            "monthly_event_cap_culturalfest",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "DesignCollective_TenantQuotaGuard",
            97,
            2,
            2.05,
            89.0,
            "TenantQuotaGuard_CulturalFest_monthly_event_cap_Evt071"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_072",
            "sms_credit_pool_sportsleague",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "CloudNativeChapter_TenantQuotaGuard",
            156,
            3,
            1.0,
            92.4,
            "TenantQuotaGuard_SportsLeague_sms_credit_pool_Evt072"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_073",
            "storage_poster_gb_researchcolloquium",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "EngineeringGuild_TenantQuotaGuard",
            220,
            4,
            1.15,
            88.4,
            "TenantQuotaGuard_ResearchColloquium_storage_poster_gb_Evt073"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_074",
            "webhook_burst_cap_opensourceday",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "CyberDefenseLab_TenantQuotaGuard",
            284,
            5,
            1.3,
            83.4,
            "TenantQuotaGuard_OpenSourceDay_webhook_burst_cap_Evt074"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_075",
            "tier_upgrade_hint_keynoteplenary",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "DebateUnion_TenantQuotaGuard",
            73,
            1,
            1.45,
            95.9,
            "TenantQuotaGuard_KeynotePlenary_tier_upgrade_hint_Evt075"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_076",
            "monthly_event_cap_paneldebate",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "DesignCollective_TenantQuotaGuard",
            92,
            2,
            1.6,
            92.4,
            "TenantQuotaGuard_PanelDebate_monthly_event_cap_Evt076"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_077",
            "sms_credit_pool_campushackathon",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "CloudNativeChapter_TenantQuotaGuard",
            121,
            3,
            1.75,
            89.0,
            "TenantQuotaGuard_CampusHackathon_sms_credit_pool_Evt077"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_078",
            "storage_poster_gb_workshoplab",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "EngineeringGuild_TenantQuotaGuard",
            180,
            4,
            1.9,
            92.4,
            "TenantQuotaGuard_WorkshopLab_storage_poster_gb_Evt078"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_079",
            "webhook_burst_cap_careerexpo",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "CyberDefenseLab_TenantQuotaGuard",
            244,
            5,
            2.05,
            88.4,
            "TenantQuotaGuard_CareerExpo_webhook_burst_cap_Evt079"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_080",
            "tier_upgrade_hint_alumnisummit",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "DebateUnion_TenantQuotaGuard",
            308,
            1,
            1.0,
            83.4,
            "TenantQuotaGuard_AlumniSummit_tier_upgrade_hint_Evt080"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_081",
            "monthly_event_cap_founderpitch",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "DesignCollective_TenantQuotaGuard",
            97,
            2,
            1.15,
            95.9,
            "TenantQuotaGuard_FounderPitch_monthly_event_cap_Evt081"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_082",
            "sms_credit_pool_volunteerdrive",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "CloudNativeChapter_TenantQuotaGuard",
            116,
            3,
            1.3,
            92.4,
            "TenantQuotaGuard_VolunteerDrive_sms_credit_pool_Evt082"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_083",
            "storage_poster_gb_cluborientation",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "EngineeringGuild_TenantQuotaGuard",
            145,
            4,
            1.45,
            89.0,
            "TenantQuotaGuard_ClubOrientation_storage_poster_gb_Evt083"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_084",
            "webhook_burst_cap_certificationexam",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "CyberDefenseLab_TenantQuotaGuard",
            120,
            5,
            1.6,
            92.4,
            "TenantQuotaGuard_CertificationExam_webhook_burst_cap_Evt084"
        ));
        return entries;
    }

    private static List<TenantQuotaGuardPolicyRule> loadStageEpsilonPolicies() {
        List<TenantQuotaGuardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_085",
            "tier_upgrade_hint_volunteerdrive",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "DataScienceClub_TenantQuotaGuard",
            244,
            1,
            1.75,
            84.6,
            "TenantQuotaGuard_VolunteerDrive_tier_upgrade_hint_Evt085"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_086",
            "monthly_event_cap_cluborientation",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "AthleticsCouncil_TenantQuotaGuard",
            33,
            2,
            1.9,
            97.0,
            "TenantQuotaGuard_ClubOrientation_monthly_event_cap_Evt086"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_087",
            "sms_credit_pool_certificationexam",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "FinTechForum_TenantQuotaGuard",
            52,
            3,
            2.05,
            93.6,
            "TenantQuotaGuard_CertificationExam_sms_credit_pool_Evt087"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_088",
            "storage_poster_gb_techsymposium",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "EntrepreneurCell_TenantQuotaGuard",
            81,
            4,
            1.0,
            90.2,
            "TenantQuotaGuard_TechSymposium_storage_poster_gb_Evt088"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_089",
            "webhook_burst_cap_culturalfest",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "RoboticsSociety_TenantQuotaGuard",
            140,
            5,
            1.15,
            86.4,
            "TenantQuotaGuard_CulturalFest_webhook_burst_cap_Evt089"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_090",
            "tier_upgrade_hint_sportsleague",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "DataScienceClub_TenantQuotaGuard",
            204,
            1,
            1.3,
            89.6,
            "TenantQuotaGuard_SportsLeague_tier_upgrade_hint_Evt090"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_091",
            "monthly_event_cap_researchcolloquium",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "AthleticsCouncil_TenantQuotaGuard",
            268,
            2,
            1.45,
            84.6,
            "TenantQuotaGuard_ResearchColloquium_monthly_event_cap_Evt091"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_092",
            "sms_credit_pool_opensourceday",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "FinTechForum_TenantQuotaGuard",
            57,
            3,
            1.6,
            97.0,
            "TenantQuotaGuard_OpenSourceDay_sms_credit_pool_Evt092"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_093",
            "storage_poster_gb_keynoteplenary",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "EntrepreneurCell_TenantQuotaGuard",
            76,
            4,
            1.75,
            93.6,
            "TenantQuotaGuard_KeynotePlenary_storage_poster_gb_Evt093"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_094",
            "webhook_burst_cap_paneldebate",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "RoboticsSociety_TenantQuotaGuard",
            105,
            5,
            1.9,
            90.2,
            "TenantQuotaGuard_PanelDebate_webhook_burst_cap_Evt094"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_095",
            "tier_upgrade_hint_campushackathon",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "DataScienceClub_TenantQuotaGuard",
            164,
            1,
            2.05,
            86.4,
            "TenantQuotaGuard_CampusHackathon_tier_upgrade_hint_Evt095"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_096",
            "monthly_event_cap_workshoplab",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "AthleticsCouncil_TenantQuotaGuard",
            228,
            2,
            1.0,
            89.6,
            "TenantQuotaGuard_WorkshopLab_monthly_event_cap_Evt096"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_097",
            "sms_credit_pool_careerexpo",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "FinTechForum_TenantQuotaGuard",
            292,
            3,
            1.15,
            84.6,
            "TenantQuotaGuard_CareerExpo_sms_credit_pool_Evt097"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_098",
            "storage_poster_gb_alumnisummit",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "EntrepreneurCell_TenantQuotaGuard",
            81,
            4,
            1.3,
            97.0,
            "TenantQuotaGuard_AlumniSummit_storage_poster_gb_Evt098"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_099",
            "webhook_burst_cap_founderpitch",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "RoboticsSociety_TenantQuotaGuard",
            100,
            5,
            1.45,
            93.6,
            "TenantQuotaGuard_FounderPitch_webhook_burst_cap_Evt099"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_100",
            "tier_upgrade_hint_volunteerdrive",
            "WS_FANOUT_SHARD_TENANTQUOTAGUARD",
            "DataScienceClub_TenantQuotaGuard",
            129,
            1,
            1.6,
            90.2,
            "TenantQuotaGuard_VolunteerDrive_tier_upgrade_hint_Evt100"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_monthly_event_cap_101",
            "monthly_event_cap_cluborientation",
            "BATCH_ASYNC_JOB_TENANTQUOTAGUARD",
            "AthleticsCouncil_TenantQuotaGuard",
            188,
            2,
            1.75,
            86.4,
            "TenantQuotaGuard_ClubOrientation_monthly_event_cap_Evt101"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_sms_credit_pool_102",
            "sms_credit_pool_certificationexam",
            "SANDBOX_WEBHOOK_TENANTQUOTAGUARD",
            "FinTechForum_TenantQuotaGuard",
            252,
            3,
            1.9,
            89.6,
            "TenantQuotaGuard_CertificationExam_sms_credit_pool_Evt102"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_storage_poster_gb_103",
            "storage_poster_gb_techsymposium",
            "PDF_RENDER_POOL_TENANTQUOTAGUARD",
            "EntrepreneurCell_TenantQuotaGuard",
            316,
            4,
            2.05,
            84.6,
            "TenantQuotaGuard_TechSymposium_storage_poster_gb_Evt103"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_webhook_burst_cap_104",
            "webhook_burst_cap_culturalfest",
            "TX_PESSIMISTIC_TENANTQUOTAGUARD",
            "RoboticsSociety_TenantQuotaGuard",
            105,
            5,
            1.0,
            97.0,
            "TenantQuotaGuard_CulturalFest_webhook_burst_cap_Evt104"
        ));
        entries.add(new TenantQuotaGuardPolicyRule(
            "es_tenant_quota_guard_tier_upgrade_hint_105",
            "tier_upgrade_hint_sportsleague",
            "INDEX_COVERED_TENANTQUOTAGUARD",
            "DataScienceClub_TenantQuotaGuard",
            40,
            1,
            1.15,
            93.6,
            "TenantQuotaGuard_SportsLeague_tier_upgrade_hint_Evt105"
        ));
        return entries;
    }

    public double computeTenantQuotaGuardMonthlyEventCapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TenantQuotaGuard.monthly_event_cap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTenantQuotaGuardSmsCreditPoolSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TenantQuotaGuard.sms_credit_pool");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTenantQuotaGuardStoragePosterGbSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TenantQuotaGuard.storage_poster_gb");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTenantQuotaGuardWebhookBurstCapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TenantQuotaGuard.webhook_burst_cap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTenantQuotaGuardTierUpgradeHintSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TenantQuotaGuard.tier_upgrade_hint");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
