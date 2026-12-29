# SQL Server dependencies

The 75 distinct procedure names below come from Java and JRXML. Run git grep -in with a name for argument order, parameters and result mappings. No schema or procedure scripts are included. Report queries also read Department and Station directly. Obtain reviewed DDL, procedure bodies, views, functions, permissions and synthetic reference data from the database owner. Do not infer DDL from Hibernate result classes. Validate against an isolated instance including any dependencies inside the procedures.

| Procedure | Call sites |
| --- | --- |
| usp_Activity_AssignRole | ActivityDAOImpl.java |
| usp_Activity_AssignStaff | ActivityDAOImpl.java |
| usp_Activity_DeleteActivity | ActivityDAOImpl.java |
| usp_Activity_ExportIncidentData | ActivityServiceImpl.java |
| usp_Activity_GetActivities | ActivityDAOImpl.java |
| usp_Activity_GetActivityDetail | ActivityDAOImpl.java, IncidentDetail.jrxml |
| usp_Activity_GetActivityImportDetail | ActivityDAOImpl.java |
| usp_Activity_GetActivityImports | ActivityDAOImpl.java |
| usp_Activity_GetActivityListWithRoles | ActivityServiceImpl.java |
| usp_Activity_GetActivityTypes | ActivityDAOImpl.java |
| usp_Activity_GetAssignedStaff | ActivityDAOImpl.java |
| usp_Activity_GetIncidentApparatus | ActivityDAOImpl.java |
| usp_Activity_GetIncidentAssignments | ActivityDAOImpl.java |
| usp_Activity_GetIncidentPositions | ActivityDAOImpl.java, IncidentDetail_NonApparatus.jrxml |
| usp_Activity_GetIncidentPositionsPivoted | IncidentDetail_Apparatus.jrxml |
| usp_Activity_GetIncidentRoles | ActivityDAOImpl.java, IncidentDetail_Roles.jrxml |
| usp_Activity_GetIncidentStaff | ActivityDAOImpl.java |
| usp_Activity_GetNonIncidentStaff | ActivityDAOImpl.java |
| usp_Activity_GetStaffActivityTotals | StaffActivity.jrxml |
| usp_Activity_LockActivity | ActivityDAOImpl.java |
| usp_Activity_SaveActivity | ActivityDAOImpl.java |
| usp_Activity_UnassignStaff | ActivityDAOImpl.java |
| usp_Activity_UnlockActivity | ActivityDAOImpl.java |
| usp_Campaign_DeleteCampaign | CampaignDAOImpl.java |
| usp_Campaign_GetCampaigns | CampaignDAOImpl.java |
| usp_Campaign_SaveCampaign | CampaignDAOImpl.java |
| usp_Donation_GetDonations | DonationDAOImpl.java |
| usp_Donation_SaveDonation | DonationDAOImpl.java |
| usp_Donor_DeleteComment | DonorDAOImpl.java |
| usp_Donor_DeleteDonor | DonorDAOImpl.java |
| usp_Donor_GetComments | DonorDAOImpl.java |
| usp_Donor_GetDonor | DonorDAOImpl.java |
| usp_Donor_SaveComment | DonorDAOImpl.java |
| usp_Donor_SaveDonor | DonorDAOImpl.java |
| usp_Donor_SearchDonors | DonorDAOImpl.java |
| usp_EMS_GetActivity | EMSDAOImpl.java |
| usp_EMS_GetClaims | ClaimsDAOImpl.java |
| usp_EMS_GetClaimsTransactions | ClaimsDAOImpl.java |
| usp_EMS_GetPCRs | PCRDAOImpl.java |
| usp_EMS_GetPCRStatusList | PCRDAOImpl.java |
| usp_Intercept_AssignPCRtoIntercept | InterceptDAOImpl.java |
| usp_Intercept_AutoApproveInterceptPayment | InterceptDAOImpl.java |
| usp_Intercept_DeleteIntercept | InterceptDAOImpl.java |
| usp_Intercept_DeleteInterceptImportSettings | InterceptDAOImpl.java |
| usp_Intercept_GetActivityByDate | InterceptDAOImpl.java |
| usp_Intercept_GetInterceptImportProviders | InterceptDAOImpl.java |
| usp_Intercept_GetInterceptImportSettings | FileUploadDAOImpl.java |
| usp_Intercept_GetInterceptInvoices | InterceptDAOImpl.java |
| usp_Intercept_GetInterceptPayments | InterceptDAOImpl.java |
| usp_Intercept_GetIntercepts | InterceptDAOImpl.java |
| usp_Intercept_GetListByStatus | InterceptDAOImpl.java |
| usp_Intercept_ProcessApproved | InterceptDAOImpl.java |
| usp_Intercept_SaveIntercept | InterceptDAOImpl.java |
| usp_Intercept_SaveInterceptImport | FileUploadDAOImpl.java |
| usp_Intercept_SaveInterceptImportSettings | InterceptDAOImpl.java |
| usp_Intercept_SaveInterceptInvoice | InterceptDAOImpl.java |
| usp_Intercept_SetPaymentOverride | InterceptDAOImpl.java |
| usp_Intercept_UnassignPCRFromIntercept | InterceptDAOImpl.java |
| usp_Login_Statistics | UserServiceImpl.java |
| usp_LookupList_GetListValues | LookupListDAOImpl.java |
| usp_Mailing_GetMailingList | MailingDAOImpl.java |
| usp_Settings_GetActivityTypes | ActivitySettingsServiceImpl.java |
| usp_Settings_GetAssignments | ActivitySettingsServiceImpl.java |
| usp_Settings_GetLookupListValues | LookupListSettingsServiceImpl.java |
| usp_Settings_SaveActivityType | ActivitySettingsServiceImpl.java |
| usp_Settings_SaveLookupListValue | LookupListSettingsServiceImpl.java |
| usp_Staff_GetStaff | StaffDAOImpl.java |
| usp_Staff_GetStaffDetail | StaffDAOImpl.java |
| usp_Staff_GetStaffStatus | StaffDAOImpl.java |
| usp_Staff_GetStaffStatusDetail | StaffDAOImpl.java |
| usp_Staff_SaveStaff | StaffDAOImpl.java |
| usp_Staff_SaveStaffStatus | StaffDAOImpl.java |
| usp_User_GetUserDetails | UserDAOImpl.java |
| usp_User_GetUserPermissions | UserDAOImpl.java |
| usp_User_SaveUser | UserDAOImpl.java |

## Local developer fixture

The separate Windows sandbox FirehouseManager_Dev needs the 43 local tables, keys and the application procedure set with its supporting functions and view. Keep imports and linked or cross-database dependencies out. Never point the launcher at a restored database. The schema itself is not distributed in this repository.

The launcher runs dev/seed-local-login.sql on the local sandbox before starting. It inserts a synthetic department, station, user, defaults and four read roles for Activity, Staff, EMS and Fundraising. It leaves the password column empty and grants no administrator role. The regular success handler updates the synthetic user after authentication. No incidents or staff are seeded. Login coverage does not imply every screen has its required reference data or grants.

For manual rollback on a disposable sandbox stop the launcher, review dev/undo-local-login.sql and run it only against FirehouseManager_Dev. It removes the seed rows. Starting again recreates them. Verify with the Windows smoke test in development.md.

## Optional populated sandbox

FirehouseManager_DevData is a separate development database with the local application schema and unmasked data, excluding external integration modules. Preserve the source and the synthetic sandbox. This repository contains no application records. The populated mode requires an isolated copy with no external dependencies, the same local procedure contracts and the existing four read roles. Do not run the synthetic seed against it.

The populated launcher uses dev/seed-populated-login.sql. It adds a developer identity with defaults for StationID 1 and four station read permissions, without changing copied users. An identity conflict aborts setup. Stop the launcher and run dev/undo-populated-login.sql against the populated sandbox to remove just those fixtures. The normal login handler updates the developer identity on login. The read permissions are for local navigation, not a guarantee that all stored procedures are side-effect free.