/**
 * @package fantasy-manager
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum Formation {
    FOUR_FOUR_TWO("4-4-2"),
    FOUR_THREE_THREE("4-3-3"),
    FOUR_TWO_THREE_ONE("4-2-3-1"),
    FOUR_ONE_TWO_ONE_TWO("4-1-2-1-2"),
    FOUR_ONE_FOUR_ONE("4-1-4-1"),
    FOUR_FIVE_ONE("4-5-1"),
    THREE_FIVE_TWO("3-5-2"),
    THREE_FOUR_THREE("3-4-3"),
    THREE_SIX_ONE("3-6-1"),
    THREE_THREE_THREE_ONE("3-3-3-1"),
    FIVE_THREE_TWO("5-3-2"),
    FIVE_FOUR_ONE("5-4-1"),
    FOUR_THREE_TWO_ONE("4-3-2-1"),
    FOUR_TWO_TWO_TWO("4-2-2-2"),
    FOUR_TWO_FOUR("4-2-4");

    private final String value;
}
