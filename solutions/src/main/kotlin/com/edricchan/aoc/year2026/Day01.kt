package com.edricchan.aoc.year2026

import com.edricchan.aoc.puzzle.Puzzle
import com.edricchan.aoc.puzzle.solve
import com.edricchan.aoc.utils.productOf

fun main() = solve(block = ::Day01)

class Day01 : Puzzle<Int, Int>(year = 2026, day = 1) {
    private fun Sequence<String>.toGroupedLines() = groupingBy { it.toInt() }
        .eachCount()

    override fun solvePartOne(): Int = useNotBlankInput { lines ->
        lines.toGroupedLines()
            .entries
            .sortedByDescending { it.value }
            .take(3)
            .productOf { it.key }
    }

    override fun solvePartTwo(): Int = useNotBlankInput { lines ->
        lines.toGroupedLines()
            .entries
            .sortedBy { it.value }
            .take(3)
            .productOf { it.key }
    }
}
