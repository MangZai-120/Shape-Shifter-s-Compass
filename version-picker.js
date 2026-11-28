"use strict";

const compassPackFormats = new Map([["1.20.1", 15], ["1.21.1", 34]]);
const releaseFamilies = new Set(minecraftVersions.release.flatMap(version => {
    const match = /^(\d+\.\d+)\.\d+$/.exec(version);
    return match ? [match[1] + ".*"] : [];
}));
const versionChoices = new Map([
    ...Array.from(compassPackFormats.keys(), id => [id, "正式版"]),
    ...minecraftVersions.release.map(id => [id, "正式版"]),
    ...Array.from(releaseFamilies, id => [id, "版本前缀"]),
    ...minecraftVersions.snapshot.map(id => [id, "快照 / 预览"]),
    ...[...minecraftVersions.old_beta, ...minecraftVersions.old_alpha].map(id => [id, "早期版本"])
]);

function versionPicker(parent, {id, title, selected, single = false, change}) {
    const choices = single ? new Map(Array.from(compassPackFormats.keys(), v => [v, ""])) : versionChoices;
    const values = new Set(selected);
    const wrapper = el("div", undefined, "version-picker");
    const label = el("label", title);
    const tags = el("div", undefined, "version-tags");
    const input = el("input");
    const list = el("ul", undefined, "version-options");
    const status = el("p", "", "version-status");
    let matches = [], active = -1;
    label.htmlFor = input.id = id;
    input.type = "search";
    input.autocomplete = "off";
    input.placeholder = "搜索 Minecraft 版本";
    input.setAttribute("role", "combobox");
    input.setAttribute("aria-autocomplete", "list");
    input.setAttribute("aria-expanded", "false");
    input.setAttribute("aria-controls", list.id = id + "-options");
    list.setAttribute("role", "listbox");
    list.setAttribute("aria-label", title);
    list.hidden = true;
    status.setAttribute("role", "status");
    const search = add(el("div", undefined, "version-search"), input, list);
    parent.append(add(wrapper, label, tags, search, status));

    function drawTags() {
        tags.replaceChildren();
        if (!values.size) tags.append(el("span", "不限 Minecraft 版本", "hint"));
        for (const value of values) {
            if (single) {
                tags.append(el("span", value, "version-tag"));
                continue;
            }
            const tag = btn(value + " ×", () => {
                values.delete(value);
                change([...values]);
                drawTags();
                input.focus();
                suggest();
            }, "version-tag");
            tag.setAttribute("aria-label", "移除版本 " + value);
            tags.append(tag);
        }
    }

    function close() {
        list.hidden = true;
        input.setAttribute("aria-expanded", "false");
        input.removeAttribute("aria-activedescendant");
        status.textContent = "";
        active = -1;
    }

    function choose(value) {
        if (!choices.has(value)) return;
        if (single) values.clear();
        values.add(value);
        change([...values]);
        input.value = "";
        drawTags();
        input.focus();
        if (single) close(); else suggest();
    }

    function suggest() {
        const query = input.value.trim().toLowerCase();
        const hits = [...choices.keys()].filter(value => !values.has(value) && value.toLowerCase().includes(query));
        const exact = hits.findIndex(value => value.toLowerCase() === query);
        if (exact > 0) hits.unshift(hits.splice(exact, 1)[0]);
        matches = hits.slice(0, 8);
        active = -1;
        list.replaceChildren();
        input.removeAttribute("aria-activedescendant");
        matches.forEach((value, i) => {
            const option = add(el("li"), el("span", value), el("small", choices.get(value)));
            option.id = list.id + "-" + i;
            option.setAttribute("role", "option");
            option.setAttribute("aria-selected", "false");
            option.onmousedown = event => event.preventDefault();
            option.onclick = () => choose(value);
            list.append(option);
        });
        list.hidden = !matches.length;
        input.setAttribute("aria-expanded", String(matches.length > 0));
        status.textContent = matches.length ? "" : (query ? "没有可添加的匹配版本" : "已选中全部候选版本");
    }

    input.onfocus = input.oninput = suggest;
    input.onclick = () => { if (list.hidden) suggest(); };
    input.onblur = close;
    input.onkeydown = event => {
        if (event.isComposing) return;
        if (event.key === "Escape" && !list.hidden) {
            event.preventDefault();
            event.stopPropagation();
            close();
        } else if (event.key === "ArrowDown" || event.key === "ArrowUp") {
            event.preventDefault();
            if (list.hidden) suggest();
            if (!matches.length) return;
            const direction = event.key === "ArrowDown" ? 1 : -1;
            active = active < 0 ? (direction > 0 ? 0 : matches.length - 1)
                                : (active + direction + matches.length) % matches.length;
            Array.from(list.children).forEach((n,i) => n.setAttribute("aria-selected", String(i === active)));
            input.setAttribute("aria-activedescendant", list.children[active].id);
            list.children[active].scrollIntoView({block:"nearest"});
        } else if (event.key === "Enter") {
            event.preventDefault();
            if (!list.hidden && matches.length) choose(matches[active < 0 ? 0 : active]);
        }
    };
    drawTags();
}
