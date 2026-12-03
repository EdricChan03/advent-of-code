package com.edricchan.aoc.year2026

import com.edricchan.aoc.puzzle.dsl.puzzles
import java.time.Year

val puzzles = puzzles(Year.of(2026)) {
    puzzle(1, Day01(), 186276, 193050)
}
