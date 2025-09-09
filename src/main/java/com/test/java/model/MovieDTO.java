package com.test.java.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


//All together now: A shortcut for @ToString, @EqualsAndHashCode, @Getter on all fields, and @Setter on all non-final fields, and @RequiredArgsConstructor!
//@Data

@Getter
@Setter
@ToString
public class MovieDTO {
	//영화명, 개봉일, 감독, 배우, 포스터
	private String title;
	private String date;
	private String director;
	private String actor;
	private String poster;
}
