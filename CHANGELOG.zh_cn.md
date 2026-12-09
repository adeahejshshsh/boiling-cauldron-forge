# 变更日志

> 本文为中文备份，英文版见 [English](CHANGELOG.md)

## 1.0.5-forge（2026-12-09）

### 修复

- **森罗物语的炉灶现在能给麻辣烫锅加热。** 之前热源判定写死为原版营火与
  `AbstractFurnaceBlock`，而森罗炉灶只带一个 `LIT` 方块状态，永远识别不到，
  锅一直显示「未加热」。现在改为跟随森罗物语自己的规则：
  **任何带 `LIT` 属性且已点燃的方块都算热源**，顺带覆盖烟熏炉、高炉以及其它模组的炉子。
  没有 `LIT` 属性的热源仍从 `malatang_heat_sources` 标签读取，
  该标签现已并入 `#kaleidoscope_cookery:heat_source_blocks_without_lit` 并加入岩浆。
- **幻色五香粉贴图不再丢失。** 物品模型
  （`models/item/phantom_five_spice_powder.json`）当时没从上游 `src/main/generated`
  复制过来，游戏只能回退到紫黑格子的缺失贴图。

## 1.0.4-forge（2026-11-28）

移植上游 **1.0.1**（麻辣烫更新）。

### 新增

- **麻辣烫锅** —— 16 格热煮容器。正下方必须有热源（营火、灵魂营火、火、灵魂火、
  岩浆块，或点燃的熔炉）。每份食材煮 **20 秒**，煮好后留在锅内等待盛取。
- **麻辣烫** —— 手持空碗右击煮好的食材起一份，之后可继续右击最多装入 **4** 种食材。
  饱食度、饱和度与药水效果逐份累加；吃完返还碗。
- **幻色五香粉** —— 与钵钵鸡或麻辣烫合成，可隐藏成品提示里的原料列表（附魔光效表示已隐藏）。
- 新配方类型 `boiling-cauldron:mask_dish`。

### 重构

- 钵钵鸡锅与麻辣烫锅改为共用 `AbstractSeasoningPotBlock`、
  `AbstractSeasoningPotBlockEntity` 与 `AbstractSeasoningPotMenu`（与上游一致）。
  钵钵鸡锅保持 60 秒浸泡，麻辣烫锅固定 20 秒。
- 钵钵鸡仍可反复浸泡叠加口味（行为不变）。

### 说明

- 上游用枚举存口味；本移植保留数据包驱动的 `FlavorProfile`，
  底料口味通过 `bobo_soak` 配方解析。

## 1.0.3-forge（2026-11-22）

### 新增

- **JEI「去哪里找」说明页** —— 9 条自然生成/野外获取途径说明：
  - 繁茂草丛、盛花荷叶（自然生成的两个方块）
  - 藏藕泥块、竹根殖块、竹荪菌落（由世界机制衍生）
  - 冬笋、莲藕、竹荪（产物）
  - 四种种子（合并为一条，说明草丛掉落 / 村庄箱子 / 流浪商人三种途径）

  文案中的群系列表与概率均取自实际 worldgen 与战利品数据，不是估计值。

## 1.0.2-forge（2026-11-22）

### 新增

- **Jade 支持** —— 三个功能方块现在会在 Jade 提示中显示状态：
  - 竹根殖块：当前存活产物数 / 5
  - 盛花荷叶：生长阶段 / 4，成熟时提示正在转化下方方块
  - 钵钵鸡锅：水量、底料名称、剩余次数、正在浸泡的格数
- Jade 为**可选**依赖；未安装时提示不显示，模组功能不受影响

## 1.0.1-forge（2026-11-21）

### 修复

- **钵钵鸡锅界面中物品悬浮提示不显示** —— `AbstractContainerScreen` 本身不渲染 tooltip，
  需要每个容器界面在自己的 `render` 里调用 `renderTooltip`；原版 `ContainerScreen` 就是这么做的。
  现在鼠标悬浮槽位会显示物品名称与口味信息，与背包界面一致。

### 说明

- 版本号提升至 `1.0.1-forge`（`gradle.properties` + `mods.toml`）。

## 1.0.0-forge（2026-11-21）

首个 Forge 1.20.1 版本，基于 Fabric 1.0.0 移植。

### 移植

- 注册体系改为 `DeferredRegister`，入口改为 `@Mod`
- 方块实体基类改为 `BaseEntityBlock`，容器接口改为 `WorldlyContainer`
- GUI 改为 `IForgeMenuType` + `NetworkHooks.openScreen` + `MenuScreens`
- 渲染层改用模型 JSON 的 `render_type: cutout`
- 战利品注入改为 `LootTableLoadEvent`，商人交易改为 `WandererTradesEvent`
- 世界生成改用 `forge:add_features` biome modifier
- 森罗厨房辣椒标签由 `c:crops/chilipepper` 修正为 `forge:crops/chilipepper`

### 修复

- **modId 合规**：Forge 要求 `^[a-z][a-z0-9_]{1,63}$`，原 `boiling-cauldron` 含连字符会导致启动崩溃。
  现使用 modId `boilingcauldron` + `namespace = "boiling-cauldron"`，资源路径与翻译键保持不变
- **补 `bamboo_root` 掉落表**：原版本缺失，导致挖掉即消失
- **补种子物品模型**：原先依赖 datagen 残留产物

### 新增

- **自定义配方类型 `boiling-cauldron:bobo_soak`**：底料 → 钵钵鸡 改为数据包驱动，
  口味、效果、次数、浸泡时长、产物全部可由 JSON 定义
- **口味完全数据化**：删除 `BoboFlavor` 枚举，改为 `FlavorProfile`（存入物品 NBT），
  数据包可新增任意口味
- **操作提示**：锅交互失败时通过 actionbar 说明原因（需先加水 / 已有底料 / 锅内有食物等）
- **JEI 兼容**：「钵钵鸡浸泡」分类展示底料 → 钵钵鸡，食物槽位枚举所有可食用物品；
  底料附带信息页
- **堆肥**：竹荪菌落 0.65、繁茂草丛 0.30
- **Forge 数据生成**：8 个 Provider 覆盖模型、语言、掉落表、配方、标签；
  92 个产物已提交至 `src/generated/resources`

### 验证

- `./gradlew build` 通过，产物约 195 KB
- 专用服务端启动通过（`Done`），配方/标签/战利品表均正常加载
- 迁移到 datagen 前后逐文件比对：**203 个资源零丢失**

### 授权

- 源代码改为 **MIT**，游戏资源继续保持 **CC0-1.0**
- 新增 `LICENSING.md` 说明双授权的文件划分与第三方内容边界

### 已知限制

- 麻辣烫（P3）尚未实现
- 盛花荷叶平面模型、钵钵鸡锅 Blockbench 模型、森罗炒锅配方、世界生成 JSON 仍为手写
- 音效、粒子、比较器输出未实现
