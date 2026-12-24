/*
 * Copyright 2019 The original author or authors of Appbase
 *
 * This project includes software developed by the author or authors of
 * Appbase (https://github.com/viveworks/Appbase).
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.viveworks.appbase.client.cloud.storage.dataplatform.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.Arrays;

/** Lossless canonical data-platform values. @author Navaneeth Mysore G @author Claude @since 2.0.0 */
public sealed interface DataPlatformValue permits DataPlatformValue.NullValue, DataPlatformValue.BooleanValue,
        DataPlatformValue.IntegerValue, DataPlatformValue.DecimalValue, DataPlatformValue.TextValue,
        DataPlatformValue.BinaryValue, DataPlatformValue.DateValue, DataPlatformValue.TimeValue,
        DataPlatformValue.TimestampValue {

    record NullValue() implements DataPlatformValue { }
    record BooleanValue(boolean value) implements DataPlatformValue { }
    record IntegerValue(long value) implements DataPlatformValue { }
    record DecimalValue(BigDecimal value) implements DataPlatformValue {
        public DecimalValue { if (value == null) { throw new IllegalArgumentException("value must not be null"); } }
    }
    record TextValue(String value) implements DataPlatformValue {
        public TextValue { if (value == null) { throw new IllegalArgumentException("value must not be null"); } }
    }
    final class BinaryValue implements DataPlatformValue {
        private final byte[] value;
        public BinaryValue(final byte[] value) {
            if (value == null) { throw new IllegalArgumentException("value must not be null"); }
            this.value = Arrays.copyOf(value, value.length);
        }
        public byte[] value() { return Arrays.copyOf(value, value.length); }
        @Override public boolean equals(final Object other) {
            return other instanceof BinaryValue && Arrays.equals(value, ((BinaryValue) other).value);
        }
        @Override public int hashCode() { return Arrays.hashCode(value); }
        @Override public String toString() { return "BinaryValue[redacted,length=" + value.length + ']'; }
    }
    record DateValue(LocalDate value) implements DataPlatformValue {
        public DateValue { if (value == null) { throw new IllegalArgumentException("value must not be null"); } }
    }
    record TimeValue(LocalTime value) implements DataPlatformValue {
        public TimeValue { if (value == null) { throw new IllegalArgumentException("value must not be null"); } }
    }
    record TimestampValue(OffsetDateTime value) implements DataPlatformValue {
        public TimestampValue { if (value == null) { throw new IllegalArgumentException("value must not be null"); } }
    }
}
