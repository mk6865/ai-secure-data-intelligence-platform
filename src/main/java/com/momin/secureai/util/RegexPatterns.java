package com.momin.secureai.util;

public final class RegexPatterns {
    private RegexPatterns() {}
    public static final String EMAIL =
            "\\b[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}\\b";

    public static final String PHONE =
            "\\b(?:\\+91[-\\s]?)?[6-9]\\d{9}\\b";

    public static final String PASSWORD =
            "(?i)\\b(password|passwd|pwd)\\b\\s*[:=]\\s*([^\\s]+)";

    public static final String API_KEY =
            "(?i)\\b(api[_-]?key|secret[_-]?key|client[_-]?secret)\\b\\s*[:=]\\s*([^\\s]+)";

    public static final String TOKEN =
            "(?i)\\b(token|access[_-]?token|bearer)\\b\\s*[:=]\\s*([^\\s]+)";

    public static final String STACK_TRACE =
            "(?i)(exception|stack trace|nullpointerexception|at\\s+[a-zA-Z0-9_.$]+\\([a-zA-Z0-9_.$]+:\\d+\\))";

    public static final String FAILED_LOGIN =
            "(?i)(failed login|invalid password|authentication failed|login failed|unauthorized access)";

    public static final String SUSPICIOUS_IP =
            "\\b(?:(?:25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\.){3}(?:25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\b";

    public static final String DEBUG_LEAK =
            "(?i)(debug\\s*=\\s*true|debug mode enabled|traceback|verbose logging)";
}
