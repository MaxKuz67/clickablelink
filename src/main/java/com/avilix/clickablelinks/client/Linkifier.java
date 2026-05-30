package com.avilix.clickablelinks.client;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Linkifier {
    private static final Pattern URL_PATTERN = Pattern.compile(
            "(?i)\\b((?:https?://|www\\.)[^\\s<>()\\[\\]{}]+|(?:[a-z0-9](?:[a-z0-9-]{0,61}[a-z0-9])?\\.)+(?:[a-z]{2,63})(?:/[^\\s<>()\\[\\]{}]*)?)"
    );

    private Linkifier() {
    }

    public static Component linkify(Component source) {
        MutableComponent result = Component.empty();

        source.visit((style, text) -> {
            appendLinkifiedText(result, text, style);
            return Optional.empty();
        }, Style.EMPTY);

        return result;
    }

    private static void appendLinkifiedText(MutableComponent target, String text, Style baseStyle) {
        Matcher matcher = URL_PATTERN.matcher(text);
        int lastEnd = 0;

        while (matcher.find()) {
            if (matcher.start() > lastEnd) {
                target.append(Component.literal(text.substring(lastEnd, matcher.start())).withStyle(baseStyle));
            }

            String visibleUrl = stripTrailingPunctuation(matcher.group(1));
            int strippedChars = matcher.group(1).length() - visibleUrl.length();

            if (!visibleUrl.isEmpty()) {
                String openUrl = normalizeUrl(visibleUrl);
                Style linkStyle = baseStyle
                        .withClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, openUrl))
                        .withUnderlined(true)
                        .withColor(ChatFormatting.AQUA);

                target.append(Component.literal(visibleUrl).withStyle(linkStyle));
            }

            if (strippedChars > 0) {
                String punctuation = matcher.group(1).substring(visibleUrl.length());
                target.append(Component.literal(punctuation).withStyle(baseStyle));
            }

            lastEnd = matcher.end();
        }

        if (lastEnd < text.length()) {
            target.append(Component.literal(text.substring(lastEnd)).withStyle(baseStyle));
        }
    }

    private static String normalizeUrl(String url) {
        String lower = url.toLowerCase();
        if (lower.startsWith("http://") || lower.startsWith("https://")) {
            return url;
        }
        return "https://" + url;
    }

    private static String stripTrailingPunctuation(String url) {
        int end = url.length();
        while (end > 0) {
            char c = url.charAt(end - 1);
            if (c == '.' || c == ',' || c == ';' || c == ':' || c == '!' || c == '?' || c == ')' || c == ']' || c == '}') {
                end--;
            } else {
                break;
            }
        }
        return url.substring(0, end);
    }
}
