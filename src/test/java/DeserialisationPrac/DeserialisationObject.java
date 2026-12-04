package DeserialisationPrac;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DeserialisationObject {

	public  String name;
	public  String  job;
	public  String  id;
	public  String  createdAt;
}
