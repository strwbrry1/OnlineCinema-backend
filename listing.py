import os

# корни проектов (при необходимости поменяй)
PROJECTS = {
    "backend": "./src",
    "frontend": "./front/src",
}

EXTENSIONS = {".java", ".js", ".jsx"}
OUTPUT_FILE = "code_listing.txt"


def collect_files(root):
    result = []
    for dirpath, _, filenames in os.walk(root):
        for name in filenames:
            if os.path.splitext(name)[1] in EXTENSIONS:
                result.append(os.path.join(dirpath, name))
    return sorted(result)


with open(OUTPUT_FILE, "w", encoding="utf-8") as out:
    for project_name, src_path in PROJECTS.items():
        if not os.path.isdir(src_path):
            continue

        out.write(f"\n{'=' * 80}\n")
        out.write(f"PROJECT: {project_name}\n")
        out.write(f"SRC: {src_path}\n")
        out.write(f"{'=' * 80}\n\n")

        for filepath in collect_files(src_path):
            out.write(f"\n{'-' * 80}\n")
            out.write(f"FILE: {filepath}\n")
            out.write(f"{'-' * 80}\n")

            with open(filepath, "r", encoding="utf-8", errors="ignore") as f:
                out.write(f.read())
                out.write("\n")

print(f"Listing saved to {OUTPUT_FILE}")
