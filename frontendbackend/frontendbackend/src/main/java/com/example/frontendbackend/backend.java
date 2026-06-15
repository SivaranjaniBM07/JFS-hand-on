package com.example.frontendbackend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class backend {


    @GetMapping("/add/{n1}/{n2}")
    public String add(@PathVariable double n1, @PathVariable double n2) {
        return "Result: " + String.format("%.3f", (n1 + n2));
    }

    @GetMapping("/sub/{n1}/{n2}")
    public String sub(@PathVariable double n1, @PathVariable double n2) {
        return "Result: " + String.format("%.3f", (n1 - n2));
    }

    @GetMapping("/mul/{n1}/{n2}")
    public String mul(@PathVariable double n1, @PathVariable double n2) {
        return "Result: " + String.format("%.3f", (n1 * n2));
    }

    @GetMapping("/divide/{n1}/{n2}")
    public String divide(@PathVariable double n1, @PathVariable double n2) {
        if (n2 == 0) {
            return "Error: Division by Zero";
        }
        return "Result: " + String.format("%.3f", (n1 / n2));
    }

    @GetMapping("/pow/{n1}/{n2}")
    public String pow(@PathVariable double n1, @PathVariable double n2) {
        return "Result: " + String.format("%.3f", Math.pow(n1, n2));
    }



    @GetMapping("/log/{n1}")
    public String log(@PathVariable double n1) {
        if (n1 <= 0) {
            return "Error: Log input must be > 0";
        }
        return "Result: " + String.format("%.3f", Math.log10(n1));
    }

    @GetMapping("/e/{n1}")
    public String eExponential(@PathVariable double n1) {
        return "Result: " + String.format("%.3f", Math.exp(n1));
    }

    @GetMapping("/sin/{n1}")
    public String sin(@PathVariable double n1) {

        return "Result: " + String.format("%.3f", Math.sin(Math.toRadians(n1)));
    }

    @GetMapping("/cos/{n1}")
    public String cos(@PathVariable double n1) {
        return "Result: " + String.format("%.3f", Math.cos(Math.toRadians(n1)));
    }

    @GetMapping("/tan/{n1}")
    public String tan(@PathVariable double n1) {

        if (Math.abs(n1 % 180) == 90) {
            return "Error: Undefined (Asymptote)";
        }
        return "Result: " + String.format("%.3f", Math.tan(Math.toRadians(n1)));
    }

    @GetMapping("/spi")
    public String spi() {
        int[][] mat = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int top = 0;
        int bottom = mat.length - 1;
        int left = 0;
        int right = mat[0].length - 1;

        StringBuilder result = new StringBuilder();

        while (top <= bottom && left <= right) {
            // Traverse top row
            for (int i = left; i <= right; i++) {
                result.append(mat[top][i]).append(" ");
            }
            top++;

            // Traverse right column
            for (int i = top; i <= bottom; i++) {
                result.append(mat[i][right]).append(" ");
            }
            right--;

            // Traverse bottom row
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result.append(mat[bottom][i]).append(" ");
                }
                bottom--;
            }

            // Traverse left column
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.append(mat[i][left]).append(" ");
                }
                left++;
            }
        }

        return result.toString().trim();
    }

}