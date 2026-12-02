package p402u2;

import android.net.Uri;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.net.UrlRequest;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p301i6.C8315N;
import p304j$.util.Objects;

/* renamed from: u2.E */
/* loaded from: classes3.dex */
public abstract class AbstractC11226E {

    /* renamed from: a */
    public static final Pattern f47701a = Pattern.compile("([a-z])=\\s?((?:.|\f)+)");

    /* renamed from: b */
    public static final Pattern f47702b = Pattern.compile("^([a-z])=$");

    /* renamed from: c */
    public static final Pattern f47703c = Pattern.compile("([\\x21\\x23-\\x27\\x2a\\x2b\\x2d\\x2e\\x30-\\x39\\x41-\\x5a\\x5e-\\x7e]+)(?::((?:.|\f)*))?");

    /* renamed from: d */
    public static final Pattern f47704d = Pattern.compile("(\\S+)\\s(\\S+)\\s(\\S+)\\s(\\S+)");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        throw p172U1.C4670V.m7744b("Malformed SDP line: ".concat(r11), null);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C11225D m18438a(String str) {
        char c6;
        C11224C c11224c = new C11224C();
        String str2 = AbstractC11253y.f47872h;
        if (!str.contains(str2)) {
            str2 = AbstractC11253y.f47871g;
        }
        String str3 = AbstractC5617G.f22445a;
        String[] split = str.split(str2, -1);
        int length = split.length;
        C11229a c11229a = null;
        int i8 = 0;
        boolean z8 = false;
        while (true) {
            C8315N c8315n = c11224c.f47678b;
            if (i8 >= length) {
                if (c11229a != null) {
                    try {
                        c8315n.m13904a(c11229a.m18444a());
                    } catch (IllegalArgumentException | IllegalStateException e3) {
                        throw C4670V.m7744b(null, e3);
                    }
                }
                try {
                    return new C11225D(c11224c);
                } catch (IllegalArgumentException | IllegalStateException e8) {
                    throw C4670V.m7744b(null, e8);
                }
            }
            String trim = split[i8].trim();
            if (!trim.isEmpty()) {
                Matcher matcher = f47701a.matcher(trim);
                if (matcher.matches()) {
                    String group = matcher.group(1);
                    group.getClass();
                    String group2 = matcher.group(2);
                    group2.getClass();
                    switch (group.hashCode()) {
                        case 97:
                            if (group.equals("a")) {
                                c6 = 11;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 98:
                            if (group.equals("b")) {
                                c6 = '\b';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 99:
                            if (group.equals("c")) {
                                c6 = 7;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 100:
                        case 102:
                        case 103:
                        case 104:
                        case 106:
                        case 108:
                        case 110:
                        case 113:
                        case 119:
                        case 120:
                        case 121:
                        default:
                            c6 = 65535;
                            break;
                        case 101:
                            if (group.equals("e")) {
                                c6 = 5;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 105:
                            if (group.equals("i")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 107:
                            if (group.equals("k")) {
                                c6 = '\n';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 109:
                            if (group.equals("m")) {
                                c6 = '\f';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 111:
                            if (group.equals("o")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 112:
                            if (group.equals("p")) {
                                c6 = 6;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 114:
                            if (group.equals("r")) {
                                c6 = '\r';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 115:
                            if (group.equals("s")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 116:
                            if (group.equals("t")) {
                                c6 = '\t';
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 117:
                            if (group.equals("u")) {
                                c6 = 4;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 118:
                            if (group.equals("v")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 122:
                            if (group.equals("z")) {
                                c6 = 14;
                                break;
                            }
                            c6 = 65535;
                            break;
                    }
                    switch (c6) {
                        case 0:
                            if (!"0".equals(group2)) {
                                throw C4670V.m7744b("SDP version " + group2 + " is not supported.", null);
                            }
                            continue;
                            i8++;
                        case 1:
                            c11224c.f47681e = group2;
                            continue;
                            i8++;
                        case 2:
                            c11224c.f47680d = group2;
                            continue;
                            i8++;
                        case 3:
                            if (!z8) {
                                if (c11229a == null) {
                                    c11224c.f47686j = group2;
                                    continue;
                                } else {
                                    c11229a.f47717g = group2;
                                }
                            }
                            i8++;
                        case 4:
                            c11224c.f47683g = Uri.parse(group2);
                            continue;
                            i8++;
                        case 5:
                            c11224c.f47687k = group2;
                            continue;
                            i8++;
                        case 6:
                            c11224c.f47688l = group2;
                            continue;
                            i8++;
                        case 7:
                            if (!z8) {
                                if (c11229a == null) {
                                    c11224c.f47684h = group2;
                                    continue;
                                } else {
                                    c11229a.f47718h = group2;
                                }
                            }
                            i8++;
                        case '\b':
                            if (!z8) {
                                String[] split2 = group2.split(":\\s?", -1);
                                AbstractC3489c.m6489z(split2.length == 2);
                                int parseInt = Integer.parseInt(split2[1]);
                                if (c11229a == null) {
                                    c11224c.f47679c = parseInt * 1000;
                                    continue;
                                } else {
                                    c11229a.f47716f = parseInt * 1000;
                                }
                                i8++;
                            }
                            break;
                        case '\t':
                            c11224c.f47682f = group2;
                            break;
                        case '\n':
                            if (!z8) {
                                if (c11229a != null) {
                                    c11229a.f47719i = group2;
                                    break;
                                } else {
                                    c11224c.f47685i = group2;
                                    break;
                                }
                            }
                            break;
                        case 11:
                            if (!z8) {
                                Matcher matcher2 = f47703c.matcher(group2);
                                if (!matcher2.matches()) {
                                    throw C4670V.m7744b("Malformed Attribute line: ".concat(trim), null);
                                }
                                String group3 = matcher2.group(1);
                                group3.getClass();
                                String group4 = matcher2.group(2);
                                if (group4 == null) {
                                    group4 = "";
                                }
                                if (c11229a != null) {
                                    c11229a.f47715e.put(group3, group4);
                                    break;
                                } else {
                                    c11224c.f47677a.put(group3, group4);
                                    break;
                                }
                            }
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            if (c11229a != null) {
                                try {
                                    c8315n.m13904a(c11229a.m18444a());
                                } catch (IllegalArgumentException | IllegalStateException e9) {
                                    throw C4670V.m7744b(null, e9);
                                }
                            }
                            Matcher matcher3 = f47704d.matcher(group2);
                            if (!matcher3.matches()) {
                                throw C4670V.m7744b("Malformed SDP media description line: ".concat(group2), null);
                            }
                            String group5 = matcher3.group(1);
                            group5.getClass();
                            String group6 = matcher3.group(2);
                            group6.getClass();
                            String group7 = matcher3.group(3);
                            group7.getClass();
                            String group8 = matcher3.group(4);
                            group8.getClass();
                            try {
                                c11229a = new C11229a(Integer.parseInt(group6), Integer.parseInt(group8), group5, group7);
                            } catch (NumberFormatException e10) {
                                AbstractC5622e.m9365l("SDPParser", "Malformed SDP media description line: ".concat(group2), e10);
                                c11229a = null;
                            }
                            if (c11229a != null) {
                                z8 = false;
                                break;
                            } else {
                                z8 = true;
                                break;
                            }
                    }
                } else {
                    Matcher matcher4 = f47702b.matcher(trim);
                    if (!matcher4.matches() || !Objects.equals(matcher4.group(1), "i")) {
                    }
                }
            }
            i8++;
        }
    }
}
