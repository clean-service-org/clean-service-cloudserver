### Prerequisites
- Docker installed on your machine.
- Set ENV variables:
  - `ARTIFACTORY_URL`: URL of your Artifactory server.
  - `SNAPSHOT_REPO`: Name of the snapshot repository in Artifactory.

### Build image script
```shell
docker build --build-arg ARTIFACTORY_URL=$ARTIFACTORY_URL --build-arg SNAPSHOT_REPO=$SNAPSHOT_REPO -t clean-cloudserver .
```