#!/usr/bin/env python3

import click
from pathlib import Path
from linkml.generators.javagen import JavaGenerator


HEADER = """/*
 * PIDInst-Java - PIDInst library for Java
 * Copyright © 2026 Damien Goutte-Gattat
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *   (1) Redistributions of source code must retain the above copyright
 *   notice, this list of conditions and the following disclaimer.
 *
 *   (2) Redistributions in binary form must reproduce the above
 *   copyright notice, this list of conditions and the following
 *   disclaimer in the documentation and/or other materials provided
 *   with the distribution.
 *
 *   (3) Neither the name of the copyright holder nor the names its
 *   contributors may be used to endorse or promote products derived
 *   from this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDER AND CONTRIBUTORS
 * "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT
 * LIMITED TO, THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR
 * A PARTICULAR PURPOSE ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT
 * HOLDER OR CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT,
 * INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING,
 * BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS
 * OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED
 * AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT
 * LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY
 * WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 */

 """


def cleanup_dir(directory: Path) -> None:
    if directory.exists():
        for file in directory.iterdir():
            file.unlink()
        directory.rmdir()


@click.option("--output-directory",
              type=click.Path(dir_okay=True, file_okay=False),
              default=Path("src/main/java"))
@click.option("--linkml-directory",
              type=click.Path(dir_okay=True, file_okay=False, exists=True),
              default=Path("src/main/linkml/schemas"))
@click.option("--template-directory",
              type=click.Path(dir_okay=True, file_okay=True, exists=True),
              default=Path("src/main/linkml/templates"))
@click.command()
def cli(output_directory: Path, linkml_directory: Path, template_directory: Path) -> None:

    cleaned_up_dirs = {}

    for schema in linkml_directory.glob("**/*.yaml"):
        package_dir = schema.relative_to(linkml_directory).parent
        output_dir = output_directory / package_dir
        if output_dir not in cleaned_up_dirs:
            cleanup_dir(output_dir)
            cleaned_up_dirs[output_dir] = 1
        output_dir.mkdir(parents=True, exist_ok=True)

        package_name = package_dir.as_posix().replace("/", ".")
        gen = JavaGenerator(schema, true_enums=True, use_aliases=True,
                            package=package_name, template_dir=template_directory)
        bundle = gen.render(template_variant="org.incenp.linkml")

        for filename, code in bundle.files.items():
            if filename in ["PIDInstVersionable.java", "PIDInstIsIdentifiableEntity.java"]:
                continue
            file = output_dir / filename
            with file.open(mode="w", encoding="UTF-8") as f:
                f.write(HEADER)
                f.write(code)


if __name__ == "__main__":
    cli()
