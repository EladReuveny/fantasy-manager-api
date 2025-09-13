/**
 * @package fantasy-manager-api
 * @author Elad Reuveny
 */
package com.reuveny.fantasy_manager.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum CompetitionType {
    LEAGUE("League"),
    CUP("Cup"),
    SUPER_CUP("Super Cup"),
    FRIENDLY("Friendly");

    private final String value;
}
