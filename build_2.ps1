
#execute current build script
clear-host;
$env:JAVA_HOME='C:\Users\kumar1272\.jdks\openjdk-26.0.2';
$env:Path="$env:JAVA_HOME\bin;$env:Path"; & 'C:\Users\kumar1272\SchoolStoreSim\gradlew.bat' run


# test files
clear-host;
$env:JAVA_HOME='C:\Users\kumar1272\.jdks\openjdk-26.0.2'; $env:Path="$env:JAVA_HOME\bin;$env:Path";
 & 'C:\Users\kumar1272\SchoolStoreSim\gradlew.bat' :app:test --tests '*InventoryTest*' --no-configuration-cache; 
 if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }; Get-Item 'app\build\test-output\wallet.json' | Select-Object FullName,Length;
 Get-Content 'app\build\test-output\wallet.json'