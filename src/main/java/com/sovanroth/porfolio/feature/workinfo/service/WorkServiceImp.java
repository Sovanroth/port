package com.sovanroth.porfolio.feature.workinfo.service;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Map;

import com.sovanroth.porfolio.base.ApiResponse;
import com.sovanroth.porfolio.feature.workinfo.dto.WorkResponse;
import com.sovanroth.porfolio.feature.workinfo.repository.WorkRepository;
import com.sovanroth.porfolio.util.AppGlobalUtil;
import org.springframework.stereotype.Service;

@Service
public class WorkServiceImp implements WorkService {

    private final WorkRepository repository;

    public WorkServiceImp(WorkRepository repository) {
        this.repository = repository;
    }

    @Override
    public ApiResponse<Map<String, Object>> getAllWorkPlace() throws Exception {

        var responseFromDB = repository.findAllByOrderByStartDateDesc();

        if (responseFromDB == null || responseFromDB.isEmpty())
            return ApiResponse.success(
                    "success",
                    Map.of("workList", new ArrayList<>())
            );

        var response = responseFromDB.stream()
                .map(info -> {

                    LocalDate endDate = info.getEndDate() == null
                            ? LocalDate.now()
                            : info.getEndDate();

                    Period period = Period.between(info.getStartDate(), endDate);

                    String duration = getDuration(period);

                    return new WorkResponse(
                            info.getId().toString(),
                            info.getCompanyName(),
                            AppGlobalUtil.formatDateDDMMMYYYY(info.getCreatedAt()),
                            AppGlobalUtil.formatDateDDMMMYYYY(info.getStartDate()),
                            info.getEndDate() == null ? "Present" : AppGlobalUtil.formatDateDDMMMYYYY(endDate),
                            duration
                    );
                }).toList();

        return ApiResponse.success(
                "success",
                Map.of("workList", response)
        );
    }

    private static String getDuration(Period period) {
        int years = period.getYears();
        int months = period.getMonths();

        String duration;

        if (years > 0 && months > 0) {
            duration = years + (years == 1 ? "Year " : "Years ")
                    + months + (months == 1 ? "Month" : "Months");
        } else if (years > 0) {
            duration = years + (years == 1 ? "Year" : "Years");
        } else {
            duration = months + (months == 1 ? "Month" : "Months");
        }
        return duration;
    }

    @Override
    public ApiResponse<Map<String, Object>> getAllDetailWorkPlace() throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAllDetailWorkPlace'");
    }

    @Override
    public ApiResponse<Map<String, Object>> getLangCode() throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getLangCode'");
    }

}
