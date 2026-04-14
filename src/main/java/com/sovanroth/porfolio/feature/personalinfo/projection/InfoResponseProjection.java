package com.sovanroth.porfolio.feature.personalinfo.projection;

import java.time.LocalDate;

public interface InfoResponseProjection {

    String getFirstName();

    String getLastName();

    LocalDate getDateOfBirth();

    String getAddress();

}
