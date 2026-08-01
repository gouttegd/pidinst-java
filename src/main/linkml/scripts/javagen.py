#!/usr/bin/env python3

import os
import click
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


@click.option("--sssom-schema",
              type=click.Path(exists=True, dir_okay=False),
              default="src/main/linkml/schemas/pidinst-schema-1_1.yaml")
@click.option("--output-directory",
              default="src/main/java/org/incenp/pidinst/model")
@click.command()
def cli(sssom_schema, output_directory):
    gen = JavaGenerator(sssom_schema, true_enums=True, use_aliases=True,
                        package="org.incenp.pidinst.model")
    bundle = gen.render(template_variant="org.incenp.linkml")

    os.makedirs(output_directory, exist_ok=True)
    for filename, code in bundle.files.items():
        if filename in ["PIDInstVersionable.java", "PIDInstIsIdentifiableEntity.java"]:
            continue
        path = os.path.join(output_directory, filename)
        with open(path, "w", encoding="UTF-8") as f:
            f.write(HEADER)
            f.write(code)


if __name__ == "__main__":
    cli()
