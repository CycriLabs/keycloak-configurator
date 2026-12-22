# [3.6.0](https://github.com/CycriLabs/keycloak-configurator/compare/3.5.0...3.6.0) (2026-12-22)


### Features

* bump quarkus to 4.0.2.1 ([3dd63ed](https://github.com/CycriLabs/keycloak-configurator/commit/3dd63ed44451132513ce21f382d1ac4ecf463115))
* **export-entities:** export all realms if no realm is given ([#53](https://github.com/CycriLabs/keycloak-configurator/issues/53)) ([dea878c](https://github.com/CycriLabs/keycloak-configurator/commit/dea878c79e1d254b16990df64aa33e86b59338e5))

# [3.5.0](https://github.com/CycriLabs/keycloak-configurator/compare/3.4.0...3.5.0) (2026-11-10)


### Bug Fixes

* page through top level groups ([6fe6650](https://github.com/CycriLabs/keycloak-configurator/commit/6fe6650aeb33dfa0545596fd310d75a41ca71b20))
* page through users and sub groups ([b271f6a](https://github.com/CycriLabs/keycloak-configurator/commit/b271f6a6afe73cb510295f43e5ff1615da656b44))


### Features

* **configure:** add client scope mapping importer ([a24f15e](https://github.com/CycriLabs/keycloak-configurator/commit/a24f15e454322ef1dc20cee878a9865f352a85a4))

# [3.4.0](https://github.com/CycriLabs/keycloak-configurator/compare/3.3.0...3.4.0) (2026-08-18)


### Features

* **diff:** add built-in entity filter ([8d1ef95](https://github.com/CycriLabs/keycloak-configurator/commit/8d1ef95e6e1262de4c9db16b13b5d3c41ec18422))
* **diff:** add comparison engine ([4e382d0](https://github.com/CycriLabs/keycloak-configurator/commit/4e382d0e4aaf12dfdddcaa7044ad8ccf7d08dc2f))
* **diff:** add diff sub-command ([39c05e9](https://github.com/CycriLabs/keycloak-configurator/commit/39c05e9b93d678886fffb35bfedab0bba79a5a06))
* **diff:** add differs for all entity types ([5b5ed6e](https://github.com/CycriLabs/keycloak-configurator/commit/5b5ed6e5e6d3838df58f5b1384604950c0e93a99))

# [3.3.0](https://github.com/CycriLabs/keycloak-configurator/compare/3.2.0...3.3.0) (2026-03-29)


### Bug Fixes

* **configure:** UserImporter - check for nulls when importing realmroles and clientroles ([735fadd](https://github.com/CycriLabs/keycloak-configurator/commit/735faddf042f87307eceb3e4f1818bf2c5bff688))


### Features

* add parameter to RuntimeServices of Velocity allow variables with hyphens ([7835780](https://github.com/CycriLabs/keycloak-configurator/commit/7835780a59b01b3620c97f0765e69f7e37e4e8ba))
* bump keycloak-admin-client to 26.0.8 ([c2916ad](https://github.com/CycriLabs/keycloak-configurator/commit/c2916ad9d2bef0dfc45c03e512bd77aec97f0b07))
* bump lombok to 1.18.44 ([e49bc92](https://github.com/CycriLabs/keycloak-configurator/commit/e49bc92fde05ea1b303c52b6ad82e9566c0a63eb))
* bump quarkus to 3.34.1 ([c8f65e0](https://github.com/CycriLabs/keycloak-configurator/commit/c8f65e0998814b4d0fe425cc2b6a34be57f09acd))
* bump quarkus-velocity to 1.16.0 ([798a318](https://github.com/CycriLabs/keycloak-configurator/commit/798a318b23ee8773e15130d404031f97ee82178f))

# [3.2.0](https://github.com/CycriLabs/keycloak-configurator/compare/3.1.0...3.2.0) (2026-02-26)


### Features

* add cli option to take password using an environment variable ([#96](https://github.com/CycriLabs/keycloak-configurator/issues/96)) ([b081d26](https://github.com/CycriLabs/keycloak-configurator/commit/b081d26587fb9230bdb6617f8304f39508f74e07))
* **configure:** add client-scope importer ([dbf2269](https://github.com/CycriLabs/keycloak-configurator/commit/dbf226997194986c9d103cc1042c9db231e5fffb))

# [3.1.0](https://github.com/CycriLabs/keycloak-configurator/compare/3.0.0...3.1.0) (2025-11-25)


### Bug Fixes

* configure custom resteasy client with low read timeout ([c826486](https://github.com/CycriLabs/keycloak-configurator/commit/c8264866eb57e77c3d567f59b5e1a19fa6e10eda))


### Features

* bump keycloak-admin-client to 26.0.7 ([9c0dd2f](https://github.com/CycriLabs/keycloak-configurator/commit/9c0dd2f62ca72f6123cca65c82921a3d406859c1))
* bump lombok to 1.18.42 ([64467ae](https://github.com/CycriLabs/keycloak-configurator/commit/64467ae8c80785abbc5bc80f83ae52ade0f62ec8))
* bump quarkus to 3.29.4 ([fd4f771](https://github.com/CycriLabs/keycloak-configurator/commit/fd4f771e306d9dfb773e0fe5c0c44de3446a86e8))
* bump quarkus-velocity to 1.15.0 ([e624451](https://github.com/CycriLabs/keycloak-configurator/commit/e6244515965ca424872b2dbd28da90977c9cd046))

# [3.0.0](https://github.com/CycriLabs/keycloak-configurator/compare/2.1.0...3.0.0) (2025-07-26)


### Bug Fixes

* **configure:** fix createing and finding child groups ([#93](https://github.com/CycriLabs/keycloak-configurator/issues/93)) ([f4e5e6d](https://github.com/CycriLabs/keycloak-configurator/commit/f4e5e6d239d8e431ea00ba3f593a7863d6c74725))
* **configure:** use realm id instead of name for component parent mapping ([b7f4e7e](https://github.com/CycriLabs/keycloak-configurator/commit/b7f4e7e379c105178fbcd8cb5396ac615cb2f1c8))
* **secrets:** fix export for clients with overlapping naming and specialized templates ([#88](https://github.com/CycriLabs/keycloak-configurator/issues/88)) ([c453d03](https://github.com/CycriLabs/keycloak-configurator/commit/c453d03959e4e602702dda5a799b3c19e7da03eb))


### Features

* bump lombok to 1.18.38 ([f0633b5](https://github.com/CycriLabs/keycloak-configurator/commit/f0633b51f056ae753be69036fc262cdf1e021723))
* bump quarkus to 3.22.1 ([372f656](https://github.com/CycriLabs/keycloak-configurator/commit/372f6565765a88fb45b9c0a5d2d2ad36684537e8))
* bump quarkus to 3.24.5 & bump keycloak-client to 26.0.6 ([ee665bf](https://github.com/CycriLabs/keycloak-configurator/commit/ee665bf2d16344e38140e31ed54c256d28afe225))
* bump quarkus-velocity to 1.11.0 ([fddb69d](https://github.com/CycriLabs/keycloak-configurator/commit/fddb69d2a201d1455f38a9eb00ba836a94da92a7))
* **configure:** add realm role import support to group importer ([#90](https://github.com/CycriLabs/keycloak-configurator/issues/90)) ([ef51226](https://github.com/CycriLabs/keycloak-configurator/commit/ef51226b0840f71d504453c3bce7b7df08a0e70e))


### BREAKING CHANGES

* the keycloak-admin-client is now tracked within the
project directly instead of relying on the quarkus version only

# [2.1.0](https://github.com/CycriLabs/keycloak-configurator/compare/2.0.0...2.1.0) (2025-05-03)


### Bug Fixes

* **configure:** fix loading clients for client role import through cache call-through ([#83](https://github.com/CycriLabs/keycloak-configurator/issues/83)) ([a23e5c1](https://github.com/CycriLabs/keycloak-configurator/commit/a23e5c16ce5ea99c741687129a6e37addd966a11))
* **configure:** flip name comparison for components to avoid NPEs ([e8809d0](https://github.com/CycriLabs/keycloak-configurator/commit/e8809d010d58c4c90fe561c486ac747f665e06bb))
* **export:** throw error if provided entity type to -t is unknown ([#82](https://github.com/CycriLabs/keycloak-configurator/issues/82)) ([66436b2](https://github.com/CycriLabs/keycloak-configurator/commit/66436b227818817cedde9e90f40055b4cd89a602))
* return correct version for --version param ([d3c6d46](https://github.com/CycriLabs/keycloak-configurator/commit/d3c6d4629f141c124681fc0343c56658e09973f1))
* throw error if provided entity type to -t is unknown ([#82](https://github.com/CycriLabs/keycloak-configurator/issues/82)) ([c4d094f](https://github.com/CycriLabs/keycloak-configurator/commit/c4d094f45ce6fd5418fd7e6e95310afba8a187cf))


### Features

* add arm64 build ([63bec11](https://github.com/CycriLabs/keycloak-configurator/commit/63bec11bbfcf30ce0dc1083ebbc4400e2429c409))
* add multi-arch builds on release & introduce next tag for develop ([cced9fc](https://github.com/CycriLabs/keycloak-configurator/commit/cced9fc68e457e7b76c3f0d87b772f6ded423195))
* **configure:** add --dry-run support ([#57](https://github.com/CycriLabs/keycloak-configurator/issues/57)) ([57cdcfd](https://github.com/CycriLabs/keycloak-configurator/commit/57cdcfd3a22ec6c5f4805fe7ad1a7c65c0195961))
* **configure:** add param --flat-files to load configuration from flat file list ([#79](https://github.com/CycriLabs/keycloak-configurator/issues/79)) ([0a45313](https://github.com/CycriLabs/keycloak-configurator/commit/0a4531348a09dc975ea39d209f34d321123410f1))

# [2.0.0](https://github.com/CycriLabs/keycloak-configurator/compare/1.5.0...2.0.0) (2025-02-28)


### Features

* add exit-on-error cli param to fail configure command fast on erros ([#69](https://github.com/CycriLabs/keycloak-configurator/issues/69)) ([069662f](https://github.com/CycriLabs/keycloak-configurator/commit/069662f1351313583c3a96f943629553d7502ed8))
* add variable replacement support to configure command ([#74](https://github.com/CycriLabs/keycloak-configurator/issues/74)) ([04c8b94](https://github.com/CycriLabs/keycloak-configurator/commit/04c8b94f7d20d6403cb9b14581f3fddc04778f10))
* bump lombok to 1.18.36 ([df4e3e5](https://github.com/CycriLabs/keycloak-configurator/commit/df4e3e58fb12a8da2d04745798aca8dffb64e746))
* bump quarkus to 3.16.1 ([1cd2b68](https://github.com/CycriLabs/keycloak-configurator/commit/1cd2b68373d9eb80add13858951accbfc64d798f))
* bump quarkus to 3.17.3 & bump quarkus-velocity to 1.7.0 ([ca38117](https://github.com/CycriLabs/keycloak-configurator/commit/ca38117f711c1125058b3ecc7d02d7d9b3a72c00))
* bump quarkus to 3.18.1/quarkus-velocity to 1.8.0 ([c3d1001](https://github.com/CycriLabs/keycloak-configurator/commit/c3d1001fdc10eba22e1991ba276e96565ae27046))
* bump quarkus to 3.19.1 ([30b0ce3](https://github.com/CycriLabs/keycloak-configurator/commit/30b0ce312fca98d44ebfa6bbd8f1e97df2563feb))
* bump quarkus-velocity to 1.6.0 ([e9c6b9c](https://github.com/CycriLabs/keycloak-configurator/commit/e9c6b9c35aa798831149043ebd7a73944bf8751e))
* bump quarkus-velocity to 1.9.0 ([973e24e](https://github.com/CycriLabs/keycloak-configurator/commit/973e24edd20ed300a88586951a450a4c158d0e87))
* improve duplicate entity error checking & change log from error to warn ([8b63a73](https://github.com/CycriLabs/keycloak-configurator/commit/8b63a73d00a37a31b6cd0817a703050458f21c24))


### BREAKING CHANGES

* the configure command only exits on errors now if
`--exit-on-error` param is provided

# [1.5.0](https://github.com/CycriLabs/keycloak-configurator/compare/1.4.2...1.5.0) (2024-10-20)


### Features

* add additional tags to container images ([#73](https://github.com/CycriLabs/keycloak-configurator/issues/73)) ([00e22c7](https://github.com/CycriLabs/keycloak-configurator/commit/00e22c7c539e7171f4b6efc415c0364cb6b1a426))
* add support for env var usage in secret templates ([#71](https://github.com/CycriLabs/keycloak-configurator/issues/71)) ([53ab483](https://github.com/CycriLabs/keycloak-configurator/commit/53ab4832b88ff7c52952810d1328fbcc8ea2172f))
* bump lombok to 1.18.34 ([e4af760](https://github.com/CycriLabs/keycloak-configurator/commit/e4af760f88113f62eee64bafeb4f5e75bda6ef43))
* bump quarkus to 3.14.2 ([7c7c7c7](https://github.com/CycriLabs/keycloak-configurator/commit/7c7c7c73e743ab222dc1b0baf4ef8ce0ad87ba89))
* bump quarkus to 3.15.1 ([9c91846](https://github.com/CycriLabs/keycloak-configurator/commit/9c918461262db29abe98a7139b94ef6376ec47e5))
* bump quarkus-velocity to 1.4.0 ([cd90497](https://github.com/CycriLabs/keycloak-configurator/commit/cd9049753cf7bdc1527765747d36b2c3d02ba363))

## [1.4.2](https://github.com/CycriLabs/keycloak-configurator/compare/1.4.1...1.4.2) (2024-10-10)


### Bug Fixes

* compare env var with boolean 'strings' ([9a531b3](https://github.com/CycriLabs/keycloak-configurator/commit/9a531b3f3590278aee6a5531314e9c30baf76877))

## [1.4.1](https://github.com/CycriLabs/keycloak-configurator/compare/1.4.0...1.4.1) (2024-10-10)


### Bug Fixes

* disable native image build & artifacts creation ([69daf52](https://github.com/CycriLabs/keycloak-configurator/commit/69daf52f8213b45b24d950d5831128258fd6dcfb))

# [1.4.0](https://github.com/CycriLabs/keycloak-configurator/compare/1.3.1...1.4.0) (2024-07-30)


### Bug Fixes

* adapt entit export directory structure to import structure ([#59](https://github.com/CycriLabs/keycloak-configurator/issues/59)) ([0d6c6a8](https://github.com/CycriLabs/keycloak-configurator/commit/0d6c6a8f5d58322c2da796c64d49726a13dc978d))
* add a custom component class to resolve serialization issues with JSONB ([c9b3ad8](https://github.com/CycriLabs/keycloak-configurator/commit/c9b3ad8923bd580f938dc37cf7bc2022d4c4a54f))
* export client roles of each client if no specific requested ([#58](https://github.com/CycriLabs/keycloak-configurator/issues/58)) ([ad15e05](https://github.com/CycriLabs/keycloak-configurator/commit/ad15e05d8491637b255b09f79fb14e80802fac80))
* fix issues when exporting entities without given type ([5affde9](https://github.com/CycriLabs/keycloak-configurator/commit/5affde925b52a08d978c976a95c9c3160837bedd))
* handle user export errors gracefully ([#63](https://github.com/CycriLabs/keycloak-configurator/issues/63)) ([f720340](https://github.com/CycriLabs/keycloak-configurator/commit/f7203408fa9f0640eab5d055a1680bc3f6d93d0f))
* read in multiple realms in config store correctly ([#52](https://github.com/CycriLabs/keycloak-configurator/issues/52)) ([67adfd3](https://github.com/CycriLabs/keycloak-configurator/commit/67adfd312a086fa7c5c2862c8b7598681c6824a1))
* replace jsonb by jackson ([#54](https://github.com/CycriLabs/keycloak-configurator/issues/54)) ([bfdbbe3](https://github.com/CycriLabs/keycloak-configurator/commit/bfdbbe37ff3967217c75bb0f2563c4f7f7b561f5))


### Features

* add component exporter ([#51](https://github.com/CycriLabs/keycloak-configurator/issues/51)) ([ff098c4](https://github.com/CycriLabs/keycloak-configurator/commit/ff098c44d58a3eb588dc5e26a3c9176038d0fb7c))
* add importer for components ([#48](https://github.com/CycriLabs/keycloak-configurator/issues/48)) ([1da7209](https://github.com/CycriLabs/keycloak-configurator/commit/1da72090941196e02c6ca65c915d8db2ac5d06b2))
* execute exporters based on entity priority ([652a12d](https://github.com/CycriLabs/keycloak-configurator/commit/652a12d948dadaa818bda9b67e60af8b71c20566))
* format json on export ([#64](https://github.com/CycriLabs/keycloak-configurator/issues/64)) ([f2bd4b9](https://github.com/CycriLabs/keycloak-configurator/commit/f2bd4b9863da62a7e314bed67656b0b3bbfd2079))
* set default log level to INFO ([3213fb9](https://github.com/CycriLabs/keycloak-configurator/commit/3213fb919a6b9a4db8189732c3ed7b52f16eda03))

## [1.3.1](https://github.com/CycriLabs/keycloak-configurator/compare/1.3.0...1.3.1) (2024-04-04)


### Bug Fixes

* generate group hierarchy base on configuration files ([#45](https://github.com/CycriLabs/keycloak-configurator/issues/45)) ([bf28181](https://github.com/CycriLabs/keycloak-configurator/commit/bf28181de72cb00895b4dff4fabca86f2359ba51))
* import files in sorted order ([#44](https://github.com/CycriLabs/keycloak-configurator/issues/44)) ([10a4402](https://github.com/CycriLabs/keycloak-configurator/commit/10a440206077e844c549eecdd70ad1444441962c))

# [1.3.0](https://github.com/CycriLabs/keycloak-configurator/compare/1.2.0...1.3.0) (2024-04-03)


### Features

* bump quarkus to 3.9.2 ([6b98bee](https://github.com/CycriLabs/keycloak-configurator/commit/6b98bee92eeb594afba452f5faa05d76a6637b87))
* bump quarkus-velocity to 1.3.0 ([466ab02](https://github.com/CycriLabs/keycloak-configurator/commit/466ab0288b52bdc6158ac38b0c1ad2aa78c046ab))

# [1.2.0](https://github.com/CycriLabs/keycloak-configurator/compare/1.1.1...1.2.0) (2024-03-02)


### Features

* add support for defining client specific secret templates ([#40](https://github.com/CycriLabs/keycloak-configurator/issues/40)) ([2f9b428](https://github.com/CycriLabs/keycloak-configurator/commit/2f9b428785481afae59e415843322a177b5569dd))
* allow to export only specific client secrets ([#36](https://github.com/CycriLabs/keycloak-configurator/issues/36)) ([e4cf4ce](https://github.com/CycriLabs/keycloak-configurator/commit/e4cf4ce9cbf4d0faf2ae4ffffdc65cf3b260a731))
* bump quarkus to 3.7.1 ([1228ad8](https://github.com/CycriLabs/keycloak-configurator/commit/1228ad8bf89cf20bdca554cd442ce42bc7f106c6))
* bump quarkus to 3.7.3 ([6966c14](https://github.com/CycriLabs/keycloak-configurator/commit/6966c14d97100022e9a1cc453625bf9a652ad1cc))
* bump quarkus to 3.8.1 ([bb9474f](https://github.com/CycriLabs/keycloak-configurator/commit/bb9474f871feea0af574220b7a4ef1b76c14f822))
* bump quarkus-velocity to 1.1.0 ([886477d](https://github.com/CycriLabs/keycloak-configurator/commit/886477d21e35288cec421acbd9556845f2b8b854))
* bump quarkus-velocity to 1.2.0 ([881a14a](https://github.com/CycriLabs/keycloak-configurator/commit/881a14a89f9ae16523ad26d79f294aec20def01a))
* extend secret export variables by client object & clients map ([#39](https://github.com/CycriLabs/keycloak-configurator/issues/39)) ([8693552](https://github.com/CycriLabs/keycloak-configurator/commit/8693552c03107eb9b8e3c9517f9a4b59db512039))

## [1.1.1](https://github.com/CycriLabs/keycloak-configurator/compare/1.1.0...1.1.1) (2024-01-28)


### Bug Fixes

* register DTOs for reflection ([9e7d291](https://github.com/CycriLabs/keycloak-configurator/commit/9e7d2918ffeda21eef199f1e867911255f49aa59))

# [1.1.0](https://github.com/CycriLabs/keycloak-configurator/compare/1.0.0...1.1.0) (2024-01-27)


### Features

* adapt importers to new configuration dir structure ([#26](https://github.com/CycriLabs/keycloak-configurator/issues/26)) ([01e0f1a](https://github.com/CycriLabs/keycloak-configurator/commit/01e0f1afeb9ba442d71282ba5d3378e58d5df7ee))
* add cycrilabs banner ([1dc5dba](https://github.com/CycriLabs/keycloak-configurator/commit/1dc5dbaed13085797c9ad06624d660d514295887))
* add realm & client roles to user ([#25](https://github.com/CycriLabs/keycloak-configurator/issues/25)) ([43d29b3](https://github.com/CycriLabs/keycloak-configurator/commit/43d29b31777e88705852561ee45b3d450ba6f812))
* add service account realm role mapping ([#31](https://github.com/CycriLabs/keycloak-configurator/issues/31)) ([cb27e62](https://github.com/CycriLabs/keycloak-configurator/commit/cb27e6214cbbcd3f421a722a1c65a383c742e3bc))
* add service user client role mapping ([#30](https://github.com/CycriLabs/keycloak-configurator/issues/30)) ([cea475a](https://github.com/CycriLabs/keycloak-configurator/commit/cea475adf65b164f9f240d1976e9b1ee375d5f20))
* add support for single entity configuration ([#12](https://github.com/CycriLabs/keycloak-configurator/issues/12)) ([f9a15f5](https://github.com/CycriLabs/keycloak-configurator/commit/f9a15f5c02101b6787f6b1018edd37f693701b86))
* bump quarkus to 3.6.4 ([668e206](https://github.com/CycriLabs/keycloak-configurator/commit/668e20605e91b3fbb0743011678a166f26828612))
* bump quarkus to 3.6.6 ([1a5b5c9](https://github.com/CycriLabs/keycloak-configurator/commit/1a5b5c905be98ff32c990f34ba2c99fed95e453b))
* bump quarkus to 3.6.8 ([72a1a66](https://github.com/CycriLabs/keycloak-configurator/commit/72a1a669673590c4b616aee2d47c88fa121b7d33))
* bump quarkus-velocity to 1.0.0 ([341506e](https://github.com/CycriLabs/keycloak-configurator/commit/341506ea42e25b123a9413ae387383d4d0106b3e))

# 1.0.0 (2023-12-19)


### Bug Fixes

* add additional reflection classes ([#22](https://github.com/CycriLabs/keycloak-configurator/issues/22)) ([e86adde](https://github.com/CycriLabs/keycloak-configurator/commit/e86added3461b57fb514217e457b255032537b74))
* add reflection config for keycloak classes ([c9c0f1a](https://github.com/CycriLabs/keycloak-configurator/commit/c9c0f1a236cd8907040842c669cbed739736a577))
* remove default template ([#23](https://github.com/CycriLabs/keycloak-configurator/issues/23)) ([c11a626](https://github.com/CycriLabs/keycloak-configurator/commit/c11a626774c1499ad56d857e6ee70312b53e3886))


### Features

* add additional velocity variables ([#20](https://github.com/CycriLabs/keycloak-configurator/issues/20)) ([bfcb327](https://github.com/CycriLabs/keycloak-configurator/commit/bfcb3274a14eed5fddc242b38d32394772989228))
* add command to generate new secrets ([#14](https://github.com/CycriLabs/keycloak-configurator/issues/14)) ([e70ded7](https://github.com/CycriLabs/keycloak-configurator/commit/e70ded712630ae5a0fd0d490b7f60e71d2ea3c57))
* add configuration command ([#1](https://github.com/CycriLabs/keycloak-configurator/issues/1)) ([a0f8a5f](https://github.com/CycriLabs/keycloak-configurator/commit/a0f8a5f29c753b9e69055582919c06c0030f651b))
* add entity exporter command ([#13](https://github.com/CycriLabs/keycloak-configurator/issues/13)) ([df43882](https://github.com/CycriLabs/keycloak-configurator/commit/df43882e7a4bf4f57aa0bef0439e0eb882b7297d))
* add quarkus velocity extension ([#22](https://github.com/CycriLabs/keycloak-configurator/issues/22)) ([bd825f3](https://github.com/CycriLabs/keycloak-configurator/commit/bd825f3be1833e7406a43e258a256bd9f30930ba))
* add release workflow ([cee5638](https://github.com/CycriLabs/keycloak-configurator/commit/cee5638a785d112e96b5a1dabbc4a7964596db51))
* add secret export command ([#2](https://github.com/CycriLabs/keycloak-configurator/issues/2)) ([174240f](https://github.com/CycriLabs/keycloak-configurator/commit/174240f0a93bedc71de4560eb5b8c881f2a0d618))
* bump lombok to 1.18.30 ([f6e56ad](https://github.com/CycriLabs/keycloak-configurator/commit/f6e56adda27e6ff1299b6416bc6f6a4f910902b1))
* bump quarkus to 3.4.1 ([66dc41c](https://github.com/CycriLabs/keycloak-configurator/commit/66dc41c6ca61f8f4676cf4e3d94f34cb6905d344))
* bump quarkus to 3.4.2 ([c4cede2](https://github.com/CycriLabs/keycloak-configurator/commit/c4cede298da8ed3310bc17a2e9d6219ced96779c))
* bump quarkus to 3.5.0 ([d7950c7](https://github.com/CycriLabs/keycloak-configurator/commit/d7950c7c88ccec857131abe1d257a99689466958))
* bump quarkus to 3.6.3 ([b86e434](https://github.com/CycriLabs/keycloak-configurator/commit/b86e434f5ab247ca265245fc161b269e955de104))
* enable interactive password input ([#5](https://github.com/CycriLabs/keycloak-configurator/issues/5)) ([0e91ec4](https://github.com/CycriLabs/keycloak-configurator/commit/0e91ec4d3e9bb4cdf10e3e900325b33479725fc5))
* initialize repository ([4859734](https://github.com/CycriLabs/keycloak-configurator/commit/48597343e025430d032d6a3bd1cf976f6f6363e8))
* switch source/target to java 21 ([0946040](https://github.com/CycriLabs/keycloak-configurator/commit/094604012c29a51a28989d614421f8e4ec462694))
