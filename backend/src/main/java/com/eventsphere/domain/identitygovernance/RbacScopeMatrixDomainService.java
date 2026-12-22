package com.eventsphere.domain.identitygovernance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class RbacScopeMatrixDomainService {

    public record RbacScopeMatrixPolicyRule(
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

    public record RbacScopeMatrixAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<RbacScopeMatrixPolicyRule> violations
    ) {}

    private final Map<String, RbacScopeMatrixPolicyRule> policyCatalog = new LinkedHashMap<>();

    public RbacScopeMatrixDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<RbacScopeMatrixPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public RbacScopeMatrixAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<RbacScopeMatrixPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new RbacScopeMatrixAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<RbacScopeMatrixPolicyRule> loadStageAlphaPolicies() {
        List<RbacScopeMatrixPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_001",
            "super_admin_acl_techsymposium",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "RoboticsSociety_RbacScopeMatrix",
            44,
            2,
            1.15,
            96.0,
            "RbacScopeMatrix_TechSymposium_super_admin_acl_Evt001"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_002",
            "organizer_tenant_culturalfest",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "DataScienceClub_RbacScopeMatrix",
            73,
            3,
            1.3,
            92.6,
            "RbacScopeMatrix_CulturalFest_organizer_tenant_Evt002"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_003",
            "community_mod_sportsleague",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "AthleticsCouncil_RbacScopeMatrix",
            132,
            4,
            1.45,
            88.8,
            "RbacScopeMatrix_SportsLeague_community_mod_Evt003"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_004",
            "staff_scanner_researchcolloquium",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "FinTechForum_RbacScopeMatrix",
            196,
            5,
            1.6,
            84.8,
            "RbacScopeMatrix_ResearchColloquium_staff_scanner_Evt004"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_005",
            "volunteer_lead_opensourceday",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "EntrepreneurCell_RbacScopeMatrix",
            260,
            1,
            1.75,
            79.8,
            "RbacScopeMatrix_OpenSourceDay_volunteer_lead_Evt005"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_006",
            "super_admin_acl_keynoteplenary",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "RoboticsSociety_RbacScopeMatrix",
            49,
            2,
            1.9,
            97.0,
            "RbacScopeMatrix_KeynotePlenary_super_admin_acl_Evt006"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_007",
            "organizer_tenant_paneldebate",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "DataScienceClub_RbacScopeMatrix",
            68,
            3,
            2.05,
            96.0,
            "RbacScopeMatrix_PanelDebate_organizer_tenant_Evt007"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_008",
            "community_mod_campushackathon",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "AthleticsCouncil_RbacScopeMatrix",
            97,
            4,
            1.0,
            92.6,
            "RbacScopeMatrix_CampusHackathon_community_mod_Evt008"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_009",
            "staff_scanner_workshoplab",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "FinTechForum_RbacScopeMatrix",
            156,
            5,
            1.15,
            88.8,
            "RbacScopeMatrix_WorkshopLab_staff_scanner_Evt009"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_010",
            "volunteer_lead_careerexpo",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "EntrepreneurCell_RbacScopeMatrix",
            220,
            1,
            1.3,
            84.8,
            "RbacScopeMatrix_CareerExpo_volunteer_lead_Evt010"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_011",
            "super_admin_acl_alumnisummit",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "RoboticsSociety_RbacScopeMatrix",
            284,
            2,
            1.45,
            79.8,
            "RbacScopeMatrix_AlumniSummit_super_admin_acl_Evt011"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_012",
            "organizer_tenant_founderpitch",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "DataScienceClub_RbacScopeMatrix",
            73,
            3,
            1.6,
            97.0,
            "RbacScopeMatrix_FounderPitch_organizer_tenant_Evt012"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_013",
            "community_mod_volunteerdrive",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "AthleticsCouncil_RbacScopeMatrix",
            92,
            4,
            1.75,
            96.0,
            "RbacScopeMatrix_VolunteerDrive_community_mod_Evt013"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_014",
            "staff_scanner_cluborientation",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "FinTechForum_RbacScopeMatrix",
            121,
            5,
            1.9,
            92.6,
            "RbacScopeMatrix_ClubOrientation_staff_scanner_Evt014"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_015",
            "volunteer_lead_certificationexam",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "EntrepreneurCell_RbacScopeMatrix",
            180,
            1,
            2.05,
            88.8,
            "RbacScopeMatrix_CertificationExam_volunteer_lead_Evt015"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_016",
            "super_admin_acl_techsymposium",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "RoboticsSociety_RbacScopeMatrix",
            244,
            2,
            1.0,
            84.8,
            "RbacScopeMatrix_TechSymposium_super_admin_acl_Evt016"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_017",
            "organizer_tenant_culturalfest",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "DataScienceClub_RbacScopeMatrix",
            308,
            3,
            1.15,
            79.8,
            "RbacScopeMatrix_CulturalFest_organizer_tenant_Evt017"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_018",
            "community_mod_sportsleague",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "AthleticsCouncil_RbacScopeMatrix",
            97,
            4,
            1.3,
            97.0,
            "RbacScopeMatrix_SportsLeague_community_mod_Evt018"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_019",
            "staff_scanner_researchcolloquium",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "FinTechForum_RbacScopeMatrix",
            116,
            5,
            1.45,
            96.0,
            "RbacScopeMatrix_ResearchColloquium_staff_scanner_Evt019"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_020",
            "volunteer_lead_opensourceday",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "EntrepreneurCell_RbacScopeMatrix",
            145,
            1,
            1.6,
            92.6,
            "RbacScopeMatrix_OpenSourceDay_volunteer_lead_Evt020"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_021",
            "super_admin_acl_keynoteplenary",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "RoboticsSociety_RbacScopeMatrix",
            120,
            2,
            1.75,
            88.8,
            "RbacScopeMatrix_KeynotePlenary_super_admin_acl_Evt021"
        ));
        return entries;
    }

    private static List<RbacScopeMatrixPolicyRule> loadStageBetaPolicies() {
        List<RbacScopeMatrixPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_022",
            "organizer_tenant_researchcolloquium",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "DesignCollective_RbacScopeMatrix",
            244,
            3,
            1.9,
            81.0,
            "RbacScopeMatrix_ResearchColloquium_organizer_tenant_Evt022"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_023",
            "community_mod_opensourceday",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "CloudNativeChapter_RbacScopeMatrix",
            33,
            4,
            2.05,
            93.5,
            "RbacScopeMatrix_OpenSourceDay_community_mod_Evt023"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_024",
            "staff_scanner_keynoteplenary",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "EngineeringGuild_RbacScopeMatrix",
            52,
            5,
            1.0,
            97.0,
            "RbacScopeMatrix_KeynotePlenary_staff_scanner_Evt024"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_025",
            "volunteer_lead_paneldebate",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "CyberDefenseLab_RbacScopeMatrix",
            81,
            1,
            1.15,
            93.8,
            "RbacScopeMatrix_PanelDebate_volunteer_lead_Evt025"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_026",
            "super_admin_acl_campushackathon",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "DebateUnion_RbacScopeMatrix",
            140,
            2,
            1.3,
            90.0,
            "RbacScopeMatrix_CampusHackathon_super_admin_acl_Evt026"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_027",
            "organizer_tenant_workshoplab",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "DesignCollective_RbacScopeMatrix",
            204,
            3,
            1.45,
            86.0,
            "RbacScopeMatrix_WorkshopLab_organizer_tenant_Evt027"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_028",
            "community_mod_careerexpo",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "CloudNativeChapter_RbacScopeMatrix",
            268,
            4,
            1.6,
            81.0,
            "RbacScopeMatrix_CareerExpo_community_mod_Evt028"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_029",
            "staff_scanner_alumnisummit",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "EngineeringGuild_RbacScopeMatrix",
            57,
            5,
            1.75,
            93.5,
            "RbacScopeMatrix_AlumniSummit_staff_scanner_Evt029"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_030",
            "volunteer_lead_founderpitch",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "CyberDefenseLab_RbacScopeMatrix",
            76,
            1,
            1.9,
            97.0,
            "RbacScopeMatrix_FounderPitch_volunteer_lead_Evt030"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_031",
            "super_admin_acl_volunteerdrive",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "DebateUnion_RbacScopeMatrix",
            105,
            2,
            2.05,
            93.8,
            "RbacScopeMatrix_VolunteerDrive_super_admin_acl_Evt031"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_032",
            "organizer_tenant_cluborientation",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "DesignCollective_RbacScopeMatrix",
            164,
            3,
            1.0,
            90.0,
            "RbacScopeMatrix_ClubOrientation_organizer_tenant_Evt032"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_033",
            "community_mod_certificationexam",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "CloudNativeChapter_RbacScopeMatrix",
            228,
            4,
            1.15,
            86.0,
            "RbacScopeMatrix_CertificationExam_community_mod_Evt033"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_034",
            "staff_scanner_techsymposium",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "EngineeringGuild_RbacScopeMatrix",
            292,
            5,
            1.3,
            81.0,
            "RbacScopeMatrix_TechSymposium_staff_scanner_Evt034"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_035",
            "volunteer_lead_culturalfest",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "CyberDefenseLab_RbacScopeMatrix",
            81,
            1,
            1.45,
            93.5,
            "RbacScopeMatrix_CulturalFest_volunteer_lead_Evt035"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_036",
            "super_admin_acl_sportsleague",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "DebateUnion_RbacScopeMatrix",
            100,
            2,
            1.6,
            97.0,
            "RbacScopeMatrix_SportsLeague_super_admin_acl_Evt036"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_037",
            "organizer_tenant_researchcolloquium",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "DesignCollective_RbacScopeMatrix",
            129,
            3,
            1.75,
            93.8,
            "RbacScopeMatrix_ResearchColloquium_organizer_tenant_Evt037"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_038",
            "community_mod_opensourceday",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "CloudNativeChapter_RbacScopeMatrix",
            188,
            4,
            1.9,
            90.0,
            "RbacScopeMatrix_OpenSourceDay_community_mod_Evt038"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_039",
            "staff_scanner_keynoteplenary",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "EngineeringGuild_RbacScopeMatrix",
            252,
            5,
            2.05,
            86.0,
            "RbacScopeMatrix_KeynotePlenary_staff_scanner_Evt039"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_040",
            "volunteer_lead_paneldebate",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "CyberDefenseLab_RbacScopeMatrix",
            316,
            1,
            1.0,
            81.0,
            "RbacScopeMatrix_PanelDebate_volunteer_lead_Evt040"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_041",
            "super_admin_acl_campushackathon",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "DebateUnion_RbacScopeMatrix",
            105,
            2,
            1.15,
            93.5,
            "RbacScopeMatrix_CampusHackathon_super_admin_acl_Evt041"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_042",
            "organizer_tenant_workshoplab",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "DesignCollective_RbacScopeMatrix",
            40,
            3,
            1.3,
            97.0,
            "RbacScopeMatrix_WorkshopLab_organizer_tenant_Evt042"
        ));
        return entries;
    }

    private static List<RbacScopeMatrixPolicyRule> loadStageGammaPolicies() {
        List<RbacScopeMatrixPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_043",
            "community_mod_paneldebate",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "FinTechForum_RbacScopeMatrix",
            124,
            4,
            1.45,
            91.2,
            "RbacScopeMatrix_PanelDebate_community_mod_Evt043"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_044",
            "staff_scanner_campushackathon",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "EntrepreneurCell_RbacScopeMatrix",
            188,
            5,
            1.6,
            87.2,
            "RbacScopeMatrix_CampusHackathon_staff_scanner_Evt044"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_045",
            "volunteer_lead_workshoplab",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "RoboticsSociety_RbacScopeMatrix",
            252,
            1,
            1.75,
            82.2,
            "RbacScopeMatrix_WorkshopLab_volunteer_lead_Evt045"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_046",
            "super_admin_acl_careerexpo",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "DataScienceClub_RbacScopeMatrix",
            41,
            2,
            1.9,
            94.7,
            "RbacScopeMatrix_CareerExpo_super_admin_acl_Evt046"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_047",
            "organizer_tenant_alumnisummit",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "AthleticsCouncil_RbacScopeMatrix",
            60,
            3,
            2.05,
            91.2,
            "RbacScopeMatrix_AlumniSummit_organizer_tenant_Evt047"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_048",
            "community_mod_founderpitch",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "FinTechForum_RbacScopeMatrix",
            89,
            4,
            1.0,
            95.0,
            "RbacScopeMatrix_FounderPitch_community_mod_Evt048"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_049",
            "staff_scanner_volunteerdrive",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "EntrepreneurCell_RbacScopeMatrix",
            148,
            5,
            1.15,
            91.2,
            "RbacScopeMatrix_VolunteerDrive_staff_scanner_Evt049"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_050",
            "volunteer_lead_cluborientation",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "RoboticsSociety_RbacScopeMatrix",
            212,
            1,
            1.3,
            87.2,
            "RbacScopeMatrix_ClubOrientation_volunteer_lead_Evt050"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_051",
            "super_admin_acl_certificationexam",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "DataScienceClub_RbacScopeMatrix",
            276,
            2,
            1.45,
            82.2,
            "RbacScopeMatrix_CertificationExam_super_admin_acl_Evt051"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_052",
            "organizer_tenant_techsymposium",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "AthleticsCouncil_RbacScopeMatrix",
            65,
            3,
            1.6,
            94.7,
            "RbacScopeMatrix_TechSymposium_organizer_tenant_Evt052"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_053",
            "community_mod_culturalfest",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "FinTechForum_RbacScopeMatrix",
            84,
            4,
            1.75,
            91.2,
            "RbacScopeMatrix_CulturalFest_community_mod_Evt053"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_054",
            "staff_scanner_sportsleague",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "EntrepreneurCell_RbacScopeMatrix",
            113,
            5,
            1.9,
            95.0,
            "RbacScopeMatrix_SportsLeague_staff_scanner_Evt054"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_055",
            "volunteer_lead_researchcolloquium",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "RoboticsSociety_RbacScopeMatrix",
            172,
            1,
            2.05,
            91.2,
            "RbacScopeMatrix_ResearchColloquium_volunteer_lead_Evt055"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_056",
            "super_admin_acl_opensourceday",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "DataScienceClub_RbacScopeMatrix",
            236,
            2,
            1.0,
            87.2,
            "RbacScopeMatrix_OpenSourceDay_super_admin_acl_Evt056"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_057",
            "organizer_tenant_keynoteplenary",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "AthleticsCouncil_RbacScopeMatrix",
            300,
            3,
            1.15,
            82.2,
            "RbacScopeMatrix_KeynotePlenary_organizer_tenant_Evt057"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_058",
            "community_mod_paneldebate",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "FinTechForum_RbacScopeMatrix",
            89,
            4,
            1.3,
            94.7,
            "RbacScopeMatrix_PanelDebate_community_mod_Evt058"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_059",
            "staff_scanner_campushackathon",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "EntrepreneurCell_RbacScopeMatrix",
            108,
            5,
            1.45,
            91.2,
            "RbacScopeMatrix_CampusHackathon_staff_scanner_Evt059"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_060",
            "volunteer_lead_workshoplab",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "RoboticsSociety_RbacScopeMatrix",
            137,
            1,
            1.6,
            95.0,
            "RbacScopeMatrix_WorkshopLab_volunteer_lead_Evt060"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_061",
            "super_admin_acl_careerexpo",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "DataScienceClub_RbacScopeMatrix",
            196,
            2,
            1.75,
            91.2,
            "RbacScopeMatrix_CareerExpo_super_admin_acl_Evt061"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_062",
            "organizer_tenant_alumnisummit",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "AthleticsCouncil_RbacScopeMatrix",
            260,
            3,
            1.9,
            87.2,
            "RbacScopeMatrix_AlumniSummit_organizer_tenant_Evt062"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_063",
            "community_mod_founderpitch",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "FinTechForum_RbacScopeMatrix",
            240,
            4,
            2.05,
            82.2,
            "RbacScopeMatrix_FounderPitch_community_mod_Evt063"
        ));
        return entries;
    }

    private static List<RbacScopeMatrixPolicyRule> loadStageDeltaPolicies() {
        List<RbacScopeMatrixPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_064",
            "staff_scanner_careerexpo",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "CyberDefenseLab_RbacScopeMatrix",
            44,
            5,
            1.0,
            92.4,
            "RbacScopeMatrix_CareerExpo_staff_scanner_Evt064"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_065",
            "volunteer_lead_alumnisummit",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "DebateUnion_RbacScopeMatrix",
            73,
            1,
            1.15,
            89.0,
            "RbacScopeMatrix_AlumniSummit_volunteer_lead_Evt065"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_066",
            "super_admin_acl_founderpitch",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "DesignCollective_RbacScopeMatrix",
            132,
            2,
            1.3,
            92.4,
            "RbacScopeMatrix_FounderPitch_super_admin_acl_Evt066"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_067",
            "organizer_tenant_volunteerdrive",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "CloudNativeChapter_RbacScopeMatrix",
            196,
            3,
            1.45,
            88.4,
            "RbacScopeMatrix_VolunteerDrive_organizer_tenant_Evt067"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_068",
            "community_mod_cluborientation",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "EngineeringGuild_RbacScopeMatrix",
            260,
            4,
            1.6,
            83.4,
            "RbacScopeMatrix_ClubOrientation_community_mod_Evt068"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_069",
            "staff_scanner_certificationexam",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "CyberDefenseLab_RbacScopeMatrix",
            49,
            5,
            1.75,
            95.9,
            "RbacScopeMatrix_CertificationExam_staff_scanner_Evt069"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_070",
            "volunteer_lead_techsymposium",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "DebateUnion_RbacScopeMatrix",
            68,
            1,
            1.9,
            92.4,
            "RbacScopeMatrix_TechSymposium_volunteer_lead_Evt070"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_071",
            "super_admin_acl_culturalfest",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "DesignCollective_RbacScopeMatrix",
            97,
            2,
            2.05,
            89.0,
            "RbacScopeMatrix_CulturalFest_super_admin_acl_Evt071"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_072",
            "organizer_tenant_sportsleague",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "CloudNativeChapter_RbacScopeMatrix",
            156,
            3,
            1.0,
            92.4,
            "RbacScopeMatrix_SportsLeague_organizer_tenant_Evt072"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_073",
            "community_mod_researchcolloquium",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "EngineeringGuild_RbacScopeMatrix",
            220,
            4,
            1.15,
            88.4,
            "RbacScopeMatrix_ResearchColloquium_community_mod_Evt073"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_074",
            "staff_scanner_opensourceday",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "CyberDefenseLab_RbacScopeMatrix",
            284,
            5,
            1.3,
            83.4,
            "RbacScopeMatrix_OpenSourceDay_staff_scanner_Evt074"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_075",
            "volunteer_lead_keynoteplenary",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "DebateUnion_RbacScopeMatrix",
            73,
            1,
            1.45,
            95.9,
            "RbacScopeMatrix_KeynotePlenary_volunteer_lead_Evt075"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_076",
            "super_admin_acl_paneldebate",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "DesignCollective_RbacScopeMatrix",
            92,
            2,
            1.6,
            92.4,
            "RbacScopeMatrix_PanelDebate_super_admin_acl_Evt076"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_077",
            "organizer_tenant_campushackathon",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "CloudNativeChapter_RbacScopeMatrix",
            121,
            3,
            1.75,
            89.0,
            "RbacScopeMatrix_CampusHackathon_organizer_tenant_Evt077"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_078",
            "community_mod_workshoplab",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "EngineeringGuild_RbacScopeMatrix",
            180,
            4,
            1.9,
            92.4,
            "RbacScopeMatrix_WorkshopLab_community_mod_Evt078"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_079",
            "staff_scanner_careerexpo",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "CyberDefenseLab_RbacScopeMatrix",
            244,
            5,
            2.05,
            88.4,
            "RbacScopeMatrix_CareerExpo_staff_scanner_Evt079"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_080",
            "volunteer_lead_alumnisummit",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "DebateUnion_RbacScopeMatrix",
            308,
            1,
            1.0,
            83.4,
            "RbacScopeMatrix_AlumniSummit_volunteer_lead_Evt080"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_081",
            "super_admin_acl_founderpitch",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "DesignCollective_RbacScopeMatrix",
            97,
            2,
            1.15,
            95.9,
            "RbacScopeMatrix_FounderPitch_super_admin_acl_Evt081"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_082",
            "organizer_tenant_volunteerdrive",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "CloudNativeChapter_RbacScopeMatrix",
            116,
            3,
            1.3,
            92.4,
            "RbacScopeMatrix_VolunteerDrive_organizer_tenant_Evt082"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_083",
            "community_mod_cluborientation",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "EngineeringGuild_RbacScopeMatrix",
            145,
            4,
            1.45,
            89.0,
            "RbacScopeMatrix_ClubOrientation_community_mod_Evt083"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_084",
            "staff_scanner_certificationexam",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "CyberDefenseLab_RbacScopeMatrix",
            120,
            5,
            1.6,
            92.4,
            "RbacScopeMatrix_CertificationExam_staff_scanner_Evt084"
        ));
        return entries;
    }

    private static List<RbacScopeMatrixPolicyRule> loadStageEpsilonPolicies() {
        List<RbacScopeMatrixPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_085",
            "volunteer_lead_volunteerdrive",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "DataScienceClub_RbacScopeMatrix",
            244,
            1,
            1.75,
            84.6,
            "RbacScopeMatrix_VolunteerDrive_volunteer_lead_Evt085"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_086",
            "super_admin_acl_cluborientation",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "AthleticsCouncil_RbacScopeMatrix",
            33,
            2,
            1.9,
            97.0,
            "RbacScopeMatrix_ClubOrientation_super_admin_acl_Evt086"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_087",
            "organizer_tenant_certificationexam",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "FinTechForum_RbacScopeMatrix",
            52,
            3,
            2.05,
            93.6,
            "RbacScopeMatrix_CertificationExam_organizer_tenant_Evt087"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_088",
            "community_mod_techsymposium",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "EntrepreneurCell_RbacScopeMatrix",
            81,
            4,
            1.0,
            90.2,
            "RbacScopeMatrix_TechSymposium_community_mod_Evt088"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_089",
            "staff_scanner_culturalfest",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "RoboticsSociety_RbacScopeMatrix",
            140,
            5,
            1.15,
            86.4,
            "RbacScopeMatrix_CulturalFest_staff_scanner_Evt089"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_090",
            "volunteer_lead_sportsleague",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "DataScienceClub_RbacScopeMatrix",
            204,
            1,
            1.3,
            89.6,
            "RbacScopeMatrix_SportsLeague_volunteer_lead_Evt090"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_091",
            "super_admin_acl_researchcolloquium",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "AthleticsCouncil_RbacScopeMatrix",
            268,
            2,
            1.45,
            84.6,
            "RbacScopeMatrix_ResearchColloquium_super_admin_acl_Evt091"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_092",
            "organizer_tenant_opensourceday",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "FinTechForum_RbacScopeMatrix",
            57,
            3,
            1.6,
            97.0,
            "RbacScopeMatrix_OpenSourceDay_organizer_tenant_Evt092"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_093",
            "community_mod_keynoteplenary",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "EntrepreneurCell_RbacScopeMatrix",
            76,
            4,
            1.75,
            93.6,
            "RbacScopeMatrix_KeynotePlenary_community_mod_Evt093"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_094",
            "staff_scanner_paneldebate",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "RoboticsSociety_RbacScopeMatrix",
            105,
            5,
            1.9,
            90.2,
            "RbacScopeMatrix_PanelDebate_staff_scanner_Evt094"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_095",
            "volunteer_lead_campushackathon",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "DataScienceClub_RbacScopeMatrix",
            164,
            1,
            2.05,
            86.4,
            "RbacScopeMatrix_CampusHackathon_volunteer_lead_Evt095"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_096",
            "super_admin_acl_workshoplab",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "AthleticsCouncil_RbacScopeMatrix",
            228,
            2,
            1.0,
            89.6,
            "RbacScopeMatrix_WorkshopLab_super_admin_acl_Evt096"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_097",
            "organizer_tenant_careerexpo",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "FinTechForum_RbacScopeMatrix",
            292,
            3,
            1.15,
            84.6,
            "RbacScopeMatrix_CareerExpo_organizer_tenant_Evt097"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_098",
            "community_mod_alumnisummit",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "EntrepreneurCell_RbacScopeMatrix",
            81,
            4,
            1.3,
            97.0,
            "RbacScopeMatrix_AlumniSummit_community_mod_Evt098"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_099",
            "staff_scanner_founderpitch",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "RoboticsSociety_RbacScopeMatrix",
            100,
            5,
            1.45,
            93.6,
            "RbacScopeMatrix_FounderPitch_staff_scanner_Evt099"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_100",
            "volunteer_lead_volunteerdrive",
            "WS_FANOUT_SHARD_RBACSCOPEMATRIX",
            "DataScienceClub_RbacScopeMatrix",
            129,
            1,
            1.6,
            90.2,
            "RbacScopeMatrix_VolunteerDrive_volunteer_lead_Evt100"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_super_admin_acl_101",
            "super_admin_acl_cluborientation",
            "BATCH_ASYNC_JOB_RBACSCOPEMATRIX",
            "AthleticsCouncil_RbacScopeMatrix",
            188,
            2,
            1.75,
            86.4,
            "RbacScopeMatrix_ClubOrientation_super_admin_acl_Evt101"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_organizer_tenant_102",
            "organizer_tenant_certificationexam",
            "SANDBOX_WEBHOOK_RBACSCOPEMATRIX",
            "FinTechForum_RbacScopeMatrix",
            252,
            3,
            1.9,
            89.6,
            "RbacScopeMatrix_CertificationExam_organizer_tenant_Evt102"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_community_mod_103",
            "community_mod_techsymposium",
            "PDF_RENDER_POOL_RBACSCOPEMATRIX",
            "EntrepreneurCell_RbacScopeMatrix",
            316,
            4,
            2.05,
            84.6,
            "RbacScopeMatrix_TechSymposium_community_mod_Evt103"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_staff_scanner_104",
            "staff_scanner_culturalfest",
            "TX_PESSIMISTIC_RBACSCOPEMATRIX",
            "RoboticsSociety_RbacScopeMatrix",
            105,
            5,
            1.0,
            97.0,
            "RbacScopeMatrix_CulturalFest_staff_scanner_Evt104"
        ));
        entries.add(new RbacScopeMatrixPolicyRule(
            "es_rbac_scope_matrix_volunteer_lead_105",
            "volunteer_lead_sportsleague",
            "INDEX_COVERED_RBACSCOPEMATRIX",
            "DataScienceClub_RbacScopeMatrix",
            40,
            1,
            1.15,
            93.6,
            "RbacScopeMatrix_SportsLeague_volunteer_lead_Evt105"
        ));
        return entries;
    }

    public double computeRbacScopeMatrixSuperAdminAclSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RbacScopeMatrix.super_admin_acl");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRbacScopeMatrixOrganizerTenantSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RbacScopeMatrix.organizer_tenant");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRbacScopeMatrixCommunityModSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RbacScopeMatrix.community_mod");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRbacScopeMatrixStaffScannerSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RbacScopeMatrix.staff_scanner");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRbacScopeMatrixVolunteerLeadSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RbacScopeMatrix.volunteer_lead");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
