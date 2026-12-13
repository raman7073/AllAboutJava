package com.raman.aihelp.corejava.chaptertwo;

public class BytecodeInvestigation {

    static Integer add(Integer a, Integer b) {

        return a + b;
    }

    static int extract(Integer value) {

        return value;
    }

    static Integer increment(Integer value) {

        return ++value;
    }

    public static void main(String[] args) {

        Integer a = 10;

        Integer b = 20;

        Integer result = add(a, b);

        System.out.println(extract(result));

        System.out.println(increment(result));
        Integer av = 10;
        Long bv = 20L;

        long c = av + bv;

        System.out.println(c);
        Byte ab = 127;
        ab++;

        System.out.println(ab);
    }
}
/*
  Step 2
  aload is in add(),extract(),increment(), main() for reference types loading
  astore is in increment(),main() for storing reference types
  invokestatic is in all methods for boxing
  invokevirtual is in all methods for unboxing
  iadd is in increment and add method for int addition
  ireturn is in extract for int return type
  areturn is in add, increment method for reference type return here Integer
  Step 3

| Method        | Boxing instructions | Unboxing instructions | Arithmetic instructions |
|    ---        |     ---             |     ---               |     ---                 |
| `add()`       | invokestatic(1)     |     invokevirtual (2) |           iadd (1)      |
| `extract()`   | None (0)            |     invokevirtual (1) |           None (0)      |
| `increment()` | invokestatic (1)    |     invokevirtual (1) |           iadd (1)      |
| `main()`      | invokestatic (5)    |     invokevirtual (2) |           None (0)      |
|

  Step 4
  Instruction          Operand stack
-----------------------------------
| Instruction                | Operand stack after execution |
|     ---                    |          ---                  |
| Initial                    |          `[]`                 |
| `aload_0`                  |      `[ref(10)]`              |
| `invokevirtual intValue()` | `[10]`                        |
| `aload_1`                  | `[10, ref(20)]`               |
| `invokevirtual intValue()` | `[10, 20]`                    |
| `iadd`                     | `[30]`                        |
| `invokestatic valueOf()`   | `[ref(30)]`                   |
| `areturn`                  | Reference returned to caller  |

Step 5
1. Does the JVM have dedicated boxing and unboxing instructions?
 no , compiler's responsibility
2. Which method calls implement Integer boxing and unboxing?
Java's compiler typically translates Integer boxing into a call to the static Integer.valueOf(int) method and unboxing into a call to the instance method Integer.intValue().
 The JVM executes these using ordinary method invocation instructions rather than dedicated boxing instructions.
3. Why does add() require primitive arithmetic?
  addition is applicable on primitives not references
4. Why does extract() use ireturn while add() uses areturn?
ireturn for int primitive return, areturn for Integer reference type return
5. Does the presence of a valueOf() call in bytecode guarantee a new heap allocation?
no
6. Does increment(result) modify the Integer object referenced by result in main()?
The local parameter is reassigned. The original Integer remains unchanged, and the caller's variable is unaffected.

In the above example, Integer.valueOf(31) returns a cached object.
Operand stack
static Integer multiply(Integer a, Integer b) {
    return a * b;
}
a = 5;
b = 4;
| Instruction | Operand stack after execution |
|---|---|
| Initial | `[]` |
| `aload_0` | [ref[5]|
| `invokevirtual Integer.intValue()` | ref[5] |
| `aload_1` | ref[4]|
| `invokevirtual Integer.intValue()` | ref[4] |
| `imul` | [20] |
| `invokestatic Integer.valueOf()` | ref[20] |
| `areturn` | Referenced return to caller|

1.boxing 1 unboxing 22.no ,it is general static method invocation
3. a local variable has reference of heap where actual object is allocated,
   on oprand stack , value is load for computation.


   correct operand stack
   | Instruction | Your answer | Correct answer |
|---|---|---|
| Initial | `[]` | `[]` |
| `aload_0` | `[ref(5)]` | `[ref(5)]` ✅ |
| `invokevirtual intValue()` | `[ref(5)]` | `[5]` ❌ |
| `aload_1` | `[ref(4)]` | `[5, ref(4)]` ❌ |
| `invokevirtual intValue()` | `[ref(4)]` | `[5, 4]` ❌ |
| `imul` | `[20]` | `[20]` ✅ |
| `invokestatic valueOf()` | `[ref(20)]` | `[ref(20)]` ✅ |
| `areturn` | Reference returned | Reference returned ✅ |
static Integer calculate(Integer a, int b) {
    return a * b + 2;
}
a = 5;
b = 4;
| Instruction | Operand stack after execution |
|---|---|
| Initial                            | `[]`    |
| `aload_0`                          | [ref[5] |
| `invokevirtual Integer.intValue()` | [5]     |
| `iload_1`                          |   [5,4] | not aload
| `imul`                             | [20]    |
| `iconst_2`                         | [20,2]  |
| `iadd`                             | [22]    |
| `invokestatic Integer.valueOf()`   | [ref(22)] |
| `areturn`                          | referenced return |


| Instruction | Operand stack after execution |
|        ---     |  ---    |
| Initial        | `[]`    |
| `iconst_3`     |  [3]    |
| `iconst_4`     |  [3,4]  |
| `iadd`         |   [7]   |
| `iconst_2`     | [7,2]   |
| `imul`         | [14]    |
| `ireturn`      | primitive int returned |
 */



