/*
 * Copyright 2026-present the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.github.jsenml.json;

import io.github.jsenml.SenmlPack;
import io.github.jsenml.SenmlRecord;
import io.github.jsenml.json.spi.SenmlJsonCodecProvider;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;

public final class TestProviders {

  public static final class High implements SenmlJsonCodecProvider {

    @Override
    public String getName() {
      return "high";
    }

    @Override
    public int getPriority() {
      return 10;
    }

    @Override
    public SenmlJsonCodec create() {
      return new NamedCodec(getName());
    }
  }

  public static final class Low implements SenmlJsonCodecProvider {

    @Override
    public String getName() {
      return "low";
    }

    @Override
    public SenmlJsonCodec create() {
      return new NamedCodec(getName());
    }
  }

  /** Same name as {@link Low} with lower priority, so it must be shadowed by it. */
  public static final class LowDuplicate implements SenmlJsonCodecProvider {

    @Override
    public String getName() {
      return "low";
    }

    @Override
    public int getPriority() {
      return -1;
    }

    @Override
    public SenmlJsonCodec create() {
      throw new AssertionError("shadowed provider must not be used");
    }
  }

  record NamedCodec(String name) implements SenmlJsonCodec {

    @Override
    public String encode(SenmlPack pack) {
      return name;
    }

    @Override
    public void encode(SenmlPack pack, Writer writer) {
      try {
        writer.write(name);
      } catch (IOException e) {
        throw new UncheckedIOException(e);
      }
    }

    @Override
    public byte[] encodeToBytes(SenmlPack pack) {
      return name.getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public void encode(SenmlPack pack, OutputStream output) {
      try {
        output.write(encodeToBytes(pack));
      } catch (IOException e) {
        throw new UncheckedIOException(e);
      }
    }

    @Override
    public SenmlPack decode(byte[] json) {
      return decode(new String(json, StandardCharsets.UTF_8));
    }

    @Override
    public SenmlPack decode(InputStream input) {
      try {
        return decode(input.readAllBytes());
      } catch (IOException e) {
        throw new UncheckedIOException(e);
      }
    }

    @Override
    public SenmlPack decode(String json) {
      return SenmlPack.of(SenmlRecord.builder().name(name).stringValue(json).build());
    }

    @Override
    public SenmlPack decode(Reader reader) {
      StringBuilder json = new StringBuilder();
      char[] buffer = new char[64];
      try {
        for (int read = reader.read(buffer); read >= 0; read = reader.read(buffer)) {
          json.append(buffer, 0, read);
        }
      } catch (IOException e) {
        throw new UncheckedIOException(e);
      }
      return decode(json.toString());
    }
  }

  private TestProviders() {}
}
