package com.eventsphere.domain.identitygovernance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AccountLockoutGuardDomainService {

    public record AccountLockoutGuardPolicyRule(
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

    public record AccountLockoutGuardAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<AccountLockoutGuardPolicyRule> violations
    ) {}

    private final Map<String, AccountLockoutGuardPolicyRule> policyCatalog = new LinkedHashMap<>();

    public AccountLockoutGuardDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<AccountLockoutGuardPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public AccountLockoutGuardAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<AccountLockoutGuardPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new AccountLockoutGuardAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<AccountLockoutGuardPolicyRule> loadStageAlphaPolicies() {
        List<AccountLockoutGuardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_001",
            "brute_window_ip_techsymposium",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "RoboticsSociety_AccountLockoutGuard",
            44,
            2,
            1.15,
            96.0,
            "AccountLockoutGuard_TechSymposium_brute_window_ip_Evt001"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_002",
            "captcha_escalate_culturalfest",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "DataScienceClub_AccountLockoutGuard",
            73,
            3,
            1.3,
            92.6,
            "AccountLockoutGuard_CulturalFest_captcha_escalate_Evt002"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_003",
            "credential_stuff_sportsleague",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "AthleticsCouncil_AccountLockoutGuard",
            132,
            4,
            1.45,
            88.8,
            "AccountLockoutGuard_SportsLeague_credential_stuff_Evt003"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_004",
            "cooldown_unlock_researchcolloquium",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "FinTechForum_AccountLockoutGuard",
            196,
            5,
            1.6,
            84.8,
            "AccountLockoutGuard_ResearchColloquium_cooldown_unlock_Evt004"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_005",
            "audit_sink_opensourceday",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "EntrepreneurCell_AccountLockoutGuard",
            260,
            1,
            1.75,
            79.8,
            "AccountLockoutGuard_OpenSourceDay_audit_sink_Evt005"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_006",
            "brute_window_ip_keynoteplenary",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "RoboticsSociety_AccountLockoutGuard",
            49,
            2,
            1.9,
            97.0,
            "AccountLockoutGuard_KeynotePlenary_brute_window_ip_Evt006"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_007",
            "captcha_escalate_paneldebate",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "DataScienceClub_AccountLockoutGuard",
            68,
            3,
            2.05,
            96.0,
            "AccountLockoutGuard_PanelDebate_captcha_escalate_Evt007"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_008",
            "credential_stuff_campushackathon",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "AthleticsCouncil_AccountLockoutGuard",
            97,
            4,
            1.0,
            92.6,
            "AccountLockoutGuard_CampusHackathon_credential_stuff_Evt008"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_009",
            "cooldown_unlock_workshoplab",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "FinTechForum_AccountLockoutGuard",
            156,
            5,
            1.15,
            88.8,
            "AccountLockoutGuard_WorkshopLab_cooldown_unlock_Evt009"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_010",
            "audit_sink_careerexpo",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "EntrepreneurCell_AccountLockoutGuard",
            220,
            1,
            1.3,
            84.8,
            "AccountLockoutGuard_CareerExpo_audit_sink_Evt010"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_011",
            "brute_window_ip_alumnisummit",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "RoboticsSociety_AccountLockoutGuard",
            284,
            2,
            1.45,
            79.8,
            "AccountLockoutGuard_AlumniSummit_brute_window_ip_Evt011"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_012",
            "captcha_escalate_founderpitch",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "DataScienceClub_AccountLockoutGuard",
            73,
            3,
            1.6,
            97.0,
            "AccountLockoutGuard_FounderPitch_captcha_escalate_Evt012"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_013",
            "credential_stuff_volunteerdrive",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "AthleticsCouncil_AccountLockoutGuard",
            92,
            4,
            1.75,
            96.0,
            "AccountLockoutGuard_VolunteerDrive_credential_stuff_Evt013"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_014",
            "cooldown_unlock_cluborientation",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "FinTechForum_AccountLockoutGuard",
            121,
            5,
            1.9,
            92.6,
            "AccountLockoutGuard_ClubOrientation_cooldown_unlock_Evt014"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_015",
            "audit_sink_certificationexam",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "EntrepreneurCell_AccountLockoutGuard",
            180,
            1,
            2.05,
            88.8,
            "AccountLockoutGuard_CertificationExam_audit_sink_Evt015"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_016",
            "brute_window_ip_techsymposium",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "RoboticsSociety_AccountLockoutGuard",
            244,
            2,
            1.0,
            84.8,
            "AccountLockoutGuard_TechSymposium_brute_window_ip_Evt016"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_017",
            "captcha_escalate_culturalfest",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "DataScienceClub_AccountLockoutGuard",
            308,
            3,
            1.15,
            79.8,
            "AccountLockoutGuard_CulturalFest_captcha_escalate_Evt017"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_018",
            "credential_stuff_sportsleague",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "AthleticsCouncil_AccountLockoutGuard",
            97,
            4,
            1.3,
            97.0,
            "AccountLockoutGuard_SportsLeague_credential_stuff_Evt018"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_019",
            "cooldown_unlock_researchcolloquium",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "FinTechForum_AccountLockoutGuard",
            116,
            5,
            1.45,
            96.0,
            "AccountLockoutGuard_ResearchColloquium_cooldown_unlock_Evt019"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_020",
            "audit_sink_opensourceday",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "EntrepreneurCell_AccountLockoutGuard",
            145,
            1,
            1.6,
            92.6,
            "AccountLockoutGuard_OpenSourceDay_audit_sink_Evt020"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_021",
            "brute_window_ip_keynoteplenary",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "RoboticsSociety_AccountLockoutGuard",
            120,
            2,
            1.75,
            88.8,
            "AccountLockoutGuard_KeynotePlenary_brute_window_ip_Evt021"
        ));
        return entries;
    }

    private static List<AccountLockoutGuardPolicyRule> loadStageBetaPolicies() {
        List<AccountLockoutGuardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_022",
            "captcha_escalate_researchcolloquium",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "DesignCollective_AccountLockoutGuard",
            244,
            3,
            1.9,
            81.0,
            "AccountLockoutGuard_ResearchColloquium_captcha_escalate_Evt022"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_023",
            "credential_stuff_opensourceday",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "CloudNativeChapter_AccountLockoutGuard",
            33,
            4,
            2.05,
            93.5,
            "AccountLockoutGuard_OpenSourceDay_credential_stuff_Evt023"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_024",
            "cooldown_unlock_keynoteplenary",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "EngineeringGuild_AccountLockoutGuard",
            52,
            5,
            1.0,
            97.0,
            "AccountLockoutGuard_KeynotePlenary_cooldown_unlock_Evt024"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_025",
            "audit_sink_paneldebate",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "CyberDefenseLab_AccountLockoutGuard",
            81,
            1,
            1.15,
            93.8,
            "AccountLockoutGuard_PanelDebate_audit_sink_Evt025"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_026",
            "brute_window_ip_campushackathon",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "DebateUnion_AccountLockoutGuard",
            140,
            2,
            1.3,
            90.0,
            "AccountLockoutGuard_CampusHackathon_brute_window_ip_Evt026"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_027",
            "captcha_escalate_workshoplab",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "DesignCollective_AccountLockoutGuard",
            204,
            3,
            1.45,
            86.0,
            "AccountLockoutGuard_WorkshopLab_captcha_escalate_Evt027"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_028",
            "credential_stuff_careerexpo",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "CloudNativeChapter_AccountLockoutGuard",
            268,
            4,
            1.6,
            81.0,
            "AccountLockoutGuard_CareerExpo_credential_stuff_Evt028"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_029",
            "cooldown_unlock_alumnisummit",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "EngineeringGuild_AccountLockoutGuard",
            57,
            5,
            1.75,
            93.5,
            "AccountLockoutGuard_AlumniSummit_cooldown_unlock_Evt029"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_030",
            "audit_sink_founderpitch",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "CyberDefenseLab_AccountLockoutGuard",
            76,
            1,
            1.9,
            97.0,
            "AccountLockoutGuard_FounderPitch_audit_sink_Evt030"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_031",
            "brute_window_ip_volunteerdrive",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "DebateUnion_AccountLockoutGuard",
            105,
            2,
            2.05,
            93.8,
            "AccountLockoutGuard_VolunteerDrive_brute_window_ip_Evt031"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_032",
            "captcha_escalate_cluborientation",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "DesignCollective_AccountLockoutGuard",
            164,
            3,
            1.0,
            90.0,
            "AccountLockoutGuard_ClubOrientation_captcha_escalate_Evt032"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_033",
            "credential_stuff_certificationexam",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "CloudNativeChapter_AccountLockoutGuard",
            228,
            4,
            1.15,
            86.0,
            "AccountLockoutGuard_CertificationExam_credential_stuff_Evt033"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_034",
            "cooldown_unlock_techsymposium",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "EngineeringGuild_AccountLockoutGuard",
            292,
            5,
            1.3,
            81.0,
            "AccountLockoutGuard_TechSymposium_cooldown_unlock_Evt034"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_035",
            "audit_sink_culturalfest",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "CyberDefenseLab_AccountLockoutGuard",
            81,
            1,
            1.45,
            93.5,
            "AccountLockoutGuard_CulturalFest_audit_sink_Evt035"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_036",
            "brute_window_ip_sportsleague",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "DebateUnion_AccountLockoutGuard",
            100,
            2,
            1.6,
            97.0,
            "AccountLockoutGuard_SportsLeague_brute_window_ip_Evt036"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_037",
            "captcha_escalate_researchcolloquium",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "DesignCollective_AccountLockoutGuard",
            129,
            3,
            1.75,
            93.8,
            "AccountLockoutGuard_ResearchColloquium_captcha_escalate_Evt037"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_038",
            "credential_stuff_opensourceday",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "CloudNativeChapter_AccountLockoutGuard",
            188,
            4,
            1.9,
            90.0,
            "AccountLockoutGuard_OpenSourceDay_credential_stuff_Evt038"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_039",
            "cooldown_unlock_keynoteplenary",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "EngineeringGuild_AccountLockoutGuard",
            252,
            5,
            2.05,
            86.0,
            "AccountLockoutGuard_KeynotePlenary_cooldown_unlock_Evt039"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_040",
            "audit_sink_paneldebate",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "CyberDefenseLab_AccountLockoutGuard",
            316,
            1,
            1.0,
            81.0,
            "AccountLockoutGuard_PanelDebate_audit_sink_Evt040"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_041",
            "brute_window_ip_campushackathon",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "DebateUnion_AccountLockoutGuard",
            105,
            2,
            1.15,
            93.5,
            "AccountLockoutGuard_CampusHackathon_brute_window_ip_Evt041"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_042",
            "captcha_escalate_workshoplab",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "DesignCollective_AccountLockoutGuard",
            40,
            3,
            1.3,
            97.0,
            "AccountLockoutGuard_WorkshopLab_captcha_escalate_Evt042"
        ));
        return entries;
    }

    private static List<AccountLockoutGuardPolicyRule> loadStageGammaPolicies() {
        List<AccountLockoutGuardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_043",
            "credential_stuff_paneldebate",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "FinTechForum_AccountLockoutGuard",
            124,
            4,
            1.45,
            91.2,
            "AccountLockoutGuard_PanelDebate_credential_stuff_Evt043"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_044",
            "cooldown_unlock_campushackathon",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "EntrepreneurCell_AccountLockoutGuard",
            188,
            5,
            1.6,
            87.2,
            "AccountLockoutGuard_CampusHackathon_cooldown_unlock_Evt044"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_045",
            "audit_sink_workshoplab",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "RoboticsSociety_AccountLockoutGuard",
            252,
            1,
            1.75,
            82.2,
            "AccountLockoutGuard_WorkshopLab_audit_sink_Evt045"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_046",
            "brute_window_ip_careerexpo",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "DataScienceClub_AccountLockoutGuard",
            41,
            2,
            1.9,
            94.7,
            "AccountLockoutGuard_CareerExpo_brute_window_ip_Evt046"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_047",
            "captcha_escalate_alumnisummit",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "AthleticsCouncil_AccountLockoutGuard",
            60,
            3,
            2.05,
            91.2,
            "AccountLockoutGuard_AlumniSummit_captcha_escalate_Evt047"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_048",
            "credential_stuff_founderpitch",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "FinTechForum_AccountLockoutGuard",
            89,
            4,
            1.0,
            95.0,
            "AccountLockoutGuard_FounderPitch_credential_stuff_Evt048"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_049",
            "cooldown_unlock_volunteerdrive",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "EntrepreneurCell_AccountLockoutGuard",
            148,
            5,
            1.15,
            91.2,
            "AccountLockoutGuard_VolunteerDrive_cooldown_unlock_Evt049"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_050",
            "audit_sink_cluborientation",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "RoboticsSociety_AccountLockoutGuard",
            212,
            1,
            1.3,
            87.2,
            "AccountLockoutGuard_ClubOrientation_audit_sink_Evt050"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_051",
            "brute_window_ip_certificationexam",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "DataScienceClub_AccountLockoutGuard",
            276,
            2,
            1.45,
            82.2,
            "AccountLockoutGuard_CertificationExam_brute_window_ip_Evt051"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_052",
            "captcha_escalate_techsymposium",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "AthleticsCouncil_AccountLockoutGuard",
            65,
            3,
            1.6,
            94.7,
            "AccountLockoutGuard_TechSymposium_captcha_escalate_Evt052"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_053",
            "credential_stuff_culturalfest",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "FinTechForum_AccountLockoutGuard",
            84,
            4,
            1.75,
            91.2,
            "AccountLockoutGuard_CulturalFest_credential_stuff_Evt053"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_054",
            "cooldown_unlock_sportsleague",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "EntrepreneurCell_AccountLockoutGuard",
            113,
            5,
            1.9,
            95.0,
            "AccountLockoutGuard_SportsLeague_cooldown_unlock_Evt054"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_055",
            "audit_sink_researchcolloquium",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "RoboticsSociety_AccountLockoutGuard",
            172,
            1,
            2.05,
            91.2,
            "AccountLockoutGuard_ResearchColloquium_audit_sink_Evt055"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_056",
            "brute_window_ip_opensourceday",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "DataScienceClub_AccountLockoutGuard",
            236,
            2,
            1.0,
            87.2,
            "AccountLockoutGuard_OpenSourceDay_brute_window_ip_Evt056"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_057",
            "captcha_escalate_keynoteplenary",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "AthleticsCouncil_AccountLockoutGuard",
            300,
            3,
            1.15,
            82.2,
            "AccountLockoutGuard_KeynotePlenary_captcha_escalate_Evt057"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_058",
            "credential_stuff_paneldebate",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "FinTechForum_AccountLockoutGuard",
            89,
            4,
            1.3,
            94.7,
            "AccountLockoutGuard_PanelDebate_credential_stuff_Evt058"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_059",
            "cooldown_unlock_campushackathon",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "EntrepreneurCell_AccountLockoutGuard",
            108,
            5,
            1.45,
            91.2,
            "AccountLockoutGuard_CampusHackathon_cooldown_unlock_Evt059"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_060",
            "audit_sink_workshoplab",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "RoboticsSociety_AccountLockoutGuard",
            137,
            1,
            1.6,
            95.0,
            "AccountLockoutGuard_WorkshopLab_audit_sink_Evt060"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_061",
            "brute_window_ip_careerexpo",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "DataScienceClub_AccountLockoutGuard",
            196,
            2,
            1.75,
            91.2,
            "AccountLockoutGuard_CareerExpo_brute_window_ip_Evt061"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_062",
            "captcha_escalate_alumnisummit",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "AthleticsCouncil_AccountLockoutGuard",
            260,
            3,
            1.9,
            87.2,
            "AccountLockoutGuard_AlumniSummit_captcha_escalate_Evt062"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_063",
            "credential_stuff_founderpitch",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "FinTechForum_AccountLockoutGuard",
            240,
            4,
            2.05,
            82.2,
            "AccountLockoutGuard_FounderPitch_credential_stuff_Evt063"
        ));
        return entries;
    }

    private static List<AccountLockoutGuardPolicyRule> loadStageDeltaPolicies() {
        List<AccountLockoutGuardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_064",
            "cooldown_unlock_careerexpo",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "CyberDefenseLab_AccountLockoutGuard",
            44,
            5,
            1.0,
            92.4,
            "AccountLockoutGuard_CareerExpo_cooldown_unlock_Evt064"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_065",
            "audit_sink_alumnisummit",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "DebateUnion_AccountLockoutGuard",
            73,
            1,
            1.15,
            89.0,
            "AccountLockoutGuard_AlumniSummit_audit_sink_Evt065"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_066",
            "brute_window_ip_founderpitch",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "DesignCollective_AccountLockoutGuard",
            132,
            2,
            1.3,
            92.4,
            "AccountLockoutGuard_FounderPitch_brute_window_ip_Evt066"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_067",
            "captcha_escalate_volunteerdrive",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "CloudNativeChapter_AccountLockoutGuard",
            196,
            3,
            1.45,
            88.4,
            "AccountLockoutGuard_VolunteerDrive_captcha_escalate_Evt067"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_068",
            "credential_stuff_cluborientation",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "EngineeringGuild_AccountLockoutGuard",
            260,
            4,
            1.6,
            83.4,
            "AccountLockoutGuard_ClubOrientation_credential_stuff_Evt068"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_069",
            "cooldown_unlock_certificationexam",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "CyberDefenseLab_AccountLockoutGuard",
            49,
            5,
            1.75,
            95.9,
            "AccountLockoutGuard_CertificationExam_cooldown_unlock_Evt069"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_070",
            "audit_sink_techsymposium",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "DebateUnion_AccountLockoutGuard",
            68,
            1,
            1.9,
            92.4,
            "AccountLockoutGuard_TechSymposium_audit_sink_Evt070"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_071",
            "brute_window_ip_culturalfest",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "DesignCollective_AccountLockoutGuard",
            97,
            2,
            2.05,
            89.0,
            "AccountLockoutGuard_CulturalFest_brute_window_ip_Evt071"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_072",
            "captcha_escalate_sportsleague",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "CloudNativeChapter_AccountLockoutGuard",
            156,
            3,
            1.0,
            92.4,
            "AccountLockoutGuard_SportsLeague_captcha_escalate_Evt072"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_073",
            "credential_stuff_researchcolloquium",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "EngineeringGuild_AccountLockoutGuard",
            220,
            4,
            1.15,
            88.4,
            "AccountLockoutGuard_ResearchColloquium_credential_stuff_Evt073"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_074",
            "cooldown_unlock_opensourceday",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "CyberDefenseLab_AccountLockoutGuard",
            284,
            5,
            1.3,
            83.4,
            "AccountLockoutGuard_OpenSourceDay_cooldown_unlock_Evt074"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_075",
            "audit_sink_keynoteplenary",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "DebateUnion_AccountLockoutGuard",
            73,
            1,
            1.45,
            95.9,
            "AccountLockoutGuard_KeynotePlenary_audit_sink_Evt075"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_076",
            "brute_window_ip_paneldebate",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "DesignCollective_AccountLockoutGuard",
            92,
            2,
            1.6,
            92.4,
            "AccountLockoutGuard_PanelDebate_brute_window_ip_Evt076"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_077",
            "captcha_escalate_campushackathon",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "CloudNativeChapter_AccountLockoutGuard",
            121,
            3,
            1.75,
            89.0,
            "AccountLockoutGuard_CampusHackathon_captcha_escalate_Evt077"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_078",
            "credential_stuff_workshoplab",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "EngineeringGuild_AccountLockoutGuard",
            180,
            4,
            1.9,
            92.4,
            "AccountLockoutGuard_WorkshopLab_credential_stuff_Evt078"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_079",
            "cooldown_unlock_careerexpo",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "CyberDefenseLab_AccountLockoutGuard",
            244,
            5,
            2.05,
            88.4,
            "AccountLockoutGuard_CareerExpo_cooldown_unlock_Evt079"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_080",
            "audit_sink_alumnisummit",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "DebateUnion_AccountLockoutGuard",
            308,
            1,
            1.0,
            83.4,
            "AccountLockoutGuard_AlumniSummit_audit_sink_Evt080"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_081",
            "brute_window_ip_founderpitch",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "DesignCollective_AccountLockoutGuard",
            97,
            2,
            1.15,
            95.9,
            "AccountLockoutGuard_FounderPitch_brute_window_ip_Evt081"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_082",
            "captcha_escalate_volunteerdrive",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "CloudNativeChapter_AccountLockoutGuard",
            116,
            3,
            1.3,
            92.4,
            "AccountLockoutGuard_VolunteerDrive_captcha_escalate_Evt082"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_083",
            "credential_stuff_cluborientation",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "EngineeringGuild_AccountLockoutGuard",
            145,
            4,
            1.45,
            89.0,
            "AccountLockoutGuard_ClubOrientation_credential_stuff_Evt083"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_084",
            "cooldown_unlock_certificationexam",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "CyberDefenseLab_AccountLockoutGuard",
            120,
            5,
            1.6,
            92.4,
            "AccountLockoutGuard_CertificationExam_cooldown_unlock_Evt084"
        ));
        return entries;
    }

    private static List<AccountLockoutGuardPolicyRule> loadStageEpsilonPolicies() {
        List<AccountLockoutGuardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_085",
            "audit_sink_volunteerdrive",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "DataScienceClub_AccountLockoutGuard",
            244,
            1,
            1.75,
            84.6,
            "AccountLockoutGuard_VolunteerDrive_audit_sink_Evt085"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_086",
            "brute_window_ip_cluborientation",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "AthleticsCouncil_AccountLockoutGuard",
            33,
            2,
            1.9,
            97.0,
            "AccountLockoutGuard_ClubOrientation_brute_window_ip_Evt086"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_087",
            "captcha_escalate_certificationexam",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "FinTechForum_AccountLockoutGuard",
            52,
            3,
            2.05,
            93.6,
            "AccountLockoutGuard_CertificationExam_captcha_escalate_Evt087"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_088",
            "credential_stuff_techsymposium",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "EntrepreneurCell_AccountLockoutGuard",
            81,
            4,
            1.0,
            90.2,
            "AccountLockoutGuard_TechSymposium_credential_stuff_Evt088"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_089",
            "cooldown_unlock_culturalfest",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "RoboticsSociety_AccountLockoutGuard",
            140,
            5,
            1.15,
            86.4,
            "AccountLockoutGuard_CulturalFest_cooldown_unlock_Evt089"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_090",
            "audit_sink_sportsleague",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "DataScienceClub_AccountLockoutGuard",
            204,
            1,
            1.3,
            89.6,
            "AccountLockoutGuard_SportsLeague_audit_sink_Evt090"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_091",
            "brute_window_ip_researchcolloquium",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "AthleticsCouncil_AccountLockoutGuard",
            268,
            2,
            1.45,
            84.6,
            "AccountLockoutGuard_ResearchColloquium_brute_window_ip_Evt091"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_092",
            "captcha_escalate_opensourceday",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "FinTechForum_AccountLockoutGuard",
            57,
            3,
            1.6,
            97.0,
            "AccountLockoutGuard_OpenSourceDay_captcha_escalate_Evt092"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_093",
            "credential_stuff_keynoteplenary",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "EntrepreneurCell_AccountLockoutGuard",
            76,
            4,
            1.75,
            93.6,
            "AccountLockoutGuard_KeynotePlenary_credential_stuff_Evt093"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_094",
            "cooldown_unlock_paneldebate",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "RoboticsSociety_AccountLockoutGuard",
            105,
            5,
            1.9,
            90.2,
            "AccountLockoutGuard_PanelDebate_cooldown_unlock_Evt094"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_095",
            "audit_sink_campushackathon",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "DataScienceClub_AccountLockoutGuard",
            164,
            1,
            2.05,
            86.4,
            "AccountLockoutGuard_CampusHackathon_audit_sink_Evt095"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_096",
            "brute_window_ip_workshoplab",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "AthleticsCouncil_AccountLockoutGuard",
            228,
            2,
            1.0,
            89.6,
            "AccountLockoutGuard_WorkshopLab_brute_window_ip_Evt096"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_097",
            "captcha_escalate_careerexpo",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "FinTechForum_AccountLockoutGuard",
            292,
            3,
            1.15,
            84.6,
            "AccountLockoutGuard_CareerExpo_captcha_escalate_Evt097"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_098",
            "credential_stuff_alumnisummit",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "EntrepreneurCell_AccountLockoutGuard",
            81,
            4,
            1.3,
            97.0,
            "AccountLockoutGuard_AlumniSummit_credential_stuff_Evt098"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_099",
            "cooldown_unlock_founderpitch",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "RoboticsSociety_AccountLockoutGuard",
            100,
            5,
            1.45,
            93.6,
            "AccountLockoutGuard_FounderPitch_cooldown_unlock_Evt099"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_100",
            "audit_sink_volunteerdrive",
            "WS_FANOUT_SHARD_ACCOUNTLOCKOUTGUARD",
            "DataScienceClub_AccountLockoutGuard",
            129,
            1,
            1.6,
            90.2,
            "AccountLockoutGuard_VolunteerDrive_audit_sink_Evt100"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_brute_window_ip_101",
            "brute_window_ip_cluborientation",
            "BATCH_ASYNC_JOB_ACCOUNTLOCKOUTGUARD",
            "AthleticsCouncil_AccountLockoutGuard",
            188,
            2,
            1.75,
            86.4,
            "AccountLockoutGuard_ClubOrientation_brute_window_ip_Evt101"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_captcha_escalate_102",
            "captcha_escalate_certificationexam",
            "SANDBOX_WEBHOOK_ACCOUNTLOCKOUTGUARD",
            "FinTechForum_AccountLockoutGuard",
            252,
            3,
            1.9,
            89.6,
            "AccountLockoutGuard_CertificationExam_captcha_escalate_Evt102"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_credential_stuff_103",
            "credential_stuff_techsymposium",
            "PDF_RENDER_POOL_ACCOUNTLOCKOUTGUARD",
            "EntrepreneurCell_AccountLockoutGuard",
            316,
            4,
            2.05,
            84.6,
            "AccountLockoutGuard_TechSymposium_credential_stuff_Evt103"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_cooldown_unlock_104",
            "cooldown_unlock_culturalfest",
            "TX_PESSIMISTIC_ACCOUNTLOCKOUTGUARD",
            "RoboticsSociety_AccountLockoutGuard",
            105,
            5,
            1.0,
            97.0,
            "AccountLockoutGuard_CulturalFest_cooldown_unlock_Evt104"
        ));
        entries.add(new AccountLockoutGuardPolicyRule(
            "es_account_lockout_guard_audit_sink_105",
            "audit_sink_sportsleague",
            "INDEX_COVERED_ACCOUNTLOCKOUTGUARD",
            "DataScienceClub_AccountLockoutGuard",
            40,
            1,
            1.15,
            93.6,
            "AccountLockoutGuard_SportsLeague_audit_sink_Evt105"
        ));
        return entries;
    }

    public double computeAccountLockoutGuardBruteWindowIpSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AccountLockoutGuard.brute_window_ip");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAccountLockoutGuardCaptchaEscalateSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AccountLockoutGuard.captcha_escalate");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAccountLockoutGuardCredentialStuffSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AccountLockoutGuard.credential_stuff");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAccountLockoutGuardCooldownUnlockSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AccountLockoutGuard.cooldown_unlock");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAccountLockoutGuardAuditSinkSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AccountLockoutGuard.audit_sink");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
