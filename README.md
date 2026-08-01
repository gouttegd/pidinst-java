PIDInst-Java - Persistent Identification of Instruments for Java
================================================================

PIDInst-Java is a library aiming to support the
[PIDInst standard](https://www.pidinst.org/) in Java applications.

Usage
-----
Currently, the library provides nothing more than a set of Java classes
and enums representing the PIDInst model in Java.

Use the [LinkML-Java runtime](https://incenp.org/dvlpt/linkml-java/) to
load PIDInst data into a `PIDInstInstrument` object from a JSON or YAML
file conformant with the (proposed) LinkML schema for PIDInst:

```java
import java.io.File;

import org.incenp.linkml.ext.DataFormat;
import org.incenp.linkml.ext.ObjectLoader;
import org.incenp.pidinst.model.PIDInstInstrument;

/* ... */
ObjectLoader loader = new ObjectLoader();
File pidinstFile = new File("my-instrument.json");
PIDInstInstrument instrument = loader.loadObject(pidinstFile,
                                                 PIDInstInstrument.class,
                                                 DataFormat.JSON);
```

Homepage and repository
-----------------------
At some point, the project will be located at
<https://incenp.org/dvlpt/pidinst-java/>. The source code is available
in a Git repository at <https://github.com/gouttegd/pidinst-java>.

Copying
-------
PIDInst-Java is distributed under the terms of the 3-clause BSD license.
The full license is included in the [COPYING file](COPYING) of the
source distribution.
