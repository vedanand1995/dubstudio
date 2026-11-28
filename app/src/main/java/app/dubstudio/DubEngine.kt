package app.dubstudio

import kotlinx.coroutines.flow.MutableStateFlow

/** UI-facing state of the one dubbing job this app runs at a time. */
data class DubState(
    val running: Boolean = false,
    val stage: String = "Taiyaar",
    val percent: Int = 0,
    val outputPath: String? = null,
    val error: String? = null,
    val lastLog: String? = null,
)

/**
 * Lives in the process, so the service and the UI share it without binding.
 * The service is the only writer.
 */
object DubEngine {
    val state = MutableStateFlow(DubState())

    fun reset() {
        state.value = DubState()
    }

    fun update(block: (DubState) -> DubState) {
        state.value = block(state.value)
    }
}
