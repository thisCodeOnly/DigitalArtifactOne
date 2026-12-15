# DigitalArtifactOne
CM014213 - Digital Artefact 50% (CR6G4Z0044-001SEM1 2627)

https://github.com/thisCodeOnly/DigitalArtifactOne

All commits: 
https://github.com/thisCodeOnly/DigitalArtifactOne/commits/main/

On first run the program will create some test User and Job data.

Maintain the folder structure for the data files:
root\data for applicaiotn data
root\test\data for application test outputs

Log in required to access 
Default user is admin / pass

For Jobs you can add, view, update and arrange a return
For users you can add a new user
Super users can find and edit user details

Serialised data files used to store the users and jobs - a database would be a better method for this type of storage.
If serialised data is corrupt, a back is made on next log in and first run data is reloaded.
Restoring from .bak is not supported for users.


Planned features
Implement dates
Implement database
Implement find all jobs for logged in user
Implement user (name) search
Automate testing
Control user permission handling for users/jobs and password hashing



