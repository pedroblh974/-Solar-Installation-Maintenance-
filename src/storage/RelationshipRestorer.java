package storage;

import java.util.Optional;

public final class RelationshipRestorer {

//Creates a new RelationshipRestorer object.
    private RelationshipRestorer() {
    }

//Checks that  is valid.
    public static <T> T require(Optional<T> reference, String type, String id, String owner) {
        return reference.orElseThrow(() -> new IllegalStateException(
                "Missing " + type + " reference '" + id + "' in " + owner));
    }
}
