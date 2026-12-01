package dev.brian.snapdrift.core;

/**
 * Game mode to give back after a benchmark that ended early (the player left the world mid-run), kept on disk so
 * it survives a restart. {@code world} identifies the save or server, {@code mode} is a {@code GameType} name.
 */
public record PendingModeRestore(String world, String mode) {
	public String serialize() {
		return world + "\n" + mode + "\n";
	}

	/** Returns null when the text is not a serialized restore. */
	public static PendingModeRestore parse(String text) {
		if (text == null) return null;
		String[] lines = text.split("\\R");
		if (lines.length < 2 || lines[0].isBlank() || lines[1].isBlank()) return null;
		return new PendingModeRestore(lines[0], lines[1].trim());
	}
}
