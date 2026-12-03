import java.util.ArrayList;
 public class InstallationRepository {
        private ArrayList<Installation> installations;
    
        public InstallationRepository() {
            this.installations = new ArrayList<>();
        }
    
        public void addInstallation(Installation installation) {
            installations.add(installation);
        }
    
        public Installation getInstallationById(String id) {
            for (Installation installation : installations) {
                if (installation.getId().equals(id)) {
                    return installation;
                }
            }
            return null;
        }
    
        public ArrayList<Installation> getAllInstallations() {
            return installations;
        }
    
        public void removeInstallationById(String id) {
           Intallation installation = getInstallationById(id);
            if (installation != null) {
                installations.remove(installation);
            }
        }
    }