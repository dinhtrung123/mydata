package com.webhuong.project.util;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.webhuong.project.model.Teams;

import kong.unirest.HttpResponse;
import kong.unirest.JsonNode;
import kong.unirest.Unirest;
import kong.unirest.json.JSONArray;
import kong.unirest.json.JSONObject;

public class HttpUtil {
    public static <T>  List<T>  getOject(String webservice_url ,String key ,Class<T> elementClass  ){


		try {
			HttpResponse<JsonNode> response = Unirest.get(webservice_url)
					.header("x-rapidapi-key", "dce0c1ac07d5d799423c3b9ff69e9216")
					.header("x-rapidapi-host", "v3.football.api-sports.io").asJson();
			JSONObject myObj = response.getBody().getObject();
			JSONArray results = myObj.getJSONArray(key);
			ObjectMapper mapper = new ObjectMapper();
			List<T> list = mapper.readValue(results.toString(), new TypeReference<List<T>>() {
			});
			CollectionType listType =
					mapper.getTypeFactory().constructCollectionType(ArrayList.class, elementClass);

			return mapper.readValue(results.toString(), listType);
		} catch (JsonMappingException e) {

			e.printStackTrace();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
    }
}
