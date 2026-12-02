package p169T7;

import java.nio.charset.Charset;
import java.util.regex.Pattern;
import p205X7.C5700w;

/* renamed from: T7.a */
/* loaded from: classes3.dex */
public abstract class AbstractC4584a {

    /* renamed from: a */
    public static final Charset f17789a;

    static {
        Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");
        Charset forName = Charset.forName("UTF-8");
        f17789a = forName;
        forName.name();
        "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        C5700w.m9488z("meta[http-equiv=content-type], meta[charset]");
    }
}
