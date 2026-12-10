# Solar Installation and Maintenance

A Java console application for managing solar installations, equipment, readings,
thresholds, anomalies, and maintenance interventions. It is built with
layered model, repository, service, storage, and UI packages and stores records
in text files.

## Features

- Create, list, find, activate, deactivate, and remove installations.
- Create and manage:
  - batteries;
  - solar panels;
  - inverters.
- Add, list, find, filter, and remove readings.
- Add active or inactive thresholds for an equipment and metric.
- Automatically detect threshold breaches when a reading is saved.
- Create and persist anomalies with references to the reading, equipment, and threshold.
- Suppress duplicate active anomalies for the same equipment and threshold.
- List, close, and maintain anomalies.
- Record maintenance interventions and intervention reports.
- Persist data between application executions.

## Project Structure

```text
src/
  Main.java
  model/       Domain objects and validation
  repository/  In-memory repositories with file persistence
  service/     Application business logic
  storage/     Text-file storage helpers and compatibility wrappers
  ui/          Console menus
  exception/   Domain and application exceptions
data/
  installations.txt
  equipment.txt
  readings.txt
  thresholds.txt
  anomalies.txt
  interventions.txt
out/           Compiled Java classes
```

## Requirements

- JDK 21 or newer recommended.
- PowerShell or a Java-compatible terminal.
- No third-party Java dependencies.

## Build and Run

From the project root:

### PowerShell

```powershell
$sources = Get-ChildItem -Path .\src -Recurse -Filter *.java |
    ForEach-Object { $_.FullName }
javac -d out $sources
java -cp out Main
```

### Other terminals

```text
javac -d out src\Main.java src\model\*.java src\repository\*.java
    src\service\*.java src\storage\*.java src\ui\*.java src\exception\*.java
java -cp out Main
```

The application uses `data` as its default storage directory. A custom directory
can be supplied:

```powershell
java -cp out Main C:\path\to\solar-data
```

If a custom directory does not exist, the storage classes create it. Missing
record files are loaded as empty files.

## Main Menu

After startup, the CLI provides:

```text
1. Installations
2. Equipment
3. Readings
4. Anomalies
5. Maintenance
6. Run Demo Scenario
0. Exit
```

### Adding an installation

From **Installations**, add an installation with:

- installation ID using `INS-xxx`;
- name;
- positive capacity;
- location.

### Adding equipment and thresholds

From **Equipment**, choose Battery, Panel, or Inverter and enter its validated
fields. The menu can also add thresholds for the equipment.

Threshold IDs use a project-defined text ID convention and a threshold includes:

- equipment ID;
- metric;
- minimum value;
- maximum value;
- active status.

The menu prevents two active thresholds for the same equipment and metric.

### Adding a reading

From **Readings**, choose **Add a reading** and enter:

- reading ID using `RD-xxx`;
- equipment ID using `EQ-xxx`;
- metric;
- numeric value;
- ISO date and time;
- source;
- operator.

The reading is saved before automatic anomaly detection runs.

## Automatic Anomaly Detection

The flow is:

```text
ReadingMenu
  -> ReadingService.addReading
  -> ReadingRepository.addReading
  -> ReadingService AnomalyService.checkReading(readingId)
  -> ThresholdRepository active thresholds
  -> Threshold.isExceeded(reading value)
  -> AnomalyRepository.addAnomaly
  -> Equipment status update
  -> Confirmation returned to ReadingMenu
```

An active threshold is considered only when both values match:

```text
threshold.equipmentId == reading.equipmentId
threshold.metric == reading.metric
```

A threshold is violated when:

```text
readingValue < minimumValue || readingValue > maximumValue
```

The minimum and maximum values are inclusive normal limits.

If a reading breaches a threshold:

1. the reading remains saved;
2. an active anomaly for the same equipment and threshold is searched;
3. a duplicate active anomaly is not created;
4. otherwise, an `AN-n` anomaly is generated and saved;
5. the equipment status is set to `false`;
6. the Reading menu prints the anomaly ID and details.

An in-range reading, missing threshold, or inactive threshold creates no anomaly.
Closing an existing anomaly is not done automatically by a later normal reading.

## Anomaly CLI Output

The Reading menu reports one of these results:

- no matching active threshold;
- threshold not exceeded;
- threshold exceeded and anomaly created;
- threshold exceeded but an active anomaly already exists;
- reading saved but automatic anomaly detection failed.

Anomaly creation includes:

- anomaly ID;
- equipment ID;
- metric;
- reading value and unit;
- minimum and maximum threshold values.

The **Anomalies** menu can also list active anomalies, list all anomalies,
close an anomaly, or manually check an existing reading.

## Persistence Format

Data uses UTF-8 pipe-delimited text files. Fields containing a pipe or backslash
are escaped by [TextCodec.java](src/storage/TextCodec.java). Missing files are
treated as empty; malformed field counts and malformed values produce explicit
exceptions instead of silent data loss.

The main files are:

| File | Main fields |
|---|---|
| `installations.txt` | ID, name, capacity, location, status |
| `equipment.txt` | ID, name, installation ID, status, maintenance date, equipment type, type-specific fields |
| `readings.txt` | ID, equipment ID, metric, value, ISO date-time, source, operator |
| `thresholds.txt` | ID, equipment ID, metric, minimum, maximum, active |
| `anomalies.txt` | ID, equipment ID, reading ID, threshold ID, description, detection date, closure date, status |
| `interventions.txt` | ID, anomaly ID, technician, start date, end date, report fields |

`equipment.txt` supports both the legacy no-name layout and the current
name-based layout. `readings.txt` also supports the earlier six-field layout and
the current seven-field source/operator layout.

Writes are serialized through temporary files and atomically replace the target
file where supported. Each repository updates its in-memory collection and
persists it with `FileStorage`.

## Validation and Exception Handling

`DomainValidation` enforces:

- equipment IDs matching `EQ-xxx`;
- reading IDs matching `RD-xxx`;
- installation IDs matching `INS-xxx`;
- required text;
- ISO dates and ISO date-times;
- finite values;
- positive values and valid ranges.

The exception package includes domain exceptions for duplicate IDs, invalid
readings/anomalies, unknown entities, closed anomalies, and invalid closures.
CLI menus catch these exceptions and display clear error messages.

## Key Classes

| Package/class | Responsibility |
|---|---|
| `model.*` | Domain entities and validation |
| `repository.InstallationRepository` | Installation persistence |
| `repository.EquipmentRepository` | Equipment types and persistence |
| `repository.ReadingRepository` | Reading persistence |
| `repository.ThresholdRepository` | Threshold lookup and persistence |
| `repository.AnomalyRepository` | Anomaly persistence and duplicate lookup |
| `repository.InterventionRepository` | Intervention persistence |
| `service.ReadingService` | Reading validation, saving, and anomaly trigger |
| `service.AnomalyService` | Threshold comparison and anomaly creation |
| `service.EquipmentService` | Equipment operations and calculations |
| `service.InstallationService` | Installation operations |
| `service.MaintenanceService` | Intervention operations |
| `ui.*Menu` | Interactive console workflows |
| `storage.FileStorage` | UTF-8 reads, writes, escaping, and atomic replacement |

## Example Workflow

1. Start the application:

   ```powershell
   java -cp out Main
   ```

2. Open **Equipment** and create an equipment.
3. Answer yes when asked whether to add a threshold.
4. Add a `TEMPERATURE` threshold with minimum `30`, maximum `45`, active `true`.
5. Open **Readings** and add:
   - a reading ID such as `RD-123`;
   - the equipment ID;
   - metric `TEMPERATURE`;
   - value `70`.
6. The reading is saved automatically, an active anomaly is created, and the
   CLI displays the anomaly ID and details.

A reading value of `30`, `35`, or `45` does not breach the range.

## Build Verification

A full source build can be run with:

```powershell
Remove-Item -Recurse -Force out
$sources = Get-ChildItem -Path .\src -Recurse -Filter *.java |
    ForEach-Object { $_.FullName }
javac -d out $sources
```

Do not delete `out` or `data` unless they are intentionally being cleaned.
The `out` directory contains generated classes and should be rebuilt after source changes.

## Existing Data

The repository may contain demonstration records in `data`. Existing data is loaded
by `Main` on startup and is not deleted by normal application operations.

Before replacing or editing a data file manually, back it up. Keep the pipe
separator and escape special characters consistently.

## Known Limitations

- There is no graphical interface or database; storage is file-based.
- The return-check model and storage helper exist, but `Main` does not currently
  inject or expose them in the main CLI.
- Multiple repositories may keep separate in-memory copies. Services generally
  share the repository instances created by `Main`.
- Anomaly closure does not automatically reactivate or reset the equipment.
- The application is console-based and does not use external libraries.
