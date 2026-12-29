-- Stop the populated launcher first. Preserve all original data.
SET XACT_ABORT ON;
IF DB_NAME() <> 'FirehouseManager_DevData' THROW 50100, 'Wrong database', 1;
BEGIN TRAN;
DECLARE @id int=(SELECT UserID FROM dbo.[User] WHERE Username='developer'
 AND ExternalID='developer@local.invalid' AND CreatedBy='developer' AND Password IS NULL);
IF @id IS NULL THROW 50104, 'Developer missing', 1;
DELETE dbo.StationPermission WHERE UserID=@id AND StationID=1;
IF @@ROWCOUNT<>4 THROW 50105, 'Unexpected permissions', 1;
DELETE dbo.UserDefaults WHERE UserID=@id AND DefaultStationID=1;
IF @@ROWCOUNT<>1 THROW 50106, 'Unexpected defaults', 1;
DELETE dbo.[User] WHERE UserID=@id;
COMMIT;
