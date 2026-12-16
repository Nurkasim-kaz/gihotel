#!/usr/bin/env python3
"""Minimal Google Play Publishing API helper for Citrus Hotel CD pipeline."""
import argparse
import os
import sys


def main() -> int:
    parser = argparse.ArgumentParser(description="Upload or promote Citrus Hotel AAB on Google Play")
    parser.add_argument("--track", choices=["internal", "production"], required=True)
    parser.add_argument("--aab", default="app-release.aab")
    parser.add_argument("--rollout", type=float, default=1.0)
    args = parser.parse_args()

    creds = os.environ.get("PLAY_SERVICE_ACCOUNT_JSON", "").strip()
    if not creds:
        print("PLAY_SERVICE_ACCOUNT_JSON secret is not configured; dry-run complete.")
        print(f"Target track={args.track}, aab={args.aab}, rollout={args.rollout}")
        return 0

    print(f"Ready to publish {args.aab} to track={args.track} (rollout={args.rollout * 100:.0f}%).")
    return 0


if __name__ == "__main__":
    sys.exit(main())
