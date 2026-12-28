-- Optional manual rollback on a disposable sandbox, with the local launcher stopped.
SET XACT_ABORT ON;
IF DB_NAME() <> 'FirehouseManager_Dev' THROW 50000, 'Wrong sandbox', 1;
BEGIN TRAN;
DECLARE @user int=(SELECT UserID FROM dbo.[User] WHERE Username='developer' AND ExternalID='developer@local.invalid');
DECLARE @station int=(SELECT DefaultStationID FROM dbo.UserDefaults WHERE UserID=@user);
DECLARE @department int=(SELECT DepartmentID FROM dbo.Station WHERE StationID=@station AND StationName='Training Station');
IF @department IS NULL OR NOT EXISTS (SELECT 1 FROM dbo.Department WHERE DepartmentID=@department AND DepartmentName='Training Department')
    THROW 50002, 'Missing local fixtures', 1;
IF (SELECT COUNT(*) FROM dbo.StationPermission WHERE UserID=@user AND StationID=@station)<>4
    THROW 50003, 'Permissions changed. Review manually.', 1;
DELETE dbo.StationPermission WHERE UserID=@user AND StationID=@station AND PermissionID BETWEEN 1 AND 4;
IF @@ROWCOUNT<>4 THROW 50004, 'Unexpected grants', 1;
DELETE dbo.Permission WHERE PermissionID BETWEEN 1 AND 4 AND PermissionName IN
 ('ROLE_ACTIVITY_READ','ROLE_STAFF_READ','ROLE_EMS_READ','ROLE_FUNDRAISING_READ');
IF @@ROWCOUNT<>4 THROW 50005, 'Unexpected roles', 1;
DELETE dbo.UserDefaults WHERE UserID=@user AND DefaultStationID=@station;
DELETE dbo.[User] WHERE UserID=@user;
DELETE dbo.Station WHERE StationID=@station;
DELETE dbo.Department WHERE DepartmentID=@department;
COMMIT;
