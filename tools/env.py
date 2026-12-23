#!/usr/bin/env python3
"""Portable tool discovery for the MadTikTok reverse-engineering toolchain.

Resolution order: explicit flag -> environment variable -> PATH -> repo-local
tools/bin. Environment overrides: JADX, JAVA_HOME, SMALI_JAR, BAKSMALI_JAR.
"""
from __future__ import annotations
import os, shutil
from pathlib import Path

TOOLS = Path(__file__).resolve().parent
PROJECT = TOOLS.parent


def _first_file(*candidates):
    for c in candidates:
        if not c:
            continue
        p = Path(c).expanduser()
        if p.is_file():
            return p
    return None


def java_path(hint=None):
    if hint and Path(hint).is_file():
        return Path(hint)
    env_home = os.environ.get("JAVA_HOME")
    if env_home:
        p = Path(env_home) / "bin" / "java"
        if p.is_file():
            return p
    found = shutil.which("java")
    return Path(found) if found else None


def jadx_path(hint=None, project=None):
    if hint:
        return _first_file(hint)
    env = os.environ.get("JADX")
    if env:
        return _first_file(env)
    found = shutil.which("jadx")
    if found:
        return Path(found)
    roots = []
    if project:
        project = Path(project)
        roots += [project, project.parent]
    roots.append(Path.home() / "Downloads")
    for root in roots:
        for p in sorted(root.glob("jadx-*/bin/jadx"), reverse=True):
            if p.is_file():
                return p
    return None


def jar_path(name, hint=None):
    if hint:
        return _first_file(hint)
    env_name = name.upper().replace("-", "_").replace(".jar", "_JAR")
    env = os.environ.get(env_name)
    if env:
        return _first_file(env)
    local = TOOLS / "bin" / name
    if local.is_file():
        return local
    return None


def smali_jar(hint=None):
    return jar_path("smali.jar", hint)


def baksmali_jar(hint=None):
    return jar_path("baksmali.jar", hint)
