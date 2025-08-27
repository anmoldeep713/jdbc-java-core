// package com.bookStore.config;

// // import org.springframework.context.annotation.Bean;
// // import org.springframework.context.annotation.Configuration;

// // import com.google.genai.Client;

// // @Configuration
// // public class GeminiConfig{
// //     @Bean
// //     public Client geminiClient(){
// //         return new Client();  
// //     }
// // }
// import com.google.genai.Client;
// import com.google.genai.GoogleGenerativeAISettings;
// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;

// @Configuration
// public class GeminiConfig {

//     @Value("${gemini.api.key}")
//     private String apiKey;

//     @Bean
//     public Client geminiClient() {
//         GoogleGenerativeAISettings settings = GoogleGenerativeAISettings.builder()
//                 .setApiKey(apiKey)
//                 .build();

//         return new Client(settings); // ✅ Pass API key explicitly
//     }
// }