-- Add only the local developer identity. Never update a copied account.
SET NOCOUNT ON;
SET XACT_ABORT ON;
IF DB_NAME() <> 'FirehouseManager_DevData' THROW 50100, 'Wrong database', 1;
BEGIN TRAN;
DECLARE @station int=1;
DECLARE @department int=(SELECT DepartmentID FROM dbo.Station WHERE StationID=@station);
IF @department IS NULL THROW 50101, 'Station 1 missing', 1;
DECLARE @roles TABLE (id int PRIMARY KEY);
INSERT @roles SELECT PermissionID FROM dbo.Permission
WHERE PermissionName IN ('ROLE_ACTIVITY_READ','ROLE_STAFF_READ','ROLE_EMS_READ','ROLE_FUNDRAISING_READ')
AND PermissionID NOT IN (6,7);
IF @@ROWCOUNT<>4 THROW 50102, 'Review local read roles', 1;
IF NOT EXISTS (SELECT 1 FROM dbo.[User] WITH (UPDLOCK,HOLDLOCK) WHERE Username='developer')
BEGIN
    INSERT dbo.[User] (Username,ExternalID,CreatedBy,Created,UpdatedBy,Updated)
    VALUES ('developer','developer@local.invalid','developer',GETDATE(),'developer',GETDATE());
    DECLARE @new int=SCOPE_IDENTITY();
    INSERT dbo.UserDefaults (UserDefaultsID,DefaultDepartmentID,DefaultStationID,UserID)
    SELECT ISNULL(MAX(UserDefaultsID),0)+1,@department,@station,@new FROM dbo.UserDefaults;
    INSERT dbo.StationPermission (UserID,PermissionID,StationID)
    SELECT @new,id,@station FROM @roles;
END;
DECLARE @id int=(SELECT UserID FROM dbo.[User] WHERE Username='developer');
IF NOT EXISTS (SELECT 1 FROM dbo.[User] WHERE UserID=@id AND ExternalID='developer@local.invalid'
                AND CreatedBy='developer' AND Password IS NULL)
 OR (SELECT COUNT(*) FROM dbo.UserDefaults WHERE UserID=@id)<>1
 OR NOT EXISTS (SELECT 1 FROM dbo.UserDefaults WHERE UserID=@id AND DefaultStationID=@station)
 OR (SELECT COUNT(*) FROM dbo.StationPermission WHERE UserID=@id)<>4
 OR EXISTS (SELECT id FROM @roles EXCEPT SELECT PermissionID FROM dbo.StationPermission WHERE UserID=@id AND StationID=@station)
    THROW 50103, 'Local identity conflict. No records changed.', 1;
COMMIT;
