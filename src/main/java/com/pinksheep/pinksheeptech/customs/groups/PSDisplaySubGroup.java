package com.pinksheep.pinksheeptech.customs.groups;

import com.balugaq.jeg.api.interfaces.DontShowInSearch;
import io.github.thebusybiscuit.slimefun4.api.items.groups.NestedItemGroup;
import io.github.thebusybiscuit.slimefun4.api.items.groups.SubItemGroup;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;

/**
 * 纯展示子组（公告说明 / 内测贡献者 / 粉羊留言册 / 历史洪流之书）。
 *
 * <p>与普通 {@link SubItemGroup} 行为完全一致，仅在类上标注 JEG 的
 * {@link DontShowInSearch}：JEG 构建搜索池时按
 * {@code item.getItemGroup().getClass().isAnnotationPresent(DontShowInSearch.class)}
 * 跳过本组全部物品——组内文本展示物品（公告、贡献者名单等）不再参与 JEG 搜索，
 * 但分组页面照常显示、点击查看不受影响（类似背景装饰物品的定位）。</p>
 *
 * <p>注意：该注解只被 JEG 读取；不装 JEG 时无任何效果，物品行为与普通子组一致。</p>
 */
@DontShowInSearch
public class PSDisplaySubGroup extends SubItemGroup {

    public PSDisplaySubGroup(NamespacedKey key, NestedItemGroup parent, ItemStack item) {
        super(key, parent, item);
    }
}
