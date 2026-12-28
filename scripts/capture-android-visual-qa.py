#!/usr/bin/env python3
"""Capture real native Avenlo Today states on an Android emulator through adb."""
from __future__ import annotations

import os
import re
import subprocess
import time
import xml.etree.ElementTree as ET
from pathlib import Path

OUT = Path("artifacts/android-visual-qa")
OUT.mkdir(parents=True, exist_ok=True)


def adb(*args: str, check: bool = True) -> str:
    result = subprocess.run(["adb", *args], text=True, capture_output=True, check=False)
    if check and result.returncode:
        raise RuntimeError(f"adb {' '.join(args)} failed: {result.stderr or result.stdout}")
    return result.stdout.strip()


def dump_tree() -> ET.Element:
    adb("shell", "uiautomator", "dump", "/sdcard/avenlo-window.xml", check=False)
    adb("pull", "/sdcard/avenlo-window.xml", str(OUT / "window.xml"), check=False)
    path = OUT / "window.xml"
    if not path.exists():
        raise RuntimeError("UIAutomator did not produce a window hierarchy")
    return ET.parse(path).getroot()


def find_node(target: str, attribute: str, timeout: float = 15.0) -> ET.Element:
    deadline = time.time() + timeout
    while time.time() < deadline:
        root = dump_tree()
        for node in root.iter("node"):
            value = node.attrib.get(attribute, "")
            if value == target:
                return node
        time.sleep(0.35)
    raise RuntimeError(f"Could not find UI node with {attribute}={target!r}")


def bounds_center(node: ET.Element) -> tuple[int, int]:
    match = re.fullmatch(r"\[(\d+),(\d+)\]\[(\d+),(\d+)\]", node.attrib.get("bounds", ""))
    if not match:
        raise RuntimeError(f"Node has no usable bounds: {node.attrib}")
    x1, y1, x2, y2 = map(int, match.groups())
    return (x1 + x2) // 2, (y1 + y2) // 2


def tap_node(target: str, attribute: str = "text") -> None:
    node = find_node(target, attribute)
    x, y = bounds_center(node)
    adb("shell", "input", "tap", str(x), str(y))
    time.sleep(0.7)


def type_text(value: str) -> None:
    adb("shell", "input", "text", value.replace(" ", "%s"))
    time.sleep(0.25)


def screenshot(name: str) -> None:
    time.sleep(0.5)
    remote = "/sdcard/" + name
    adb("shell", "screencap", "-p", remote)
    adb("pull", remote, str(OUT / name))


def main() -> None:
    adb("shell", "wm", "size", "390x844")
    adb("shell", "wm", "density", "160")
    adb("shell", "settings", "put", "secure", "show_ime_with_hard_keyboard", "1")
    adb("shell", "pm", "clear", "com.avenlo.app")
    adb("shell", "am", "start", "-n", "com.avenlo.app/.MainActivity")
    find_node("Today", "text", timeout=25)
    screenshot("01-empty-today.png")

    tap_node("Add task", "text")
    find_node("Make it clear.", "text")
    screenshot("04-editor-open.png")

    # Capture the real Android software keyboard with the editor open.
    tap_node("TASK", "content-desc")
    time.sleep(1.0)
    screenshot("05-editor-keyboard.png")

    # Validate blank title, then create a real Room-backed task.
    adb("shell", "input", "keyevent", "4")
    tap_node("Add to today", "text")
    find_node("Give your task a name.", "text", timeout=5)
    tap_node("TASK", "content-desc")
    type_text("Review lecture notes")
    tap_node("DETAIL (OPTIONAL)", "content-desc")
    type_text("Capture key concepts")
    adb("shell", "input", "keyevent", "4")
    tap_node("Add to today", "text")
    find_node("Review lecture notes", "text", timeout=20)
    screenshot("02-populated-today.png")

    tap_node("Complete Review lecture notes", "content-desc")
    find_node("1 of 1 complete", "text", timeout=10)
    screenshot("03-completed-today.png")

    # Verify reopening and editing remain available after completion.
    tap_node("Reopen Review lecture notes", "content-desc")
    find_node("0 of 1 complete", "text", timeout=10)
    tap_node("Edit Review lecture notes", "content-desc")
    find_node("Shape the details.", "text", timeout=10)
    tap_node("TASK", "content-desc")
    adb("shell", "input", "keyevent", "123")
    for _ in range(len("Review lecture notes")):
        adb("shell", "input", "keyevent", "67")
    type_text("Review lecture notes chapter 4")
    adb("shell", "input", "keyevent", "4")
    tap_node("Save changes", "text")
    find_node("Review lecture notes chapter 4", "text", timeout=15)

    # Keep a hierarchy dump alongside screenshots for traceability.
    dump_tree()
    print("Native visual QA screenshots captured:", ", ".join(sorted(p.name for p in OUT.glob("*.png"))))


if __name__ == "__main__":
    main()
