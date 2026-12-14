package de.hsbo.kommonitor.datamanagement.api.impl.spatialunits;

import de.hsbo.kommonitor.datamanagement.model.SpatialUnitOverviewType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

class SpatialUnitsHierarchySortTest {

    private static SpatialUnitOverviewType unit(String level, String upper, String lower) {
        return new SpatialUnitOverviewType()
                .spatialUnitLevel(level)
                .nextUpperHierarchyLevel(upper)
                .nextLowerHierarchyLevel(lower);
    }

    private static List<String> levels(List<SpatialUnitOverviewType> units) {
        return units.stream().map(SpatialUnitOverviewType::getSpatialUnitLevel).toList();
    }

    @Test
    void sortsCompleteHierarchyTopDown() {
        List<SpatialUnitOverviewType> input = new ArrayList<>(List.of(
                unit("Baublock", "Stadtteil", null),
                unit("Stadt", null, "Stadtbezirk"),
                unit("Stadtteil", "Stadtbezirk", "Baublock"),
                unit("Stadtbezirk", "Stadt", "Stadtteil")));

        Assertions.assertEquals(List.of("Stadt", "Stadtbezirk", "Stadtteil", "Baublock"),
                levels(SpatialUnitsManager.sortSpatialUnitsHierarchically(input)));
    }

    @Test
    void sortsHierarchyWithoutVisibleTopLevel() {
        // top level "Stadt" is missing, e.g. due to missing permissions
        List<SpatialUnitOverviewType> input = new ArrayList<>(List.of(
                unit("Baublock", "Stadtteil", null),
                unit("Stadtteil", "Stadtbezirk", "Baublock"),
                unit("Stadtbezirk", "Stadt", "Stadtteil")));

        Assertions.assertEquals(List.of("Stadtbezirk", "Stadtteil", "Baublock"),
                levels(SpatialUnitsManager.sortSpatialUnitsHierarchically(input)));
    }

    @Test
    void keepsAllElementsIfIntermediateLevelIsMissing() {
        List<SpatialUnitOverviewType> input = new ArrayList<>(List.of(
                unit("Baublock", "Stadtteil", null),
                unit("Stadt", null, "Stadtbezirk"),
                unit("Stadtteil", "Stadtbezirk", "Baublock")));

        Assertions.assertEquals(List.of("Stadt", "Stadtteil", "Baublock"),
                levels(SpatialUnitsManager.sortSpatialUnitsHierarchically(input)));
    }

    @Test
    void handlesEmptyList() {
        Assertions.assertTrue(SpatialUnitsManager.sortSpatialUnitsHierarchically(new ArrayList<>()).isEmpty());
    }
}
