package storage;

import java.nio.file.Path;
import java.util.ArrayList;

import model.ReturnCheck;

public final class FileReturnCheckRepository {

    private final FileStorage storage;
    private final ArrayList<ReturnCheck> returnChecks = new ArrayList<>();

//Creates a new FileReturnCheckRepository object.
    public FileReturnCheckRepository(Path directory) {
        storage = new FileStorage(directory);
        for (ArrayList<String> fields : storage.readRecords(DataFiles.RETURN_CHECKS)) {
            FileStorage.requireFieldCount(fields, 7, DataFiles.RETURN_CHECKS);
            returnChecks.add(new ReturnCheck(fields.get(0), fields.get(1), fields.get(2),
                    fields.get(3), FileStorage.parseBoolean(
                            fields.get(4), "return check result", DataFiles.RETURN_CHECKS),
                    fields.get(5), fields.get(6)));
        }
    }

//Adds a new return check.
    public void addReturnCheck(ReturnCheck returnCheck) {
        if (returnCheck == null) {
//Handles illegal argument exception.
            throw new IllegalArgumentException("Return check cannot be null");
        }
        if (getReturnCheckById(returnCheck.getId()) != null) {
//Handles illegal argument exception.
            throw new IllegalArgumentException("Duplicate return check id: " + returnCheck.getId());
        }
        returnChecks.add(returnCheck);
        try {
            saveChanges();
        } catch (RuntimeException exception) {
            returnChecks.remove(returnCheck);
            throw exception;
        }
    }

//Gets the values stored in this object.
    public ReturnCheck getReturnCheckById(String id) {
        for (ReturnCheck returnCheck : returnChecks) {
            if (returnCheck.getId().equals(id)) {
                return returnCheck;
            }
        }
        return null;
    }

    public ArrayList<ReturnCheck> getAllReturnChecks() {
        return new ArrayList<>(returnChecks);
    }

//Removes  return check by id.
    public void removeReturnCheckById(String id) {
        ReturnCheck returnCheck = getReturnCheckById(id);
        if (returnCheck == null) {
            return;
        }
        int index = returnChecks.indexOf(returnCheck);
        returnChecks.remove(index);
        try {
            saveChanges();
        } catch (RuntimeException exception) {
            returnChecks.add(index, returnCheck);
            throw exception;
        }
    }

//Saves the changes.
    public void saveChanges() {
        ArrayList<ArrayList<String>> records = new ArrayList<>();
        for (ReturnCheck check : returnChecks) {
            ArrayList<String> fields = new ArrayList<>();
            fields.add(check.getId());
            fields.add(check.getinteventionId());
            fields.add(check.getcheckDate());
            fields.add(check.getchecker());
            fields.add(Boolean.toString(check.getresult()));
            fields.add(check.getnewReadingId());
            fields.add(check.getcomment());
            records.add(fields);
        }
        storage.writeRecords(DataFiles.RETURN_CHECKS, records);
    }
}
