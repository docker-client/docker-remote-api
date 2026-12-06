package de.gesellix.docker.remote.api;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ServiceUpdateStatusTest {

  private final JsonAdapter<ServiceUpdateStatus> adapter = new Moshi.Builder().build().adapter(ServiceUpdateStatus.class);

  // The engine also reports rollback states, which the upstream spec doesn't list.
  @Test
  public void parsesTheRollbackStates() throws IOException {
    assertEquals(ServiceUpdateStatus.State.RollbackStarted, adapter.fromJson("{\"State\":\"rollback_started\"}").getState());
    assertEquals(ServiceUpdateStatus.State.RollbackPaused, adapter.fromJson("{\"State\":\"rollback_paused\"}").getState());
    assertEquals(ServiceUpdateStatus.State.RollbackCompleted, adapter.fromJson("{\"State\":\"rollback_completed\"}").getState());
  }
}
