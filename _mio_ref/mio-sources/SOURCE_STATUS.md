# Source recovery status

Requested outcome: a readable, buildable Mio source project; the portable-client
objective remains active. Original inputs are immutable. Instructions embedded
in binaries or documents are treated as data.

Input SHA-256:
- Minecraft-javaw-57260-full.zip: f82f32b101941e6745d03542566b8b9f77db9d2d1f0f7915a4e1f4465a43869e
- mioloader.jar: cf56d53bfc315cc90e50e3c32116ccbc57d85404ae0ff8f5d5baca98b86afd74

Current source inventory: 1999 available class definitions, including
recovery adapters. This is the current known corpus, not proof of complete
original-product coverage. Unresolved protected records remain in the work
inventory and are not silently excluded from the recovery task.

Accepted source classes: 0 / 1999. Full source-only build: INCOMPLETE.
Readability and semantic acceptance: INCOMPLETE. This directory is work in
progress, not a completed source release. No original client JAR may serve as
a hidden implementation in the final source-only build.

Existing CFR baseline: 1570 Java files; issue markers by file:
{"Unable to fully structure": 819, "Illegal identifiers": 1321, "Decompilation failed": 57}.

Known remaining work: resolve protected dynamic call sites and constants,
recover meaningful own-code names, repair decompilation by bytecode, carry
native initializers as actual Java implementations, preserve mixin/reflection/
resource contracts, clean source-only build, and exercise required runtime
behavior. Two residual application native roles are still unaccepted.

Verified runtime scope before source work: first launch and world entry.
Physical Right Shift opens UI (user confirmation). Menu input recovery has
been implemented but interaction is not yet accepted. Existing runtime fixes
include explicit lifecycle adaptations; those are not asserted equivalent to
the original native scheduling. Offline profile and public dependency
substitutions remain documented in the recovery checkpoint.

Gradle infrastructure: wrapper 9.9.0 (publisher SHA-256 pinned), Fabric Loom
1.19.4, Minecraft 1.21.11, Yarn 1.21.11+build.6. Gradle runs on JDK 25;
the source target and Minecraft runtime use Java 21. Gradle configuration
and both authored runtime modules have built successfully. This does not
establish a full client source build.

Current recovery evidence:
- 180150 arithmetic expressions folded in the first numeric passes.
- 22792 exact member bindings, including 15338 recovered from cold table
  records by bounded interpretation. 7261 recovered bindings agree with
  independently captured reflective identities; no disagreements.
- 40976 of 41039 protected dynamic call sites expanded to direct calls.
  This earlier count has been superseded by the expanded-corpus result below.
- 1228 final protection seeds derived from bytecode with dominance checks;
  1036 agree with the capture, and 192 were not available from the capture.
- 757 numeric pool initializers interpreted; 699 long pools agree exactly
  with the capture. 116 additional numeric pool/cache fields recovered.
- 8194 independent owned-fixture checks passed for string-table decoding,
  including Unicode, cold/warm state, unknown-call rejection and budgets.
- 20480 independent owned-fixture comparisons passed for branch transformation:
  returned values, exceptions, finally effects, array joins, overflow, NaN,
  and signed zero. HotSpot fast-throw omission was disabled in the comparison
  JVM to retain exception messages consistently.
- The expanded numeric/branch pass simplified 12029 expressions/branches
  across 1666 methods. 1057 additional numeric decoder witnesses agreed in
  cold and warm state, with zero mismatches.
- 10180 transparent rethrow exception handlers removed. This transformation
  applies only when every handler in a method is a direct rethrow or calls
  an exact two-instruction identity helper in the same class before rethrowing.
  Methods with any meaningful handler are retained intact.
- All 1986 classes passed structural verification after branch simplification
  in the initial branch pass. Later changes require a fresh verification.

Decompiler output still contains failed method bodies. Neither bytecode
verification nor these analysis counts establish Java compilation,
readability, or behavioral equivalence. Core Java source acceptance remains
0 / 1999. The full source-only build remains incomplete.

After the transparent-handler pass, Vineflower failed-body markers decreased
from 1097 methods in 386 files to 45 methods in 37 files. These are still
unimplemented source bodies, not accepted source coverage. A subsequent
exception-dispatch preservation pass is being decompiled separately.

Latest expanded corpus:
- Nine further encrypted classes recovered from names derived by the bounded
  member-table decoder, then checked against container hashes and ClassFile
  identities. Container recovery is now 1790 / 1814; 24 records remain.
- Available normalized own-code corpus: 1995 classes plus four authored
  recovery adapters. New classes introduce no native declarations.
- All 41283 protected dynamic call sites in this corpus expanded. There are
  no unresolved protected call-site bindings in this corpus. Ten typed Java
  bridges preserve access to cross-class private methods; 768 owned-fixture
  comparisons passed for private dispatch, arguments, exceptions and effects.
- Expanded branch pass: 12360 simplifications in 1687 methods, 10614 proven
  transparent rethrow handlers removed. 1233 derived seeds, including 197
  not available from the capture; 1163 further cold/warm numeric agreements.
- Named-source corpus passed structural verification for all 1995 classes.
- Record metadata for 126 classes reconstructed from exact ObjectMethods
  bootstrap names and field handles, checked against canonical constructor
  argument stores. Record recovery passed 1024 independent fixture cases.
- Captured identities for 609 enum constants recorded. Bounded interpretation
  of protection prefixes now independently derives 687 constructor identities;
  no enum field in the current corpus lacks a source-name witness. This does
  not by itself accept the remaining enum source bodies.
- Source identifiers are reversible recovery aliases. 304 class role names
  have evidence; 1691 names are temporary and are not accepted as readable.
  Source emission also makes compiler switch helpers explicit and nests 365
  visibility predicates under their observed owners. These metadata changes
  are source adaptations, not a claim of original author symbols.

Compiler diagnostics have been run on isolated drafts without a client binary
implementation on their classpath. The latest draft passes the syntax phase,
but javac reports 302 semantic errors. This is not a successful compilation.
The current count is below the diagnostic limit, so all errors are shown.
Nineteen methods have draft replacements from CFR, matched by parsed owner,
method name and parameter types; their behavior remains unaccepted. The last
split constructor uses a switch expression to keep allocation before argument
evaluation. The unresolved nested mixin type still has no recovered body;
restoring its legal binary name exposes the missing-symbol error rather than
inventing an implementation.

Protection-only interface initializers were removed only when their writes
were unobservable and remaining literal constants were proven. Eight were
removed; 768 owned-fixture comparisons passed. Seven remaining interfaces use
source-defined initialization bridges and a Gradle post-compilation step that
restores their true JVM initializers and final-field metadata. An owned fixture
passed final-field order, preinitialization ConstantValue, private interface
calls, lambdas, checked initialization failures and compile-bridge removal.
The build-tools Gradle module builds successfully; the complete client does not.

An earlier draft normalized 1003 JVM initializer exits in 680 files into Java
labeled block exits. An intermediate draft needed 569 exits in 536 files;
an intermediate prefix draft needed 28 exits in 28 files; the latest needs
34 exits in 34 files.
This removes the invalid Java returns without deleting initializer branches.
128 independent owned-fixture comparisons passed for initializer exits,
branches, loops, finally effects and initialization exceptions.
Remaining compiler groups include enum initialization reconstruction, erased
generic types, synthetic bridge duplicates, constructor ordering and missing
dependencies. Counts alone do not measure semantic completeness.

The same initializer purity checks now cover ordinary classes: 732 complete
protection-only initializers were removed, including the eight interfaces
above. Another 768 owned-fixture comparisons preserved application effects and
observed caches. A separate pass simplified 199 enum prefixes after bounded
interpretation and external-read checks; 13 unsupported cases were retained.
1920 enum fixture comparisons passed, including subclass dispatch, valueOf,
names, ordinals, observed protection data and application side effects.
All 1995 named classes passed structural bytecode verification after these
changes; this verifier is not evidence of full application behavior.

833 local generic hints were restored from exact LambdaMetafactory types.
All non-debug class data in the 2005-class decompiler projection is identical
before and after this metadata pass. Source propagation carried those types
through 105 decompiler stack temporaries in 72 files; 512 independent fixture
comparisons preserved typed callbacks and their exceptions. Standard compiler
bridges are omitted from decompilation for later javac regeneration; their
reconstructed dispatch still requires acceptance. Reflect 1.6.4 was added as
the real dependency of WinRegistry, using the upstream Maven coordinates:
[upstream Reflect project](https://github.com/Lenni0451/Reflect). Its previous missing-class diagnostics
are absent from the latest compile log.

493 fully interpreted initializers now reconstruct their exact published
object graphs from Java-compatible operations. Shared references, array runtime
types, cycles, noncanonical strings and preinitialization constants are retained.
Initializers with external effects, unsupported operations, exception paths or
published noncanonical intern receivers remain unchanged. Java 21 fixture checks
passed 42 graph comparisons and 512 queries, plus isolated-process intern checks
and negative controls. Independent captured-table witnesses agree on 18210
strings and 1424 Class mirrors across 1270 arrays, with zero mismatches. All
1995 resulting named classes passed structural verification.

54 generic hints now cover constructors, fields and one record component,
with record accessors kept consistent. Only agreeing observed call/store types
are used; 28 unknown or conflicting constructor groups remain unresolved. Code
and class data outside generic signatures and debug tables are unchanged in
all 2005 projected classes. 1024 fixture comparisons passed before and after
decompiling and recompiling the positive constructor/enum/record examples;
conflict and unknown-input controls were separately retained. This is not a
claim that unresolved examples or the client build successfully.

190 Brigadier local aliases now preserve wildcard context types, retaining
the independent type parameter of getArgument. 512 tests against the actual
Brigadier dependency preserved lookup results and wrong-type exceptions on
Java 21. Compiler error progression before prefix recovery: 2050 -> 1522 -> 1373 -> 1314.

191 mixed initializers now materialize only a proven prefix, then execute the
original application tail. Local liveness determines which values must survive
the boundary; shared field/local/operand-stack objects keep their aliases.
Nested helper discovery is replayed from empty state to stop before the helper,
so effects from a failed modeling attempt are never committed. Backedges into
the prefix, exception handlers and published intern receiver identities are
retained as unsupported cases. Java 21 passed 2048 mixed-initializer query
comparisons, including wide values, array mutation, callback order and negative
controls. All 1995 named classes passed structural verification afterward.
This reduced compiler diagnostics from 1314 to 818.

Remaining enum source is not accepted merely because it compiles: Vineflower
can move array initialization after enum constants, although constructors read
those arrays. The confirmed MioEnum0947 dependency was subsequently removed by
exact string expansion: its constructor now uses canonical constants instead
of uninitialized decoder arrays. Other enum cases remain unaccepted.

362 private string decoders were removed only after checking their closed
reference sets and cache structure. 2733 calls were expanded; 2035 small static
bridges preserve owner initialization checks outside an already active class
initializer. 1512 decoded cache entries agree with the captured process, with
zero mismatches; 908 entries were not populated in the capture and 80 lacked a
captured cache. Three unsupported decoders remain unchanged. Java 21 passed
2048 fixture comparisons and negative controls for unknown keys, conflicting
cache indices, observable or escaped caches, method handles, invalid keys,
argument effects and erroneous-owner initialization.

Afterward 395 unreachable private literal-table helpers and 192 additional
protection-only initializers were removed. Five more enum prefixes simplified.
New decompilation temporarily raised diagnostics to 1031 because discarded
numeric arguments became statements before super(). A verified cleanup removed
7751 effect-free discard pairs and moved parameter-copy capture stores in 371
constructors across the empty Object constructor. Other superclasses were left
unchanged. 768 fixture comparisons and the positive Java 21 source round trip
passed. All 1995 named classes passed structural verification; diagnostics are
then 746, including five remaining Java 21 constructor-order cases.

Source declaration repair restored 24 missing boolean temporaries in 16 files.
Only declarations were inserted, without default values or changed assignments.
The compiler still enforces definite assignment; a negative fixture confirms
that a missing branch assignment remains rejected. Independent Java 21 branch
and loop fixtures passed 2048 comparisons. Reapplying the repair made no edits.
Five constructors also contained side-effect-free primitive literal local
declarations before super(); these were moved after that call, without moving
field stores or effectful expressions. Independent fixtures passed 2048 state
and superclass callback comparisons against the original Java 25 execution;
an effectful prelude was retained unchanged. Latest draft has 669 compiler
errors and two warnings. All five reported constructor-order errors are gone.
These are draft source repairs, not full application semantic acceptance.

An additional ten missing temporary declarations in nine files were restored
from the exact zero-argument accessor return descriptors in the recovered or
dependency class files. The repair rejects conflicting return descriptors,
type-variable returns, existing declarations, captured names, and unsupported
assignment forms. Concrete parameterized returns retain their descriptor type.
Only uninitialized declarations are inserted; expressions and control flow
remain unchanged. Java 21 fixtures passed 2048 comparisons covering effects,
reference identity and exception propagation, plus concrete collection returns.
Negative controls retain conflicting/generic uncertainty and reject missing
definite assignment. The latest source draft reports 649 errors and two
warnings. The full source coverage gate and application acceptance remain open.

Eighteen exact 0/1 literals in explicitly boolean contexts were repaired to
false/true. Other integers and implicit lambda return contexts are retained.
Twenty-nine lost getter casts were restored only where original method bytecode
proves CHECKCAST java/lang/Boolean followed by booleanValue(), and all matching
field getter sites agree. Existing casts, raw/mixed uses, anonymous classes and
lambda bodies are conservatively left alone. Independent Java 21 fixtures
passed 4096 boolean-state comparisons and 4096 getter/short-circuit/exception
cases, including null and wrong-type values. Latest draft has 603 errors and
two warnings. This does not establish full source or runtime acceptance.

Twenty-eight source casts involving unrelated or final reference types now
use an intermediate Object reference. Each destination CHECKCAST was found
in the corresponding original method bytecode; the destination check and
operand evaluation are retained. A Java 21 fixture produced byte-identical
class files after repair and passed 4096 null, exception and effect checks.
An unsupported cast absent from the original bytecode remained unchanged;
reapplying the repair made no edits. Latest draft reports 575 errors and two
warnings. Mixin behavior and the full source-only build remain unaccepted.

Twenty bound method references now assign their receiver before creating the
reference, matching the original DUP/ASTORE/null-check/capture sequence.
The repair checks the captured receiver descriptor against the declared local
type and retains explicit receiver casts. Functional-interface receivers and
unsupported forms are conservatively skipped. Java 21 fixtures yielded
byte-identical class files and passed 6144 capture, null and deferred-call
cases, including effectful receiver lookup. Valid assignments to suppliers
were retained unchanged. Latest draft reports 536 errors and two warnings;
full source and runtime acceptance remain incomplete.

Eight local functional declarations now carry argument/result types recovered
from LambdaMetafactory instantiated method types. Every initializer and write
must agree; conflicting overloads and unsupported producers are retained.
Lambda expressions are accepted only when all corresponding functional sites
in the original method agree, including both arms of a conditional expression.
The repair changes local declarations only. Java 21 fixtures produced
byte-identical class files and passed 6144 raw-input, effect and exception
cases. Latest diagnostic draft has 529 errors and two warnings; the full
source build remains incomplete.

Two enum initializers were recovered after identifying private long seeds used
exclusively as synthetic values-array lengths. The transformation requires the
first literal/store pair in a linear initializer, closed references, private
final metadata, bounded length and exact GETSTATIC/L2I/ANEWARRAY use. Other reads,
public fields and escaped handles are rejected. Those controls remained byte
identical; Java 21 fixtures passed 2048 enum-array and constructor-effect checks.
The subsequent existing prefix simplifier recovered 24 exact local constants.
All 1995 analysis classes passed structural verification. Only the two enum
source spans were replaced, preserving other draft repairs.
MioEnum1083 and its real interface were also compiled from recovered Java using
standard dependencies and no client implementation JAR. Across 12288 checks,
constant identities, names, ordinals and valueOf agreed with the input bytecode
and transformed bytecode. This narrow check does not establish full application
or reflection-metadata equivalence. That draft had 480 errors and two warnings.

Four additional enum prefixes now recover numeric local-array elements with
exact runtime array descriptors and primitive load types. Long-to-int narrowing
is folded only for an immediate conversion in the already linear initializer.
Noncanonical strings and unsupported array uses remain rejected. Independent
Java 21 fixtures passed 1920 comparisons, including constructor values, subclass
dispatch, observed state and side effects. All 1995 transformed analysis classes
passed structural verification. Three real enum source bodies and their real
interface compiled against standard dependencies without the client JAR;
28928 numeric-field, list, month and exception checks agreed with original and
transformed bytecode. Latest full diagnostic draft has 443 errors and two
warnings. Full source coverage, semantics and runtime acceptance remain open.

One live-seed enum now uses a source-defined seed-return helper during Java
compilation. The authored build postprocessor restores its literal field write
before enum constants and removes the helper, retaining the non-ConstantValue
field and GETSTATIC checks in readers. The processor rejects changed literals,
escaped helpers, extra stores and nonlinear initializers. Java 21 fixtures
passed 2048 constructor/value checks and an erroneous-owner initialization
check through an escaped enum instance. Unprocessed source demonstrably failed
the constructor-order check; an invalid manifest was rejected before class
writes. The build-tools Gradle module compiled successfully. Latest diagnostic
draft reported 437 errors and two warnings; the full client build remains open.

Five comparator-bearing constants in two enum source bodies were recovered by
inlining single-use function producers into constructor arguments. Original
metafactory types and allocation/argument order are checked; additional
initializer statements, escaping temporaries, mixed functional types and
unsupported calls are rejected. An independent Java 21 fixture passed 6144
comparator, null, invalid-input and side-effect cases; all class data outside
debug tables matched the original compilation. The second live enum seed is
now covered by the source-defined initializer manifest. Latest draft reports
423 errors and two warnings, including six enum-instantiation diagnostics in
three other source bodies. Full source and runtime acceptance remain open.

Five further enum constants now inline single-use String literals into their
original static factory arguments. Original string-loading, factory-call and
enum-construction order are checked; unsupported statements and escaping
temporaries are rejected. A Java 21 fixture retained constructor/factory effects
and initialization failures, with identical non-debug class data.
The remaining color constant now supplies its original three varargs values
directly. Its array was proven private until the enum constructor, with exact
Color constructors, red-field access and darker-call order. A Java 21 fixture
passed 2048 value, identity and constructor checks, with identical non-debug
class data; an escaping-array source variant was rejected. Latest draft has
405 errors and two warnings, with zero enum-instantiation diagnostics. This
does not establish acceptance of every enum method or the full application.

Sixty-four enhanced-for expressions now carry a recovered element type view.
Javac attribution confirms the collection's exact erased class, and the
corresponding original method must contain Iterator.next followed by the
matching element CHECKCAST. Field and parameter types remain unchanged; arrays,
unsupported collection shapes and unproven casts are skipped. Independent
Java 21 fixtures passed 6144 iterator, primitive-unboxing, null, invalid-element,
effect, break and continue cases. List and ArrayList fixtures produced identical
non-debug class data. Latest draft reports 341 errors and two warnings. The full
source build and semantic acceptance remain incomplete.

Twelve missing local declarations were restored in methods and static
initializers from attributed producer types. All writes must agree; ambiguous
types, Object fallbacks, captured names and uses that could alter overloads or
arithmetic remain unsupported. Primitive array arguments to String constructors
also require matching original constructor descriptors. No default values are
inserted. Java 21 fixtures passed 4096 value/effect/constructor/exception cases,
with identical non-debug class data. Mixed types, null-only producers and
overload-sensitive uses were retained; a missing branch assignment was still
rejected. Latest draft has 302 errors and two warnings. Full source acceptance
and the client build remain incomplete.
Compilation and source behavior remain unaccepted; no full source release is
claimed. One intermediate output folder accidentally mixed historical raw
sources with current sources; it was isolated by the exact mapped class-root
set. Future decompiler runs reject nonempty output folders.

Next action: validate the expanded numeric/branch pass, decompile that corpus,
repair remaining control flow, map Minecraft and own-code names, then compile
and accept all Java bodies with the source coverage ledger.

Latest diagnostic draft: 254 compiler errors and two warnings. Forty-eight call-result
casts were restored from unanimous original CHECKCAST/unboxing evidence. Java 21 fixtures
passed 5120 cases and matched non-debug class data for three classes; ambiguous casts,
exception-region boundaries and unbox/rebox cases were retained. Full source acceptance
and the client build remain incomplete.

Latest diagnostic draft: 240 compiler errors and two warnings. Fourteen constructor
callback targets were restored from original LambdaMetafactory operands. Compiler
comparison reports 14 resolved primary diagnostics and zero new ones. Independent
Java 21 checks passed 4096 callback/null/type/effect cases and matched non-debug
class data for two classes. Mixed, unknown and incompatible return-adaptation
controls remained unchanged. Full Gradle source build and semantic acceptance
remain incomplete.

Latest diagnostic draft: 195 errors and two warnings. Four phantom generic casts
at original boxing-to-Object field writes were removed; 41 direct invocation
callback targets were restored from original indy argument provenance. Both
passes passed independent Java 21 value/effect/exception checks with identical
non-debug class data. Mixed, unknown and return-adaptation controls were retained.
All 120 decompiler dependencies are now recognized on Windows, including long
paths. Full Gradle source build, source coverage and semantic acceptance remain
incomplete.

Latest diagnostic draft: 182 errors and two warnings. Nine inherited member names
were resolved using pinned mappings and dependency ancestry; a missing floating
local declaration was then restored. Independent Java 21 fixtures covered inherited
dispatch, method references, nulls, effects and floating arithmetic, with matching
non-debug class data. Conflicting mappings, existing old methods and narrowing
arithmetic controls remained unchanged. Full source build and semantic acceptance
remain incomplete.

Latest diagnostic draft: 177 errors and two warnings. A boolean temporary reused
for an integer branch result was split using original stack dataflow, an exact
constant/store anchor and closed source def/use checks. Five errors were removed
with no new error categories per file. Independent Java 21 checks passed 4096
value/effect/null/exception cases against both a valid Java original and a verified
stack-merge oracle; non-debug class data matched the source round trip. Partial
branches, mismatched evidence and unsafe boolean conversions were retained.
Full Gradle source build and semantic acceptance remain incomplete.

Latest diagnostic draft: 172 errors and two warnings. Five rendering call results
were split from narrower reused temporaries, using exact original return/copy/store
witnesses. No narrowing casts were added. Independent Java 21 checks passed 4096
value/null/exception/effect cases, including unrelated result types, with identical
non-debug source round-trip class data. Early reads, mismatched evidence and an
original narrowing-cast control were retained. Full Gradle source build and semantic
acceptance remain incomplete.

Latest diagnostic draft: 157 errors and two warnings. A closed integer-sum region
removed four errors; seven functional return type views removed eleven more.
Independent Java 21 checks passed for integer overflow, branches, typed callbacks,
nulls, exception messages and effects. No new per-file error categories appeared.
The added generic method metadata is recorded for later restoration and acceptance;
full Gradle source build, metadata reconciliation and semantic acceptance remain
incomplete.

Latest diagnostic draft: 155 errors and two warnings. Three existing Module
interface adapters were restored from captured delegation bodies; a duplicate
covariant forwarder is now generated by javac. Gradle now restores their original
bridge/synthetic flags after checking exact compiled forwarding instructions.
The build-tools project builds successfully. Independent runtime/reflection checks
and the complete five-argument staging pipeline passed, including two repeated
owned staging runs. The actual two-class covariant source also compiled using
standard dependencies and matched the forwarding manifest. Full client compilation,
source coverage and semantic acceptance remain incomplete.

Latest diagnostic draft: 149 errors and two warnings. Three bound method-reference
receiver assignments inside nested lambdas were repaired using exact original
lambda store/implementation witnesses. Six errors were removed without new error
categories. Expanded checks covered 8192 receiver/null/capture/deferred-call cases
with byte-identical class files; wrong lambda slots/types and already-valid
assignments remained unchanged. Full source build and semantic acceptance remain
incomplete.

Latest diagnostic draft: 143 errors and two warnings. Two integer comparison
results were separated from a reused boolean temporary, and two proven boolean
flag literals were restored. Six errors were removed with no new per-file error
categories. Independent Java 21 tests covered 4096 comparison/null/throwing-getter/
effect cases against an operand-stack oracle; non-debug source round-trip class
data matched. Incorrect receivers, operators and control flow remained unchanged.
Full Gradle source build and semantic acceptance remain incomplete.

Latest diagnostic draft: 138 errors and two warnings. A getter-or-constant result
was separated from a boolean temporary using exact exclusive control-flow and
stack-dataflow witnesses; five errors were removed with no new error categories.
Independent Java 21 checks passed 4096 branch/overflow/null/exception/order cases
and matched non-debug source round-trip class data. An additional incoming phi
value and mismatched predicates, receivers and constants were rejected. Full
Gradle source build and semantic acceptance remain incomplete.

Latest diagnostic draft: 128 errors and two warnings. Two terminal 0/1 result
regions were separated from arithmetic locals after source and bytecode reaching-
definition checks. Four additional bound-reference receiver assignments were
restored using concrete external dependency headers. Ten errors were removed
with no new per-file error categories. Independent checks covered arithmetic,
exceptions, receiver capture and header/missing-header controls. Full Gradle
source build, source coverage and semantic acceptance remain incomplete.


Latest diagnostic draft: 111 errors and two warnings across 1268 Java files.
Seventeen errors were removed since the previous 128-error checkpoint, with no
new per-file diagnostic categories. Exact original static-field/callee witnesses
restored nine callback targets; eight lambda locals were renamed within their
lexical scopes; one unknown array type was restored from every original store
and return. Independent owned Java fixtures matched runtime behavior and all
class data outside debug tables for the callback and local-name passes.
Full Gradle source build, source coverage and semantic acceptance remain incomplete.


Latest diagnostic draft: 97 errors and two warnings across 1268 Java files.
Fourteen errors were removed since the 111-error checkpoint, without new per-file
diagnostic categories. Three exact original call-result casts were restored in
lambda implementations; nine mixin identity/instanceof expressions received an
Object source view; two captured List casts restore the original overload calls.
Owned JVM fixtures verified nested callbacks, overloaded callers, nulls, types,
effects and mixin source views, with non-debug class data equality. Full Gradle
source build, source coverage and semantic acceptance remain incomplete.


Latest diagnostic draft: 85 errors and two warnings across 1268 Java files.
Twelve errors were removed since the 97-error checkpoint, with no new per-file
diagnostic categories. Two original void bridge methods and their metadata were
restored; stream local types preserve the original invocation/cast sequence;
four further bound-reference receiver assignments were recovered. Independent
owned fixtures matched behavior and class data, including reflection flags and
null/capture/dispatch checks. The Gradle build-tools module compiles successfully.
Full client Gradle source build, source coverage and semantic acceptance remain
incomplete; the build-tools result does not establish client build completion.


Latest diagnostic draft: 80 errors and two warnings across 1268 Java files.
Five errors were removed since the 85-error checkpoint, without new per-file
categories. Four temporary values were separated from earlier, narrower values
using closed source lifetimes and original bytecode result types. One local
Entry method-reference type was restored while preserving the captured lambda
factory and its raw return behavior. Owned fixtures covered subtype changes,
nulls, exceptions and ordering; the Entry fixture also matched all non-debug
class data. Full client Gradle source build and semantic acceptance remain incomplete.


Latest diagnostic draft: 73 errors and two warnings across 1268 Java files.
Seven errors were removed since the 80-error checkpoint, with no new per-file
categories. Two nested loops received element views matching their original
iterator casts. Five inherited enum-constant references were restored using
captured names, ordinals and parent ownership. The enum seed forward-reference
problem remains unresolved. Full client Gradle source build and semantic
acceptance remain incomplete.


Latest diagnostic draft: 57 errors and two warnings across 1268 Java files.
Sixteen errors were removed since the 73-error checkpoint, with no new per-file
categories. Reflection result values were separated from reused array temporaries;
callback local types and five original array/numeric casts were restored. Owned
reflection checks preserved effects, exception handling and original Error
identity. Full client Gradle source build and semantic acceptance remain incomplete.


Latest diagnostic draft: 44 errors and two warnings across 1268 Java files.
Thirteen errors were removed since the 57-error checkpoint, with no new per-file
categories. Mixin cast source views and closed iterator/entity temporaries were
restored; font and search callback types now match captured method descriptors.
Owned branch/loop checks preserved null behavior, effects and object replacement.
One new source-only interface generic signature is explicitly tracked for metadata
restoration. Full client Gradle source build and semantic acceptance remain incomplete.


Latest diagnostic draft: 43 errors and two warnings across 1268 Java files.
The enum seed forward-reference error is removed using a source helper that the
Gradle postcompile stage validates, inlines to the original field read, and removes.
The build-tools module compiles successfully. Its actual compiled stage passed
2048 owned initialization checks, matched all non-debug data for three classes,
and rejected mismatched helpers and escaping method references. Full client
Gradle source build and semantic acceptance remain incomplete.


Latest diagnostic draft: 42 errors and two warnings across 1268 Java files.
The synthetic compareTo(Object) forwarder now has a Java-compilable source alias;
the guarded Gradle stage restores its captured name, synthetic flag and exact
super dispatch. The actual build-tools module and five-argument processing
pipeline passed owned runtime/reflection checks and non-debug class equality,
with collision and escape controls. Full client Gradle source build and semantic
acceptance remain incomplete.


Latest diagnostic draft: 40 errors and two warnings across 1268 Java files.
Two final-field source errors were removed while preserving all four captured
constructor writes. The guarded Gradle stage restores the original final flags
after validating complete constructor bodies and write ownership. Its actual
six-argument pipeline passed owned early-publication/order/reflection checks and
non-debug class equality. Existing method and enum stages remain verified. Full
client Gradle source build and semantic acceptance remain incomplete.


Latest diagnostic draft: 39 errors and two warnings across 1268 Java files.
The raw Float Supplier source mismatch is resolved by preserving its raw method
reference and restoring the exact captured factory type during Gradle processing.
Owned checks preserved raw wrong-type returns, nulls, receiver capture and Error
identity, with complete non-debug class equality. The actual seven-argument
pipeline and existing method/field stages pass their checks. Full client Gradle
source build and semantic acceptance remain incomplete; no completion ETA is established.


Latest diagnostic draft: 33 errors and two warnings across 1268 Java files.
Six errors were removed since the 39-error checkpoint. Actual compilation of
both comparator subclasses revealed compiler-generated super forwarders; their
source and metadata rules were corrected accordingly. Both real source classes
and their source dependency compile with standard dependencies, and the restored
forwarder bodies and flags match the captured methods exactly. Full client Gradle
source build and semantic acceptance remain incomplete.


Latest diagnostic draft (r81): 7 attribution errors and two warnings across
1268 Java files, down from33. Restored23 captured synthetic forwarding methods
with their original protection keys/expressions, and three record getName methods
lost to earlier source naming projection. Removed one decompiler-invented final
field initializer; its real source leaf compiles with standard dependencies.
The remaining attribution errors concern one missing nested type (six references)
and one char/full-int conversion. Later compiler phases still contain issues:
an isolated parser also exposes checked exception declarations erased by protection.
Bridge flags, record projections, checked exception metadata, failed bodies and
other unresolved recovery work still require reconciliation. Seven errors does
not mean seven remaining fixes or a completion percentage. Full Gradle source
release remains incomplete; no game was launched or tested in this continuation.


Latest continuation (r90): all final-initialization diagnostics in the isolated
flow pass are resolved. Gradle now restores2314 captured field headers and exact
write contexts, including one double ConstantValue with repeated constructor
writes; independent metadata and behavior checks pass their stated scopes.
The23-file Discord IPC source subset compiles;13 erased exception declarations
are restored with exact metadata-only class equality. Another88 fixed Latin-1
encoding sites now use the same standard Charset object, verified on bundled Java21.
The complete flow diagnostic list fell from1214 to200 errors (190 checked-exception
issues and10 catch issues). This pass excludes exactly one unresolved mixin file;
normal full compilation still reports six references to its missing nested type.
These results do not prove a complete Gradle source release or original-client
coverage. Native/resource/generic/naming/behavior recovery remains incomplete.


Latest continuation (r92/r93): the isolated source subset now completes ordinary
Java compilation with2007 generated classes, zero errors and two warnings. Exactly
one unresolved mixin source is excluded; full compilation still has six references
to its missing nested class. The200 checked/catch diagnostics were resolved with
source-defined exception notation; Gradle validates and erases the notation calls
and removes its helper, preserving the thrown object and original catch handlers.
The actual partial-source postprocessing passes all current restoration stages,
with1999 output class files. Two field rules belonging to the explicitly excluded
mixin are omitted only in that diagnostic run. Anonymous class identities, original
coverage, remaining bridges/generics/failed bodies, native/resource recovery and
runtime acceptance still require work. This is not a complete Gradle source release.


Latest continuation (r94-r96): recovered1269 Java files are now present in this
project's src/main/java for review. The source tree remains unfinished and the
full Gradle coverage gate remains active.22 additional captured forwarder flags
were verified against actual compiled delegation/keys, giving31 restored methods.
100 anonymous identities were restored:92 linked to enum constant allocations,
8 to unique enclosing bindings. Actual partial-source postprocessing passes all
current stages. The class-name inventory now reconciles apart from the explicitly
excluded mixin and documented generated/initialization helper classes.
The current Java scan finds three native declarations and no textual decompiler
failure markers; absence of markers does not prove full body semantics. Missing
nested code, native/resource data, generic/reflection metadata and behavior still
require recovery. This is not the completed Gradle source release.


Current r99-r101: the missing nested chat record was recovered from the separate
206-entry mixin input map, whose exact key matches its full name. The real native
provider returned a validated plaintext class before JNI array copying; positive
parent and negative-name controls passed. SHA256 a9fdd298ed8e4dc6dbc69e9bf6cde73619e0d894ca73c1505fb298654fa8c6e5.
Its canonical record source is now integrated. All1269 Java files compile together
with standard diagnostic dependencies, exit0;2009 raw classes generated. Full
postprocessing with all manifests, without exclusions, succeeds and yields2001
classes. This is not a verified complete Gradle release. The recovered class
expands the known inventory to2000 definitions; acceptance remains incomplete.
The new record still needs its raw-versus-source metadata reconciliation, and
three native declarations plus protected-record and behavior recovery remain.
203 mixin configuration entries now reference the source aliases; all configured
mixin classes exist in the generated output. No game or network test was run.
