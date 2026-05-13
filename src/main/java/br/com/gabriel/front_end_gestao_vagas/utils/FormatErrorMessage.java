package br.com.gabriel.front_end_gestao_vagas.utils;



import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

public class FormatErrorMessage {
    

    public static String formatErrorMessage(String message) {
        ObjectMapper objectMapper = new ObjectMapper();
        try{
            JsonNode rootNode = objectMapper.readTree(message);
            if(rootNode.isArray()){
                return formatArrayErrorMessage(rootNode);
            }
            return rootNode.asString();
        }catch(Exception e){
           return message;
        }
        
    }

    public static String formatArrayErrorMessage(JsonNode arrayNode){
        StringBuilder formatedMessager = new StringBuilder();
        for(JsonNode node: arrayNode){
            formatedMessager.append("- ").append(node.get("message").asString()).append("\n");
        }
        return formatedMessager.toString();
    }
}
