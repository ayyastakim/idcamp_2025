package org.example

// Notes: Const 'val' is only allowed on top level, in named objects, or in companion objects.

// top-level file
val libraryName2 = "Dicoding Library"  // OK
const val LIBRARY_NAME2 = "Dicoding Library"	// OK

class SCHOOL {
    val libraryNameNew = "Dicoding Library"  // OK
    // const val LIBRARY_NAME_NEW = "Dicoding Library"	// ERROR

    companion object {
        const val LIBRARY_NAME_NEW = "Dicoding Library"	// OK
    }
}

object Test {
    const val constantValue = "TEST"    // OK
}

fun main() {
    val testValue1 = "test1"				// OK
    // const val testValue2 = "test2"			// ERROR
}