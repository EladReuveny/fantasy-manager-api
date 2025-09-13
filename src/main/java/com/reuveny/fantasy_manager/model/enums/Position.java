/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum Position {
    GK("Goalkeeper"),
    LB("Left Back"),
    CB("Center Back"),
    RB("Right Back"),
    LWB("Left Wing Back"),
    RWB("Right Wing Back"),
    CDM("Central Defensive Midfielder"),
    CM("Central Midfielder"),
    LM("Left Midfielder"),
    RM("Right Midfielder"),
    CAM("Central Attacking Midfielder"),
    RW("Right Winger"),
    LW("Left Winger"),
    ST("Striker"),
    CF("Center Forward");

    private final String value;
}

