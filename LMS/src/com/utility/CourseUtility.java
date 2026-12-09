package com.utility;

import com.dto.CourseDto;

import java.util.Comparator;

public class CourseUtility implements Comparator<CourseDto> {

    @Override
    public int compare(CourseDto o1, CourseDto o2) {
        double fee1 = o1.fee();
        double fee2 = o2.fee();

        if(fee1 < fee2){
            return -1;  // will not do anything because already sorted
        }

        if(fee1 > fee2){ // it will auto swap (not sorted)
            return 1;
        }
        return 0; // equal
    }

}
