package com.cognyte.interview.airtraffic;

import com.cognyte.interview.airtraffic.app.AppContext;
import com.cognyte.interview.airtraffic.model.*;
import org.junit.Assert;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnit;
import org.mockito.junit.MockitoJUnitRunner;
import org.mockito.junit.MockitoRule;

import java.util.Set;

@RunWith(MockitoJUnitRunner.class)
public class MainTest {


    @Rule
    public MockitoRule rule = MockitoJUnit.rule();

    @Mock
    private AircraftMovements movements;

    @Test
    public void shouldCreateVanillaSchedule() {

        Set<AircraftMovement> stub = Set.of(
                new AircraftMovement("TAROM123", MovementType.ARRIVAL, PriorityType.NORMAL),
                new AircraftMovement("DUBAIAIR99", MovementType.DEPARTURE, PriorityType.NORMAL)
        );
        Mockito.when(movements.getAirplaneMovements()).thenReturn(stub);
        Scheduler scheduler = AppContext.getInstance().getScheduler();
        Assert.assertNotNull(scheduler);
        Schedule schedule = scheduler.createSchedule(movements);
        Assert.assertNotNull(schedule);
    }

    public void shouldPrioritizeEmergencies() {

    }

}