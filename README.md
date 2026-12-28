# IronSpellTweaks

Minecraft 1.21.1 / NeoForge 的铁魔法微调模组。首次运行世界后，在世界目录的 `serverconfig/ironspelltweaks-server.toml` 中设置以下开关（均默认为 `true`）：

- `allSpellsLearned`：所有法术视为已学习。
- `infiniteMana`：无限法力，并跳过法力写入与相关 NBT 保存。
- `preventDamageCastCancel`：受到伤害时不打断施法。

将开关设为 `false` 即恢复对应的原版铁魔法行为。更改配置后重新进入世界。
