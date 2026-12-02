package p205X7;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.net.UrlRequest;
import p169T7.AbstractC4587d;
import p169T7.C4586c;
import p169T7.C4588e;
import p172U1.C4723y;
import p178U7.AbstractC4814i;
import p178U7.C4806a;
import p187V7.AbstractC5064p;
import p187V7.AbstractC5065q;
import p187V7.C5052d;
import p187V7.C5053e;
import p187V7.C5054f;
import p187V7.C5072x;
import p188W.AbstractC5147m;
import p196W7.C5499U;
import p196W7.C5511a;
import p442z0.AbstractC12295c;

/* renamed from: X7.w */
/* loaded from: classes3.dex */
public final class C5700w implements AutoCloseable {

    /* renamed from: p */
    public static final char[] f22611p = {'>', '+', '~'};

    /* renamed from: q */
    public static final String[] f22612q = {"=", "!=", "^=", "$=", "*=", "~="};

    /* renamed from: r */
    public static final char[] f22613r = {',', ')'};

    /* renamed from: s */
    public static final Pattern f22614s = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);

    /* renamed from: t */
    public static final Pattern f22615t = Pattern.compile("([+-])?(\\d+)");

    /* renamed from: m */
    public final C5499U f22616m;

    /* renamed from: n */
    public final String f22617n;

    /* renamed from: o */
    public boolean f22618o;

    public C5700w(String str) {
        AbstractC4587d.m7629G(str);
        String trim = str.trim();
        this.f22617n = trim;
        this.f22616m = new C5499U(trim);
    }

    /* renamed from: b */
    public static AbstractC5693p m9487b(AbstractC5693p abstractC5693p, AbstractC5693p abstractC5693p2) {
        if (abstractC5693p == null) {
            return abstractC5693p2;
        }
        if (!(abstractC5693p instanceof C5679b)) {
            return new C5679b(Arrays.asList(abstractC5693p, abstractC5693p2));
        }
        C5679b c5679b = (C5679b) abstractC5693p;
        c5679b.f22583a.add(abstractC5693p2);
        c5679b.m9478i();
        return abstractC5693p;
    }

    /* renamed from: z */
    public static AbstractC5693p m9488z(String str) {
        try {
            C5700w c5700w = new C5700w(str);
            try {
                AbstractC5693p m9490B = c5700w.m9490B();
                C5499U c5499u = c5700w.f22616m;
                c5499u.m9098i();
                C5511a c5511a = c5499u.f22220m;
                if (!c5511a.m9118B()) {
                    throw new C4723y("Could not parse query '%s': unexpected token at '%s'", c5700w.f22617n, c5511a.m9139z());
                }
                c5700w.close();
                return m9490B;
            } finally {
            }
        } catch (IllegalArgumentException e3) {
            throw new C4723y(e3.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [X7.p] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [X7.p] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X7.p] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [X7.A, X7.D] */
    /* JADX WARN: Type inference failed for: r4v8, types: [X7.p] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* renamed from: A */
    public final AbstractC5693p m9489A() {
        int i8 = 0;
        C5499U c5499u = this.f22616m;
        c5499u.m9098i();
        char[] cArr = f22611p;
        C5511a c5511a = c5499u.f22220m;
        ?? c5684g = c5511a.m9123M(cArr) ? new C5684g(8) : m9491E();
        while (true) {
            char c6 = c5499u.m9098i() ? ' ' : (char) 0;
            if (!c5511a.m9123M(cArr)) {
                if (c5511a.m9123M(f22613r)) {
                    break;
                }
            } else {
                c6 = c5511a.m9133i();
            }
            if (c6 == 0) {
                break;
            }
            AbstractC5693p m9491E = m9491E();
            if (c6 == ' ') {
                c5684g = m9487b(new C5702y(c5684g, i8), m9491E);
            } else if (c6 == '+') {
                c5684g = m9487b(new C5675B(c5684g), m9491E);
            } else if (c6 == '>') {
                c5684g = c5684g instanceof C5674A ? (C5674A) c5684g : new C5674A(c5684g);
                c5684g.f22578d.add(m9491E);
                c5684g.f22579e = m9491E.mo9469c() + c5684g.f22579e;
                c5684g.f22581b |= m9491E.mo9476h();
            } else {
                if (c6 != '~') {
                    throw new C4723y("Unknown combinator '%s'", Character.valueOf(c6));
                }
                c5684g = m9487b(new C5676C(c5684g), m9491E);
            }
        }
        return c5684g;
    }

    /* renamed from: B */
    public final AbstractC5693p m9490B() {
        AbstractC5693p m9489A = m9489A();
        while (this.f22616m.m9099m(',')) {
            AbstractC5693p m9489A2 = m9489A();
            if (m9489A instanceof C5680c) {
                C5680c c5680c = (C5680c) m9489A;
                c5680c.f22583a.add(m9489A2);
                c5680c.m9478i();
            } else {
                m9489A = new C5680c(m9489A, m9489A2);
            }
        }
        return m9489A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: E */
    public final AbstractC5693p m9491E() {
        AbstractC5693p c5685h;
        AbstractC5693p c5685h2;
        int i8 = 9;
        int i9 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        C5499U c5499u = this.f22616m;
        c5499u.m9098i();
        C5511a c5511a = c5499u.f22220m;
        if (Character.isLetterOrDigit(c5511a.m9117A()) || c5511a.m9125Q("*|")) {
            char[] cArr = C5499U.f22219n;
            StringBuilder m7970c = AbstractC4814i.m7970c();
            while (!c5511a.m9118B()) {
                char m9117A = c5511a.m9117A();
                if (m9117A != '\\') {
                    if (!Character.isLetterOrDigit(c5511a.m9117A()) && !c5511a.m9123M(cArr)) {
                        break;
                    }
                    m7970c.append(m9117A);
                    c5499u.m9095b();
                } else {
                    c5499u.m9095b();
                    if (c5511a.m9118B()) {
                        break;
                    }
                    m7970c.append(c5511a.m9133i());
                }
            }
            String m7961d = C4806a.m7961d(AbstractC4814i.m7980m(m7970c));
            AbstractC4587d.m7629G(m7961d);
            if (m7961d.startsWith("*|")) {
                String substring = m7961d.substring(2);
                c5685h = new C5680c(new C5685h(i8, substring, objArr4 == true ? 1 : 0), new C5685h(10, AbstractC5147m.m8427F(":", substring), objArr3 == true ? 1 : 0));
            } else if (m7961d.endsWith("|*")) {
                c5685h2 = new C5685h(11, m7961d.substring(0, m7961d.length() - 2) + ":", objArr2 == true ? 1 : 0);
            } else {
                if (m7961d.contains("|")) {
                    m7961d = m7961d.replace("|", ":");
                }
                c5685h = new C5685h(i8, m7961d, objArr == true ? 1 : 0);
            }
            c5685h2 = c5685h;
        } else {
            c5685h2 = c5499u.m9099m('*') ? new C5684g(i9) : null;
        }
        while (true) {
            AbstractC5693p m9492F = m9492F();
            if (m9492F == null) {
                break;
            }
            c5685h2 = m9487b(c5685h2, m9492F);
        }
        if (c5685h2 != null) {
            return c5685h2;
        }
        throw new C4723y("Could not parse query '%s': unexpected token at '%s'", this.f22617n, c5511a.m9139z());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: F */
    public final AbstractC5693p m9492F() {
        char c6;
        char c8;
        AbstractC5693p c5696s;
        int i8 = 7;
        int i9 = 6;
        int i10 = 8;
        int i11 = 5;
        int i12 = 4;
        int i13 = 3;
        int i14 = 1;
        boolean z8 = false;
        int i15 = 2;
        C5499U c5499u = this.f22616m;
        if (c5499u.m9099m('#')) {
            String m9097e = c5499u.m9097e();
            AbstractC4587d.m7629G(m9097e);
            return new C5685h(i10, m9097e, z8);
        }
        if (c5499u.m9099m('.')) {
            String m9097e2 = c5499u.m9097e();
            AbstractC4587d.m7629G(m9097e2);
            return new C5685h(i15, m9097e2.trim(), z8);
        }
        C5511a c5511a = c5499u.f22220m;
        if (c5511a.m9122J('[')) {
            C5499U c5499u2 = new C5499U(c5499u.m9096c('[', ']'));
            try {
                AbstractC5693p m9498q = m9498q(c5499u2);
                c5499u2.close();
                return m9498q;
            } finally {
            }
        } else {
            boolean m9121H = c5511a.m9121H("::");
            String str = this.f22617n;
            if (!m9121H) {
                if (!c5499u.m9099m(':')) {
                    return null;
                }
                String m9097e3 = c5499u.m9097e();
                m9097e3.getClass();
                switch (m9097e3.hashCode()) {
                    case -2141736343:
                        if (m9097e3.equals("containsData")) {
                            c6 = 0;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -2136991809:
                        if (m9097e3.equals("first-child")) {
                            c6 = 1;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1939921007:
                        if (m9097e3.equals("matchesWholeText")) {
                            c6 = 2;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1754914063:
                        if (m9097e3.equals("nth-child")) {
                            c6 = 3;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1629748624:
                        if (m9097e3.equals("nth-last-child")) {
                            c6 = 4;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -947996741:
                        if (m9097e3.equals("only-child")) {
                            c6 = 5;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -897532411:
                        if (m9097e3.equals("nth-of-type")) {
                            c6 = 6;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -872629820:
                        if (m9097e3.equals("nth-last-of-type")) {
                            c6 = 7;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -567445985:
                        if (m9097e3.equals("contains")) {
                            c6 = '\b';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -55413797:
                        if (m9097e3.equals("containsWholeOwnText")) {
                            c6 = '\t';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3244:
                        if (m9097e3.equals("eq")) {
                            c6 = '\n';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3309:
                        if (m9097e3.equals("gt")) {
                            c6 = 11;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3370:
                        if (m9097e3.equals("is")) {
                            c6 = '\f';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3464:
                        if (m9097e3.equals("lt")) {
                            c6 = '\r';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 103066:
                        if (m9097e3.equals("has")) {
                            c6 = 14;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 109267:
                        if (m9097e3.equals("not")) {
                            c6 = 15;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 3506402:
                        if (m9097e3.equals("root")) {
                            c6 = 16;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 93819220:
                        if (m9097e3.equals("blank")) {
                            c6 = 17;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 96634189:
                        if (m9097e3.equals("empty")) {
                            c6 = 18;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 208017639:
                        if (m9097e3.equals("containsOwn")) {
                            c6 = 19;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 614017170:
                        if (m9097e3.equals("matchText")) {
                            c6 = 20;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 835834661:
                        if (m9097e3.equals("last-child")) {
                            c6 = 21;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 840862003:
                        if (m9097e3.equals("matches")) {
                            c6 = 22;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1255901423:
                        if (m9097e3.equals("matchesWholeOwnText")) {
                            c6 = 23;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1292941139:
                        if (m9097e3.equals("first-of-type")) {
                            c6 = 24;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1455900751:
                        if (m9097e3.equals("only-of-type")) {
                            c6 = 25;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1870740819:
                        if (m9097e3.equals("matchesOwn")) {
                            c6 = 26;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 2014184485:
                        if (m9097e3.equals("containsWholeText")) {
                            c6 = 27;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 2025926969:
                        if (m9097e3.equals("last-of-type")) {
                            c6 = 28;
                            break;
                        }
                        c6 = 65535;
                        break;
                    default:
                        c6 = 65535;
                        break;
                }
                switch (c6) {
                    case 0:
                        String m9094q = C5499U.m9094q(m9494e());
                        AbstractC4587d.m7630H(m9094q, ":containsData(text) query must not be empty");
                        return new C5685h(m9094q, 3);
                    case 1:
                        return new C5684g(i15);
                    case 2:
                        return m9500u(false);
                    case 3:
                        return m9497m(false, false);
                    case 4:
                        return m9497m(true, false);
                    case 5:
                        return new C5684g(i12);
                    case 6:
                        return m9497m(false, true);
                    case 7:
                        return m9497m(true, true);
                    case '\b':
                        return m9495i(false);
                    case '\t':
                        return m9496l(true);
                    case '\n':
                        return new C5688k(m9493c(), 0);
                    case 11:
                        return new C5688k(m9493c(), 1);
                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                        AbstractC4587d.m7624B(":is() must have a selector", c5499u.m9099m('('));
                        AbstractC5693p m9490B = m9490B();
                        AbstractC4587d.m7624B(":is() must have a selector", c5499u.m9099m(')'));
                        return new C5702y(m9490B, i14);
                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                        return new C5688k(m9493c(), 2);
                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                        AbstractC4587d.m7624B(":has() must have a selector", c5499u.m9099m('('));
                        AbstractC5693p m9490B2 = m9490B();
                        AbstractC4587d.m7624B(":has() must have a selector", c5499u.m9099m(')'));
                        return new C5703z(m9490B2);
                    case AbstractC12295c.f51960e /* 15 */:
                        String m9494e = m9494e();
                        AbstractC4587d.m7630H(m9494e, ":not(selector) subselect must not be empty");
                        return new C5702y(m9488z(m9494e), i15);
                    case 16:
                        return new C5684g(i9);
                    case 17:
                        return new C5694q();
                    case 18:
                        return new C5684g(i14);
                    case 19:
                        return m9495i(true);
                    case 20:
                        C5684g c5684g = new C5684g(i8);
                        if (!C5684g.f22591b) {
                            C5684g.f22591b = true;
                            System.err.println("WARNING: :matchText selector is deprecated and will be removed in jsoup 1.24.1. Use Element#selectNodes(String, Class) with selector ::textnode and class TextNode instead.");
                        }
                        return c5684g;
                    case 21:
                        return new C5684g(i13);
                    case 22:
                        return m9499t(false);
                    case 23:
                        return m9500u(true);
                    case 24:
                        return new C5689l(0, 1, 3);
                    case 25:
                        return new C5684g(i11);
                    case 26:
                        return m9499t(true);
                    case 27:
                        return m9496l(false);
                    case 28:
                        return new C5690m(0, 1, 2);
                    default:
                        throw new C4723y("Could not parse query '%s': unexpected token at '%s'", str, c5511a.m9139z());
                }
            }
            String m9097e4 = c5499u.m9097e();
            this.f22618o = true;
            m9097e4.getClass();
            switch (m9097e4.hashCode()) {
                case 3076010:
                    if (m9097e4.equals("data")) {
                        c8 = 0;
                        break;
                    }
                    c8 = 65535;
                    break;
                case 3386882:
                    if (m9097e4.equals("node")) {
                        c8 = 1;
                        break;
                    }
                    c8 = 65535;
                    break;
                case 3556653:
                    if (m9097e4.equals("text")) {
                        c8 = 2;
                        break;
                    }
                    c8 = 65535;
                    break;
                case 94504589:
                    if (m9097e4.equals("cdata")) {
                        c8 = 3;
                        break;
                    }
                    c8 = 65535;
                    break;
                case 950398559:
                    if (m9097e4.equals("comment")) {
                        c8 = 4;
                        break;
                    }
                    c8 = 65535;
                    break;
                case 1563127392:
                    if (m9097e4.equals("leafnode")) {
                        c8 = 5;
                        break;
                    }
                    c8 = 65535;
                    break;
                default:
                    c8 = 65535;
                    break;
            }
            switch (c8) {
                case 0:
                    c5696s = new C5696s(C5054f.class, m9097e4);
                    break;
                case 1:
                    c5696s = new C5696s(AbstractC5065q.class, m9097e4);
                    break;
                case 2:
                    c5696s = new C5696s(C5072x.class, m9097e4);
                    break;
                case 3:
                    c5696s = new C5696s(C5052d.class, m9097e4);
                    break;
                case 4:
                    c5696s = new C5696s(C5053e.class, m9097e4);
                    break;
                case 5:
                    c5696s = new C5696s(AbstractC5064p.class, m9097e4);
                    break;
                default:
                    throw new C4723y("Could not parse query '%s': unknown node type '::%s'", str, m9097e4);
            }
            while (true) {
                AbstractC5693p m9492F = m9492F();
                if (m9492F == null) {
                    this.f22618o = false;
                    return c5696s;
                }
                c5696s = m9487b(c5696s, m9492F);
            }
        }
    }

    /* renamed from: c */
    public final int m9493c() {
        String trim = m9494e().trim();
        boolean z8 = false;
        if (trim != null && trim.length() != 0) {
            int length = trim.length();
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    z8 = true;
                    break;
                }
                if (!AbstractC4814i.m7975h(trim.charAt(i8))) {
                    break;
                }
                i8++;
            }
        }
        AbstractC4587d.m7624B("Index must be numeric", z8);
        return Integer.parseInt(trim);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f22616m.close();
    }

    /* renamed from: e */
    public final String m9494e() {
        return this.f22616m.m9096c('(', ')');
    }

    /* renamed from: i */
    public final AbstractC5693p m9495i(boolean z8) {
        String str = z8 ? ":containsOwn" : ":contains";
        String m9094q = C5499U.m9094q(m9494e());
        AbstractC4587d.m7630H(m9094q, str.concat("(text) query must not be empty"));
        return this.f22618o ? new C5695r(m9094q) : z8 ? new C5685h(m9094q, 4) : new C5685h(m9094q, 5);
    }

    /* renamed from: l */
    public final AbstractC5693p m9496l(boolean z8) {
        String str = z8 ? ":containsWholeOwnText" : ":containsWholeText";
        String m9094q = C5499U.m9094q(m9494e());
        AbstractC4587d.m7630H(m9094q, str.concat("(text) query must not be empty"));
        return z8 ? new C5685h(6, m9094q, false) : new C5685h(7, m9094q, false);
    }

    /* renamed from: m */
    public final C5691n m9497m(boolean z8, boolean z9) {
        int parseInt;
        int i8;
        String m7961d = C4806a.m7961d(m9494e());
        if ("odd".equals(m7961d)) {
            i8 = 2;
            parseInt = 1;
        } else {
            if ("even".equals(m7961d)) {
                i8 = 2;
            } else {
                Matcher matcher = f22614s.matcher(m7961d);
                if (matcher.matches()) {
                    i8 = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : "-".equals(matcher.group(2)) ? -1 : 1;
                    if (matcher.group(4) != null) {
                        parseInt = Integer.parseInt(matcher.group(4).replaceFirst("^\\+", ""));
                    }
                } else {
                    Matcher matcher2 = f22615t.matcher(m7961d);
                    if (!matcher2.matches()) {
                        throw new C4723y("Could not parse nth-index '%s': unexpected format", m7961d);
                    }
                    parseInt = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                    i8 = 0;
                }
            }
            parseInt = 0;
        }
        return z9 ? z8 ? new C5691n(i8, parseInt, 2) : new C5691n(i8, parseInt, 3) : z8 ? new C5691n(i8, parseInt, 1) : new C5691n(i8, parseInt, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public final AbstractC5693p m9498q(C5499U c5499u) {
        C5511a c5511a;
        int i8 = 0;
        Object[] objArr = 0;
        String[] strArr = f22612q;
        StringBuilder m7970c = AbstractC4814i.m7970c();
        loop0: while (true) {
            c5511a = c5499u.f22220m;
            if (c5511a.m9118B()) {
                break;
            }
            for (int i9 = 0; i9 < 6; i9++) {
                if (c5511a.m9125Q(strArr[i9])) {
                    break loop0;
                }
            }
            m7970c.append(c5511a.m9133i());
        }
        String m7961d = C4806a.m7961d(AbstractC4814i.m7980m(m7970c));
        AbstractC4587d.m7629G(m7961d);
        if (m7961d.equals("abs:")) {
            throw new C4588e("Absolute attribute key must have a name");
        }
        c5499u.m9098i();
        if (c5511a.m9118B()) {
            return m7961d.startsWith("^") ? new C5685h(m7961d.substring(1), 1) : m7961d.equals("*") ? new C5685h("", 1) : new C5685h(i8, m7961d, objArr == true ? 1 : 0);
        }
        if (c5499u.m9099m('=')) {
            return new C5686i(m7961d, 0, c5511a.m9139z());
        }
        if (c5511a.m9121H("!=")) {
            return new C5686i(m7961d, 3, c5511a.m9139z());
        }
        if (c5511a.m9121H("^=")) {
            return new C5686i(m7961d, 4, c5511a.m9139z());
        }
        if (c5511a.m9121H("$=")) {
            return new C5686i(m7961d, 2, c5511a.m9139z());
        }
        if (c5511a.m9121H("*=")) {
            return new C5686i(m7961d, 1, c5511a.m9139z());
        }
        if (c5511a.m9121H("~=")) {
            return new C5687j(m7961d, C4586c.m7622a(c5511a.m9139z()));
        }
        throw new C4723y("Could not parse attribute query '%s': unexpected token at '%s'", this.f22617n, c5511a.m9139z());
    }

    /* renamed from: t */
    public final AbstractC5693p m9499t(boolean z8) {
        String str = z8 ? ":matchesOwn" : ":matches";
        String m9494e = m9494e();
        AbstractC4587d.m7630H(m9494e, str.concat("(regex) query must not be empty"));
        C4586c m7622a = C4586c.m7622a(m9494e);
        return this.f22618o ? new C5695r(m7622a) : z8 ? new C5692o(m7622a, 1) : new C5692o(m7622a, 0);
    }

    public final String toString() {
        return this.f22617n;
    }

    /* renamed from: u */
    public final AbstractC5693p m9500u(boolean z8) {
        String str = z8 ? ":matchesWholeOwnText" : ":matchesWholeText";
        String m9494e = m9494e();
        AbstractC4587d.m7630H(m9494e, str.concat("(regex) query must not be empty"));
        C4586c m7622a = C4586c.m7622a(m9494e);
        return z8 ? new C5692o(m7622a, 2) : new C5692o(m7622a, 3);
    }
}
