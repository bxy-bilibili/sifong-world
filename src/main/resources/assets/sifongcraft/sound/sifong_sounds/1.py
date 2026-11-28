#!/usr/bin/env python3
"""
将当前目录下所有 .mp3 文件转换为真正的 OGG (Vorbis) 格式。
输出文件名 = 原文件名（不含扩展名） + .ogg
"""

import os
import subprocess
import sys
import shutil

def check_ffmpeg():
    if shutil.which("ffmpeg") is None:
        print("错误: 未找到 ffmpeg，请先安装并确保它在 PATH 中。")
        sys.exit(1)

def convert_mp3_to_ogg(directory="."):
    mp3_files = [f for f in os.listdir(directory)
                 if f.lower().endswith(".mp3") and os.path.isfile(os.path.join(directory, f))]

    if not mp3_files:
        print("当前目录没有 .mp3 文件。")
        return

    print(f"找到 {len(mp3_files)} 个 mp3 文件，开始转换...\n")
    success, failed = 0, []

    for mp3 in mp3_files:
        base = os.path.splitext(mp3)[0]
        src = os.path.join(directory, mp3)
        dst = os.path.join(directory, base + ".ogg")

        if os.path.exists(dst):
            print(f"跳过（已存在）: {dst}")
            continue

        # -vn: 丢弃视频/封面流；-c:a libvorbis: 使用 Vorbis 编码；-q:a 5: 约 160kbps 可变码率
        cmd = [
            "ffmpeg", "-y", "-i", src,
            "-vn",
            "-c:a", "libvorbis",
            "-q:a", "5",
            dst,
        ]

        print(f"转换: {mp3} -> {base}.ogg")
        try:
            result = subprocess.run(cmd, stdout=subprocess.DEVNULL,
                                    stderr=subprocess.PIPE, check=True)
            success += 1
        except subprocess.CalledProcessError as e:
            print(f"  失败: {e.stderr.decode(errors='ignore')[:200]}")
            failed.append(mp3)
            # 删除可能生成的不完整文件
            if os.path.exists(dst):
                os.remove(dst)

    print(f"\n完成: 成功 {success} 个，失败 {len(failed)} 个。")
    if failed:
        print("失败的文件：")
        for f in failed:
            print("  -", f)

if __name__ == "__main__":
    check_ffmpeg()
    convert_mp3_to_ogg(".")