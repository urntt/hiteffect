# hiteffect

## English

English | [中文](#中文)

A simple client-side Fabric mod for Minecraft: Java Edition that lets you customize hit-related visual effects.

- **Flashing equipment.** In vanilla, only an entity's body flashes when it is hurt. With this mod, its equipment can flash too, each with its own toggle: armor, elytra, horse armor, wolf armor (with its cracks), saddles, and other equipment (llama carpets, happy ghast harnesses, nautilus armor).
- **Flashing items.** Items held or carried by an entity can flash with it, each with its own toggle: held items, items worn on the head (carved pumpkins, skulls, blocks), and the items of villagers, foxes, pandas and dolphins and the blocks of endermen.
- **First-person arm.** Your arm can flash in first person while you are hurt.
- **Hurt color.** Pick the flash color (hex code, RGB sliders, or presets) and its strength, or let it cycle through a rainbow.
- **Sharpness particles on every hit.** Your melee attacks show enchanted hit particles whatever you hold.
- **Crit particles on every hit.** Your melee attacks can also show critical hit particles (off by default).

Hit particles appear the moment you attack a mob or player, without waiting for the server. Only the entity you attack gets them; entities caught by a sweep do not, as in vanilla. When the server also sends a particle for that attack, for example with a Sharpness sword, it is not shown twice.

The mod is purely client-side: it only changes what your client draws, sends nothing to servers, and changes no gameplay.

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/) and [Fabric API](https://modrinth.com/mod/fabric-api).
2. Download the jar from this repository's [Releases](https://github.com/urntt/hiteffect/releases) page. Each release supports a single Minecraft version, shown after the `+` in its version number. For example, `1.0.0+26.3` is for Minecraft 26.3.
3. Put the jar into your `.minecraft/mods` folder.

Optional:

- [Mod Menu](https://modrinth.com/mod/modmenu) opens the settings screen from the mod list.
- [OneConfig](https://modrinth.com/mod/oneconfig) can manage the settings instead (see below).

## Usage

Open the settings screen from Mod Menu, or bind the **Open hiteffect Settings** key in **Options → Controls → Key Binds**. It is unbound by default.

The button at the top of the screen selects the mode:

| Mode | Effect |
| --- | --- |
| Disabled | Every effect is off, and everything looks vanilla. |
| Custom | The settings on this screen apply. |
| OneConfig (default) | The settings registered with OneConfig apply, and are changed in OneConfig. This screen shows them greyed out. Only offered when OneConfig is installed. |

OneConfig mode is the default. Without OneConfig installed, the settings on this screen apply instead, and the button shows Custom; once you install OneConfig, it takes over. The same happens if OneConfig is removed later.

On this screen, every flash toggle and the sharpness particles are on by default, the crit particles are off, and the hurt color is vanilla red at vanilla strength (30 %). The first preset color restores vanilla red. Settings are saved to `config/hiteffect.json` as soon as you change them.

## Development

Building requires the JDK version set by `java_version` in `gradle.properties`.

Build the mod:

```bash
./gradlew build
```

The jar is written to `build/libs/`.

Run the client game tests, which start Minecraft and check the settings screen and modes, the hurt color, which parts flash (by counting pixels in screenshots), and the hit particles:

```bash
./gradlew runClientGameTest
```

The game tests need a display. On a headless Linux machine, run them under Xvfb. Xvfb offers no sRGB-capable OpenGL visuals, so install Mesa's Vulkan driver (`mesa-vulkan-drivers` on Ubuntu) for the game to render with. It runs on the CPU, and the test run allows such devices:

```bash
xvfb-run -a -s "-screen 0 1920x1080x24" ./gradlew runClientGameTest
```

Screenshots taken by the tests are saved to `build/run/clientGameTest/screenshots/`.

By default, the development client and the tests run without OneConfig. Add `-PoneConfigRuntime=true` to run them with OneConfig installed, which offers the OneConfig mode. In that run, the tests check the OneConfig mode and skip the in-world effect checks, which do not depend on OneConfig:

```bash
./gradlew runClientGameTest -PoneConfigRuntime=true
```

OneConfig publishes a build for each Minecraft version, sometimes days after the game. Until it has one for the version this mod targets, its ids in `gradle.properties` are empty and `-PoneConfigRuntime=true` stops with a message.

## License

[MIT](LICENSE)

## 中文

[English](#english) | 中文

一个可以自定义打击相关视觉效果的客户端模组。

- **装备闪烁**。在原版中，实体受伤时只有身体会闪烁。装上这个模组后，它的装备也可以一起闪烁，每种装备都有单独的开关：盔甲、鞘翅、马铠、狼铠（包括裂纹）、鞍以及其他装备（羊驼地毯、快乐恶魂挽具、鹦鹉螺铠甲）。
- **物品闪烁**。实体手持或携带的物品可以随它一起闪烁，每种物品都有单独的开关：手持物品、戴在头上的物品（雕刻南瓜、头颅、方块），以及村民、狐狸、熊猫和海豚的物品和末影人搬着的方块。
- **第一人称手臂**。你受伤时，第一人称视角下的手臂也可以闪烁。
- **受伤颜色**。可以选择闪烁的颜色（十六进制颜色代码、RGB 滑块或预设）和强度，也可以让它在彩虹色之间循环变化。
- **每次命中都显示锋利粒子**。无论手持什么，你的近战攻击都会显示附魔命中粒子。
- **每次命中都显示暴击粒子**。你的近战攻击还可以显示暴击粒子（默认关闭）。

攻击生物或玩家的瞬间就会显示命中粒子，无需等待服务器。只有被你攻击的实体会显示这些粒子，和原版一样，被横扫攻击波及的实体不会显示。如果服务器也为这次攻击发送了粒子（例如使用带锋利附魔的剑时），粒子不会重复显示。

该模组是纯客户端模组：它只改变客户端绘制的画面，不会向服务器发送任何内容，也不会改变任何游戏玩法。

## 安装

1. 安装 [Fabric Loader](https://fabricmc.net/use/) 和 [Fabric API](https://modrinth.com/mod/fabric-api)。
2. 从仓库的[发布页](https://github.com/urntt/hiteffect/releases)下载模组。每个模组版本都支持一个特定的 Minecraft 版本（模组版本号中加号后面那部分就对应这个版本的模组支持的 Minecraft 版本，比如模组版本 `1.0.0+26.3` 对应 Minecraft 26.3）。
3. 将下载的模组 jar 放进 `.minecraft/mods` 文件夹。

可选安装：

- [Mod Menu](https://modrinth.com/mod/modmenu)：可以从模组列表中打开设置界面。
- [OneConfig](https://modrinth.com/mod/oneconfig)：可以改由它管理设置（见下文）。

## 使用

可以从 Mod Menu 打开设置界面，也可以在**选项 → 按键控制 → 按键绑定**中绑定**打开 hiteffect 设置**快捷键来打开。该快捷键默认未绑定。

界面顶部的按钮用于选择模式：

| 模式 | 效果 |
| --- | --- |
| 未生效 | 所有效果都关闭，一切保持原版。 |
| 自定义 | 使用此界面上的设置。 |
| OneConfig（默认） | 使用在 OneConfig 中注册的设置，并在 OneConfig 中修改。此界面会以灰色显示这些设置。只有安装了 OneConfig 后才能选择此模式。 |

默认使用 OneConfig 模式。如果没有安装 OneConfig，则会改为使用此界面上的设置，按钮也会显示为“自定义”；安装 OneConfig 后，OneConfig 就会接管设置。之后如果卸载了 OneConfig，也会同样切换回来。

在此界面上，所有闪烁开关和锋利粒子默认开启，暴击粒子默认关闭，受伤颜色默认为原版的红色和原版强度（30 %）。第一个预设颜色可以恢复原版红色。每次修改设置时，设置都会立即保存到 `config/hiteffect.json`。

## 开发

构建模组需要使用 `gradle.properties` 中 `java_version` 指定的 JDK 版本。

构建模组：

```bash
./gradlew build
```

生成的 jar 文件位于 `build/libs/`。

运行会启动 Minecraft，检查设置界面和模式、受伤颜色、哪些部分会闪烁（通过统计截图中的像素）以及命中粒子的客户端游戏测试：

```bash
./gradlew runClientGameTest
```

游戏测试需要图形显示环境。在无图形界面的 Linux 机器上，需要通过 Xvfb 运行测试。由于 Xvfb 不提供支持 sRGB 的 OpenGL 图形配置，因此需要安装 Mesa 的 Vulkan 驱动（Ubuntu 上的软件包为 `mesa-vulkan-drivers`）供游戏渲染。它使用 CPU 进行渲染，测试运行时会允许使用这类设备：

```bash
xvfb-run -a -s "-screen 0 1920x1080x24" ./gradlew runClientGameTest
```

测试生成的截图保存在 `build/run/clientGameTest/screenshots/`。

默认情况下，开发客户端和测试都不加载 OneConfig。添加 `-PoneConfigRuntime=true` 即可在安装了 OneConfig 的情况下运行，此时可以选择 OneConfig 模式。在这种运行方式下，测试会检查 OneConfig 模式，并跳过与 OneConfig 无关的游戏内效果检查：

```bash
./gradlew runClientGameTest -PoneConfigRuntime=true
```

OneConfig 会为每个 Minecraft 版本发布构建，有时会比游戏晚几天。在 OneConfig 发布适用于该模组目标版本的构建之前，`gradle.properties` 中它的版本 ID 为空，`-PoneConfigRuntime=true` 会显示相应提示并停止运行。

## 许可证

[MIT](LICENSE)
