package util;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LocalDateTimeAdapter extends TypeAdapter<LocalDateTime> {

	private final DateTimeFormatter formatter;

	public LocalDateTimeAdapter() {
		this.formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
	}

	
	public LocalDateTimeAdapter(String pattern) {
		this.formatter = DateTimeFormatter.ofPattern(pattern);
	}

	@Override
	public void write(JsonWriter out, LocalDateTime value) throws IOException {
		if (value == null) {
			out.nullValue();
			return;
		}
		out.value(value.format(formatter));
	}

	@Override
	public LocalDateTime read(JsonReader in) throws IOException {
		if (in.peek() == JsonToken.NULL) {
			in.nextNull();
			return null;
		}
		return LocalDateTime.parse(in.nextString(), formatter);

	}
}