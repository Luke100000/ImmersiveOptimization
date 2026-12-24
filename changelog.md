# 0.3.1

* Fixed an incompatibility with Moonrise

# 0.3.0

* Added block entity rules (`blockEntities` config, `/io config blacklistBlockEntity`)

# 0.2.0

* Added tags and * to blacklist
* Improved performance

# 0.1.6

* Clean up after the server shuts down

# 0.1.5

* Fixed rare concurrent access crashes
* Support force-loaded chunks
* Disabled block entity optimization by default since it causes too many issues

# 0.1.4

* Added permission levels to commands
* /io report no longer prints inactive dimensions

# 0.1.3

* Added WorldThreader support (Thanks runningbird2!)

# 0.1.2

* Fixed config file creation
* Fixed Fabric dedicated server crash

# 0.1.1

* Projectiles are no longer culled (configurable)
* Ported to Minecraft 1.21.11

# 0.1.0

* Removed budgeting mechanics (It causes unexpected behavior and has limited effect)
* Move to GPL-3.0 License
* Added combat with Valkyrion Skies
* Add Valkyrion Skies and ender pearl to blacklist
* Fixed more warnings

# 0.0.4/5

* Added culling by tracking distance
* Made culling by render distance singleplayer only
* Blacklisted Create by default

# 0.0.3

* Fixed some warnings

# 0.0.2

* Added blacklist and config reload commands
* Updated default blacklist
* Namespaces can now be blacklisted
* Fixed issues when no players are nearby

# 0.0.1

* Added tick scheduler
    * Distance culling
    * Viewport culling on integrated servers
* Configuration
* Server report and configuration commands