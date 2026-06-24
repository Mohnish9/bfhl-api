package com.mohnish.bfhl.service.impl;

import com.mohnish.bfhl.dto.BFHLRequest;
import com.mohnish.bfhl.dto.BFHLResponse;
import com.mohnish.bfhl.service.BFHLService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BFHLServiceImpl implements BFHLService {

    @Override
    public BFHLResponse processData(BFHLRequest request) {

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        long sum = 0;

        StringBuilder allAlphabets = new StringBuilder();

        for (String item : request.getData()) {

            if (item.matches("\\d+")) {

                long num = Long.parseLong(item);

                sum += num;

                if (num % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }

            } else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                allAlphabets.append(item);

            } else {

                specialCharacters.add(item);

            }
        }

        String concatString = generateConcatString(allAlphabets.toString());

        return BFHLResponse.builder()
                .success(true)
                .user_id("mohnish_kaplish_07082005")
                .email("mohnish2155.be23@chitkara.edu.in")
                .roll_number("2310992155")
                .odd_numbers(oddNumbers)
                .even_numbers(evenNumbers)
                .alphabets(alphabets)
                .special_characters(specialCharacters)
                .sum(String.valueOf(sum))
                .concat_string(concatString)
                .build();
    }

    private String generateConcatString(String input) {

        String reversed = new StringBuilder(input)
                .reverse()
                .toString();

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < reversed.length(); i++) {

            char c = Character.toLowerCase(reversed.charAt(i));

            if (i % 2 == 0) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }
}