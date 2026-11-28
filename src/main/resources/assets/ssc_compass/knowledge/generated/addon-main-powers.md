<!-- compass: mod=ssc_addon version=8.0.1-dev.101,8.0.1-dev.99,8.0.1-dev.100 -->

## beast_form_tag shape-shifter-curse:beast_form_tag

能力 ID：shape-shifter-curse:beast_form_tag；类型：apoli:action_on_callback。



来源：data/shape-shifter-curse/powers/beast_form_tag.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_amethyst_shard_from_block ssc_addon:form_allay_sp_amethyst_shard_from_block

能力 ID：ssc_addon:form_allay_sp_amethyst_shard_from_block；类型：apoli:item_on_item。



来源：data/ssc_addon/powers/form_allay_sp_amethyst_shard_from_block.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 水晶食性 ssc_addon:form_allay_sp_amethyst_shard_only

能力 ID：ssc_addon:form_allay_sp_amethyst_shard_only；类型：apoli:prevent_item_use。
你只能食用紫水晶碎片，其他食物对你来说难以下咽。
condition：{"type":"ssc_addon:food_habit_enabled"}


来源：data/ssc_addon/powers/form_allay_sp_amethyst_shard_only.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_attack_heal ssc_addon:form_allay_sp_attack_heal

能力 ID：ssc_addon:form_allay_sp_attack_heal；类型：apoli:self_action_on_hit。

cooldown：10


来源：data/ssc_addon/powers/form_allay_sp_attack_heal.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_beacon_active ssc_addon:form_allay_sp_beacon_active

能力 ID：ssc_addon:form_allay_sp_beacon_active；类型：ssc_addon:beacon_active。



来源：data/ssc_addon/powers/form_allay_sp_beacon_active.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_beacon_effect ssc_addon:form_allay_sp_beacon_effect

能力 ID：ssc_addon:form_allay_sp_beacon_effect；类型：apoli:simple。



来源：data/ssc_addon/powers/form_allay_sp_beacon_effect.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_beacon_mana_tick ssc_addon:form_allay_sp_beacon_mana_tick

能力 ID：ssc_addon:form_allay_sp_beacon_mana_tick；类型：apoli:simple。



来源：data/ssc_addon/powers/form_allay_sp_beacon_mana_tick.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_digging_speed_down ssc_addon:form_allay_sp_digging_speed_down

能力 ID：ssc_addon:form_allay_sp_digging_speed_down；类型：apoli:modify_break_speed。

modifier：{"operation":"multiply_base","value":-0.45}


来源：data/ssc_addon/powers/form_allay_sp_digging_speed_down.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 应急食品 ssc_addon:form_allay_sp_emergency_food

能力 ID：ssc_addon:form_allay_sp_emergency_food；类型：apoli:action_over_time。
消耗50点魔力恢复1点饱食度（0.5个鸡腿），并暂停魔力回复3.5秒。
condition：{"type":"apoli:and","conditions":[{"type":"apoli:food_level","comparison":"==","compare_to":0},{"type":"apoli:resource","resource":"ssc_addon:form_allay_sp_mana_resource","comparison":">=","compare_to":50}]}


来源：data/ssc_addon/powers/form_allay_sp_emergency_food.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_fly_hunger ssc_addon:form_allay_sp_fly_hunger

能力 ID：ssc_addon:form_allay_sp_fly_hunger；类型：apoli:exhaust。

condition：{"type":"apoli:power_active","power":"ssc_addon:form_allay_sp_levitate"}


来源：data/ssc_addon/powers/form_allay_sp_fly_hunger.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Group Heal ssc_addon:form_allay_sp_group_heal

能力 ID：ssc_addon:form_allay_sp_group_heal；类型：apoli:multiple。
Charge for 3 seconds to heal all living entities within 20 blocks for 20 HP. Consumes all mana. Healed entities display heart particles. 30s cooldown.


来源：data/ssc_addon/powers/form_allay_sp_group_heal.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_health ssc_addon:form_allay_sp_health

能力 ID：ssc_addon:form_allay_sp_health；类型：apoli:attribute。

modifier：{"name":"Form ocelot0 health reduction","attribute":"minecraft:generic.max_health","value":-10.0,"operation":"addition"}


来源：data/ssc_addon/powers/form_allay_sp_health.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_hero_of_village ssc_addon:form_allay_sp_hero_of_village

能力 ID：ssc_addon:form_allay_sp_hero_of_village；类型：apoli:action_on_entity_use。



来源：data/ssc_addon/powers/form_allay_sp_hero_of_village.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_jukebox_heal ssc_addon:form_allay_sp_jukebox_heal

能力 ID：ssc_addon:form_allay_sp_jukebox_heal；类型：apoli:action_over_time。

condition：{"type":"apoli:block_in_radius","block_condition":{"type":"apoli:and","conditions":[{"type":"apoli:block","block":"minecraft:jukebox"},{"type":"apoli:block_state","property":"has_record","value":true}]},"radius":3,"shape":"cube","comparison":">=","compare_to":1}


来源：data/ssc_addon/powers/form_allay_sp_jukebox_heal.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_levitate ssc_addon:form_allay_sp_levitate

能力 ID：ssc_addon:form_allay_sp_levitate；类型：shape-shifter-curse:levitate。



来源：data/ssc_addon/powers/form_allay_sp_levitate.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_levitate_speed_up ssc_addon:form_allay_sp_levitate_speed_up

能力 ID：ssc_addon:form_allay_sp_levitate_speed_up；类型：apoli:conditioned_attribute。

tick_rate：1
condition：{"type":"apoli:power_active","power":"ssc_addon:form_allay_sp_levitate"}
modifier：{"attribute":"minecraft:generic.movement_speed","operation":"multiply_total","value":0.16,"name":"Inc speed when flying"}


来源：data/ssc_addon/powers/form_allay_sp_levitate_speed_up.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Mana ssc_addon:form_allay_sp_mana

能力 ID：ssc_addon:form_allay_sp_mana；类型：apoli:multiple。
Custom mana resource for Allay SP form.


来源：data/ssc_addon/powers/form_allay_sp_mana.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_melee_damage_down ssc_addon:form_allay_sp_melee_damage_down

能力 ID：ssc_addon:form_allay_sp_melee_damage_down；类型：apoli:modify_damage_dealt。

modifier：{"operation":"multiply_total","value":-0.5}


来源：data/ssc_addon/powers/form_allay_sp_melee_damage_down.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_mob_glow_in_range ssc_addon:form_allay_sp_mob_glow_in_range

能力 ID：ssc_addon:form_allay_sp_mob_glow_in_range；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_allay_sp_mob_glow_in_range.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## SP Allay Portable Beacon ssc_addon:form_allay_sp_portable_beacon

能力 ID：ssc_addon:form_allay_sp_portable_beacon；类型：apoli:simple。
Allows the SP Allay to use a Beacon as a portable buff source.


来源：data/ssc_addon/powers/form_allay_sp_portable_beacon.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_prevent_digging_when_fly ssc_addon:form_allay_sp_prevent_digging_when_fly

能力 ID：ssc_addon:form_allay_sp_prevent_digging_when_fly；类型：apoli:modify_break_speed。

condition：{"type":"apoli:creative_flying"}
modifier：{"operation":"multiply_total","value":-0.8}


来源：data/ssc_addon/powers/form_allay_sp_prevent_digging_when_fly.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_projectile_damage_up ssc_addon:form_allay_sp_projectile_damage_up

能力 ID：ssc_addon:form_allay_sp_projectile_damage_up；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_allay_sp_projectile_damage_up.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Purification ssc_addon:form_allay_sp_purify

能力 ID：ssc_addon:form_allay_sp_purify；类型：apoli:multiple。
Charge for 1.5 seconds to clear all status effects from yourself and unprotected living entities within 20 blocks. Interrupt their spell casts with full cooldowns and interrupt skills such as Vortex Impact and Group Heal. Other Allays' Purification charges continue.


来源：data/ssc_addon/powers/form_allay_sp_purify.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_resonant_core_trinket ssc_addon:form_allay_sp_resonant_core_trinket

能力 ID：ssc_addon:form_allay_sp_resonant_core_trinket；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_allay_sp_resonant_core_trinket.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_scale ssc_addon:form_allay_sp_scale

能力 ID：ssc_addon:form_allay_sp_scale；类型：shape-shifter-curse:scale。



来源：data/ssc_addon/powers/form_allay_sp_scale.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_slipperiness ssc_addon:form_allay_sp_slipperiness

能力 ID：ssc_addon:form_allay_sp_slipperiness；类型：apoli:modify_slipperiness。

modifier：{"operation":"multiply_total","value":0.3}


来源：data/ssc_addon/powers/form_allay_sp_slipperiness.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_slow_falling ssc_addon:form_allay_sp_slow_falling

能力 ID：ssc_addon:form_allay_sp_slow_falling；类型：apoli:modify_falling。

condition：{"type":"apoli:or","conditions":[{"type":"apoli:and","conditions":[{"type":"apoli:sneaking"},{"type":"apoli:fall_flying"}]},{"type":"apoli:and","conditions":[{"type":"apoli:sneaking","inverted":true},{"type":"apoli:fall_flying","inverted":true},{"type":"apoli:on_block","inverted":true}]}]}


来源：data/ssc_addon/powers/form_allay_sp_slow_falling.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_sound ssc_addon:form_allay_sp_sound

能力 ID：ssc_addon:form_allay_sp_sound；类型：apoli:action_over_time。

condition：{"type":"apoli:and","conditions":[{"type":"shape-shifter-curse:enable_random_sound"},{"type":"shape-shifter-curse:chance","chance":0.3}]}


来源：data/ssc_addon/powers/form_allay_sp_sound.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_sound_hurt ssc_addon:form_allay_sp_sound_hurt

能力 ID：ssc_addon:form_allay_sp_sound_hurt；类型：apoli:self_action_when_hit。

condition：{"type":"shape-shifter-curse:chance","chance":0.8}


来源：data/ssc_addon/powers/form_allay_sp_sound_hurt.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_sound_key ssc_addon:form_allay_sp_sound_key

能力 ID：ssc_addon:form_allay_sp_sound_key；类型：apoli:active_self。

cooldown：5


来源：data/ssc_addon/powers/form_allay_sp_sound_key.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 灵辉回响 ssc_addon:form_allay_sp_spell_relay

能力 ID：ssc_addon:form_allay_sp_spell_relay；类型：apoli:simple。
每名受伤玩家每次至少回复0.25点生命，仍不超过其最大生命值。法术对敌人实际扣血的25%，平均治疗自身16格内受伤的白名单玩家，包含自己。满血玩家不占份额，宠物和召唤物不参与；自伤、友伤、护盾吸收和过量伤害不计。实际产生治疗后，追加本次实际崩解度消耗的15%，整次最多一次。原有月辉冷却、召唤亲和、原生技能、Perk和饰品增强保留。


来源：data/ssc_addon/powers/form_allay_sp_spell_relay.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Totem Guard ssc_addon:form_allay_sp_totem

能力 ID：ssc_addon:form_allay_sp_totem；类型：apoli:simple。
Right-click with Totem of Undying to activate. Prevents death of nearby allies.


来源：data/ssc_addon/powers/form_allay_sp_totem.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_allay_sp_walk_on_powder_snow ssc_addon:form_allay_sp_walk_on_powder_snow

能力 ID：ssc_addon:form_allay_sp_walk_on_powder_snow；类型：shape-shifter-curse:powder_snow_walker。



来源：data/ssc_addon/powers/form_allay_sp_walk_on_powder_snow.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 裁庭号令 ssc_addon:form_anubis_wolf_sp_court_order

能力 ID：ssc_addon:form_anubis_wolf_sp_court_order；类型：apoli:simple。
法术直接命中或成功施加负面状态后，消耗5点灵魂能量，号令一只自己的冥狼突袭该目标；同次施法最多触发一次。场上没有自己的存活冥狼时，在命中目标5格外寻找安全位置补召一只，沿用原冥狼等级、领域、饰品与30秒寿命，并遵守主人活动范围和召唤上限。灵魂不足、无安全位置或无法号令时不扣费。普通攻击、原生技能、毒伤等持续伤害与治疗不触发。原法术命中积魂、Perk和饰品保留。


来源：data/ssc_addon/powers/form_anubis_wolf_sp_court_order.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 凋零酿造 ssc_addon:form_anubis_wolf_sp_craft_wither_potion

能力 ID：ssc_addon:form_anubis_wolf_sp_craft_wither_potion；类型：apoli:item_on_item。
手持药水与凋零玫瑰（一个在光标一个在背包格），点击合成 1 瓶凋零药水（可叠 3）。凋零药水仅你能饮用，喝下（32t 蓄力）获得固定凋零 II、持续 20 秒。


来源：data/ssc_addon/powers/form_anubis_wolf_sp_craft_wither_potion.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 凋零酿造 ssc_addon:form_anubis_wolf_sp_craft_wither_potion_alt

能力 ID：ssc_addon:form_anubis_wolf_sp_craft_wither_potion_alt；类型：apoli:item_on_item。
手持药水与凋零玫瑰（一个在光标一个在背包格），点击合成 1 瓶凋零药水（可叠 3）。凋零药水仅你能饮用，喝下（32t 蓄力）获得固定凋零 II、持续 20 秒。


来源：data/ssc_addon/powers/form_anubis_wolf_sp_craft_wither_potion_alt.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 死亡领域 ssc_addon:form_anubis_wolf_sp_death_domain

能力 ID：ssc_addon:form_anubis_wolf_sp_death_domain；类型：ssc_addon:fail_aware_active_self。
蓄力2秒后，将周围16格半径的圆柱范围内所有方块暂时变为灵魂沙。领域内的敌对生物受到缓慢I、凋零I并被削减15%的生命值上限。领域持续15秒。
cooldown：1000
condition：{"type":"apoli:sneaking","inverted":true}


来源：data/ssc_addon/powers/form_anubis_wolf_sp_death_domain.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_anubis_wolf_sp_death_sentence ssc_addon:form_anubis_wolf_sp_death_sentence

能力 ID：ssc_addon:form_anubis_wolf_sp_death_sentence；类型：apoli:modify_damage_dealt。

modifier：{"operation":"multiply_total","value":0.2,"name":"Death Sentence"}


来源：data/ssc_addon/powers/form_anubis_wolf_sp_death_sentence.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_anubis_wolf_sp_health ssc_addon:form_anubis_wolf_sp_health

能力 ID：ssc_addon:form_anubis_wolf_sp_health；类型：apoli:attribute。

modifier：{"name":"SP Anubis Wolf Health","attribute":"minecraft:generic.max_health","value":4.0,"operation":"addition"}


来源：data/ssc_addon/powers/form_anubis_wolf_sp_health.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_anubis_wolf_sp_soul_energy ssc_addon:form_anubis_wolf_sp_soul_energy

能力 ID：ssc_addon:form_anubis_wolf_sp_soul_energy；类型：apoli:resource。

min：0
max：100
start_value：0


来源：data/ssc_addon/powers/form_anubis_wolf_sp_soul_energy.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_anubis_wolf_sp_soul_sand_heal ssc_addon:form_anubis_wolf_sp_soul_sand_heal

能力 ID：ssc_addon:form_anubis_wolf_sp_soul_sand_heal；类型：apoli:action_over_time。

condition：{"type":"apoli:and","conditions":[{"type":"ssc_addon:skill_disabled","form":"anubis_wolf","skill":"soul_sand_heal"},{"type":"apoli:on_block","block_condition":{"type":"apoli:or","conditions":[{"type":"apoli:block","block":"minecraft:soul_sand"},{"type":"apoli:block","block":"minecraft:soul_soil"}]}}]}


来源：data/ssc_addon/powers/form_anubis_wolf_sp_soul_sand_heal.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_anubis_wolf_sp_soul_scrutiny ssc_addon:form_anubis_wolf_sp_soul_scrutiny

能力 ID：ssc_addon:form_anubis_wolf_sp_soul_scrutiny；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_anubis_wolf_sp_soul_scrutiny.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_anubis_wolf_sp_summon_wolf_on_hit ssc_addon:form_anubis_wolf_sp_summon_wolf_on_hit

能力 ID：ssc_addon:form_anubis_wolf_sp_summon_wolf_on_hit；类型：apoli:action_on_hit。



来源：data/ssc_addon/powers/form_anubis_wolf_sp_summon_wolf_on_hit.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_anubis_wolf_sp_summon_wolf_when_hit ssc_addon:form_anubis_wolf_sp_summon_wolf_when_hit

能力 ID：ssc_addon:form_anubis_wolf_sp_summon_wolf_when_hit；类型：apoli:action_when_hit。



来源：data/ssc_addon/powers/form_anubis_wolf_sp_summon_wolf_when_hit.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 冥狼裁庭 ssc_addon:form_anubis_wolf_sp_summon_wolves

能力 ID：ssc_addon:form_anubis_wolf_sp_summon_wolves；类型：ssc_addon:fail_aware_active_self。
嚎叫1.5秒后召唤冥狼仆从。冥狼攻击目标时附加凋零效果，攻击已凋零的目标时治愈施法者。死亡领域激活时，召唤数量翻倍且冥狼获得增强属性。
cooldown：600
condition：{"type":"apoli:sneaking","inverted":true}


来源：data/ssc_addon/powers/form_anubis_wolf_sp_summon_wolves.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_anubis_wolf_sp_undead_neutral ssc_addon:form_anubis_wolf_sp_undead_neutral

能力 ID：ssc_addon:form_anubis_wolf_sp_undead_neutral；类型：apoli:simple。



来源：data/ssc_addon/powers/form_anubis_wolf_sp_undead_neutral.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 凋零共生 ssc_addon:form_anubis_wolf_sp_wither_frenzy

能力 ID：ssc_addon:form_anubis_wolf_sp_wither_frenzy；类型：apoli:multiple。
亡灵体质让你与凋零共存：凋零对你的伤害减少20%且伤害间隔延长40%；凋零期间你与冥狼的伤害随持续时间阶梯递增（每2秒+10%，最高+30%）。你或冥狼攻击时会消耗自身凋零时间（每次5秒）传染给目标（不足则消耗全部，等级继承），目标调零累加上限15秒；凋零状态下击杀额外获得10点灵魂能量。


来源：data/ssc_addon/powers/form_anubis_wolf_sp_wither_frenzy.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 凋零追猎 ssc_addon:form_anubis_wolf_sp_wither_hunt

能力 ID：ssc_addon:form_anubis_wolf_sp_wither_hunt；类型：apoli:multiple。
当24格内存在身上带有凋零效果的生物时，在非灵魂沙区域获得20%移动速度加成。


来源：data/ssc_addon/powers/form_anubis_wolf_sp_wither_hunt.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_anubis_wolf_sp_wither_on_hit ssc_addon:form_anubis_wolf_sp_wither_on_hit

能力 ID：ssc_addon:form_anubis_wolf_sp_wither_on_hit；类型：apoli:self_action_when_hit。

condition：{"type":"ssc_addon:in_own_death_domain","inverted":true}


来源：data/ssc_addon/powers/form_anubis_wolf_sp_wither_on_hit.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_anubis_wolf_sp_withered_bandage_plus ssc_addon:form_anubis_wolf_sp_withered_bandage_plus

能力 ID：ssc_addon:form_anubis_wolf_sp_withered_bandage_plus；类型：apoli:self_action_when_hit。

condition：{"type":"ssc_addon:in_own_death_domain","inverted":true}


来源：data/ssc_addon/powers/form_anubis_wolf_sp_withered_bandage_plus.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Moisture Extinguish ssc_addon:form_axolotl_aling_fire_extinguish

能力 ID：ssc_addon:form_axolotl_aling_fire_extinguish；类型：apoli:simple。
After 3 ticks on fire, spend 10 moisture to extinguish yourself. If still burning, retry up to twice at 20-tick intervals.
condition：{"type":"ssc_addon:skill_disabled","form":"axolotl","skill":"fire_extinguish"}


来源：data/ssc_addon/powers/form_axolotl_aling_fire_extinguish.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_axolotl_aling_health ssc_addon:form_axolotl_aling_health

能力 ID：ssc_addon:form_axolotl_aling_health；类型：apoli:attribute。

modifier：{"name":"Form axolotl aling health","attribute":"minecraft:generic.max_health","value":2.0,"operation":"addition"}


来源：data/ssc_addon/powers/form_axolotl_aling_health.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 湿润度消耗 ssc_addon:form_axolotl_aling_moisture_drain

能力 ID：ssc_addon:form_axolotl_aling_moisture_drain；类型：apoli:action_over_time。
阿澪在干燥地面每27 tick流失3点湿润度；解锁植被步态后减为每27 tick流失1点，保留原本较慢的流失节奏。
condition：{"type":"apoli:and","conditions":[{"type":"apoli:on_block"},{"type":"apoli:submerged_in","fluid":"water","inverted":true},{"type":"apoli:in_rain","inverted":true}]}


来源：data/ssc_addon/powers/form_axolotl_aling_moisture_drain.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Dehydration ssc_addon:form_axolotl_fluorescent_dehydration

能力 ID：ssc_addon:form_axolotl_fluorescent_dehydration；类型：apoli:action_over_time。
When moisture (air) is depleted, take 2 damage per second.
condition：{"type":"apoli:air","comparison":"<=","compare_to":0}


来源：data/ssc_addon/powers/form_axolotl_fluorescent_dehydration.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Slime Membrane Dodge ssc_addon:form_axolotl_fluorescent_dodge

能力 ID：ssc_addon:form_axolotl_fluorescent_dodge；类型：apoli:multiple。
20% chance to completely dodge physical attacks (melee / projectiles). Triggers water splash feedback.


来源：data/ssc_addon/powers/form_axolotl_fluorescent_dodge.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Slime Membrane ssc_addon:form_axolotl_fluorescent_fall_immunity

能力 ID：ssc_addon:form_axolotl_fluorescent_fall_immunity；类型：apoli:invulnerability。
Immune to fall damage.


来源：data/ssc_addon/powers/form_axolotl_fluorescent_fall_immunity.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Moisture Extinguish ssc_addon:form_axolotl_fluorescent_fire_extinguish

能力 ID：ssc_addon:form_axolotl_fluorescent_fire_extinguish；类型：apoli:simple。
After 3 ticks on fire, spend 10 moisture to extinguish yourself. If still burning, retry up to twice at 20-tick intervals.
condition：{"type":"ssc_addon:skill_disabled","form":"axolotl","skill":"fire_extinguish"}


来源：data/ssc_addon/powers/form_axolotl_fluorescent_fire_extinguish.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_axolotl_fluorescent_health ssc_addon:form_axolotl_fluorescent_health

能力 ID：ssc_addon:form_axolotl_fluorescent_health；类型：apoli:attribute。

modifier：{"name":"Form axolotl fluorescent health","attribute":"minecraft:generic.max_health","value":2.0,"operation":"addition"}


来源：data/ssc_addon/powers/form_axolotl_fluorescent_health.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_axolotl_fluorescent_keep_sneaking_when_head_collide ssc_addon:form_axolotl_fluorescent_keep_sneaking_when_head_collide

能力 ID：ssc_addon:form_axolotl_fluorescent_keep_sneaking_when_head_collide；类型：shape-shifter-curse:keep_sneaking。

condition：{"type":"apoli:and","conditions":[{"type":"shape-shifter-curse:must_crawling","width":0.4,"height":1.35},{"type":"apoli:swimming","inverted":true},{"type":"apoli:riding","inverted":true}]}


来源：data/ssc_addon/powers/form_axolotl_fluorescent_keep_sneaking_when_head_collide.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_axolotl_fluorescent_laser ssc_addon:form_axolotl_fluorescent_laser

能力 ID：ssc_addon:form_axolotl_fluorescent_laser；类型：ssc_addon:fail_aware_active_self。

cooldown：400


来源：data/ssc_addon/powers/form_axolotl_fluorescent_laser.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Laser State ssc_addon:form_axolotl_fluorescent_laser_state

能力 ID：ssc_addon:form_axolotl_fluorescent_laser_state；类型：apoli:resource。
Internal state for Array Laser skill (0=idle, 1=charging, 2=firing, 3=fading).
min：0
max：3
start_value：0


来源：data/ssc_addon/powers/form_axolotl_fluorescent_laser_state.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 湿润度消耗 ssc_addon:form_axolotl_fluorescent_moisture_drain

能力 ID：ssc_addon:form_axolotl_fluorescent_moisture_drain；类型：apoli:action_over_time。
在干燥地面每秒流失3点湿润度；解锁植被步态后减为每秒1点。
condition：{"type":"apoli:and","conditions":[{"type":"apoli:on_block"},{"type":"apoli:submerged_in","fluid":"water","inverted":true},{"type":"apoli:in_rain","inverted":true}]}


来源：data/ssc_addon/powers/form_axolotl_fluorescent_moisture_drain.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_axolotl_fluorescent_scale ssc_addon:form_axolotl_fluorescent_scale

能力 ID：ssc_addon:form_axolotl_fluorescent_scale；类型：shape-shifter-curse:scale。



来源：data/ssc_addon/powers/form_axolotl_fluorescent_scale.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_axolotl_fluorescent_shot_cd ssc_addon:form_axolotl_fluorescent_shot_cd

能力 ID：ssc_addon:form_axolotl_fluorescent_shot_cd；类型：apoli:resource。

min：0
max：8
start_value：0


来源：data/ssc_addon/powers/form_axolotl_fluorescent_shot_cd.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_axolotl_fluorescent_tidal ssc_addon:form_axolotl_fluorescent_tidal

能力 ID：ssc_addon:form_axolotl_fluorescent_tidal；类型：ssc_addon:fail_aware_active_self。

cooldown：160


来源：data/ssc_addon/powers/form_axolotl_fluorescent_tidal.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Tidal State ssc_addon:form_axolotl_fluorescent_tidal_state

能力 ID：ssc_addon:form_axolotl_fluorescent_tidal_state；类型：apoli:resource。
Internal state for Tidal Surge skill (0=idle, 1=charging, 2=orb flying).
min：0
max：2
start_value：0


来源：data/ssc_addon/powers/form_axolotl_fluorescent_tidal_state.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_axolotl_sp_crawling ssc_addon:form_axolotl_sp_crawling

能力 ID：ssc_addon:form_axolotl_sp_crawling；类型：shape-shifter-curse:crawling。

condition：{"type":"apoli:and","conditions":[{"type":"apoli:sneaking"},{"type":"apoli:swimming","inverted":true}]}


来源：data/ssc_addon/powers/form_axolotl_sp_crawling.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Moisture Extinguish ssc_addon:form_axolotl_sp_fire_extinguish

能力 ID：ssc_addon:form_axolotl_sp_fire_extinguish；类型：apoli:simple。
After 3 ticks on fire, spend 10 moisture to extinguish yourself. If still burning, retry up to twice at 20-tick intervals.
condition：{"type":"ssc_addon:skill_disabled","form":"axolotl","skill":"fire_extinguish"}


来源：data/ssc_addon/powers/form_axolotl_sp_fire_extinguish.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 水流喷泉 ssc_addon:form_axolotl_sp_fountain_belt_trinket

能力 ID：ssc_addon:form_axolotl_sp_fountain_belt_trinket；类型：apoli:multiple。
佩戴喷泉腰带时替换水流爆破：站在地面潜行时按次要技能键，将周围实体与自身弹向空中，不造成伤害。消耗20点湿润度（水流魔力效率：12点），冷却3秒。


来源：data/ssc_addon/powers/form_axolotl_sp_fountain_belt_trinket.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 强化水流喷泉 ssc_addon:form_axolotl_sp_fountain_belt_trinket_plus

能力 ID：ssc_addon:form_axolotl_sp_fountain_belt_trinket_plus；类型：apoli:multiple。
佩戴喷泉腰带+时替换水流爆破：站在地面潜行时按次要技能键，将周围实体与自身弹向空中并施加缓降，不造成伤害。消耗20点湿润度（水流魔力效率：12点），冷却3秒。


来源：data/ssc_addon/powers/form_axolotl_sp_fountain_belt_trinket_plus.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_axolotl_sp_health ssc_addon:form_axolotl_sp_health

能力 ID：ssc_addon:form_axolotl_sp_health；类型：apoli:attribute。

modifier：{"name":"Form axolotl sp health","attribute":"minecraft:generic.max_health","value":14.0,"operation":"addition"}


来源：data/ssc_addon/powers/form_axolotl_sp_health.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_axolotl_sp_jump_out_water ssc_addon:form_axolotl_sp_jump_out_water

能力 ID：ssc_addon:form_axolotl_sp_jump_out_water；类型：apoli:active_self。

cooldown：2
condition：{"type":"apoli:and","conditions":[{"type":"apoli:fluid_height","fluid":"minecraft:water","comparison":">","compare_to":0},{"type":"apoli:fluid_height","fluid":"minecraft:water","comparison":"<","compare_to":0.2}]}


来源：data/ssc_addon/powers/form_axolotl_sp_jump_out_water.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Rapid Metabolism ssc_addon:form_axolotl_sp_natural_regen_boost

能力 ID：ssc_addon:form_axolotl_sp_natural_regen_boost；类型：apoli:action_over_time。
Restore an extra 0.75 health every 2 seconds, independent of natural regeneration.
condition：{"type":"ssc_addon:skill_disabled","form":"axolotl","skill":"natural_regen_boost"}


来源：data/ssc_addon/powers/form_axolotl_sp_natural_regen_boost.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 假死 ssc_addon:form_axolotl_sp_play_dead

能力 ID：ssc_addon:form_axolotl_sp_play_dead；类型：apoli:multiple。
站立时按次要技能键主动进入假死状态持续6秒，期间获得失明和无法移动效果，消除所有怪物仇恨，持续回复生命（共约15点）并减免60%伤害。31秒冷却。


来源：data/ssc_addon/powers/form_axolotl_sp_play_dead.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Rain Hydration ssc_addon:form_axolotl_sp_rain_wetness

能力 ID：ssc_addon:form_axolotl_sp_rain_wetness；类型：apoli:action_over_time。
Slowly gain wetness (air) when exposed to rain.
condition：{"type":"apoli:and","conditions":[{"type":"ssc_addon:skill_disabled","form":"axolotl","skill":"rain_wetness"},{"type":"apoli:in_rain"},{"type":"apoli:exposed_to_sky"}]}


来源：data/ssc_addon/powers/form_axolotl_sp_rain_wetness.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_axolotl_sp_scale ssc_addon:form_axolotl_sp_scale

能力 ID：ssc_addon:form_axolotl_sp_scale；类型：shape-shifter-curse:scale。



来源：data/ssc_addon/powers/form_axolotl_sp_scale.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_axolotl_sp_vortex_charge ssc_addon:form_axolotl_sp_vortex_charge

能力 ID：ssc_addon:form_axolotl_sp_vortex_charge；类型：ssc_addon:fail_aware_active_self。

cooldown：300


来源：data/ssc_addon/powers/form_axolotl_sp_vortex_charge.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 涡流冲击 ssc_addon:form_axolotl_sp_vortex_impact

能力 ID：ssc_addon:form_axolotl_sp_vortex_impact；类型：apoli:multiple。
按一次主要技能键开始蓄力，再按一次提前释放；满4秒自动释放，持续将周围敌人吸往自己身边，蓄力越久伤害越高（最高16点）且默认累计消耗最多60湿润度（水流魔力效率下为36）；释放时击飞敌人并施加缓慢III。技能期间减少50%受到的伤害。 被净化会取消蓄力、不产生冲击，并进入完整15秒冷却。 被涡流吸附的非白名单非玩家生物暂时无法对你造成攻击伤害。


来源：data/ssc_addon/powers/form_axolotl_sp_vortex_impact.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 强化水流爆破 ssc_addon:form_axolotl_sp_water_ball

能力 ID：ssc_addon:form_axolotl_sp_water_ball；类型：ssc_addon:fail_aware_active_self。
在地面潜行时按次要技能键触发水流爆破：爆炸伤害提升50%，并额外造成4点基础物理伤害。消耗20湿润度（水流魔力效率下为12），冷却3秒。
cooldown：60
condition：{"type":"apoli:and","conditions":[{"type":"apoli:on_block"},{"type":"apoli:status_effect","effect":"ssc_addon:playing_dead","inverted":true},{"type":"apoli:sneaking"},{"type":"apoli:air","comparison":">","compare_to":0}]}


来源：data/ssc_addon/powers/form_axolotl_sp_water_ball.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_axolotl_sp_water_flexibility ssc_addon:form_axolotl_sp_water_flexibility

能力 ID：ssc_addon:form_axolotl_sp_water_flexibility；类型：shape-shifter-curse:water_flexibility。

condition：{"type":"apoli:in_block","block_condition":{"type":"apoli:block","block":"minecraft:water"}}


来源：data/ssc_addon/powers/form_axolotl_sp_water_flexibility.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Water Spear Crafting ssc_addon:form_axolotl_sp_water_spear

能力 ID：ssc_addon:form_axolotl_sp_water_spear；类型：apoli:multiple。
With an empty main hand and arrows in your offhand, press Use to craft a Water Spear for 15 Moisture and 1 arrow. Block and creature interactions take priority. The spear disappears on hit or landing, deals area damage and applies Slowness II for 5 seconds.


来源：data/ssc_addon/powers/form_axolotl_sp_water_spear.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 血渴值 ssc_addon:form_bat_desmodus_blood

能力 ID：ssc_addon:form_bat_desmodus_blood；类型：apoli:multiple。
普攻命中+8(0.3s内CD)；凝聚爆破命中+12/6/3；击杀+15。脱战12s后每秒-4。血渴低于上限的25%时减伤15%，达到50%时吸血30%，达到75%时伤害+15%且吸血52.5%。


来源：data/ssc_addon/powers/form_bat_desmodus_blood.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 血契施法 ssc_addon:form_bat_desmodus_blood_casting

能力 ID：ssc_addon:form_bat_desmodus_blood_casting；类型：apoli:simple。
起手血值至少15时自动消耗15点血值，使本次法术的崩解度增长减少35%；不足时正常施法，不扣血值。整次只支付一次，中断不返还。原有血契、月华治愈加成、原生技能、Perk及饰品保留。


来源：data/ssc_addon/powers/form_bat_desmodus_blood_casting.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 猩红汲取 ssc_addon:form_bat_desmodus_blood_kill

能力 ID：ssc_addon:form_bat_desmodus_blood_kill；类型：apoli:self_action_on_kill。
击杀生物时汲取精血，血渴值 +15。


来源：data/ssc_addon/powers/form_bat_desmodus_blood_kill.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 回声定位 ssc_addon:form_bat_desmodus_echolocation

能力 ID：ssc_addon:form_bat_desmodus_echolocation；类型：apoli:action_over_time。
一到夜晚就自动启动（不论室内室外），每 3 秒对周围 12 格内的所有生物施加一次发光效果、持续 1 秒，循环不断，便于在夜间追踪敌人。
condition：{"type":"apoli:and","conditions":[{"type":"apoli:time_of_day","comparison":">=","compare_to":13000},{"type":"apoli:time_of_day","comparison":"<=","compare_to":23000}]}


来源：data/ssc_addon/powers/form_bat_desmodus_echolocation.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 银血脆性 ssc_addon:form_bat_desmodus_iron_weakness

能力 ID：ssc_addon:form_bat_desmodus_iron_weakness；类型：apoli:modify_damage_taken。
被持有铁制武器（铁剑/铁斧/铁镐/铁锹/铁锄）的攻击者命中时，受到的伤害额外增加 15%。吸血鬼血脉对精炼之铁尤为敏感。
modifier：{"operation":"multiply_total","value":0.15,"name":"Bat Desmodus Iron Weakness"}


来源：data/ssc_addon/powers/form_bat_desmodus_iron_weakness.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 幽雾化形 ssc_addon:form_bat_desmodus_mist_form

能力 ID：ssc_addon:form_bat_desmodus_mist_form；类型：ssc_addon:mist_form。
按下后化为一团幽雾，模型消散无形。雾化期间除虚空伤害外免疫一切伤害，持续约4.5秒。化雾1秒后再次按主动技能键可凝聚爆破，对周围4格内敌人造成12点伤害并击退。冷却10秒。
cooldown：200


来源：data/ssc_addon/powers/form_bat_desmodus_mist_form.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_bat_desmodus_mist_form_invulnerability ssc_addon:form_bat_desmodus_mist_form_invulnerability

能力 ID：ssc_addon:form_bat_desmodus_mist_form_invulnerability；类型：apoli:invulnerability。

condition：{"type":"apoli:status_effect","effect":"ssc_addon:mist_form"}


来源：data/ssc_addon/powers/form_bat_desmodus_mist_form_invulnerability.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 月夜亢奋 ssc_addon:form_bat_desmodus_moon_buff

能力 ID：ssc_addon:form_bat_desmodus_moon_buff；类型：apoli:multiple。
在夜晚且头顶天空无遮挡时，月光唤起吸血鬼的猎食本能：攻击力 +15%、移动速度 +5%，且脱战时血渴值衰减减半为每秒 2。


来源：data/ssc_addon/powers/form_bat_desmodus_moon_buff.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 声破超波 ssc_addon:form_bat_desmodus_sonic_wave

能力 ID：ssc_addon:form_bat_desmodus_sonic_wave；类型：ssc_addon:sonic_wave。
向前方释放3.5格宽、8格长的超声波，对范围内非白名单生物造成6点物理伤害，并施加3秒反胃；玩家目标额外获得3秒失聪（暂时听不到任何声音），非玩家目标获得3秒失明。冷却8秒。
cooldown：160


来源：data/ssc_addon/powers/form_bat_desmodus_sonic_wave.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 日光虚弱 ssc_addon:form_bat_desmodus_sun_weak

能力 ID：ssc_addon:form_bat_desmodus_sun_weak；类型：apoli:multiple。
在日间且头顶天空无遮挡时，吸血鬼的本能使你陷入虚弱：攻击力 -20%、移动速度 -10%，且脱战时血渴值衰减加快 50%。进入阴影、水下或方块掩体后立刻消除。


来源：data/ssc_addon/powers/form_bat_desmodus_sun_weak.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 咒疫传播 ssc_addon:form_bat_parasitic_fruit_debuff_spread

能力 ID：ssc_addon:form_bat_parasitic_fruit_debuff_spread；类型：apoli:simple。
带有负面状态的非红色法术，崩解度增长增加25%，所施加的减益可以传播；不含点燃、击退、瞬时伤害和增益。非白名单生物在感染者3格球形范围内连续停留超过2.5秒后感染，离开后重新计时。每名感染者最多额外传染2个目标，最初命中者算第1代，最多3代，第3代不再传播。只复制减益剩余时长，净化、死亡或减益结束后该目标停止传播；同次施法不会循环传染。原有召唤亲和、播种、原生技能、Perk及饰品保留。


来源：data/ssc_addon/powers/form_bat_parasitic_fruit_debuff_spread.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_bat_parasitic_fruit_health ssc_addon:form_bat_parasitic_fruit_health

能力 ID：ssc_addon:form_bat_parasitic_fruit_health；类型：apoli:attribute。

modifier：{"name":"Parasitic fruit bat fixed max health","attribute":"minecraft:generic.max_health","value":-4.0,"operation":"addition"}


来源：data/ssc_addon/powers/form_bat_parasitic_fruit_health.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 灵果寄生 ssc_addon:form_bat_parasitic_fruit_parasitic_seed

能力 ID：ssc_addon:form_bat_parasitic_fruit_parasitic_seed；类型：ssc_addon:parasitic_fruit_seed。
长按主技能蓄力0.5～1.5秒，松手抛出灵果种子，蓄力越久射得越远；不足0.5秒取消，满蓄力后可继续按住。快速双击依次切换自动、缠藤、苦涩、腐熟、酸涩，小槽显示当前选择。自动在命中时按目标状态确定敌方果实；手动固定所选果实；友方始终按交战状态与血量动态获得急迫、迅捷、治疗或黄心。命中后生根1秒，此后每1.25秒结果。每个目标所有施法者共用总计3层，同种果实分别计层、不同果实并存，超出时替换最早的一层；各层独立持续，交战5秒、未交战15秒。同种状态取最高等级，治疗与黄心不随层数翻倍。敌方果实提供缓慢、虚弱、发光或中毒，寄生期间目标受到的治疗减少50%；对非玩家敌人的减益额外提高1级。成功投出消耗1点种子量并冷却1秒；双生种荚消耗2点、冷却2秒。未命中保留落地种子圈，不返还消耗与冷却。选择在重登和死亡重生后保留，切换形态后恢复自动。
cooldown：20


来源：data/ssc_addon/powers/form_bat_parasitic_fruit_parasitic_seed.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 灵果催生 ssc_addon:form_bat_parasitic_fruit_plant_growth

能力 ID：ssc_addon:form_bat_parasitic_fruit_plant_growth；类型：ssc_addon:fruit_bat_plant_growth。
形态被动：每秒对身周 5 格半径内的每株农作物有 5% 概率促使其再生长一次。


来源：data/ssc_addon/powers/form_bat_parasitic_fruit_plant_growth.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_bat_parasitic_fruit_seed_eat ssc_addon:form_bat_parasitic_fruit_seed_eat

能力 ID：ssc_addon:form_bat_parasitic_fruit_seed_eat；类型：shape-shifter-curse:custom_edible。

saturation_modifier：0.0
always_edible：true


来源：data/ssc_addon/powers/form_bat_parasitic_fruit_seed_eat.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 种子量 ssc_addon:form_bat_parasitic_fruit_seed_energy

能力 ID：ssc_addon:form_bat_parasitic_fruit_seed_energy；类型：apoli:resource。
寄生果蝠形态专属能量。上限 10，两个主动技能每次释放消耗 1 点，能量不足时无法释放。潜行下右键主手原版种子可消耗 1 个种子立即回复 1 点能量，同时能量每 5 秒自然回复 1 点。
min：0
max：10
start_value：10


来源：data/ssc_addon/powers/form_bat_parasitic_fruit_seed_energy.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 种子量恢复 ssc_addon:form_bat_parasitic_fruit_seed_regen

能力 ID：ssc_addon:form_bat_parasitic_fruit_seed_regen；类型：apoli:action_over_time。
每 5 秒回复 1 点种子量，吊顶以 10 点为上限。
condition：{"type":"apoli:constant","value":false}


来源：data/ssc_addon/powers/form_bat_parasitic_fruit_seed_regen.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 感染孢子弹 ssc_addon:form_bat_parasitic_fruit_spore_bomb

能力 ID：ssc_addon:form_bat_parasitic_fruit_spore_bomb；类型：ssc_addon:parasitic_spore_bomb。
投出一颗爆炸种子，命中方块或生物时无伤害爆炸并释放孢子。爆炸 4 格内：受白名单保护的友方在感染期间持续回复生命，其余生物则被感染——感染持续 10 秒，期间以中毒节奏周期扣血（约每 1.25 秒 1 点），无法以饱食度恢复血量，造成的所有伤害减少 15%；被感染目标 1.5 格内的非白名单生物会被传染，剩余时间继承自当前感染源。落地时还会在地面留下一团直径 4 格、持续 10 秒的毒雾云：进入云中的非白名单生物会按云的剩余时间被感染（已感染者不再重复感染），友方进入则获得治疗孢子；悦灵的「净化」可清除感染并驱散毒雾云。冷却 1 秒，消耗 1 点种子量。 对非白名单非玩家生物施加的中毒等级提高 1 级。
cooldown：20


来源：data/ssc_addon/powers/form_bat_parasitic_fruit_spore_bomb.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_empower_state ssc_addon:form_empower_state

能力 ID：ssc_addon:form_empower_state；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_empower_state.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 暗影尖啸 ssc_addon:form_fallen_allay_sp_active_scream

能力 ID：ssc_addon:form_fallen_allay_sp_active_scream；类型：apoli:multiple。
蓄力1秒后高亮25格半径内所有非白名单生物并击落所有飞行物。高亮持续8秒，全体玩家可见。20秒CD。 对非白名单非玩家生物的发光持续 16 秒；标记期间，其对你造成的伤害减少 25%，你对其造成的伤害额外增加 25%。


来源：data/ssc_addon/powers/form_fallen_allay_sp_active_scream.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 召唤恼鬼 ssc_addon:form_fallen_allay_sp_active_vex

能力 ID：ssc_addon:form_fallen_allay_sp_active_vex；类型：apoli:multiple。
召唤两个恼鬼为你作战。恼鬼会优先攻击被标记的目标和非白名单玩家，存活35秒。全部死亡后进入20秒CD。


来源：data/ssc_addon/powers/form_fallen_allay_sp_active_vex.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 仇恨标记 ssc_addon:form_fallen_allay_sp_attack_mark

能力 ID：ssc_addon:form_fallen_allay_sp_attack_mark；类型：apoli:multiple。
攻击或被攻击时，目标/攻击者会被标记发光10秒，恼鬼会优先攻击被标记的目标。


来源：data/ssc_addon/powers/form_fallen_allay_sp_attack_mark.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 嗜肉食性 ssc_addon:form_fallen_allay_sp_cooked_meat_only

能力 ID：ssc_addon:form_fallen_allay_sp_cooked_meat_only；类型：apoli:prevent_item_use。
你只能食用熟肉，其他食物对你来说难以下咽。
condition：{"type":"ssc_addon:food_habit_enabled"}


来源：data/ssc_addon/powers/form_fallen_allay_sp_cooked_meat_only.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 焰灵体质 ssc_addon:form_fallen_allay_sp_fire_immune

能力 ID：ssc_addon:form_fallen_allay_sp_fire_immune；类型：apoli:invulnerability。
作为堕落的灵体，你对火焰伤害完全免疫。


来源：data/ssc_addon/powers/form_fallen_allay_sp_fire_immune.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 暗影利刃 ssc_addon:form_fallen_allay_sp_melee_damage_up

能力 ID：ssc_addon:form_fallen_allay_sp_melee_damage_up；类型：apoli:modify_damage_dealt。
手持铁质及以上武器时，近战攻击伤害提高2点。空手或低级武器不生效。
modifier：{"operation":"addition","value":2.0}


来源：data/ssc_addon/powers/form_fallen_allay_sp_melee_damage_up.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 劫掠阵营 ssc_addon:form_fallen_allay_sp_raid_faction

能力 ID：ssc_addon:form_fallen_allay_sp_raid_faction；类型：apoli:multiple。
你归属于劫掠阵营，劫掠者不会攻击你，你也无法攻击劫掠阵营的生物。你的存在会吓跑附近的村民。


来源：data/ssc_addon/powers/form_fallen_allay_sp_raid_faction.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 咒息连锁 ssc_addon:form_fallen_allay_sp_spell_chain

能力 ID：ssc_addon:form_fallen_allay_sp_spell_chain；类型：apoli:simple。
直接诅咒法术命中后，将相同效果连锁给原目标5格内最近且可见的另一非白名单敌人。包含诅咒标记和恐惧低语；整次施法最多一个额外目标，不递归连锁，不重复选原有目标。腐蚀之雾等自身范围持续效果不触发。实际连锁成功后，追加本次实际崩解度消耗的15%，整次最多一次。原有诅咒延时、噬咒、原生技能、Perk和饰品增强保留。


来源：data/ssc_addon/powers/form_fallen_allay_sp_spell_chain.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_barehand_attack_range ssc_addon:form_familiar_fox_mancianima_barehand_attack_range

能力 ID：ssc_addon:form_familiar_fox_mancianima_barehand_attack_range；类型：apoli:conditioned_attribute。

tick_rate：5
condition：{"type":"apoli:equipped_item","equipment_slot":"mainhand","item_condition":{"type":"apoli:empty"},"inverted":true}
modifier：{"attribute":"reach-entity-attributes:attack_range","operation":"multiply_total","value":0.2,"name":"Mancianima Bare Hand Attack Range Up"}


来源：data/ssc_addon/powers/form_familiar_fox_mancianima_barehand_attack_range.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_contract_mark ssc_addon:form_familiar_fox_mancianima_contract_mark

能力 ID：ssc_addon:form_familiar_fox_mancianima_contract_mark；类型：ssc_addon:fail_aware_active_self。

cooldown：100


来源：data/ssc_addon/powers/form_familiar_fox_mancianima_contract_mark.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_glow_crosshair ssc_addon:form_familiar_fox_mancianima_glow_crosshair

能力 ID：ssc_addon:form_familiar_fox_mancianima_glow_crosshair；类型：apoli:entity_glow。



来源：data/ssc_addon/powers/form_familiar_fox_mancianima_glow_crosshair.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_glow_in_range ssc_addon:form_familiar_fox_mancianima_glow_in_range

能力 ID：ssc_addon:form_familiar_fox_mancianima_glow_in_range；类型：apoli:entity_glow。



来源：data/ssc_addon/powers/form_familiar_fox_mancianima_glow_in_range.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_glow_orange ssc_addon:form_familiar_fox_mancianima_glow_orange

能力 ID：ssc_addon:form_familiar_fox_mancianima_glow_orange；类型：apoli:entity_glow。



来源：data/ssc_addon/powers/form_familiar_fox_mancianima_glow_orange.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_glow_red ssc_addon:form_familiar_fox_mancianima_glow_red

能力 ID：ssc_addon:form_familiar_fox_mancianima_glow_red；类型：apoli:entity_glow。



来源：data/ssc_addon/powers/form_familiar_fox_mancianima_glow_red.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_glow_yellow ssc_addon:form_familiar_fox_mancianima_glow_yellow

能力 ID：ssc_addon:form_familiar_fox_mancianima_glow_yellow；类型：apoli:entity_glow。



来源：data/ssc_addon/powers/form_familiar_fox_mancianima_glow_yellow.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_init_mana ssc_addon:form_familiar_fox_mancianima_init_mana

能力 ID：ssc_addon:form_familiar_fox_mancianima_init_mana；类型：apoli:action_on_callback。



来源：data/ssc_addon/powers/form_familiar_fox_mancianima_init_mana.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_mana ssc_addon:form_familiar_fox_mancianima_mana

能力 ID：ssc_addon:form_familiar_fox_mancianima_mana；类型：shape-shifter-curse:mana_type_power。



来源：data/ssc_addon/powers/form_familiar_fox_mancianima_mana.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_mana_regen ssc_addon:form_familiar_fox_mancianima_mana_regen

能力 ID：ssc_addon:form_familiar_fox_mancianima_mana_regen；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_familiar_fox_mancianima_mana_regen.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_no_buff_effect ssc_addon:form_familiar_fox_mancianima_no_buff_effect

能力 ID：ssc_addon:form_familiar_fox_mancianima_no_buff_effect；类型：apoli:effect_immunity。



来源：data/ssc_addon/powers/form_familiar_fox_mancianima_no_buff_effect.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_soul_teleport ssc_addon:form_familiar_fox_mancianima_soul_teleport

能力 ID：ssc_addon:form_familiar_fox_mancianima_soul_teleport；类型：ssc_addon:fail_aware_active_self。

cooldown：70


来源：data/ssc_addon/powers/form_familiar_fox_mancianima_soul_teleport.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_villager_drain ssc_addon:form_familiar_fox_mancianima_villager_drain

能力 ID：ssc_addon:form_familiar_fox_mancianima_villager_drain；类型：apoli:action_on_entity_use。



来源：data/ssc_addon/powers/form_familiar_fox_mancianima_villager_drain.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_villager_drain_cd ssc_addon:form_familiar_fox_mancianima_villager_drain_cd

能力 ID：ssc_addon:form_familiar_fox_mancianima_villager_drain_cd；类型：apoli:resource。

min：0
max：60
start_value：0


来源：data/ssc_addon/powers/form_familiar_fox_mancianima_villager_drain_cd.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_villager_drain_cd_tick ssc_addon:form_familiar_fox_mancianima_villager_drain_cd_tick

能力 ID：ssc_addon:form_familiar_fox_mancianima_villager_drain_cd_tick；类型：apoli:action_over_time。

condition：{"type":"apoli:resource","resource":"ssc_addon:form_familiar_fox_mancianima_villager_drain_cd","comparison":">","compare_to":0}


来源：data/ssc_addon/powers/form_familiar_fox_mancianima_villager_drain_cd_tick.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_weapon_attack_range ssc_addon:form_familiar_fox_mancianima_weapon_attack_range

能力 ID：ssc_addon:form_familiar_fox_mancianima_weapon_attack_range；类型：apoli:conditioned_attribute。

tick_rate：5
condition：{"type":"apoli:equipped_item","equipment_slot":"mainhand","item_condition":{"type":"apoli:empty"}}
modifier：{"attribute":"reach-entity-attributes:attack_range","operation":"multiply_total","value":-0.2,"name":"Mancianima Weapon Attack Range Down"}


来源：data/ssc_addon/powers/form_familiar_fox_mancianima_weapon_attack_range.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_mancianima_weapon_attack_speed ssc_addon:form_familiar_fox_mancianima_weapon_attack_speed

能力 ID：ssc_addon:form_familiar_fox_mancianima_weapon_attack_speed；类型：apoli:conditioned_attribute。

tick_rate：5
condition：{"type":"apoli:equipped_item","equipment_slot":"mainhand","item_condition":{"type":"apoli:empty"}}
modifier：{"attribute":"minecraft:generic.attack_speed","operation":"multiply_total","value":-0.2,"name":"Mancianima Weapon Attack Speed Down"}


来源：data/ssc_addon/powers/form_familiar_fox_mancianima_weapon_attack_speed.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_red_blue_fire_ring ssc_addon:form_familiar_fox_red_blue_fire_ring

能力 ID：ssc_addon:form_familiar_fox_red_blue_fire_ring；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_familiar_fox_red_blue_fire_ring.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_red_blue_fire_ring_amulet ssc_addon:form_familiar_fox_red_blue_fire_ring_amulet

能力 ID：ssc_addon:form_familiar_fox_red_blue_fire_ring_amulet；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_familiar_fox_red_blue_fire_ring_amulet.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_red_debuffs ssc_addon:form_familiar_fox_red_debuffs

能力 ID：ssc_addon:form_familiar_fox_red_debuffs；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_familiar_fox_red_debuffs.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 狐火火球 (Red) ssc_addon:form_familiar_fox_red_fox_fire_breath

能力 ID：ssc_addon:form_familiar_fox_red_fox_fire_breath；类型：ssc_addon:familiar_skill。
消耗20点法力，向前喷射狐火火球：前12格穿透敌人造成魔法伤害并触发额外爆炸，12格后碰撞爆炸造成范围物理伤害与腰部火环连锁；发射时近身60°、4格扇形霰击。
cooldown：100
condition：{"type":"apoli:and","conditions":[{"type":"shape-shifter-curse:has_mana","mana":20},{"type":"ssc_addon:not_empowered"}]}


来源：data/ssc_addon/powers/form_familiar_fox_red_fox_fire_breath.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_red_health ssc_addon:form_familiar_fox_red_health

能力 ID：ssc_addon:form_familiar_fox_red_health；类型：apoli:attribute。

modifier：{"name":"Red familiar fox health adjustment","attribute":"minecraft:generic.max_health","value":-4.0,"operation":"addition"}


来源：data/ssc_addon/powers/form_familiar_fox_red_health.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_red_mana_regen ssc_addon:form_familiar_fox_red_mana_regen

能力 ID：ssc_addon:form_familiar_fox_red_mana_regen；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_familiar_fox_red_mana_regen.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_red_scale ssc_addon:form_familiar_fox_red_scale

能力 ID：ssc_addon:form_familiar_fox_red_scale；类型：shape-shifter-curse:scale。



来源：data/ssc_addon/powers/form_familiar_fox_red_scale.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 魔力汲取 ssc_addon:form_familiar_fox_sp_absorb

能力 ID：ssc_addon:form_familiar_fox_sp_absorb；类型：apoli:action_on_entity_use。
潜行并右击生物可汲取其生命精华：普通生物与人类会回馈大量魔力与饱食度，敌对生物则回馈少量魔力并伴随致盲、缓慢、虚弱等削弱效果。有内置冷却。
condition：{"type":"apoli:and","conditions":[{"type":"apoli:sneaking"},{"type":"apoli:resource","resource":"shape-shifter-curse:form_familiar_fox_use_entity_cooldown","comparison":"<","compare_to":1}]}


来源：data/ssc_addon/powers/form_familiar_fox_sp_absorb.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 苍蓝火环 ssc_addon:form_familiar_fox_sp_blue_fire_ring

能力 ID：ssc_addon:form_familiar_fox_sp_blue_fire_ring；类型：apoli:multiple。
需要满魔力激活。每秒消耗魔力，对周围造成伤害并点燃。激活时增强击杀回复效果。


来源：data/ssc_addon/powers/form_familiar_fox_sp_blue_fire_ring.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_sp_blue_fire_ring_amulet ssc_addon:form_familiar_fox_sp_blue_fire_ring_amulet

能力 ID：ssc_addon:form_familiar_fox_sp_blue_fire_ring_amulet；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_familiar_fox_sp_blue_fire_ring_amulet.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 灵能护幕 ssc_addon:form_familiar_fox_sp_damage_reduction

能力 ID：ssc_addon:form_familiar_fox_sp_damage_reduction；类型：apoli:modify_damage_taken。
当魔力保持在50点以上时，持续获得50%伤害减免。
condition：{"type":"shape-shifter-curse:has_mana","mana":50.0}
modifier：{"name":"High Mana Protection","operation":"multiply_total","value":-0.5}


来源：data/ssc_addon/powers/form_familiar_fox_sp_damage_reduction.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 魔力失衡 ssc_addon:form_familiar_fox_sp_debuffs

能力 ID：ssc_addon:form_familiar_fox_sp_debuffs；类型：apoli:multiple。
魔力<10%时攻击、移速、挖掘各-20%，<3%时进一步降至-60%并更易受伤。魔力见底就是折磨。


来源：data/ssc_addon/powers/form_familiar_fox_sp_debuffs.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_sp_effect_nerf ssc_addon:form_familiar_fox_sp_effect_nerf

能力 ID：ssc_addon:form_familiar_fox_sp_effect_nerf；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_familiar_fox_sp_effect_nerf.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_sp_food_down ssc_addon:form_familiar_fox_sp_food_down

能力 ID：ssc_addon:form_familiar_fox_sp_food_down；类型：apoli:modify_food。

condition：{"type":"ssc_addon:food_habit_enabled"}
food_modifier：{"name":"Decreased food points","operation":"multiply_base_multiplicative","value":-0.8}
saturation_modifier：{"name":"Decreased saturation points","operation":"multiply_base_multiplicative","value":-0.8}


来源：data/ssc_addon/powers/form_familiar_fox_sp_food_down.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 狐火吐息 ssc_addon:form_familiar_fox_sp_fox_fire_breath

能力 ID：ssc_addon:form_familiar_fox_sp_fox_fire_breath；类型：ssc_addon:familiar_skill。
消耗15点法力，向前方8格范围喷吐灵魂狐火，造成6点伤害（对非玩家生物×3）并点燃敌人5秒。
cooldown：20
condition：{"type":"apoli:and","conditions":[{"type":"shape-shifter-curse:has_mana","mana":15},{"type":"ssc_addon:not_empowered"}]}


来源：data/ssc_addon/powers/form_familiar_fox_sp_fox_fire_breath.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 满月初启 ssc_addon:form_familiar_fox_sp_init_mana

能力 ID：ssc_addon:form_familiar_fox_sp_init_mana；类型：apoli:action_on_callback。
获得形态时直接充盈至100点魔力，为后续战斗打好底色。


来源：data/ssc_addon/powers/form_familiar_fox_sp_init_mana.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 灵魂收割 ssc_addon:form_familiar_fox_sp_kill_mana

能力 ID：ssc_addon:form_familiar_fox_sp_kill_mana；类型：apoli:self_action_on_kill。
击杀目标后恢复10点魔力。


来源：data/ssc_addon/powers/form_familiar_fox_sp_kill_mana.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_sp_kill_mana_amulet ssc_addon:form_familiar_fox_sp_kill_mana_amulet

能力 ID：ssc_addon:form_familiar_fox_sp_kill_mana_amulet；类型：apoli:self_action_on_kill。

condition：{"type":"apoli:and","conditions":[{"type":"ssc_addon:has_blue_fire_amulet"},{"type":"apoli:or","conditions":[{"type":"apoli:resource","resource":"ssc_addon:form_familiar_fox_sp_blue_fire_ring_amulet_toggle_state","comparison":"==","compare_to":1},{"type":"apoli:resource","resource":"ssc_addon:form_familiar_fox_red_blue_fire_ring_amulet_toggle_state","comparison":"==","compare_to":1}]}]}


来源：data/ssc_addon/powers/form_familiar_fox_sp_kill_mana_amulet.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 灵源涌动 ssc_addon:form_familiar_fox_sp_mana_regen

能力 ID：ssc_addon:form_familiar_fox_sp_mana_regen；类型：apoli:multiple。
每0.5秒被动恢复1点魔力；释放技能消耗魔力后会暂停回复约6秒。月华在你体内缓缓回流。


来源：data/ssc_addon/powers/form_familiar_fox_sp_mana_regen.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_sp_max_mana ssc_addon:form_familiar_fox_sp_max_mana

能力 ID：ssc_addon:form_familiar_fox_sp_max_mana；类型：shape-shifter-curse:mana_attribute。



来源：data/ssc_addon/powers/form_familiar_fox_sp_max_mana.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_sp_mob_glow_in_range ssc_addon:form_familiar_fox_sp_mob_glow_in_range

能力 ID：ssc_addon:form_familiar_fox_sp_mob_glow_in_range；类型：apoli:entity_glow。



来源：data/ssc_addon/powers/form_familiar_fox_sp_mob_glow_in_range.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 灵体化身 ssc_addon:form_familiar_fox_sp_no_buff_effect

能力 ID：ssc_addon:form_familiar_fox_sp_no_buff_effect；类型：apoli:effect_immunity。
作为强大的灵体生物，你免疫中毒、饥饿、反胃等常规负面状态，且不会因为着火而受到伤害（但仍害怕灵魂火）。


来源：data/ssc_addon/powers/form_familiar_fox_sp_no_buff_effect.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Phantom Bell Effect ssc_addon:form_familiar_fox_sp_phantom_bell

能力 ID：ssc_addon:form_familiar_fox_sp_phantom_bell；类型：apoli:action_when_damage_taken。
Triggers illusion escape when health is below 2 and attacked by entities.
cooldown：1
condition：{"type":"apoli:and","conditions":[{"type":"ssc_addon:has_trinket","item":"ssc_addon:phantom_bell"},{"type":"ssc_addon:item_on_cooldown","item":"ssc_addon:phantom_bell","inverted":true},{"type":"apoli:health","comparison":"<","compare_to":4.0}]}


来源：data/ssc_addon/powers/form_familiar_fox_sp_phantom_bell.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_familiar_fox_sp_scale ssc_addon:form_familiar_fox_sp_scale

能力 ID：ssc_addon:form_familiar_fox_sp_scale；类型：shape-shifter-curse:scale。



来源：data/ssc_addon/powers/form_familiar_fox_sp_scale.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 隐匿气息 ssc_addon:form_familiar_fox_sp_visibility

能力 ID：ssc_addon:form_familiar_fox_sp_visibility；类型：apoli:simple。
你散发着如同幽灵般的气息，怪物发现你的距离减少33%。


来源：data/ssc_addon/powers/form_familiar_fox_sp_visibility.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 烙印感知 ssc_addon:form_golden_sandstorm_sp_brand_glow

能力 ID：ssc_addon:form_golden_sandstorm_sp_brand_glow；类型：apoli:multiple。
被侵蚀烙印标记的生物会发出荧光：黄色(1层)、橙色(2层)、红色(3层)、绿色(冷却)。


来源：data/ssc_addon/powers/form_golden_sandstorm_sp_brand_glow.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 反噬冲击 ssc_addon:form_golden_sandstorm_sp_counter_burst

能力 ID：ssc_addon:form_golden_sandstorm_sp_counter_burst；类型：apoli:action_when_damage_taken。
被攻击时自动触发：对周围4格内的非白名单生物造成小幅击退并附加凋零I效果（5秒）。15秒CD。
cooldown：0


来源：data/ssc_addon/powers/form_golden_sandstorm_sp_counter_burst.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_golden_sandstorm_sp_counter_burst_cd ssc_addon:form_golden_sandstorm_sp_counter_burst_cd

能力 ID：ssc_addon:form_golden_sandstorm_sp_counter_burst_cd；类型：apoli:resource。

min：0
max：300
start_value：0


来源：data/ssc_addon/powers/form_golden_sandstorm_sp_counter_burst_cd.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_golden_sandstorm_sp_counter_burst_cd_tick ssc_addon:form_golden_sandstorm_sp_counter_burst_cd_tick

能力 ID：ssc_addon:form_golden_sandstorm_sp_counter_burst_cd_tick；类型：apoli:action_over_time。

condition：{"type":"apoli:resource","resource":"ssc_addon:form_golden_sandstorm_sp_counter_burst_cd","comparison":">","compare_to":0}


来源：data/ssc_addon/powers/form_golden_sandstorm_sp_counter_burst_cd_tick.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 引爆标记 ssc_addon:form_golden_sandstorm_sp_erosion_brand

能力 ID：ssc_addon:form_golden_sandstorm_sp_erosion_brand；类型：ssc_addon:fail_aware_active_self。
未潜行时按次要技能键，引爆当前维度内由你施加的非绿色侵蚀烙印，对非白名单目标造成其当前生命值20%的伤害（上限20点）。3层目标先触发被动爆发再引爆；只要成功引爆至少一个目标，你就回复一次已损生命值的20%。目标进入绿色状态10秒，其中前5秒无法重新叠层。冷却10秒；没有可引爆目标时不进入冷却。

法术直接命中或成功施加负面状态也能叠加侵蚀烙印，同次施法对同一目标最多触发一次。近战和法术共用翻倍的叠印间隔：默认2秒，装备蚀沙棱晶时为2.6秒。满3层后的再次命中也要等间隔结束才能触发原被动爆发。原引爆、绿色冷却、回血、法术亲和、Perk和饰品保留；烙印爆发、原生技能及毒伤等持续伤害不循环触发本法术联动。
cooldown：200
condition：{"type":"apoli:sneaking","inverted":true}


来源：data/ssc_addon/powers/form_golden_sandstorm_sp_erosion_brand.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 侵蚀烙印 ssc_addon:form_golden_sandstorm_sp_erosion_brand_hit

能力 ID：ssc_addon:form_golden_sandstorm_sp_erosion_brand_hit；类型：apoli:action_on_hit。
近战及法术命中叠加侵蚀烙印（共享间隔，每2秒最多1层，最多3层，持续10秒）。3层满后继续攻击触发被动爆发：造成目标20%当前生命值伤害（上限20），自愈10%最大生命值，目标进入5秒叠层冷却（绿色标志持续10秒）。近战叠标记不受白名单限制，但扩散叠标记受白名单保护。

法术直接命中或成功施加负面状态也能叠加侵蚀烙印，同次施法对同一目标最多触发一次。近战和法术共用翻倍的叠印间隔：默认2秒，装备蚀沙棱晶时为2.6秒。满3层后的再次命中也要等间隔结束才能触发原被动爆发。原引爆、绿色冷却、回血、法术亲和、Perk和饰品保留；烙印爆发、原生技能及毒伤等持续伤害不循环触发本法术联动。


来源：data/ssc_addon/powers/form_golden_sandstorm_sp_erosion_brand_hit.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 凋零体质 ssc_addon:form_golden_sandstorm_sp_immunity

能力 ID：ssc_addon:form_golden_sandstorm_sp_immunity；类型：apoli:effect_immunity。
免疫凋零、失明、沙盲和生命恢复效果，无法通过饱食度自然回血。你施加的凋零每次造成伤害时回复1点生命，亲手击杀回复4点生命，冥狼替你击杀回复3点生命。另有被动恢复：交战时每6秒回复1点生命，脱战时每10秒回复1点生命。侵蚀烙印的爆发与引爆也可治疗自己。以上为默认数值。


来源：data/ssc_addon/powers/form_golden_sandstorm_sp_immunity.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 咒蚀烙印 ssc_addon:form_golden_sandstorm_sp_spell_brand

能力 ID：ssc_addon:form_golden_sandstorm_sp_spell_brand；类型：apoli:simple。
法术直接命中或成功施加负面状态也能叠加侵蚀烙印，同次施法对同一目标最多触发一次。近战和法术共用翻倍的叠印间隔：默认2秒，装备蚀沙棱晶时为2.6秒。满3层后的再次命中也要等间隔结束才能触发原被动爆发。原引爆、绿色冷却、回血、法术亲和、Perk和饰品保留；烙印爆发、原生技能及毒伤等持续伤害不循环触发本法术联动。


来源：data/ssc_addon/powers/form_golden_sandstorm_sp_spell_brand.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 凋零金沙 ssc_addon:form_golden_sandstorm_sp_wither_sand

能力 ID：ssc_addon:form_golden_sandstorm_sp_wither_sand；类型：ssc_addon:fail_aware_active_self。
未潜行时按主要技能键，蓄力1秒后释放半径15格的金沙风暴，对非白名单生物施加沙盲3秒并叠加1层侵蚀烙印。蓄力期间移动速度降低50%，受到伤害会打断蓄力并进入7秒冷却；成功释放后冷却26秒。
cooldown：520
condition：{"type":"apoli:sneaking","inverted":true}


来源：data/ssc_addon/powers/form_golden_sandstorm_sp_wither_sand.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 击杀赋能 ssc_addon:form_kill_empower

能力 ID：ssc_addon:form_kill_empower；类型：apoli:simple。
正常火环或正常次要技能（火球／吐息）击杀非白名单生物后，获得持续10秒的赋能，无独立冷却。每次赋能只能无视冷却与魔力免费释放一次主要或次要技能，二选一；持有期间不叠加、不刷新。赋能火环持续期间仍可使用正常次要技能。赋能技能及其灼烧不会触发新赋能。


来源：data/ssc_addon/powers/form_kill_empower.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_mancianima_iframes ssc_addon:form_mancianima_iframes

能力 ID：ssc_addon:form_mancianima_iframes；类型：apoli:resource。

min：0
max：40
start_value：0


来源：data/ssc_addon/powers/form_mancianima_iframes.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_mancianima_iframes_tick ssc_addon:form_mancianima_iframes_tick

能力 ID：ssc_addon:form_mancianima_iframes_tick；类型：apoli:action_over_time。

condition：{"type":"apoli:resource","resource":"ssc_addon:form_mancianima_iframes","comparison":">","compare_to":0}


来源：data/ssc_addon/powers/form_mancianima_iframes_tick.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_mancianima_link_cd ssc_addon:form_mancianima_link_cd

能力 ID：ssc_addon:form_mancianima_link_cd；类型：apoli:resource。

min：0
max：2147483647
start_value：0


来源：data/ssc_addon/powers/form_mancianima_link_cd.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_mancianima_link_cd_tick ssc_addon:form_mancianima_link_cd_tick

能力 ID：ssc_addon:form_mancianima_link_cd_tick；类型：apoli:action_over_time。

condition：{"type":"apoli:resource","resource":"ssc_addon:form_mancianima_link_cd","comparison":">","compare_to":0}


来源：data/ssc_addon/powers/form_mancianima_link_cd_tick.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_mancianima_resistance ssc_addon:form_mancianima_resistance

能力 ID：ssc_addon:form_mancianima_resistance；类型：apoli:resource。

min：0
max：2
start_value：2


来源：data/ssc_addon/powers/form_mancianima_resistance.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_ocelot_fiber_ball_plus_trinket ssc_addon:form_ocelot_fiber_ball_plus_trinket

能力 ID：ssc_addon:form_ocelot_fiber_ball_plus_trinket；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_ocelot_fiber_ball_plus_trinket.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 舍身爆炸 ssc_addon:form_ocelot_nova_charge

能力 ID：ssc_addon:form_ocelot_nova_charge；类型：ssc_addon:fail_aware_active_self。
蓄力 5 秒后自爆并消耗 1 条命：蓄力期间减速 70%、获得抗性提升 III（5 秒）、暂时无法疾跑。半径 5 格内造成 50 点致命伤害，随距离衰减至半径 12 格，不破坏方块、无友伤。冷却 30 秒。 对非白名单非玩家生物的近距离基础伤害为 100 点，保留距离衰减。
cooldown：600


来源：data/ssc_addon/powers/form_ocelot_nova_charge.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_ocelot_nova_charging ssc_addon:form_ocelot_nova_charging

能力 ID：ssc_addon:form_ocelot_nova_charging；类型：apoli:resource。

min：0
max：1
start_value：0


来源：data/ssc_addon/powers/form_ocelot_nova_charging.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_ocelot_nova_health_reduction ssc_addon:form_ocelot_nova_health_reduction

能力 ID：ssc_addon:form_ocelot_nova_health_reduction；类型：apoli:attribute。

modifier：{"name":"Nova extra health reduction","attribute":"minecraft:generic.max_health","value":-2.0,"operation":"addition"}


来源：data/ssc_addon/powers/form_ocelot_nova_health_reduction.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 灵跃闪身 ssc_addon:form_ocelot_nova_leap

能力 ID：ssc_addon:form_ocelot_nova_leap；类型：ssc_addon:fail_aware_active_self。
朝准星方向跳冲（空中可用），可连用两次，两次间隔最多 5 秒；每次使用增加 20% 闪避（持续 3 秒）。冷却 10 秒；只用一次且超过窗口期后进入 6 秒冷却。闪避：有几率完全免疫一次近战或远程伤害，不受伤也不被击退。
cooldown：200


来源：data/ssc_addon/powers/form_ocelot_nova_leap.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 九命 ssc_addon:form_ocelot_nova_nine_lives

能力 ID：ssc_addon:form_ocelot_nova_nine_lives；类型：apoli:resource。
猫有九条命。被致命伤害击倒时自动消耗 1 条命原地复活：恢复 6 点生命、获得 6 颗黄心护盾（30 秒）、1 秒无敌；随后 3 秒内再被击倒将真正死亡。命数上限 8，脱离战斗后每 20 秒回复 1 条命；真正死亡并重生后回满 8 条命。你天生拥有 15% 基础闪避（可完全免疫一次伤害）。
min：0
max：8
start_value：8


来源：data/ssc_addon/powers/form_ocelot_nova_nine_lives.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 九命余响 ssc_addon:form_ocelot_nova_quick_casting

能力 ID：ssc_addon:form_ocelot_nova_quick_casting；类型：apoli:simple。
九命成功复活后的5秒内，法术跳过前置蓄力；有不可打断阶段的法术从该阶段开始，演出保持原速。增益期间起手的法术保留本次时长；普通死亡重生不触发，法术消耗、冷却和失败规则不变。


来源：data/ssc_addon/powers/form_ocelot_nova_quick_casting.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_ocelot_wind_spirit_claw_buff ssc_addon:form_ocelot_wind_spirit_claw_buff

能力 ID：ssc_addon:form_ocelot_wind_spirit_claw_buff；类型：ssc_addon:fail_aware_active_self。

cooldown：40


来源：data/ssc_addon/powers/form_ocelot_wind_spirit_claw_buff.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 风行施法 ssc_addon:form_ocelot_wind_spirit_mobile_casting

能力 ID：ssc_addon:form_ocelot_wind_spirit_mobile_casting；类型：apoli:simple。
蓄力时可以按正常步行速度的30%移动，不受法术原有禁动和蓄力位移限制。进入不可打断阶段前，普通疾跑、潜行键触发的奔跑或使用形态技能会中断施法；进入后禁用这些奔跑和形态技能，仍可步行。有锁定目标或落点的法术超过有效射程的1.5倍时仍会强制失败。原有消耗、冷却和空间亲和保留。


来源：data/ssc_addon/powers/form_ocelot_wind_spirit_mobile_casting.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_ocelot_wind_spirit_wind_dash ssc_addon:form_ocelot_wind_spirit_wind_dash

能力 ID：ssc_addon:form_ocelot_wind_spirit_wind_dash；类型：ssc_addon:fail_aware_active_self。

cooldown：240


来源：data/ssc_addon/powers/form_ocelot_wind_spirit_wind_dash.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 霜寒代谢 ssc_addon:form_snow_fox_frostspine_cold_metabolism

能力 ID：ssc_addon:form_snow_fox_frostspine_cold_metabolism；类型：apoli:action_over_time。
身处寒冷生物群系（生物群系温度低于0.2）或站立在细雪上时，每3秒恢复1点生命（技能冷却中暂停恢复）。
condition：{"type":"apoli:and","conditions":[{"type":"apoli:or","conditions":[{"type":"apoli:biome","condition":{"type":"apoli:temperature","comparison":"<","compare_to":0.2}},{"type":"apoli:on_block","block_condition":{"type":"apoli:block","block":"minecraft:powder_snow"}}]},{"type":"ssc_addon:skill_ready","power":"ssc_addon:form_snow_fox_frostspine_frost_spike"}]}


来源：data/ssc_addon/powers/form_snow_fox_frostspine_cold_metabolism.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 凝棘 ssc_addon:form_snow_fox_frostspine_frost_forge

能力 ID：ssc_addon:form_snow_fox_frostspine_frost_forge；类型：apoli:simple。
需先用主要技能凝聚环绕冰锥。长按次要技能键，每1秒消耗1根冰锥强化头顶冰锥，松开后发射。蓄力时移速降至10%，不能同时凝聚普通冰锥；未消耗冰锥就松开会取消。


来源：data/ssc_addon/powers/form_snow_fox_frostspine_frost_forge.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 冰刺 ssc_addon:form_snow_fox_frostspine_frost_spike

能力 ID：ssc_addon:form_snow_fox_frostspine_frost_spike；类型：ssc_addon:fail_aware_active_self。
长按主要技能键，每1.2秒凝聚1根环绕冰锥，最多5根，每根存在60秒；满额时替换最旧的一根。点按主要技能键依次发射冰锥，发射间隔0.2秒。
cooldown：4


来源：data/ssc_addon/powers/form_snow_fox_frostspine_frost_spike.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 寒棘供能 ssc_addon:form_snow_fox_frostspine_ice_catalysis

能力 ID：ssc_addon:form_snow_fox_frostspine_ice_catalysis；类型：apoli:simple。
施放冰系法术时消耗身上环绕冰锥的寿命，降低本次崩解度增长。默认每根消耗18秒寿命、减耗5%，5根合计25%。剩余寿命不足18秒也提供完整减耗，随后碎裂并使周围结冰；中断不返还已消耗的寿命。


来源：data/ssc_addon/powers/form_snow_fox_frostspine_ice_catalysis.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 冰雪疾行 ssc_addon:form_snow_fox_frostspine_snow_stride

能力 ID：ssc_addon:form_snow_fox_frostspine_snow_stride；类型：apoli:conditioned_attribute。
在冰、雪与细雪上移动速度提升15%。
tick_rate：4
condition：{"type":"apoli:on_block","block_condition":{"type":"apoli:or","conditions":[{"type":"apoli:in_tag","tag":"minecraft:ice"},{"type":"apoli:in_tag","tag":"minecraft:snow"},{"type":"apoli:block","block":"minecraft:powder_snow"}]}}
modifier：{"attribute":"minecraft:generic.movement_speed","operation":"multiply_total","value":0.15}


来源：data/ssc_addon/powers/form_snow_fox_frostspine_snow_stride.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_snow_fox_sp_cold_strength ssc_addon:form_snow_fox_sp_cold_strength

能力 ID：ssc_addon:form_snow_fox_sp_cold_strength；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_snow_fox_sp_cold_strength.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_snow_fox_sp_form_speed ssc_addon:form_snow_fox_sp_form_speed

能力 ID：ssc_addon:form_snow_fox_sp_form_speed；类型：ssc_addon:snow_fox_sp_form_speed。



来源：data/ssc_addon/powers/form_snow_fox_sp_form_speed.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_snow_fox_sp_frost_pawglove_warning ssc_addon:form_snow_fox_sp_frost_pawglove_warning

能力 ID：ssc_addon:form_snow_fox_sp_frost_pawglove_warning；类型：apoli:action_over_time。

condition：{"type":"ssc_addon:has_trinket","item":"shape-shifter-curse:frost_pawglove"}


来源：data/ssc_addon/powers/form_snow_fox_sp_frost_pawglove_warning.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_snow_fox_sp_frost_regen ssc_addon:form_snow_fox_sp_frost_regen

能力 ID：ssc_addon:form_snow_fox_sp_frost_regen；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_snow_fox_sp_frost_regen.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_snow_fox_sp_frost_shield ssc_addon:form_snow_fox_sp_frost_shield

能力 ID：ssc_addon:form_snow_fox_sp_frost_shield；类型：apoli:modify_damage_taken。

condition：{"type":"apoli:resource","resource":"ssc_addon:form_snow_fox_sp_resource","comparison":">=","compare_to":20}
modifier：{"operation":"multiply_total","value":-0.5}


来源：data/ssc_addon/powers/form_snow_fox_sp_frost_shield.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_snow_fox_sp_frost_shield_visual ssc_addon:form_snow_fox_sp_frost_shield_visual

能力 ID：ssc_addon:form_snow_fox_sp_frost_shield_visual；类型：apoli:action_over_time。

condition：{"type":"apoli:resource","resource":"ssc_addon:form_snow_fox_sp_resource","comparison":">=","compare_to":20}


来源：data/ssc_addon/powers/form_snow_fox_sp_frost_shield_visual.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_snow_fox_sp_gain_cooldown ssc_addon:form_snow_fox_sp_gain_cooldown

能力 ID：ssc_addon:form_snow_fox_sp_gain_cooldown；类型：apoli:resource。

min：0
max：300
start_value：0


来源：data/ssc_addon/powers/form_snow_fox_sp_gain_cooldown.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_snow_fox_sp_gain_cooldown_tick ssc_addon:form_snow_fox_sp_gain_cooldown_tick

能力 ID：ssc_addon:form_snow_fox_sp_gain_cooldown_tick；类型：apoli:action_over_time。



来源：data/ssc_addon/powers/form_snow_fox_sp_gain_cooldown_tick.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_snow_fox_sp_health ssc_addon:form_snow_fox_sp_health

能力 ID：ssc_addon:form_snow_fox_sp_health；类型：apoli:attribute。

modifier：{"name":"SP Snow Fox Health","attribute":"minecraft:generic.max_health","value":-8.0,"operation":"addition"}


来源：data/ssc_addon/powers/form_snow_fox_sp_health.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_snow_fox_sp_hot_weakness ssc_addon:form_snow_fox_sp_hot_weakness

能力 ID：ssc_addon:form_snow_fox_sp_hot_weakness；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_snow_fox_sp_hot_weakness.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 冰系预构 ssc_addon:form_snow_fox_sp_ice_preparation

能力 ID：ssc_addon:form_snow_fox_sp_ice_preparation；类型：apoli:simple。
原生寒霜技能成功命中后，短时间内下一次冰系法术减少崩解度增长。默认3秒内减耗15%；重复命中刷新时限，不叠层。正式开始冰系施法时消费，中断不返还。


来源：data/ssc_addon/powers/form_snow_fox_sp_ice_preparation.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_snow_fox_sp_init_mana ssc_addon:form_snow_fox_sp_init_mana

能力 ID：ssc_addon:form_snow_fox_sp_init_mana；类型：apoli:action_on_callback。



来源：data/ssc_addon/powers/form_snow_fox_sp_init_mana.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 雪刺冲刺 ssc_addon:form_snow_fox_sp_melee_primary

能力 ID：ssc_addon:form_snow_fox_sp_melee_primary；类型：ssc_addon:fail_aware_active_self。
向准星方向冲刺8格，碰撞敌人造成6点魔法伤害并施加霜凝效果3秒。消耗15点霜寒值，冷却6秒。
cooldown：120
condition：{"type":"apoli:and","conditions":[{"type":"apoli:resource","resource":"ssc_addon:form_snow_fox_sp_switch_state","comparison":"==","compare_to":0},{"type":"apoli:sneaking","inverted":true}]}


来源：data/ssc_addon/powers/form_snow_fox_sp_melee_primary.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 瞬移攻击 ssc_addon:form_snow_fox_sp_melee_secondary

能力 ID：ssc_addon:form_snow_fox_sp_melee_secondary；类型：ssc_addon:fail_aware_active_self。
瞬移到10格范围内最多3个敌人身后攻击，造成6点伤害（霜凝状态+3点魔法伤害），技能期间受伤减少65%。消耗30点霜寒值，冷却20秒。
cooldown：400
condition：{"type":"apoli:and","conditions":[{"type":"apoli:resource","resource":"ssc_addon:form_snow_fox_sp_switch_state","comparison":"==","compare_to":0},{"type":"apoli:sneaking","inverted":true}]}


来源：data/ssc_addon/powers/form_snow_fox_sp_melee_secondary.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_snow_fox_sp_no_slip ssc_addon:form_snow_fox_sp_no_slip

能力 ID：ssc_addon:form_snow_fox_sp_no_slip；类型：shape-shifter-curse:conditioned_modify_slipperiness。

modifier：-0.38


来源：data/ssc_addon/powers/form_snow_fox_sp_no_slip.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 法术冰球 ssc_addon:form_snow_fox_sp_ranged_primary

能力 ID：ssc_addon:form_snow_fox_sp_ranged_primary；类型：ssc_addon:fail_aware_active_self。
发射无下坠冰球，飞行速度10b/s，最多飞行25格。命中施加霜降效果4秒（移速-30%）。消耗15点霜寒值，冷却5秒。
cooldown：100
condition：{"type":"apoli:and","conditions":[{"type":"apoli:resource","resource":"ssc_addon:form_snow_fox_sp_switch_state","comparison":"==","compare_to":1},{"type":"apoli:sneaking","inverted":true}]}


来源：data/ssc_addon/powers/form_snow_fox_sp_ranged_primary.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 冰风暴 ssc_addon:form_snow_fox_sp_ranged_secondary

能力 ID：ssc_addon:form_snow_fox_sp_ranged_secondary；类型：ssc_addon:fail_aware_active_self。
1.5秒蓄力后在准星位置释放冰风暴，持续10秒，每秒2点魔法伤害，吸附6格内敌人。消耗30点霜寒值，冷却30秒。
cooldown：600
condition：{"type":"apoli:and","conditions":[{"type":"apoli:resource","resource":"ssc_addon:form_snow_fox_sp_switch_state","comparison":"==","compare_to":1},{"type":"apoli:sneaking","inverted":true}]}


来源：data/ssc_addon/powers/form_snow_fox_sp_ranged_secondary.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_snow_fox_sp_resource ssc_addon:form_snow_fox_sp_resource

能力 ID：ssc_addon:form_snow_fox_sp_resource；类型：apoli:resource。

min：0
max：100
start_value：0


来源：data/ssc_addon/powers/form_snow_fox_sp_resource.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_snow_fox_sp_switch_state ssc_addon:form_snow_fox_sp_switch_state

能力 ID：ssc_addon:form_snow_fox_sp_switch_state；类型：apoli:resource。

min：0
max：1
start_value：0


来源：data/ssc_addon/powers/form_snow_fox_sp_switch_state.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_snow_fox_sp_toggle ssc_addon:form_snow_fox_sp_toggle

能力 ID：ssc_addon:form_snow_fox_sp_toggle；类型：ssc_addon:fail_aware_active_self。

cooldown：100
condition：{"type":"apoli:sneaking"}


来源：data/ssc_addon/powers/form_snow_fox_sp_toggle.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_sp_primary_cd ssc_addon:form_sp_primary_cd

能力 ID：ssc_addon:form_sp_primary_cd；类型：apoli:resource。

min：0
max：1200
start_value：0


来源：data/ssc_addon/powers/form_sp_primary_cd.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_sp_primary_cd_tick ssc_addon:form_sp_primary_cd_tick

能力 ID：ssc_addon:form_sp_primary_cd_tick；类型：apoli:action_over_time。

condition：{"type":"apoli:resource","resource":"ssc_addon:form_sp_primary_cd","comparison":">","compare_to":0}


来源：data/ssc_addon/powers/form_sp_primary_cd_tick.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_sp_secondary_cd ssc_addon:form_sp_secondary_cd

能力 ID：ssc_addon:form_sp_secondary_cd；类型：apoli:resource。

min：0
max：1200
start_value：0


来源：data/ssc_addon/powers/form_sp_secondary_cd.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_sp_secondary_cd_tick ssc_addon:form_sp_secondary_cd_tick

能力 ID：ssc_addon:form_sp_secondary_cd_tick；类型：apoli:action_over_time。

condition：{"type":"apoli:resource","resource":"ssc_addon:form_sp_secondary_cd","comparison":">","compare_to":0}


来源：data/ssc_addon/powers/form_sp_secondary_cd_tick.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 茧化猎手 ssc_addon:form_spider_moon_weaver_cocooned_prey

能力 ID：ssc_addon:form_spider_moon_weaver_cocooned_prey；类型：apoli:modify_damage_dealt。
近身攻击被你裹茧（完全无法动弹）的目标时，造成的伤害提高 15%。与攻击茧化目标回复蛛丝法力的本能相辅相成。 你对裹茧中的非白名单非玩家生物额外造成 25% 伤害，可与原有增伤叠加。
modifier：{"operation":"multiply_total","value":0.15,"name":"Moon Weaver Cocooned Prey Bonus"}


来源：data/ssc_addon/powers/form_spider_moon_weaver_cocooned_prey.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 月毒侵蚀 ssc_addon:form_spider_moon_weaver_moon_poison

能力 ID：ssc_addon:form_spider_moon_weaver_moon_poison；类型：apoli:simple。
被你的蛛网缠身或裹茧状态所困的敌人，将不断受到月毒侵蚀、持续中毒（中毒 I）。蜘蛛类与悦灵系免疫。


来源：data/ssc_addon/powers/form_spider_moon_weaver_moon_poison.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 咒丝织法 ssc_addon:form_spider_moon_weaver_spell_weave

能力 ID：ssc_addon:form_spider_moon_weaver_spell_weave；类型：apoli:simple。
投射物法术整次消耗8点蛛丝能量：落地留下约3×3蛛网膜，60～90秒消失；直接有效命中不铺网，有15%概率完整裹茧（生物15秒、玩家5秒）。同次施法对同一目标只抽一次；诅咒标记未刷新也照抽。穿刺直击后不再铺网，白名单免疫。能量不足时普通施法，不扣能量、不附加效果。原有月辉、月毒、裹茧增伤与饰品增强保留。


来源：data/ssc_addon/powers/form_spider_moon_weaver_spell_weave.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_spider_moon_weaver_swing ssc_addon:form_spider_moon_weaver_swing

能力 ID：ssc_addon:form_spider_moon_weaver_swing；类型：ssc_addon:fail_aware_active_self。

cooldown：100


来源：data/ssc_addon/powers/form_spider_moon_weaver_swing.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_spider_moon_weaver_web ssc_addon:form_spider_moon_weaver_web

能力 ID：ssc_addon:form_spider_moon_weaver_web；类型：ssc_addon:fail_aware_active_self。

cooldown：60


来源：data/ssc_addon/powers/form_spider_moon_weaver_web.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 蛛网亲和 ssc_addon:form_spider_moon_weaver_web_affinity

能力 ID：ssc_addon:form_spider_moon_weaver_web_affinity；类型：apoli:multiple。
当你站上或触碰蜘蛛网与自己所织的蛛网膜时，你的织网主场便会苏醒：移动速度 +20%，每秒回复 1 点蛛丝法力，受到的伤害减少 20%。


来源：data/ssc_addon/powers/form_spider_moon_weaver_web_affinity.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_spider_salticidae_health ssc_addon:form_spider_salticidae_health

能力 ID：ssc_addon:form_spider_salticidae_health；类型：apoli:attribute。

modifier：{"name":"Form spider salticidae health","attribute":"minecraft:generic.max_health","value":-4.0,"operation":"addition"}


来源：data/ssc_addon/powers/form_spider_salticidae_health.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_spider_salticidae_jump_high ssc_addon:form_spider_salticidae_jump_high

能力 ID：ssc_addon:form_spider_salticidae_jump_high；类型：apoli:modify_jump。

modifier：{"operation":"multiply_total","value":0.65}


来源：data/ssc_addon/powers/form_spider_salticidae_jump_high.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_spider_salticidae_jump_kill ssc_addon:form_spider_salticidae_jump_kill

能力 ID：ssc_addon:form_spider_salticidae_jump_kill；类型：ssc_addon:fail_aware_active_self。

cooldown：240


来源：data/ssc_addon/powers/form_spider_salticidae_jump_kill.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 掠食者之力 ssc_addon:form_spider_salticidae_melee_up

能力 ID：ssc_addon:form_spider_salticidae_melee_up；类型：apoli:modify_damage_dealt。
左键近战攻击造成的伤害提高 2 点。
modifier：{"operation":"addition","value":2.0}


来源：data/ssc_addon/powers/form_spider_salticidae_melee_up.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 跃袭咒印 ssc_addon:form_spider_salticidae_spell_curse

能力 ID：ssc_addon:form_spider_salticidae_spell_curse；类型：apoli:simple。
跳杀有效命中后，朝目标瞬发一次书内非红色诅咒法术：选中法术可用时优先，否则随机其它可用槽。消耗正常崩解度的20%，不消耗卷轴次数，新冷却只保留10%。没有可用法术或全部冷却时，免费随机触发白色诅咒，已有较长冷却保留。只查已装备书，不查背包。原有诅咒亲和、跳杀、Perk及饰品保留。


来源：data/ssc_addon/powers/form_spider_salticidae_spell_curse.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_spider_salticidae_venom ssc_addon:form_spider_salticidae_venom

能力 ID：ssc_addon:form_spider_salticidae_venom；类型：ssc_addon:fail_aware_active_self。

cooldown：200


来源：data/ssc_addon/powers/form_spider_salticidae_venom.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 毒牙 ssc_addon:form_spider_salticidae_venom_fang

能力 ID：ssc_addon:form_spider_salticidae_venom_fang；类型：apoli:action_on_hit。
左键近战攻击命中生物时，注入毒液使其中毒 I 5秒（白名单内个体免疫；装备毒液腺体后变为中毒 II 3秒）。


来源：data/ssc_addon/powers/form_spider_salticidae_venom_fang.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_spider_salticidae_web_sense_off ssc_addon:form_spider_salticidae_web_sense_off

能力 ID：ssc_addon:form_spider_salticidae_web_sense_off；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_spider_salticidae_web_sense_off.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_sprint_step_sound_1_5_run_0_9 ssc_addon:form_sprint_step_sound_1_5_run_0_9

能力 ID：ssc_addon:form_sprint_step_sound_1_5_run_0_9；类型：shape-shifter-curse:modify_footstep_sound_speed。



来源：data/ssc_addon/powers/form_sprint_step_sound_1_5_run_0_9.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_axolotl_dash_hud ssc_addon:form_upgrade_axolotl_dash_hud

能力 ID：ssc_addon:form_upgrade_axolotl_dash_hud；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_upgrade_axolotl_dash_hud.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Dehydration ssc_addon:form_upgrade_axolotl_dehydration

能力 ID：ssc_addon:form_upgrade_axolotl_dehydration；类型：apoli:action_over_time。
When moisture (air) is depleted, take 2 damage per second.
condition：{"type":"apoli:air","comparison":"<=","compare_to":0}


来源：data/ssc_addon/powers/form_upgrade_axolotl_dehydration.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_axolotl_health ssc_addon:form_upgrade_axolotl_health

能力 ID：ssc_addon:form_upgrade_axolotl_health；类型：apoli:attribute。

modifier：{"name":"Form upgrade axolotl health","attribute":"minecraft:generic.max_health","value":2.0,"operation":"addition"}


来源：data/ssc_addon/powers/form_upgrade_axolotl_health.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_axolotl_jump_out_water ssc_addon:form_upgrade_axolotl_jump_out_water

能力 ID：ssc_addon:form_upgrade_axolotl_jump_out_water；类型：apoli:active_self。

cooldown：2
condition：{"type":"apoli:and","conditions":[{"type":"apoli:fluid_height","fluid":"minecraft:water","comparison":">","compare_to":0},{"type":"apoli:fluid_height","fluid":"minecraft:water","comparison":"<","compare_to":0.2}]}


来源：data/ssc_addon/powers/form_upgrade_axolotl_jump_out_water.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Moisture Drain ssc_addon:form_upgrade_axolotl_moisture_drain

能力 ID：ssc_addon:form_upgrade_axolotl_moisture_drain；类型：apoli:action_over_time。
On the ground, lose 1% moisture (air) per second. Moisture drops cause dehydration damage.
condition：{"type":"apoli:and","conditions":[{"type":"apoli:on_block"},{"type":"apoli:submerged_in","fluid":"water","inverted":true},{"type":"apoli:in_rain","inverted":true}]}


来源：data/ssc_addon/powers/form_upgrade_axolotl_moisture_drain.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Extra Moisture Drain ssc_addon:form_upgrade_axolotl_moisture_extra_drain

能力 ID：ssc_addon:form_upgrade_axolotl_moisture_extra_drain；类型：apoli:action_over_time。
Before unlocking Become Water: extra 0.5x moisture drain on land (total 1.5x).
condition：{"type":"apoli:and","conditions":[{"type":"apoli:on_block"},{"type":"apoli:submerged_in","fluid":"water","inverted":true},{"type":"apoli:in_rain","inverted":true},{"type":"ssc_addon:has_talent","talent_id":"become_water","inverted":true}]}


来源：data/ssc_addon/powers/form_upgrade_axolotl_moisture_extra_drain.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Rain Hydration ssc_addon:form_upgrade_axolotl_rain_wetness

能力 ID：ssc_addon:form_upgrade_axolotl_rain_wetness；类型：apoli:action_over_time。
Slowly regain moisture (air) when exposed to rain.
condition：{"type":"apoli:and","conditions":[{"type":"apoli:in_rain"},{"type":"apoli:exposed_to_sky"}]}


来源：data/ssc_addon/powers/form_upgrade_axolotl_rain_wetness.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_axolotl_scale ssc_addon:form_upgrade_axolotl_scale

能力 ID：ssc_addon:form_upgrade_axolotl_scale；类型：shape-shifter-curse:scale。



来源：data/ssc_addon/powers/form_upgrade_axolotl_scale.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_axolotl_sprint_jump ssc_addon:form_upgrade_axolotl_sprint_jump

能力 ID：ssc_addon:form_upgrade_axolotl_sprint_jump；类型：shape-shifter-curse:action_on_jump。



来源：data/ssc_addon/powers/form_upgrade_axolotl_sprint_jump.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_axolotl_sprint_speed ssc_addon:form_upgrade_axolotl_sprint_speed

能力 ID：ssc_addon:form_upgrade_axolotl_sprint_speed；类型：apoli:conditioned_attribute。

tick_rate：1
condition：{"type":"apoli:and","conditions":[{"type":"apoli:fluid_height","fluid":"minecraft:water","comparison":"<=","compare_to":0},{"type":"apoli:sprinting"},{"type":"apoli:air","comparison":">","compare_to":0},{"type":"ssc_addon:has_talent","talent_id":"water_propel"}]}
modifier：{"attribute":"minecraft:generic.movement_speed","operation":"multiply_total","value":0.65}


来源：data/ssc_addon/powers/form_upgrade_axolotl_sprint_speed.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_axolotl_sprint_step_height ssc_addon:form_upgrade_axolotl_sprint_step_height

能力 ID：ssc_addon:form_upgrade_axolotl_sprint_step_height；类型：shape-shifter-curse:modify_step_height。

condition：{"type":"apoli:power_active","power":"ssc_addon:form_upgrade_axolotl_sprint_speed"}


来源：data/ssc_addon/powers/form_upgrade_axolotl_sprint_step_height.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_axolotl_swim_speed ssc_addon:form_upgrade_axolotl_swim_speed

能力 ID：ssc_addon:form_upgrade_axolotl_swim_speed；类型：apoli:conditioned_attribute。

tick_rate：5
condition：{"type":"ssc_addon:has_talent","talent_id":"aquatic_adapt"}
modifier：{"attribute":"additionalentityattributes:generic.water_speed","name":"Additional swim speed","value":1.5,"operation":"multiply_base"}


来源：data/ssc_addon/powers/form_upgrade_axolotl_swim_speed.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_axolotl_vortex_guide ssc_addon:form_upgrade_axolotl_vortex_guide

能力 ID：ssc_addon:form_upgrade_axolotl_vortex_guide；类型：ssc_addon:fail_aware_active_self。

cooldown：160


来源：data/ssc_addon/powers/form_upgrade_axolotl_vortex_guide.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_axolotl_water_spear ssc_addon:form_upgrade_axolotl_water_spear

能力 ID：ssc_addon:form_upgrade_axolotl_water_spear；类型：ssc_addon:fail_aware_active_self。

cooldown：160


来源：data/ssc_addon/powers/form_upgrade_axolotl_water_spear.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_axolotl_water_vision ssc_addon:form_upgrade_axolotl_water_vision

能力 ID：ssc_addon:form_upgrade_axolotl_water_vision；类型：apoli:night_vision。

condition：{"type":"apoli:and","conditions":[{"type":"apoli:submerged_in","fluid":"minecraft:water"},{"type":"ssc_addon:has_talent","talent_id":"aquatic_adapt"}]}


来源：data/ssc_addon/powers/form_upgrade_axolotl_water_vision.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_absorb ssc_addon:form_upgrade_familiar_fox_absorb

能力 ID：ssc_addon:form_upgrade_familiar_fox_absorb；类型：apoli:action_on_entity_use。

condition：{"type":"apoli:and","conditions":[{"type":"apoli:sneaking"},{"type":"apoli:resource","resource":"shape-shifter-curse:form_familiar_fox_use_entity_cooldown","comparison":"<","compare_to":1},{"type":"ssc_addon:has_talent","talent_id":"mana_system"}]}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_absorb.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_alchemy_effect_immunity ssc_addon:form_upgrade_familiar_fox_alchemy_effect_immunity

能力 ID：ssc_addon:form_upgrade_familiar_fox_alchemy_effect_immunity；类型：shape-shifter-curse:optional_effect_immunity。

condition：{"type":"ssc_addon:has_talent","talent_id":"alchemy"}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_alchemy_effect_immunity.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_alchemy_mana_boost ssc_addon:form_upgrade_familiar_fox_alchemy_mana_boost

能力 ID：ssc_addon:form_upgrade_familiar_fox_alchemy_mana_boost；类型：ssc_addon:conditional_mana_attribute。

condition：{"type":"ssc_addon:has_talent","talent_id":"alchemy"}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_alchemy_mana_boost.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_amulet_bracelet_plus_trinket ssc_addon:form_upgrade_familiar_fox_amulet_bracelet_plus_trinket

能力 ID：ssc_addon:form_upgrade_familiar_fox_amulet_bracelet_plus_trinket；类型：apoli:action_on_entity_use。



来源：data/ssc_addon/powers/form_upgrade_familiar_fox_amulet_bracelet_plus_trinket.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_buff_immunity ssc_addon:form_upgrade_familiar_fox_buff_immunity

能力 ID：ssc_addon:form_upgrade_familiar_fox_buff_immunity；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_upgrade_familiar_fox_buff_immunity.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_charm_paper_fireball ssc_addon:form_upgrade_familiar_fox_charm_paper_fireball

能力 ID：ssc_addon:form_upgrade_familiar_fox_charm_paper_fireball；类型：apoli:action_on_item_use。

condition：{"type":"apoli:and","conditions":[{"type":"apoli:resource","resource":"shape-shifter-curse:form_familiar_fox_fire_arrow_cooldown","comparison":"<","compare_to":1},{"type":"shape-shifter-curse:has_mana","mana":2.5},{"type":"ssc_addon:has_talent","talent_id":"rocket"}]}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_charm_paper_fireball.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_charm_paper_fireball_damage ssc_addon:form_upgrade_familiar_fox_charm_paper_fireball_damage

能力 ID：ssc_addon:form_upgrade_familiar_fox_charm_paper_fireball_damage；类型：apoli:modify_projectile_damage。

condition：{"type":"apoli:and","conditions":[{"type":"apoli:resource","resource":"shape-shifter-curse:form_familiar_fox_fireball_kind_boolean_resource","comparison":"==","compare_to":1},{"type":"ssc_addon:has_talent","talent_id":"rocket"}]}
modifier：{"operation":"set_total","value":9.0}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_charm_paper_fireball_damage.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_charm_paper_fireball_npc_damage ssc_addon:form_upgrade_familiar_fox_charm_paper_fireball_npc_damage

能力 ID：ssc_addon:form_upgrade_familiar_fox_charm_paper_fireball_npc_damage；类型：apoli:modify_projectile_damage。

condition：{"type":"apoli:and","conditions":[{"type":"apoli:resource","resource":"shape-shifter-curse:form_familiar_fox_fireball_kind_boolean_resource","comparison":"==","compare_to":1},{"type":"ssc_addon:has_talent","talent_id":"rocket"}]}
modifier：{"operation":"set_total","value":18.0}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_charm_paper_fireball_npc_damage.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_craft_harming_potion ssc_addon:form_upgrade_familiar_fox_craft_harming_potion

能力 ID：ssc_addon:form_upgrade_familiar_fox_craft_harming_potion；类型：apoli:item_on_item。

condition：{"type":"apoli:and","conditions":[{"type":"shape-shifter-curse:has_mana","mana":5},{"type":"ssc_addon:has_talent","talent_id":"alchemy"}]}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_craft_harming_potion.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_craft_healing_potion ssc_addon:form_upgrade_familiar_fox_craft_healing_potion

能力 ID：ssc_addon:form_upgrade_familiar_fox_craft_healing_potion；类型：apoli:item_on_item。

condition：{"type":"apoli:and","conditions":[{"type":"shape-shifter-curse:has_mana","mana":5},{"type":"ssc_addon:has_talent","talent_id":"alchemy"}]}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_craft_healing_potion.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_craft_poison_potion ssc_addon:form_upgrade_familiar_fox_craft_poison_potion

能力 ID：ssc_addon:form_upgrade_familiar_fox_craft_poison_potion；类型：apoli:item_on_item。

condition：{"type":"apoli:and","conditions":[{"type":"shape-shifter-curse:has_mana","mana":5},{"type":"ssc_addon:has_talent","talent_id":"alchemy"}]}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_craft_poison_potion.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 火环 ssc_addon:form_upgrade_familiar_fox_fire_ring

能力 ID：ssc_addon:form_upgrade_familiar_fox_fire_ring；类型：ssc_addon:fail_aware_active_self。
消耗11点法力，以自身为中心释放火环（半径约4格），对非白名单生物造成8点伤害并点燃10秒。需解锁火环节点；解锁后取代火花技能。
cooldown：40
condition：{"type":"apoli:and","conditions":[{"type":"ssc_addon:has_talent","talent_id":"fire_ring"},{"type":"shape-shifter-curse:has_mana","mana":11}]}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_fire_ring.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_fire_ring_mana_boost ssc_addon:form_upgrade_familiar_fox_fire_ring_mana_boost

能力 ID：ssc_addon:form_upgrade_familiar_fox_fire_ring_mana_boost；类型：ssc_addon:conditional_mana_attribute。

condition：{"type":"ssc_addon:has_talent","talent_id":"fire_ring"}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_fire_ring_mana_boost.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_fire_ring_particle ssc_addon:form_upgrade_familiar_fox_fire_ring_particle

能力 ID：ssc_addon:form_upgrade_familiar_fox_fire_ring_particle；类型：apoli:particle。

condition：{"type":"ssc_addon:has_talent","talent_id":"fire_ring"}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_fire_ring_particle.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_mana_regen_pause ssc_addon:form_upgrade_familiar_fox_mana_regen_pause

能力 ID：ssc_addon:form_upgrade_familiar_fox_mana_regen_pause；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_upgrade_familiar_fox_mana_regen_pause.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_mana_shield ssc_addon:form_upgrade_familiar_fox_mana_shield

能力 ID：ssc_addon:form_upgrade_familiar_fox_mana_shield；类型：apoli:modify_damage_taken。

condition：{"type":"apoli:and","conditions":[{"type":"ssc_addon:has_talent","talent_id":"mana_system"},{"type":"ssc_addon:has_mana_percent_safe","mana_percent":0.5,"comparison":">="}]}
modifier：{"operation":"multiply_total_multiplicative","value":-0.15}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_mana_shield.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_mana_system ssc_addon:form_upgrade_familiar_fox_mana_system

能力 ID：ssc_addon:form_upgrade_familiar_fox_mana_system；类型：apoli:multiple。



来源：data/ssc_addon/powers/form_upgrade_familiar_fox_mana_system.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_rocket_mana_boost ssc_addon:form_upgrade_familiar_fox_rocket_mana_boost

能力 ID：ssc_addon:form_upgrade_familiar_fox_rocket_mana_boost；类型：ssc_addon:conditional_mana_attribute。

condition：{"type":"ssc_addon:has_talent","talent_id":"rocket"}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_rocket_mana_boost.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_scale ssc_addon:form_upgrade_familiar_fox_scale

能力 ID：ssc_addon:form_upgrade_familiar_fox_scale；类型：shape-shifter-curse:scale。



来源：data/ssc_addon/powers/form_upgrade_familiar_fox_scale.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 火花 ssc_addon:form_upgrade_familiar_fox_spark

能力 ID：ssc_addon:form_upgrade_familiar_fox_spark；类型：ssc_addon:fail_aware_active_self。
消耗11点法力，以自身为中心释放削弱版火环（半径约3格），对非白名单生物造成4点伤害并点燃5秒。需解锁火花节点。
cooldown：40
condition：{"type":"apoli:and","conditions":[{"type":"ssc_addon:has_talent","talent_id":"spark"},{"type":"ssc_addon:has_talent","talent_id":"fire_ring","inverted":true},{"type":"shape-shifter-curse:has_mana","mana":11}]}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_spark.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_spark_mana_boost ssc_addon:form_upgrade_familiar_fox_spark_mana_boost

能力 ID：ssc_addon:form_upgrade_familiar_fox_spark_mana_boost；类型：ssc_addon:conditional_mana_attribute。

condition：{"type":"ssc_addon:has_talent","talent_id":"spark"}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_spark_mana_boost.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_spirit_vision ssc_addon:form_upgrade_familiar_fox_spirit_vision

能力 ID：ssc_addon:form_upgrade_familiar_fox_spirit_vision；类型：apoli:entity_glow。

condition：{"type":"ssc_addon:has_talent","talent_id":"spirit_vision"}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_spirit_vision.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_spirit_vision_mana_boost ssc_addon:form_upgrade_familiar_fox_spirit_vision_mana_boost

能力 ID：ssc_addon:form_upgrade_familiar_fox_spirit_vision_mana_boost；类型：ssc_addon:conditional_mana_attribute。

condition：{"type":"ssc_addon:has_talent","talent_id":"spirit_vision"}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_spirit_vision_mana_boost.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_stick_fireball ssc_addon:form_upgrade_familiar_fox_stick_fireball

能力 ID：ssc_addon:form_upgrade_familiar_fox_stick_fireball；类型：apoli:action_on_item_use。

condition：{"type":"apoli:and","conditions":[{"type":"apoli:resource","resource":"shape-shifter-curse:form_familiar_fox_fire_arrow_cooldown","comparison":"<","compare_to":1},{"type":"shape-shifter-curse:has_mana","mana":2.5},{"type":"ssc_addon:has_talent","talent_id":"rocket"}]}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_stick_fireball.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_stick_fireball_damage ssc_addon:form_upgrade_familiar_fox_stick_fireball_damage

能力 ID：ssc_addon:form_upgrade_familiar_fox_stick_fireball_damage；类型：apoli:modify_projectile_damage。

condition：{"type":"apoli:and","conditions":[{"type":"apoli:resource","resource":"shape-shifter-curse:form_familiar_fox_fireball_kind_boolean_resource","comparison":"==","compare_to":0},{"type":"ssc_addon:has_talent","talent_id":"rocket"}]}
modifier：{"operation":"set_total","value":5.0}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_stick_fireball_damage.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## form_upgrade_familiar_fox_stick_fireball_npc_damage ssc_addon:form_upgrade_familiar_fox_stick_fireball_npc_damage

能力 ID：ssc_addon:form_upgrade_familiar_fox_stick_fireball_npc_damage；类型：apoli:modify_projectile_damage。

condition：{"type":"apoli:and","conditions":[{"type":"apoli:resource","resource":"shape-shifter-curse:form_familiar_fox_fireball_kind_boolean_resource","comparison":"==","compare_to":0},{"type":"ssc_addon:has_talent","talent_id":"rocket"}]}
modifier：{"operation":"set_total","value":10.0}


来源：data/ssc_addon/powers/form_upgrade_familiar_fox_stick_fireball_npc_damage.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 诅咒之月共鸣 ssc_addon:form_wild_cat_nightmare_cursed_moon_resonance

能力 ID：ssc_addon:form_wild_cat_nightmare_cursed_moon_resonance；类型：apoli:multiple。
你诞生于诅咒之月的魔力，与那轮紫月同频共振：诅咒之月当夜，触发入梦所需的累计伤害从10点降为6点，「恐惧」的冷却从20秒缩短为14秒。


来源：data/ssc_addon/powers/form_wild_cat_nightmare_cursed_moon_resonance.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 梦境施法 ssc_addon:form_wild_cat_nightmare_dream_casting

能力 ID：ssc_addon:form_wild_cat_nightmare_dream_casting；类型：apoli:simple。
法术命中或施加减益时，若目标仍在你名下的入梦状态，法术伤害提高35%，负面状态持续时间提高35%（向上取整到tick），等级与强度不变。其他食梦魔的入梦不享受你的加成；不增强普通近战、原生技能、药水或增益。原有虚无系亲和、命中返还、噬梦、Perk与饰品保留。


来源：data/ssc_addon/powers/form_wild_cat_nightmare_dream_casting.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 噬梦 ssc_addon:form_wild_cat_nightmare_dream_devour

能力 ID：ssc_addon:form_wild_cat_nightmare_dream_devour；类型：apoli:multiple。
你从猎物的梦中汲取滋养：对已入梦目标造成伤害时，将其中的15%转化为自身生命；若目标在梦中死去，你还会吞噬它最后的残梦，额外回复4点生命。


来源：data/ssc_addon/powers/form_wild_cat_nightmare_dream_devour.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 恐惧 ssc_addon:form_wild_cat_nightmare_fear

能力 ID：ssc_addon:form_wild_cat_nightmare_fear；类型：ssc_addon:fail_aware_active_self。
对已入梦的敌人降下恐惧：其视野被粉色雾气球壳压缩至16格，行动迟缓20%，耳畔萦绕守护者般的心跳——梦魇不在视野内时心跳微弱，靠得越近心跳越响。恐惧期间入梦时间被锁定，首次受到食梦魔或其白名单成员的伤害将翻倍；梦魇在16格外对其完全隐身，进入16格后以每2秒隐匿、0.6秒现形的脉冲闪现，而梦魇的攻击会令其现形1.5秒。对陷入恐惧的生物，它们看不见降下恐惧的梦魔本人，无法对其产生仇恨，被其攻击后仅有2秒的反击之力，随后仇恨彻底消散。恐惧结束后目标强制苏醒，并在20秒内无法再次入梦。冷却20秒。
cooldown：400
condition：{"type":"apoli:sneaking","inverted":true}


来源：data/ssc_addon/powers/form_wild_cat_nightmare_fear.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 幻翼亲和 ssc_addon:form_wild_cat_nightmare_phantom_affinity

能力 ID：ssc_addon:form_wild_cat_nightmare_phantom_affinity；类型：apoli:multiple。
幻翼是失眠者梦魇滋生的造物，它们视你为梦境边缘的同类，绝不会主动将你列为猎物——即使受到你的攻击，也只是远远退开。


来源：data/ssc_addon/powers/form_wild_cat_nightmare_phantom_affinity.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 惊吓 ssc_addon:form_wild_cat_nightmare_spook

能力 ID：ssc_addon:form_wild_cat_nightmare_spook；类型：ssc_addon:fail_aware_active_self。
在已入梦敌人身后悄悄响起苦力怕的引信声，一只只有它能看见的幽灵苦力怕正在逼近，3秒后原地炸裂（无实伤）。若它忍不住回头攻击那只苦力怕，消散的烟雾中将窜出一只幽灵野猫，哈看低吼着扑向它的脸狠狠一击（12点魔法伤害），随后化作烟花散去，而这一切只有它自己看得见。对已入梦的生物，无形的幽灵野猫会直接撕咬一口（12点魔法伤害），并将其入梦时间重置为20秒。冷却8秒。
cooldown：160
condition：{"type":"apoli:sneaking","inverted":true}


来源：data/ssc_addon/powers/form_wild_cat_nightmare_spook.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 潜影施法 ssc_addon:form_wild_cat_sp_hidden_casting

能力 ID：ssc_addon:form_wild_cat_sp_hidden_casting；类型：apoli:simple。
主技能真实隐身期间起手施放法术，蓄力期间维持本次隐身，直到法术释放生效或被打断；长蓄力可超过原隐身时长。适用于法术书、独立卷轴和蓝图；墨囊的短暂隐身不享受此保护。主动解除、净化、死亡与切换形态仍按原规则结束隐身，原有技能、Perk与饰品保留。


来源：data/ssc_addon/powers/form_wild_cat_sp_hidden_casting.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## perk_anubis_wolf_sp_soul_excitation ssc_addon:perk_anubis_wolf_sp_soul_excitation

能力 ID：ssc_addon:perk_anubis_wolf_sp_soul_excitation；类型：apoli:simple。
被动：场上狼灵数量上限常驻增加1只，作用于被动召唤、冥狼裁庭和领域召唤。单次召唤数量不变，不自动补狼。主动召狼上限由6只提高至7只，佩戴晶石时由8只提高至9只。


来源：data/ssc_addon/powers/perk_anubis_wolf_sp_soul_excitation.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## perk_anubis_wolf_sp_soul_recall ssc_addon:perk_anubis_wolf_sp_soul_recall

能力 ID：ssc_addon:perk_anubis_wolf_sp_soul_recall；类型：apoli:active_self。
技能键3：清除自身凋零并回收全部狼灵，同时停止尚未完成的召唤。冷却10秒。已学习狼群响应Ⅰ时，每回收一只存活狼灵回复2点生命值。
cooldown：200


来源：data/ssc_addon/powers/perk_anubis_wolf_sp_soul_recall.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## perk_anubis_wolf_sp_summoning_1 ssc_addon:perk_anubis_wolf_sp_summoning_1

能力 ID：ssc_addon:perk_anubis_wolf_sp_summoning_1；类型：apoli:simple。



来源：data/ssc_addon/powers/perk_anubis_wolf_sp_summoning_1.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## perk_anubis_wolf_sp_summoning_2 ssc_addon:perk_anubis_wolf_sp_summoning_2

能力 ID：ssc_addon:perk_anubis_wolf_sp_summoning_2；类型：apoli:simple。



来源：data/ssc_addon/powers/perk_anubis_wolf_sp_summoning_2.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 干燥耐受 ssc_addon:perk_axolotl_fluorescent_dry_tolerance

能力 ID：ssc_addon:perk_axolotl_fluorescent_dry_tolerance；类型：apoli:attribute。
常驻增加6点最大生命，此项加成不受湿润度影响；保留原湿润度生命分档。无其他加成时，满湿最大生命34点，湿润度150时28点，湿润度耗尽时18点。
modifier：{"name":"Fluorescent dry tolerance","attribute":"minecraft:generic.max_health","operation":"addition","value":6}


来源：data/ssc_addon/powers/perk_axolotl_fluorescent_dry_tolerance.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## perk_axolotl_fluorescent_moisture_return ssc_addon:perk_axolotl_fluorescent_moisture_return

能力 ID：ssc_addon:perk_axolotl_fluorescent_moisture_return；类型：apoli:multiple。



来源：data/ssc_addon/powers/perk_axolotl_fluorescent_moisture_return.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 水流魔力效率 ssc_addon:perk_axolotl_fluorescent_water_magic_efficiency

能力 ID：ssc_addon:perk_axolotl_fluorescent_water_magic_efficiency；类型：apoli:multiple。
踏浪攻击耗湿由10降至6；普通激光蓄力缩短2秒（默认7秒降至5秒）；三连发主技能伤害增加25%（含阿澪天生三连发）；副技能潮汐球飞行速度增加25%。


来源：data/ssc_addon/powers/perk_axolotl_fluorescent_water_magic_efficiency.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 潮汐牵引 ssc_addon:perk_axolotl_sp_tidal_pull

能力 ID：ssc_addon:perk_axolotl_sp_tidal_pull；类型：apoli:multiple。
按住主动技能键3，起手需至少20点湿润度，实际预付5点，标记视线内20格的生物；松开将其向自己拉近并向上击飞，附加5秒缓降。基础冷却1秒。


来源：data/ssc_addon/powers/perk_axolotl_sp_tidal_pull.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 水流魔力效率 ssc_addon:perk_axolotl_sp_water_magic_efficiency

能力 ID：ssc_addon:perk_axolotl_sp_water_magic_efficiency；类型：apoli:multiple。
踏浪攻击耗湿由10降至6；强化水流爆破耗湿由20降至12（减少8点），保留次要技能键和3秒冷却；漩涡蓄力费用降低40%，默认满蓄力由60降至36，伤害、时长与冷却不变。水矛费用不变。


来源：data/ssc_addon/powers/perk_axolotl_sp_water_magic_efficiency.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 回声定位 ssc_addon:perk_bat_desmodus_echolocation

能力 ID：ssc_addon:perk_bat_desmodus_echolocation；类型：apoli:action_over_time。
被动强化夜间回声：范围12→32格，每3秒探测一次，发光持续3秒；同时给敌人虚弱Ⅰ3秒，白名单不受虚弱影响。室内夜间仍可用，白天不增加手动定位，不占用技能2。
condition：{"type":"apoli:and","conditions":[{"type":"apoli:time_of_day","comparison":">=","compare_to":13000},{"type":"apoli:time_of_day","comparison":"<=","compare_to":23000}]}


来源：data/ssc_addon/powers/perk_bat_desmodus_echolocation.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.bat_wingbeat.name ssc_addon:perk_bat_desmodus_wingbeat

能力 ID：ssc_addon:perk_bat_desmodus_wingbeat；类型：apoli:active_self。
滑翔时按技能键3，沿自身前向增加1.5速度，直接消耗1点饱食度（半格食物图标），至少需1点饱食度。冷却2秒，不触发幽雾化形或声破超波。
cooldown：40
condition：{"type":"apoli:and","conditions":[{"type":"apoli:fall_flying"},{"type":"apoli:food_level","comparison":">=","compare_to":1}]}


来源：data/ssc_addon/powers/perk_bat_desmodus_wingbeat.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.bat_echolocation.name ssc_addon:perk_bat_parasitic_fruit_echolocation

能力 ID：ssc_addon:perk_bat_parasitic_fruit_echolocation；类型：apoli:action_over_time。
夜间被动回声：每3秒探测32格内的生物，施加发光3秒；同时给敌人虚弱Ⅰ3秒，白名单不受虚弱影响。室内夜间仍可用，白天不触发，不占用技能2。
condition：{"type":"apoli:and","conditions":[{"type":"apoli:time_of_day","comparison":">=","compare_to":13000},{"type":"apoli:time_of_day","comparison":"<=","compare_to":23000}]}


来源：data/ssc_addon/powers/perk_bat_parasitic_fruit_echolocation.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.bat_wingbeat.name ssc_addon:perk_bat_parasitic_fruit_wingbeat

能力 ID：ssc_addon:perk_bat_parasitic_fruit_wingbeat；类型：apoli:active_self。
滑翔时按技能键3，沿自身前向增加1.5速度，直接消耗1点饱食度（半格食物图标），至少需1点饱食度。冷却2秒，不触发灵果寄生或感染孢子弹。
cooldown：40
condition：{"type":"apoli:and","conditions":[{"type":"apoli:fall_flying"},{"type":"apoli:food_level","comparison":">=","compare_to":1}]}


来源：data/ssc_addon/powers/perk_bat_parasitic_fruit_wingbeat.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 半透法力场Ⅰ ssc_addon:perk_familiar_fox_sp_permeable_field_1

能力 ID：ssc_addon:perk_familiar_fox_sp_permeable_field_1；类型：apoli:effect_immunity。
速度、急迫和隐身状态可以生效，统一压至Ⅰ级，保留正常持续时间。其余状态免疫保留。


来源：data/ssc_addon/powers/perk_familiar_fox_sp_permeable_field_1.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 半透法力场Ⅱ ssc_addon:perk_familiar_fox_sp_permeable_field_2

能力 ID：ssc_addon:perk_familiar_fox_sp_permeable_field_2；类型：apoli:effect_immunity。
替换半透法力场Ⅰ，在Ⅰ基础上再允许力量、水下呼吸和夜视生效。六种状态统一压至Ⅰ级，保留正常持续时间，其余状态免疫保留。


来源：data/ssc_addon/powers/perk_familiar_fox_sp_permeable_field_2.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 反射式汲取Ⅰ ssc_addon:perk_familiar_fox_sp_siphon_1

能力 ID：ssc_addon:perk_familiar_fox_sp_siphon_1；类型：apoli:simple。
单次对敌方造成大于0.1点实际扣血时回复2魔力。每次符合条件的伤害均可触发，无额外冷却；完全被盾牌、黄心或护盾抵消时不返魔。


来源：data/ssc_addon/powers/perk_familiar_fox_sp_siphon_1.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 反射式汲取Ⅱ ssc_addon:perk_familiar_fox_sp_siphon_2

能力 ID：ssc_addon:perk_familiar_fox_sp_siphon_2；类型：apoli:simple。
替换反射式汲取Ⅰ：每次对敌方造成大于0.1点实际扣血时回复4魔力。保留Ⅰ的伤害判定与无额外冷却规则，不与Ⅰ叠加。


来源：data/ssc_addon/powers/perk_familiar_fox_sp_siphon_2.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 侵蚀增幅 ssc_addon:perk_golden_sandstorm_amplification

能力 ID：ssc_addon:perk_golden_sandstorm_amplification；类型：apoli:simple。
侵蚀烙印被动爆发及主动引爆的生命伤害比例与伤害上限提高25%：默认20%→25%，上限20→25；枯沙指环上限26→32.5。饰品扩散不重复加成。


来源：data/ssc_addon/powers/perk_golden_sandstorm_amplification.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 烙印激发 ssc_addon:perk_golden_sandstorm_excitation

能力 ID：ssc_addon:perk_golden_sandstorm_excitation；类型：apoli:simple。
被动：凋零金沙每次有效叠加2层侵蚀烙印，仍最多3层，保留绿色保护期及叠层间隔。不会因额外层数重复触发爆发；普通近战和饰品扩散的单次叠层数不变。


来源：data/ssc_addon/powers/perk_golden_sandstorm_excitation.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 烙印回收 ssc_addon:perk_golden_sandstorm_recall

能力 ID：ssc_addon:perk_golden_sandstorm_recall；类型：ssc_addon:fail_aware_active_self。
技能键3（站立／潜行均可）：回收当前维度自己施加的有效非绿色烙印，每层回复2%最大生命，一次最多20%。不触发爆发、扩散或引爆回血。冷却10秒；无可回收烙印时不进入冷却。
cooldown：200


来源：data/ssc_addon/powers/perk_golden_sandstorm_recall.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 沙暴响应Ⅰ ssc_addon:perk_golden_sandstorm_response_1

能力 ID：ssc_addon:perk_golden_sandstorm_response_1；类型：apoli:simple。
凋零金沙成功释放后的冷却减少3秒，默认26秒→23秒；打断冷却不变。


来源：data/ssc_addon/powers/perk_golden_sandstorm_response_1.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 沙暴响应Ⅱ ssc_addon:perk_golden_sandstorm_response_2

能力 ID：ssc_addon:perk_golden_sandstorm_response_2；类型：apoli:simple。
替换Ⅰ级：凋零金沙成功释放后的冷却共减少6秒，默认26秒→20秒；两级不叠加，打断冷却不变。


来源：data/ssc_addon/powers/perk_golden_sandstorm_response_2.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 枯沙韧性Ⅰ ssc_addon:perk_golden_sandstorm_vitality_1

能力 ID：ssc_addon:perk_golden_sandstorm_vitality_1；类型：apoli:attribute。
常驻增加2点最大生命，不额外立即回复生命。
modifier：{"name":"Golden Sandstorm vitality 1","attribute":"minecraft:generic.max_health","operation":"addition","value":2}


来源：data/ssc_addon/powers/perk_golden_sandstorm_vitality_1.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 枯沙韧性Ⅱ ssc_addon:perk_golden_sandstorm_vitality_2

能力 ID：ssc_addon:perk_golden_sandstorm_vitality_2；类型：apoli:attribute。
替换Ⅰ级：常驻共增加4点最大生命，两级不叠加，不额外立即回复生命。
modifier：{"name":"Golden Sandstorm vitality 2","attribute":"minecraft:generic.max_health","operation":"addition","value":4}


来源：data/ssc_addon/powers/perk_golden_sandstorm_vitality_2.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.ocelot_long_pounce.name ssc_addon:perk_ocelot_nova_long_pounce

能力 ID：ssc_addon:perk_ocelot_nova_long_pounce；类型：apoli:simple。
此强化暂时停用，不提供额外距离、伤害、速度或冷却加成。


来源：data/ssc_addon/powers/perk_ocelot_nova_long_pounce.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.ocelot_metabolic_overload.name ssc_addon:perk_ocelot_nova_metabolic_overload

能力 ID：ssc_addon:perk_ocelot_nova_metabolic_overload；类型：apoli:active_self。
按主动技能键3释放，要求至少8饥饿值，基础扣费8（受代谢调整减免）；获得30秒伤害吸收Ⅱ和迅捷Ⅰ，以及15秒力量Ⅰ。冷却15秒。
cooldown：300
condition：{"type":"apoli:food_level","comparison":">=","compare_to":8}


来源：data/ssc_addon/powers/perk_ocelot_nova_metabolic_overload.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.ocelot_metabolism_1.name ssc_addon:perk_ocelot_nova_metabolism_1

能力 ID：ssc_addon:perk_ocelot_nova_metabolism_1；类型：apoli:simple。
饱食度消耗减少15%，包括跑跳、挖掘、自然回血的疲劳消耗和技能直接扣食。小数消耗累计结算。


来源：data/ssc_addon/powers/perk_ocelot_nova_metabolism_1.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.ocelot_metabolism_2.name ssc_addon:perk_ocelot_nova_metabolism_2

能力 ID：ssc_addon:perk_ocelot_nova_metabolism_2；类型：apoli:simple。
替换代谢调整Ⅰ，饱食度消耗合计减少25%，不与Ⅰ级叠加。覆盖疲劳消耗及技能直接扣食，小数消耗累计结算。


来源：data/ssc_addon/powers/perk_ocelot_nova_metabolism_2.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.snow_fox_elusive_paws.name ssc_addon:perk_snow_fox_sp_elusive_paws

能力 ID：ssc_addon:perk_snow_fox_sp_elusive_paws；类型：apoli:simple。
power.shape-shifter-curse.perks.snow_fox_elusive_paws.description


来源：data/ssc_addon/powers/perk_snow_fox_sp_elusive_paws.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.snow_fox_frost_dive.name ssc_addon:perk_snow_fox_sp_frost_dive

能力 ID：ssc_addon:perk_snow_fox_sp_frost_dive；类型：shape-shifter-curse:frost_dive。
在空中按主动技能键3，消耗2饥饿值垂直俯冲，熄灭火焰并获得10秒霜爪（临时冰霜行者效果）。俯冲期间免疫摔落伤害；下降超过4格后落地，对4格范围内的敌人造成6点基础伤害并施加5秒缓慢Ⅲ。冷却8秒。
cooldown：160
condition：{"type":"apoli:food_level","comparison":">=","compare_to":2}


来源：data/ssc_addon/powers/perk_snow_fox_sp_frost_dive.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.spider_bridge_weaver.name ssc_addon:perk_spider_moon_weaver_bridge_weaver

能力 ID：ssc_addon:perk_spider_moon_weaver_bridge_weaver；类型：apoli:simple。
强化主技能的搭路模式，包括平铺桥与搭路弹：蓄力阈值缩至14／28／42 tick（0.7／1.4／2.1秒），各档总耗法仍为5／10／15点，冷却和提前松手规则保留。不占用次技能键。以上为默认配置数值。


来源：data/ssc_addon/powers/perk_spider_moon_weaver_bridge_weaver.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.spider_perceptual_web.name ssc_addon:perk_spider_moon_weaver_perceptual_web

能力 ID：ssc_addon:perk_spider_moon_weaver_perceptual_web；类型：apoli:multiple。
接触或站在普通蛛网、桥梁蛛网或减速网膜上时，可透视32格内的生物，并每0.5秒刷新力量Ⅱ1秒。原有蛛网亲和独立生效。


来源：data/ssc_addon/powers/perk_spider_moon_weaver_perceptual_web.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.spider_rapid_spinner.name ssc_addon:perk_spider_moon_weaver_rapid_spinner

能力 ID：ssc_addon:perk_spider_moon_weaver_rapid_spinner；类型：apoli:simple。
强化主技能的攻击模式：蓄力阈值缩至14／28／42 tick（0.7／1.4／2.1秒），各档总耗法仍为5／10／15点，冷却和提前松手规则保留。不影响搭路模式或蛛丝荡漾。以上为默认配置数值。


来源：data/ssc_addon/powers/perk_spider_moon_weaver_rapid_spinner.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.spider_bridge_weaver.name ssc_addon:perk_spider_salticidae_charge

能力 ID：ssc_addon:perk_spider_salticidae_charge；类型：apoli:simple。
跳杀满蓄力由3秒缩至2.1秒（42 tick）。索敌距离仍为3～16格，安全丝规则保留。以上为默认配置数值。


来源：data/ssc_addon/powers/perk_spider_salticidae_charge.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.spider_cocoon_digestion_1.name ssc_addon:perk_spider_salticidae_feeding_1

能力 ID：ssc_addon:perk_spider_salticidae_feeding_1；类型：apoli:simple。
跳杀直接击杀非白名单目标后，回复2点生命（1颗心）。后续中毒、普通近战或其他玩家击杀不触发。


来源：data/ssc_addon/powers/perk_spider_salticidae_feeding_1.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.spider_cocoon_digestion_2.name ssc_addon:perk_spider_salticidae_feeding_2

能力 ID：ssc_addon:perk_spider_salticidae_feeding_2；类型：apoli:simple。
替换Ⅰ级：跳杀直接击杀非白名单目标后，回复4点生命（2颗心），两级不叠加。后续中毒、普通近战或其他玩家击杀不触发。


来源：data/ssc_addon/powers/perk_spider_salticidae_feeding_2.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.spider_rapid_spinner.name ssc_addon:perk_spider_salticidae_rapid

能力 ID：ssc_addon:perk_spider_salticidae_rapid；类型：apoli:simple。
毒液次技能冷却由10秒降至7秒，普通喷毒和安全丝强化冲刺共用此冷却。以上为默认配置数值。


来源：data/ssc_addon/powers/perk_spider_salticidae_rapid.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.spider_silk_secretion_1.name ssc_addon:perk_spider_salticidae_recovery_1

能力 ID：ssc_addon:perk_spider_salticidae_recovery_1；类型：apoli:simple。
跳杀成功及扑空冷却减少15%：扑中12→10.2秒，扑空8→6.8秒。以上为默认配置数值。


来源：data/ssc_addon/powers/perk_spider_salticidae_recovery_1.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.spider_silk_secretion_2.name ssc_addon:perk_spider_salticidae_recovery_2

能力 ID：ssc_addon:perk_spider_salticidae_recovery_2；类型：apoli:simple。
替换Ⅰ级：跳杀成功及扑空冷却减少25%，两级不叠加。扑中12→9秒，扑空8→6秒。以上为默认配置数值。


来源：data/ssc_addon/powers/perk_spider_salticidae_recovery_2.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.spider_perceptual_web.name ssc_addon:perk_spider_salticidae_sense

能力 ID：ssc_addon:perk_spider_salticidae_sense；类型：apoli:multiple。
跳杀蓄力期间，可透视32格内的生物；实际锁定仍受跳杀索敌范围限制。跳杀造成实际扣血后，获得力量Ⅱ3秒。完全被护盾或伤害吸收挡住时不触发。


来源：data/ssc_addon/powers/perk_spider_salticidae_sense.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.spider_stabilized_projectile.name ssc_addon:perk_spider_salticidae_stable

能力 ID：ssc_addon:perk_spider_salticidae_stable；类型：apoli:simple。
毒液三种直接伤害提高25%：喷毒4→5、冲刺碰撞2→2.5、毒爆6→7.5。不提高中毒每跳伤害，保留毒液腺体与非玩家生物倍率。以上伤害为默认基础值。


来源：data/ssc_addon/powers/perk_spider_salticidae_stable.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.axolotl_dry_tolerance.name ssc_addon:perk_upgrade_axolotl_dry_tolerance

能力 ID：ssc_addon:perk_upgrade_axolotl_dry_tolerance；类型：apoli:attribute。
常驻增加6点最大生命，不受湿润度影响。无其他加成时，生命上限由22增至28。
modifier：{"name":"Upgrade axolotl dry tolerance","attribute":"minecraft:generic.max_health","operation":"addition","value":6}


来源：data/ssc_addon/powers/perk_upgrade_axolotl_dry_tolerance.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.axolotl_propulsion_efficiency.name ssc_addon:perk_upgrade_axolotl_propulsion_efficiency

能力 ID：ssc_addon:perk_upgrade_axolotl_propulsion_efficiency；类型：shape-shifter-curse:action_on_jump。
解锁“水流推进”天赋后，陆地疾跑跳跃的推进耗湿由3点降至1点，保留原推进效果。


来源：data/ssc_addon/powers/perk_upgrade_axolotl_propulsion_efficiency.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.axolotl_tidal_pull.name ssc_addon:perk_upgrade_axolotl_tidal_pull

能力 ID：ssc_addon:perk_upgrade_axolotl_tidal_pull；类型：apoli:multiple。
需解锁“技能：涡流引导”。按住技能键3起手需至少20点湿润度，实际消耗5点，标记20格内准星指向的生物；松开将其拉近并向上击飞，施加5秒缓降，冷却1秒。


来源：data/ssc_addon/powers/perk_upgrade_axolotl_tidal_pull.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.axolotl_vegetation.name ssc_addon:perk_upgrade_axolotl_vegetation

能力 ID：ssc_addon:perk_upgrade_axolotl_vegetation；类型：apoli:action_over_time。
在植被地面时，基础耗湿由每秒3点降至1点。“成为水”解锁前每2秒额外流失3点的规则保留，不改变行走速度。
condition：{"type":"apoli:and","conditions":[{"type":"apoli:on_block"},{"type":"apoli:submerged_in","fluid":"water","inverted":true},{"type":"apoli:in_rain","inverted":true}]}


来源：data/ssc_addon/powers/perk_upgrade_axolotl_vegetation.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.axolotl_water_magic_efficiency.name ssc_addon:perk_upgrade_axolotl_water_magic_efficiency

能力 ID：ssc_addon:perk_upgrade_axolotl_water_magic_efficiency；类型：apoli:simple。
解锁“投掷水矛”天赋后，水矛耗湿由18点降至10点。涡流引导仍为免费治疗，保留原效果。以上为默认配置数值。


来源：data/ssc_addon/powers/perk_upgrade_axolotl_water_magic_efficiency.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## ssc_perk.shape-shifter-curse.axolotl_wave_efficiency.name ssc_addon:perk_upgrade_axolotl_wave_efficiency

能力 ID：ssc_addon:perk_upgrade_axolotl_wave_efficiency；类型：apoli:simple。
解锁“水流喷射”天赋后，陆地冲刺耗湿由12点降至6点。水下冲刺免费；水陆均连按两下疾跑键触发，各自冷却5秒。以上为默认配置数值。


来源：data/ssc_addon/powers/perk_upgrade_axolotl_wave_efficiency.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.familiar_fox_deflection.name ssc_addon:perk_upgrade_familiar_fox_deflection

能力 ID：ssc_addon:perk_upgrade_familiar_fox_deflection；类型：apoli:multiple。
解锁魔力系统后生效。未举盾且魔力大于5点时，受到的弹射物伤害减少50%，每次消耗5点魔力。


来源：data/ssc_addon/powers/perk_upgrade_familiar_fox_deflection.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.familiar_fox_mana_capacity_1.name ssc_addon:perk_upgrade_familiar_fox_mana_capacity_1

能力 ID：ssc_addon:perk_upgrade_familiar_fox_mana_capacity_1；类型：ssc_addon:conditional_mana_attribute。
解锁魔力系统后生效。最终魔力上限增加25点，不受进化使魔的基础容量倍率影响。魔力护幕仍在魔力达到上限的50%时生效。
condition：{"type":"ssc_addon:has_talent","talent_id":"mana_system"}


来源：data/ssc_addon/powers/perk_upgrade_familiar_fox_mana_capacity_1.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.familiar_fox_mana_capacity_2.name ssc_addon:perk_upgrade_familiar_fox_mana_capacity_2

能力 ID：ssc_addon:perk_upgrade_familiar_fox_mana_capacity_2；类型：ssc_addon:conditional_mana_attribute。
解锁魔力系统后生效。最终魔力上限增加50点，替代Ⅰ级，不受进化使魔的基础容量倍率影响。魔力护幕仍在魔力达到上限的50%时生效。
condition：{"type":"ssc_addon:has_talent","talent_id":"mana_system"}


来源：data/ssc_addon/powers/perk_upgrade_familiar_fox_mana_capacity_2.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.familiar_fox_permeable_field_1.name ssc_addon:perk_upgrade_familiar_fox_permeable_field_1

能力 ID：ssc_addon:perk_upgrade_familiar_fox_permeable_field_1；类型：apoli:effect_immunity。
解锁Buff免疫后生效。允许速度、急迫和隐身通过免疫，效果等级统一为Ⅰ级，持续时间保留正常药水时长。其余免疫和火焰免疫保留。
condition：{"type":"ssc_addon:has_talent","talent_id":"buff_immunity"}


来源：data/ssc_addon/powers/perk_upgrade_familiar_fox_permeable_field_1.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.familiar_fox_permeable_field_2.name ssc_addon:perk_upgrade_familiar_fox_permeable_field_2

能力 ID：ssc_addon:perk_upgrade_familiar_fox_permeable_field_2；类型：apoli:effect_immunity。
解锁Buff免疫后生效。在Ⅰ级基础上额外允许力量、水下呼吸和夜视，效果等级统一为Ⅰ级，持续时间保留正常药水时长。替代Ⅰ级，其余免疫和火焰免疫保留。
condition：{"type":"ssc_addon:has_talent","talent_id":"buff_immunity"}


来源：data/ssc_addon/powers/perk_upgrade_familiar_fox_permeable_field_2.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.familiar_fox_potion_charms.name ssc_addon:perk_upgrade_familiar_fox_potion_charms

能力 ID：ssc_addon:perk_upgrade_familiar_fox_potion_charms；类型：apoli:multiple。
解锁炼药能力后，可以用纸分别与闪烁的西瓜片、发酵蛛眼、蜘蛛眼制作治疗、伤害、剧毒符纸，每次消耗5点魔力。使用符纸也需要炼药能力，使用冷却1秒。


来源：data/ssc_addon/powers/perk_upgrade_familiar_fox_potion_charms.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.familiar_fox_return_shield.name ssc_addon:perk_upgrade_familiar_fox_return_shield

能力 ID：ssc_addon:perk_upgrade_familiar_fox_return_shield；类型：shape-shifter-curse:action_on_shield_block。
解锁魔力系统后生效。潜行举盾成功挡住弹射物且魔力至少5点时，消耗5点魔力，向攻击者反击火球。
condition：{"type":"apoli:and","conditions":[{"type":"ssc_addon:has_talent","talent_id":"mana_system"},{"type":"apoli:and","conditions":[{"type":"apoli:sneaking"},{"type":"shape-shifter-curse:mana_compare","comparison":">=","compare_to":5}]}]}


来源：data/ssc_addon/powers/perk_upgrade_familiar_fox_return_shield.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.familiar_fox_siphon_1.name ssc_addon:perk_upgrade_familiar_fox_siphon_1

能力 ID：ssc_addon:perk_upgrade_familiar_fox_siphon_1；类型：apoli:simple。
解锁魔力系统后生效。每次对敌人造成大于0.1点的实际生命伤害，回复2点魔力，无额外冷却。完全被盾牌、吸收生命或护盾挡住时不回复。
condition：{"type":"ssc_addon:has_talent","talent_id":"mana_system"}


来源：data/ssc_addon/powers/perk_upgrade_familiar_fox_siphon_1.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.familiar_fox_siphon_2.name ssc_addon:perk_upgrade_familiar_fox_siphon_2

能力 ID：ssc_addon:perk_upgrade_familiar_fox_siphon_2；类型：apoli:simple。
解锁魔力系统后生效。每次对敌人造成大于0.1点的实际生命伤害，回复4点魔力，无额外冷却。完全被盾牌、吸收生命或护盾挡住时不回复，替代Ⅰ级。
condition：{"type":"ssc_addon:has_talent","talent_id":"mana_system"}


来源：data/ssc_addon/powers/perk_upgrade_familiar_fox_siphon_2.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.ocelot_long_pounce.name ssc_addon:perk_wind_spirit_long_pounce

能力 ID：ssc_addon:perk_wind_spirit_long_pounce；类型：apoli:simple。
此强化暂时停用，不提供额外距离、伤害、速度或冷却加成。


来源：data/ssc_addon/powers/perk_wind_spirit_long_pounce.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.ocelot_metabolic_overload.name ssc_addon:perk_wind_spirit_metabolic_overload

能力 ID：ssc_addon:perk_wind_spirit_metabolic_overload；类型：apoli:active_self。
按主动技能键3释放，要求至少8饥饿值，基础扣费8（受代谢调整减免）；获得30秒伤害吸收Ⅱ和迅捷Ⅰ，以及15秒力量Ⅰ。冷却15秒。
cooldown：300
condition：{"type":"apoli:food_level","comparison":">=","compare_to":8}


来源：data/ssc_addon/powers/perk_wind_spirit_metabolic_overload.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.ocelot_metabolism_1.name ssc_addon:perk_wind_spirit_metabolism_1

能力 ID：ssc_addon:perk_wind_spirit_metabolism_1；类型：apoli:simple。
饱食度消耗减少15%，包括连爪、跑跳、挖掘、自然回血的疲劳消耗和技能直接扣食。小数消耗累计结算。


来源：data/ssc_addon/powers/perk_wind_spirit_metabolism_1.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## power.shape-shifter-curse.perks.ocelot_metabolism_2.name ssc_addon:perk_wind_spirit_metabolism_2

能力 ID：ssc_addon:perk_wind_spirit_metabolism_2；类型：apoli:simple。
替换代谢调整Ⅰ，饱食度消耗合计减少25%，不与Ⅰ级叠加。覆盖疲劳消耗及技能直接扣食，小数消耗累计结算。


来源：data/ssc_addon/powers/perk_wind_spirit_metabolism_2.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 滚动出击 ssc_addon:snow_fox_rolling_charge

能力 ID：ssc_addon:snow_fox_rolling_charge；类型：ssc_addon:fail_aware_active_self。
化为可操控的雪球，初始质量10，上限50，最多宽5格。受击消耗质量，低于0时破壳；撞敌或撞墙在3格内造成6至18点伤害。再次使用可解除。冷却12秒。
cooldown：240


来源：data/ssc_addon/powers/snow_fox_rolling_charge.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 超级雪狐俯冲 ssc_addon:snow_fox_super_dive

能力 ID：ssc_addon:snow_fox_super_dive；类型：ssc_addon:fail_aware_active_self。
在空中凝霜0.5秒后垂直下砸。2格冲击波造成8点伤害，冰刺在1秒内推进到6格，造成6点伤害。冷却10秒。
cooldown：200


来源：data/ssc_addon/powers/snow_fox_super_dive.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 真实隐身 ssc_addon:true_invisibility

能力 ID：ssc_addon:true_invisibility；类型：ssc_addon:true_invisibility。
按下后进入真实隐身状态，期间所有生物均无法看见你。隐身期间攻击、挖掘或使用物品会破隐（玻璃碎裂声）。再次按键主动解除（猫哈气声）。无论以何种方式解除隐身，都会进入12秒CD。

主技能真实隐身期间起手施放法术，蓄力期间维持本次隐身，直到法术释放生效或被打断；长蓄力可超过原隐身时长。适用于法术书、独立卷轴和蓝图；墨囊的短暂隐身不享受此保护。主动解除、净化、死亡与切换形态仍按原规则结束隐身，原有技能、Perk与饰品保留。
cooldown：240


来源：data/ssc_addon/powers/true_invisibility.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 震慑冲刺 ssc_addon:true_invisibility_dash

能力 ID：ssc_addon:true_invisibility_dash；类型：ssc_addon:true_invisibility_dash。
隐身时按下次要技能键，破隐并向前冲刺5格。落地时震慑周围5格内敌人5秒。
cooldown：240


来源：data/ssc_addon/powers/true_invisibility_dash.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Feral Diet ssc_addon:wild_cat_sp_diet

能力 ID：ssc_addon:wild_cat_sp_diet；类型：apoli:multiple。
Raw meat provides 100% more nourishment.


来源：data/ssc_addon/powers/wild_cat_sp_diet.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## wild_cat_sp_health ssc_addon:wild_cat_sp_health

能力 ID：ssc_addon:wild_cat_sp_health；类型：apoli:attribute。

modifier：{"name":"SP Wild Cat Health","attribute":"minecraft:generic.max_health","value":-4.0,"operation":"addition"}


来源：data/ssc_addon/powers/wild_cat_sp_health.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Ink Blindness ssc_addon:wild_cat_sp_ink_blind

能力 ID：ssc_addon:wild_cat_sp_ink_blind；类型：apoli:active_self。
Right click with Ink Sac (Main Hand) to blind nearby creatures.
cooldown：80
condition：{"type":"apoli:equipped_item","equipment_slot":"mainhand","item_condition":{"type":"apoli:ingredient","ingredient":{"item":"minecraft:ink_sac"}}}


来源：data/ssc_addon/powers/wild_cat_sp_ink_blind.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## 保命猫尾 ssc_addon:wild_cat_sp_lifesaving_tail

能力 ID：ssc_addon:wild_cat_sp_lifesaving_tail；类型：apoli:prevent_death。
其它猫身上的尾巴，或许能阻挡死亡
cooldown：1
condition：{"type":"apoli:and","conditions":[{"type":"ssc_addon:has_trinket","item":"ssc_addon:lifesaving_cat_tail"},{"type":"ssc_addon:item_on_cooldown","item":"ssc_addon:lifesaving_cat_tail","inverted":true},{"type":"apoli:equipped_item","equipment_slot":"mainhand","item_condition":{"type":"apoli:ingredient","ingredient":{"item":"minecraft:totem_of_undying"}},"inverted":true},{"type":"apoli:equipped_item","equipment_slot":"offhand","item_condition":{"type":"apoli:ingredient","ingredient":{"item":"minecraft:totem_of_undying"}},"inverted":true}]}


来源：data/ssc_addon/powers/wild_cat_sp_lifesaving_tail.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Night Force ssc_addon:wild_cat_sp_night_strength

能力 ID：ssc_addon:wild_cat_sp_night_strength；类型：apoli:modify_damage_dealt。
You deal more damage at night. (Note: This bonus applies on hit and may not appear in the inventory).
condition：{"type":"apoli:and","conditions":[{"type":"apoli:time_of_day","compare_to":13000,"comparison":">="},{"type":"apoli:time_of_day","compare_to":23000,"comparison":"<="}]}
modifier：{"operation":"addition","value":1.0,"name":"Wild Cat SP Night Strength"}


来源：data/ssc_addon/powers/wild_cat_sp_night_strength.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## Permanent Night Vision ssc_addon:wild_cat_sp_night_vision

能力 ID：ssc_addon:wild_cat_sp_night_vision；类型：apoli:night_vision。
You have permanent night vision.


来源：data/ssc_addon/powers/wild_cat_sp_night_vision.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## wild_cat_sp_vf_jump_boost ssc_addon:wild_cat_sp_vf_jump_boost

能力 ID：ssc_addon:wild_cat_sp_vf_jump_boost；类型：apoli:multiple。



来源：data/ssc_addon/powers/wild_cat_sp_vf_jump_boost.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。

## wild_cat_sp_vf_speed_up ssc_addon:wild_cat_sp_vf_speed_up

能力 ID：ssc_addon:wild_cat_sp_vf_speed_up；类型：apoli:multiple。



来源：data/ssc_addon/powers/wild_cat_sp_vf_speed_up.json；SSCA 8.0.1-dev.101 主线工作树，基线 4ceb308ebcff，SSC 1.10.0。数值是出厂默认，服务器配置与数据包优先。
