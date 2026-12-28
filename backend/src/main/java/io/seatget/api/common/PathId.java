package io.seatget.api.common;

/** 경로의 공백 제거와 16진수 변환으로 다른 리소스를 가리키지 않도록 10진 양수만 받는다. */
public record PathId(long value) {

	public PathId {
		if (value <= 0) {
			throw new IllegalArgumentException("ID must be positive");
		}
	}

	public static PathId valueOf(String text) {
		if (!text.matches("[0-9]+")) {
			throw new IllegalArgumentException("Expected a decimal ID");
		}
		return new PathId(Long.parseLong(text));
	}
}
