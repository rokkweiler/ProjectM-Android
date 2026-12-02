# Permanent signing for ProjectM TV Favourites

This fork publishes signed updates from the `tv-favourites` branch only. The existing Android updater checks this fork on launch and every six hours while the app is active. It downloads in the background and prompts for Android's normal install confirmation. Automatic checks can be disabled, and Settings > Advanced includes Check for updates.

## One-time signing setup (Windows PowerShell)

Run the following locally on a machine with Java's keytool on PATH. Do not paste the generated secret into a chat, repository file, or workflow log.

```powershell
$dir = Join-Path $HOME 'ProjectM-Favourites-signing'
New-Item -ItemType Directory -Force $dir | Out-Null
$key = Join-Path $dir 'favourites.p12'
$backup = Join-Path $dir 'signing-bundle.json'
if ((Test-Path $key) -or (Test-Path $backup)) { throw 'Signing files already exist. Do not generate a replacement key.' }
$bytes = New-Object byte[] 24
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($bytes)
$rng.Dispose()
$pw = -join ($bytes | ForEach-Object { $_.ToString('x2') })
& keytool -genkeypair -storetype PKCS12 -keystore $key -storepass $pw -keypass $pw -alias favourites -keyalg RSA -keysize 3072 -validity 10000 -dname 'CN=ProjectM TV Favourites'
if ($LASTEXITCODE -ne 0) { throw 'keytool failed. Do not continue.' }
$bundle = @{password=$pw; keystore=[Convert]::ToBase64String([IO.File]::ReadAllBytes($key))} | ConvertTo-Json -Compress
[IO.File]::WriteAllText($backup, $bundle)
Set-Clipboard -Value $bundle
Write-Host 'Signing bundle copied to clipboard. Paste ONLY into the GitHub Actions repository secret.'
```

Create the repository Actions secret named `FAVOURITES_SIGNING_BUNDLE` at https://github.com/rokkweiler/ProjectM-Android/settings/secrets/actions . Paste the clipboard value into Secret and save. Clear your clipboard afterwards. The backup JSON contains the private signing key and password: keep it in secure private storage, not a shared or synced folder. Losing it would make future in-place updates impossible. Never generate a different key for the same installed app.

Then push a fresh commit to trigger a new Favourites TV APK workflow after adding the secret. A rerun of an earlier workflow may not pick up newly added secrets. It deliberately fails without the secret; there is no debug-key fallback for publishing. The build creates a normal (not prerelease) versioned GitHub release with a versioned APK for the updater and an unversioned alias for first-time installation.

## First installation

Uninstall only the previous temporary-key **Favourites** test app, not the upstream app. This one-time uninstall removes that test app's local data. Install the first permanently signed APK from the fork. Later signed updates retain data and use increasing Android version codes. The stable bootstrap URL is https://github.com/rokkweiler/ProjectM-Android/releases/latest/download/ProjectM-TV-Favourites.apk after a signed release exists.

Do not replace a previously published version tag or change the signing key. GitHub-hosted runners have temporary debug keys; those old test releases cannot be used as an update base.

## In-place update smoke test

After installing the first permanently signed release, save a favourite and use Settings > Advanced > Check for updates when the next signed release has published. Confirm Android installs the update over the existing app, then verify the saved favourite and settings remain. No uninstall should be needed.
