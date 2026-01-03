package com.vs.wintermagicseries.snowGlobeShake

data class Snowflake(
    val xPercent: Float,      // Random horizontal position (0.0 to 1.0)
    val size: Float,          // Diameter (1dp to 6dp)
    val isDot: Boolean        // Type: White dot or Snowflake shape
)