-- Synthetic data only. Run against the local empty development sandbox.
SET NOCOUNT ON;
SET XACT_ABORT ON;
IF DB_NAME() <> 'FirehouseManager_Dev' THROW 50000, 'Wrong sandbox', 1;
BEGIN TRANSACTION;
IF EXISTS (SELECT 1 FROM dbo.[User] WHERE Username='developer' AND ExternalID='developer@local.invalid')
BEGIN
    COMMIT;
    RETURN;
END;
IF EXISTS (SELECT 1 FROM dbo.[User]) OR EXISTS (SELECT 1 FROM dbo.Station)
   OR EXISTS (SELECT 1 FROM dbo.Department) OR EXISTS (SELECT 1 FROM dbo.Permission)
    THROW 50001, 'Unexpected data. Review sandbox before seeding.', 1;

INSERT dbo.Department (DepartmentName,CreatedBy,Created,UpdatedBy,Updated)
VALUES ('Training Department','developer',GETDATE(),'developer',GETDATE());
DECLARE @department int=SCOPE_IDENTITY();
INSERT dbo.Station (DepartmentID,StationName,CreatedBy,Created,UpdatedBy,Updated)
VALUES (@department,'Training Station','developer',GETDATE(),'developer',GETDATE());
DECLARE @station int=SCOPE_IDENTITY();
INSERT dbo.[User] (Username,ExternalID,CreatedBy,Created,UpdatedBy,Updated)
VALUES ('developer','developer@local.invalid','developer',GETDATE(),'developer',GETDATE());
DECLARE @user int=SCOPE_IDENTITY();
INSERT dbo.UserDefaults (UserDefaultsID,DefaultDepartmentID,DefaultStationID,UserID)
VALUES (1,@department,@station,@user);
-- IDs 6 and 7 confer all permissions in usp_User_GetUserPermissions.
SET IDENTITY_INSERT dbo.Permission ON;
INSERT dbo.Permission (PermissionID,PermissionName)
VALUES (1,'ROLE_ACTIVITY_READ'),(2,'ROLE_STAFF_READ'),(3,'ROLE_EMS_READ'),(4,'ROLE_FUNDRAISING_READ');
SET IDENTITY_INSERT dbo.Permission OFF;
INSERT dbo.StationPermission (UserID,PermissionID,StationID)
SELECT @user,PermissionID,@station FROM dbo.Permission;
COMMIT;
