package de.gesellix.docker.remote.api;

import com.squareup.moshi.Moshi;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * The spec's default values describe the daemon's behaviour for omitted fields.
 * The model must neither send them nor fill them in when they are absent in a response.
 * See templates/data_class_opt_var.mustache.
 */
class OmittedDefaultsTest {

  private final Moshi moshi = new Moshi.Builder().build();

  static Stream<Arguments> minimalRequests() {
    return Stream.of(
        Arguments.of(ContainerCreateRequest.class, "{\"Image\":\"alpine\"}"),
        Arguments.of(ContainerUpdateRequest.class, "{}"),
        Arguments.of(NetworkCreateRequest.class, "{\"Name\":\"a-network\"}"),
        Arguments.of(VolumeCreateRequest.class, "{}"),
        Arguments.of(SwarmInitRequest.class, "{}")
    );
  }

  @ParameterizedTest
  @MethodSource("minimalRequests")
  public <T> void roundTripDoesNotAddDefaults(Class<T> type, String json) throws IOException {
    T request = moshi.adapter(type).fromJson(json);
    assertEquals(json, moshi.adapter(type).toJson(request));
  }

  @org.junit.jupiter.api.Test
  public void absentResponseFieldsStayNull() throws IOException {
    SystemInfo info = moshi.adapter(SystemInfo.class).fromJson("{}");
    assertNull(info.getCgroupVersion());
    assertNull(info.getDefaultRuntime());

    ContainerConfig config = moshi.adapter(ContainerConfig.class).fromJson("{}");
    assertNull(config.getAttachStdout());
    assertNull(config.getStopSignal());
  }
}
