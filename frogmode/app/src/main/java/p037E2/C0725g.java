package p037E2;

import android.content.Context;
import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.chromium.net.UrlRequest;
import p020C2.C0445e;
import p055G2.RunnableC1218c;
import p199X1.AbstractC5619b;
import p199X1.C5612B;
import p199X1.C5639v;
import p199X1.C5641x;
import p225a2.InterfaceC5874I;
import p288h2.C7547h;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8321U;
import p301i6.C8354n0;
import p442z0.AbstractC12295c;

/* renamed from: E2.g */
/* loaded from: classes3.dex */
public final class C0725g implements InterfaceC0722d, InterfaceC5874I {

    /* renamed from: p */
    public static final C8354n0 f2526p = AbstractC8318Q.m13926v(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* renamed from: q */
    public static final C8354n0 f2527q = AbstractC8318Q.m13926v(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* renamed from: r */
    public static final C8354n0 f2528r = AbstractC8318Q.m13926v(2000000L, 1300000L, 1000000L, 860000L, 610000L);

    /* renamed from: s */
    public static final C8354n0 f2529s = AbstractC8318Q.m13926v(2500000L, 1700000L, 1200000L, 970000L, 680000L);

    /* renamed from: t */
    public static final C8354n0 f2530t = AbstractC8318Q.m13926v(4700000L, 2800000L, 2100000L, 1700000L, 980000L);

    /* renamed from: u */
    public static final C8354n0 f2531u = AbstractC8318Q.m13926v(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);

    /* renamed from: v */
    public static C0725g f2532v;

    /* renamed from: a */
    public final Context f2533a;

    /* renamed from: b */
    public final AbstractC8321U f2534b;

    /* renamed from: c */
    public final C0445e f2535c;

    /* renamed from: d */
    public final C5612B f2536d;

    /* renamed from: e */
    public final boolean f2537e;

    /* renamed from: f */
    public final C0739u f2538f;

    /* renamed from: g */
    public int f2539g;

    /* renamed from: h */
    public long f2540h;

    /* renamed from: i */
    public long f2541i;

    /* renamed from: j */
    public long f2542j;

    /* renamed from: k */
    public long f2543k;

    /* renamed from: l */
    public long f2544l;

    /* renamed from: m */
    public long f2545m;

    /* renamed from: n */
    public int f2546n;

    /* renamed from: o */
    public String f2547o;

    public C0725g(Context context, HashMap hashMap) {
        boolean z8;
        C5612B c5612b = C5612B.f22435a;
        this.f2533a = context == null ? null : context.getApplicationContext();
        this.f2534b = AbstractC8321U.m13932a(hashMap);
        this.f2535c = new C0445e(2);
        this.f2538f = new C0739u();
        this.f2536d = c5612b;
        this.f2537e = true;
        if (context == null) {
            this.f2546n = 0;
            this.f2544l = 1000000L;
            return;
        }
        C5641x m9389a = C5641x.m9389a(context);
        int m9390b = m9389a.m9390b();
        this.f2546n = m9390b;
        this.f2544l = m1587e(m9390b);
        C0724f c0724f = new C0724f(this);
        Executor m9344q = AbstractC5619b.m9344q();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) m9389a.f22530d;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C5639v c5639v = (C5639v) it.next();
            if (c5639v.f22521a.get() == null) {
                copyOnWriteArrayList.remove(c5639v);
            }
        }
        C5639v c5639v2 = new C5639v(m9389a, c0724f, m9344q);
        synchronized (m9389a.f22531e) {
            ((CopyOnWriteArrayList) m9389a.f22530d).add(c5639v2);
            z8 = m9389a.f22528b;
        }
        if (z8) {
            c5639v2.f22522b.execute(new RunnableC1218c(10, c5639v2));
        }
    }

    @Override // p037E2.InterfaceC0722d
    /* renamed from: b */
    public final void mo1582b(C7547h c7547h) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f2535c.f1553n;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C0721c c0721c = (C0721c) it.next();
            if (c0721c.f2517b == c7547h) {
                c0721c.f2518c = true;
                copyOnWriteArrayList.remove(c0721c);
            }
        }
    }

    @Override // p037E2.InterfaceC0722d
    /* renamed from: c */
    public final synchronized long mo1583c() {
        return this.f2544l;
    }

    @Override // p037E2.InterfaceC0722d
    /* renamed from: d */
    public final void mo1584d(Handler handler, C7547h c7547h) {
        c7547h.getClass();
        C0445e c0445e = this.f2535c;
        c0445e.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) c0445e.f1553n;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C0721c c0721c = (C0721c) it.next();
            if (c0721c.f2517b == c7547h) {
                c0721c.f2518c = true;
                copyOnWriteArrayList.remove(c0721c);
            }
        }
        copyOnWriteArrayList.add(new C0721c(handler, c7547h));
    }

    /* renamed from: e */
    public final long m1587e(int i8) {
        char c6;
        int[] iArr;
        long longValue;
        Integer valueOf = Integer.valueOf(i8);
        AbstractC8321U abstractC8321U = this.f2534b;
        Long l8 = (Long) abstractC8321U.get(valueOf);
        if (l8 == null) {
            l8 = (Long) abstractC8321U.get(0);
        } else if (l8.longValue() == -9223372036854775807L) {
            String str = this.f2547o;
            if (str == null) {
                str = "";
            }
            char c8 = 65535;
            switch (str.hashCode()) {
                case 2083:
                    c6 = 1;
                    if (str.equals("AD")) {
                        c8 = 0;
                        break;
                    }
                    break;
                case 2084:
                    c6 = 1;
                    if (str.equals("AE")) {
                        c8 = 1;
                        break;
                    }
                    break;
                case 2085:
                    c6 = 1;
                    if (str.equals("AF")) {
                        c8 = 2;
                        break;
                    }
                    break;
                case 2086:
                    c6 = 1;
                    if (str.equals("AG")) {
                        c8 = 3;
                        break;
                    }
                    break;
                case 2088:
                    c6 = 1;
                    if (str.equals("AI")) {
                        c8 = 4;
                        break;
                    }
                    break;
                case 2091:
                    c6 = 1;
                    if (str.equals("AL")) {
                        c8 = 5;
                        break;
                    }
                    break;
                case 2092:
                    c6 = 1;
                    if (str.equals("AM")) {
                        c8 = 6;
                        break;
                    }
                    break;
                case 2094:
                    c6 = 1;
                    if (str.equals("AO")) {
                        c8 = 7;
                        break;
                    }
                    break;
                case 2096:
                    c6 = 1;
                    if (str.equals("AQ")) {
                        c8 = '\b';
                        break;
                    }
                    break;
                case 2097:
                    c6 = 1;
                    if (str.equals("AR")) {
                        c8 = '\t';
                        break;
                    }
                    break;
                case 2098:
                    c6 = 1;
                    if (str.equals("AS")) {
                        c8 = '\n';
                        break;
                    }
                    break;
                case 2099:
                    c6 = 1;
                    if (str.equals("AT")) {
                        c8 = 11;
                        break;
                    }
                    break;
                case 2100:
                    c6 = 1;
                    if (str.equals("AU")) {
                        c8 = '\f';
                        break;
                    }
                    break;
                case 2102:
                    c6 = 1;
                    if (str.equals("AW")) {
                        c8 = '\r';
                        break;
                    }
                    break;
                case 2103:
                    c6 = 1;
                    if (str.equals("AX")) {
                        c8 = 14;
                        break;
                    }
                    break;
                case 2105:
                    c6 = 1;
                    if (str.equals("AZ")) {
                        c8 = 15;
                        break;
                    }
                    break;
                case 2111:
                    c6 = 1;
                    if (str.equals("BA")) {
                        c8 = 16;
                        break;
                    }
                    break;
                case 2112:
                    c6 = 1;
                    if (str.equals("BB")) {
                        c8 = 17;
                        break;
                    }
                    break;
                case 2114:
                    c6 = 1;
                    if (str.equals("BD")) {
                        c8 = 18;
                        break;
                    }
                    break;
                case 2115:
                    c6 = 1;
                    if (str.equals("BE")) {
                        c8 = 19;
                        break;
                    }
                    break;
                case 2116:
                    c6 = 1;
                    if (str.equals("BF")) {
                        c8 = 20;
                        break;
                    }
                    break;
                case 2117:
                    c6 = 1;
                    if (str.equals("BG")) {
                        c8 = 21;
                        break;
                    }
                    break;
                case 2118:
                    c6 = 1;
                    if (str.equals("BH")) {
                        c8 = 22;
                        break;
                    }
                    break;
                case 2119:
                    c6 = 1;
                    if (str.equals("BI")) {
                        c8 = 23;
                        break;
                    }
                    break;
                case 2120:
                    c6 = 1;
                    if (str.equals("BJ")) {
                        c8 = 24;
                        break;
                    }
                    break;
                case 2122:
                    c6 = 1;
                    if (str.equals("BL")) {
                        c8 = 25;
                        break;
                    }
                    break;
                case 2123:
                    c6 = 1;
                    if (str.equals("BM")) {
                        c8 = 26;
                        break;
                    }
                    break;
                case 2124:
                    c6 = 1;
                    if (str.equals("BN")) {
                        c8 = 27;
                        break;
                    }
                    break;
                case 2125:
                    c6 = 1;
                    if (str.equals("BO")) {
                        c8 = 28;
                        break;
                    }
                    break;
                case 2127:
                    c6 = 1;
                    if (str.equals("BQ")) {
                        c8 = 29;
                        break;
                    }
                    break;
                case 2128:
                    c6 = 1;
                    if (str.equals("BR")) {
                        c8 = 30;
                        break;
                    }
                    break;
                case 2129:
                    c6 = 1;
                    if (str.equals("BS")) {
                        c8 = 31;
                        break;
                    }
                    break;
                case 2130:
                    c6 = 1;
                    if (str.equals("BT")) {
                        c8 = ' ';
                        break;
                    }
                    break;
                case 2133:
                    c6 = 1;
                    if (str.equals("BW")) {
                        c8 = '!';
                        break;
                    }
                    break;
                case 2135:
                    c6 = 1;
                    if (str.equals("BY")) {
                        c8 = '\"';
                        break;
                    }
                    break;
                case 2136:
                    c6 = 1;
                    if (str.equals("BZ")) {
                        c8 = '#';
                        break;
                    }
                    break;
                case 2142:
                    c6 = 1;
                    if (str.equals("CA")) {
                        c8 = '$';
                        break;
                    }
                    break;
                case 2145:
                    c6 = 1;
                    if (str.equals("CD")) {
                        c8 = '%';
                        break;
                    }
                    break;
                case 2147:
                    c6 = 1;
                    if (str.equals("CF")) {
                        c8 = '&';
                        break;
                    }
                    break;
                case 2148:
                    c6 = 1;
                    if (str.equals("CG")) {
                        c8 = '\'';
                        break;
                    }
                    break;
                case 2149:
                    c6 = 1;
                    if (str.equals("CH")) {
                        c8 = '(';
                        break;
                    }
                    break;
                case 2150:
                    c6 = 1;
                    if (str.equals("CI")) {
                        c8 = ')';
                        break;
                    }
                    break;
                case 2152:
                    c6 = 1;
                    if (str.equals("CK")) {
                        c8 = '*';
                        break;
                    }
                    break;
                case 2153:
                    c6 = 1;
                    if (str.equals("CL")) {
                        c8 = '+';
                        break;
                    }
                    break;
                case 2154:
                    c6 = 1;
                    if (str.equals("CM")) {
                        c8 = ',';
                        break;
                    }
                    break;
                case 2155:
                    c6 = 1;
                    if (str.equals("CN")) {
                        c8 = '-';
                        break;
                    }
                    break;
                case 2156:
                    c6 = 1;
                    if (str.equals("CO")) {
                        c8 = '.';
                        break;
                    }
                    break;
                case 2159:
                    c6 = 1;
                    if (str.equals("CR")) {
                        c8 = '/';
                        break;
                    }
                    break;
                case 2162:
                    c6 = 1;
                    if (str.equals("CU")) {
                        c8 = '0';
                        break;
                    }
                    break;
                case 2163:
                    c6 = 1;
                    if (str.equals("CV")) {
                        c8 = '1';
                        break;
                    }
                    break;
                case 2164:
                    c6 = 1;
                    if (str.equals("CW")) {
                        c8 = '2';
                        break;
                    }
                    break;
                case 2165:
                    c6 = 1;
                    if (str.equals("CX")) {
                        c8 = '3';
                        break;
                    }
                    break;
                case 2166:
                    c6 = 1;
                    if (str.equals("CY")) {
                        c8 = '4';
                        break;
                    }
                    break;
                case 2167:
                    c6 = 1;
                    if (str.equals("CZ")) {
                        c8 = '5';
                        break;
                    }
                    break;
                case 2177:
                    c6 = 1;
                    if (str.equals("DE")) {
                        c8 = '6';
                        break;
                    }
                    break;
                case 2182:
                    c6 = 1;
                    if (str.equals("DJ")) {
                        c8 = '7';
                        break;
                    }
                    break;
                case 2183:
                    c6 = 1;
                    if (str.equals("DK")) {
                        c8 = '8';
                        break;
                    }
                    break;
                case 2185:
                    c6 = 1;
                    if (str.equals("DM")) {
                        c8 = '9';
                        break;
                    }
                    break;
                case 2187:
                    c6 = 1;
                    if (str.equals("DO")) {
                        c8 = ':';
                        break;
                    }
                    break;
                case 2198:
                    c6 = 1;
                    if (str.equals("DZ")) {
                        c8 = ';';
                        break;
                    }
                    break;
                case 2206:
                    c6 = 1;
                    if (str.equals("EC")) {
                        c8 = '<';
                        break;
                    }
                    break;
                case 2208:
                    c6 = 1;
                    if (str.equals("EE")) {
                        c8 = '=';
                        break;
                    }
                    break;
                case 2210:
                    c6 = 1;
                    if (str.equals("EG")) {
                        c8 = '>';
                        break;
                    }
                    break;
                case 2221:
                    c6 = 1;
                    if (str.equals("ER")) {
                        c8 = '?';
                        break;
                    }
                    break;
                case 2222:
                    c6 = 1;
                    if (str.equals("ES")) {
                        c8 = '@';
                        break;
                    }
                    break;
                case 2223:
                    c6 = 1;
                    if (str.equals("ET")) {
                        c8 = 'A';
                        break;
                    }
                    break;
                case 2243:
                    c6 = 1;
                    if (str.equals("FI")) {
                        c8 = 'B';
                        break;
                    }
                    break;
                case 2244:
                    c6 = 1;
                    if (str.equals("FJ")) {
                        c8 = 'C';
                        break;
                    }
                    break;
                case 2245:
                    c6 = 1;
                    if (str.equals("FK")) {
                        c8 = 'D';
                        break;
                    }
                    break;
                case 2247:
                    c6 = 1;
                    if (str.equals("FM")) {
                        c8 = 'E';
                        break;
                    }
                    break;
                case 2249:
                    c6 = 1;
                    if (str.equals("FO")) {
                        c8 = 'F';
                        break;
                    }
                    break;
                case 2252:
                    c6 = 1;
                    if (str.equals("FR")) {
                        c8 = 'G';
                        break;
                    }
                    break;
                case 2266:
                    c6 = 1;
                    if (str.equals("GA")) {
                        c8 = 'H';
                        break;
                    }
                    break;
                case 2267:
                    c6 = 1;
                    if (str.equals("GB")) {
                        c8 = 'I';
                        break;
                    }
                    break;
                case 2269:
                    c6 = 1;
                    if (str.equals("GD")) {
                        c8 = 'J';
                        break;
                    }
                    break;
                case 2270:
                    c6 = 1;
                    if (str.equals("GE")) {
                        c8 = 'K';
                        break;
                    }
                    break;
                case 2271:
                    c6 = 1;
                    if (str.equals("GF")) {
                        c8 = 'L';
                        break;
                    }
                    break;
                case 2272:
                    c6 = 1;
                    if (str.equals("GG")) {
                        c8 = 'M';
                        break;
                    }
                    break;
                case 2273:
                    c6 = 1;
                    if (str.equals("GH")) {
                        c8 = 'N';
                        break;
                    }
                    break;
                case 2274:
                    c6 = 1;
                    if (str.equals("GI")) {
                        c8 = 'O';
                        break;
                    }
                    break;
                case 2277:
                    c6 = 1;
                    if (str.equals("GL")) {
                        c8 = 'P';
                        break;
                    }
                    break;
                case 2278:
                    c6 = 1;
                    if (str.equals("GM")) {
                        c8 = 'Q';
                        break;
                    }
                    break;
                case 2279:
                    c6 = 1;
                    if (str.equals("GN")) {
                        c8 = 'R';
                        break;
                    }
                    break;
                case 2281:
                    c6 = 1;
                    if (str.equals("GP")) {
                        c8 = 'S';
                        break;
                    }
                    break;
                case 2282:
                    c6 = 1;
                    if (str.equals("GQ")) {
                        c8 = 'T';
                        break;
                    }
                    break;
                case 2283:
                    c6 = 1;
                    if (str.equals("GR")) {
                        c8 = 'U';
                        break;
                    }
                    break;
                case 2285:
                    c6 = 1;
                    if (str.equals("GT")) {
                        c8 = 'V';
                        break;
                    }
                    break;
                case 2286:
                    c6 = 1;
                    if (str.equals("GU")) {
                        c8 = 'W';
                        break;
                    }
                    break;
                case 2288:
                    c6 = 1;
                    if (str.equals("GW")) {
                        c8 = 'X';
                        break;
                    }
                    break;
                case 2290:
                    c6 = 1;
                    if (str.equals("GY")) {
                        c8 = 'Y';
                        break;
                    }
                    break;
                case 2307:
                    c6 = 1;
                    if (str.equals("HK")) {
                        c8 = 'Z';
                        break;
                    }
                    break;
                case 2314:
                    c6 = 1;
                    if (str.equals("HR")) {
                        c8 = '[';
                        break;
                    }
                    break;
                case 2316:
                    c6 = 1;
                    if (str.equals("HT")) {
                        c8 = '\\';
                        break;
                    }
                    break;
                case 2317:
                    c6 = 1;
                    if (str.equals("HU")) {
                        c8 = ']';
                        break;
                    }
                    break;
                case 2331:
                    c6 = 1;
                    if (str.equals("ID")) {
                        c8 = '^';
                        break;
                    }
                    break;
                case 2332:
                    c6 = 1;
                    if (str.equals("IE")) {
                        c8 = '_';
                        break;
                    }
                    break;
                case 2339:
                    c6 = 1;
                    if (str.equals("IL")) {
                        c8 = '`';
                        break;
                    }
                    break;
                case 2340:
                    c6 = 1;
                    if (str.equals("IM")) {
                        c8 = 'a';
                        break;
                    }
                    break;
                case 2341:
                    c6 = 1;
                    if (str.equals("IN")) {
                        c8 = 'b';
                        break;
                    }
                    break;
                case 2342:
                    c6 = 1;
                    if (str.equals("IO")) {
                        c8 = 'c';
                        break;
                    }
                    break;
                case 2344:
                    c6 = 1;
                    if (str.equals("IQ")) {
                        c8 = 'd';
                        break;
                    }
                    break;
                case 2345:
                    c6 = 1;
                    if (str.equals("IR")) {
                        c8 = 'e';
                        break;
                    }
                    break;
                case 2346:
                    c6 = 1;
                    if (str.equals("IS")) {
                        c8 = 'f';
                        break;
                    }
                    break;
                case 2347:
                    c6 = 1;
                    if (str.equals("IT")) {
                        c8 = 'g';
                        break;
                    }
                    break;
                case 2363:
                    c6 = 1;
                    if (str.equals("JE")) {
                        c8 = 'h';
                        break;
                    }
                    break;
                case 2371:
                    c6 = 1;
                    if (str.equals("JM")) {
                        c8 = 'i';
                        break;
                    }
                    break;
                case 2373:
                    c6 = 1;
                    if (str.equals("JO")) {
                        c8 = 'j';
                        break;
                    }
                    break;
                case 2374:
                    c6 = 1;
                    if (str.equals("JP")) {
                        c8 = 'k';
                        break;
                    }
                    break;
                case 2394:
                    c6 = 1;
                    if (str.equals("KE")) {
                        c8 = 'l';
                        break;
                    }
                    break;
                case 2396:
                    c6 = 1;
                    if (str.equals("KG")) {
                        c8 = 'm';
                        break;
                    }
                    break;
                case 2397:
                    c6 = 1;
                    if (str.equals("KH")) {
                        c8 = 'n';
                        break;
                    }
                    break;
                case 2398:
                    c6 = 1;
                    if (str.equals("KI")) {
                        c8 = 'o';
                        break;
                    }
                    break;
                case 2402:
                    c6 = 1;
                    if (str.equals("KM")) {
                        c8 = 'p';
                        break;
                    }
                    break;
                case 2403:
                    c6 = 1;
                    if (str.equals("KN")) {
                        c8 = 'q';
                        break;
                    }
                    break;
                case 2407:
                    c6 = 1;
                    if (str.equals("KR")) {
                        c8 = 'r';
                        break;
                    }
                    break;
                case 2412:
                    c6 = 1;
                    if (str.equals("KW")) {
                        c8 = 's';
                        break;
                    }
                    break;
                case 2414:
                    c6 = 1;
                    if (str.equals("KY")) {
                        c8 = 't';
                        break;
                    }
                    break;
                case 2415:
                    c6 = 1;
                    if (str.equals("KZ")) {
                        c8 = 'u';
                        break;
                    }
                    break;
                case 2421:
                    c6 = 1;
                    if (str.equals("LA")) {
                        c8 = 'v';
                        break;
                    }
                    break;
                case 2422:
                    c6 = 1;
                    if (str.equals("LB")) {
                        c8 = 'w';
                        break;
                    }
                    break;
                case 2423:
                    c6 = 1;
                    if (str.equals("LC")) {
                        c8 = 'x';
                        break;
                    }
                    break;
                case 2429:
                    c6 = 1;
                    if (str.equals("LI")) {
                        c8 = 'y';
                        break;
                    }
                    break;
                case 2431:
                    c6 = 1;
                    if (str.equals("LK")) {
                        c8 = 'z';
                        break;
                    }
                    break;
                case 2438:
                    c6 = 1;
                    if (str.equals("LR")) {
                        c8 = '{';
                        break;
                    }
                    break;
                case 2439:
                    c6 = 1;
                    if (str.equals("LS")) {
                        c8 = '|';
                        break;
                    }
                    break;
                case 2440:
                    c6 = 1;
                    if (str.equals("LT")) {
                        c8 = '}';
                        break;
                    }
                    break;
                case 2441:
                    c6 = 1;
                    if (str.equals("LU")) {
                        c8 = '~';
                        break;
                    }
                    break;
                case 2442:
                    c6 = 1;
                    if (str.equals("LV")) {
                        c8 = 127;
                        break;
                    }
                    break;
                case 2445:
                    c6 = 1;
                    if (str.equals("LY")) {
                        c8 = 128;
                        break;
                    }
                    break;
                case 2452:
                    c6 = 1;
                    if (str.equals("MA")) {
                        c8 = 129;
                        break;
                    }
                    break;
                case 2454:
                    c6 = 1;
                    if (str.equals("MC")) {
                        c8 = 130;
                        break;
                    }
                    break;
                case 2455:
                    c6 = 1;
                    if (str.equals("MD")) {
                        c8 = 131;
                        break;
                    }
                    break;
                case 2456:
                    c6 = 1;
                    if (str.equals("ME")) {
                        c8 = 132;
                        break;
                    }
                    break;
                case 2457:
                    c6 = 1;
                    if (str.equals("MF")) {
                        c8 = 133;
                        break;
                    }
                    break;
                case 2458:
                    c6 = 1;
                    if (str.equals("MG")) {
                        c8 = 134;
                        break;
                    }
                    break;
                case 2459:
                    c6 = 1;
                    if (str.equals("MH")) {
                        c8 = 135;
                        break;
                    }
                    break;
                case 2462:
                    c6 = 1;
                    if (str.equals("MK")) {
                        c8 = 136;
                        break;
                    }
                    break;
                case 2463:
                    c6 = 1;
                    if (str.equals("ML")) {
                        c8 = 137;
                        break;
                    }
                    break;
                case 2464:
                    c6 = 1;
                    if (str.equals("MM")) {
                        c8 = 138;
                        break;
                    }
                    break;
                case 2465:
                    c6 = 1;
                    if (str.equals("MN")) {
                        c8 = 139;
                        break;
                    }
                    break;
                case 2466:
                    c6 = 1;
                    if (str.equals("MO")) {
                        c8 = 140;
                        break;
                    }
                    break;
                case 2467:
                    c6 = 1;
                    if (str.equals("MP")) {
                        c8 = 141;
                        break;
                    }
                    break;
                case 2468:
                    c6 = 1;
                    if (str.equals("MQ")) {
                        c8 = 142;
                        break;
                    }
                    break;
                case 2469:
                    c6 = 1;
                    if (str.equals("MR")) {
                        c8 = 143;
                        break;
                    }
                    break;
                case 2470:
                    c6 = 1;
                    if (str.equals("MS")) {
                        c8 = 144;
                        break;
                    }
                    break;
                case 2471:
                    c6 = 1;
                    if (str.equals("MT")) {
                        c8 = 145;
                        break;
                    }
                    break;
                case 2472:
                    c6 = 1;
                    if (str.equals("MU")) {
                        c8 = 146;
                        break;
                    }
                    break;
                case 2473:
                    c6 = 1;
                    if (str.equals("MV")) {
                        c8 = 147;
                        break;
                    }
                    break;
                case 2474:
                    c6 = 1;
                    if (str.equals("MW")) {
                        c8 = 148;
                        break;
                    }
                    break;
                case 2475:
                    c6 = 1;
                    if (str.equals("MX")) {
                        c8 = 149;
                        break;
                    }
                    break;
                case 2476:
                    c6 = 1;
                    if (str.equals("MY")) {
                        c8 = 150;
                        break;
                    }
                    break;
                case 2477:
                    c6 = 1;
                    if (str.equals("MZ")) {
                        c8 = 151;
                        break;
                    }
                    break;
                case 2483:
                    c6 = 1;
                    if (str.equals("NA")) {
                        c8 = 152;
                        break;
                    }
                    break;
                case 2485:
                    c6 = 1;
                    if (str.equals("NC")) {
                        c8 = 153;
                        break;
                    }
                    break;
                case 2487:
                    c6 = 1;
                    if (str.equals("NE")) {
                        c8 = 154;
                        break;
                    }
                    break;
                case 2488:
                    c6 = 1;
                    if (str.equals("NF")) {
                        c8 = 155;
                        break;
                    }
                    break;
                case 2489:
                    c6 = 1;
                    if (str.equals("NG")) {
                        c8 = 156;
                        break;
                    }
                    break;
                case 2491:
                    c6 = 1;
                    if (str.equals("NI")) {
                        c8 = 157;
                        break;
                    }
                    break;
                case 2494:
                    c6 = 1;
                    if (str.equals("NL")) {
                        c8 = 158;
                        break;
                    }
                    break;
                case 2497:
                    c6 = 1;
                    if (str.equals("NO")) {
                        c8 = 159;
                        break;
                    }
                    break;
                case 2498:
                    c6 = 1;
                    if (str.equals("NP")) {
                        c8 = 160;
                        break;
                    }
                    break;
                case 2500:
                    c6 = 1;
                    if (str.equals("NR")) {
                        c8 = 161;
                        break;
                    }
                    break;
                case 2503:
                    c6 = 1;
                    if (str.equals("NU")) {
                        c8 = 162;
                        break;
                    }
                    break;
                case 2508:
                    c6 = 1;
                    if (str.equals("NZ")) {
                        c8 = 163;
                        break;
                    }
                    break;
                case 2526:
                    c6 = 1;
                    if (str.equals("OM")) {
                        c8 = 164;
                        break;
                    }
                    break;
                case 2545:
                    c6 = 1;
                    if (str.equals("PA")) {
                        c8 = 165;
                        break;
                    }
                    break;
                case 2549:
                    c6 = 1;
                    if (str.equals("PE")) {
                        c8 = 166;
                        break;
                    }
                    break;
                case 2550:
                    c6 = 1;
                    if (str.equals("PF")) {
                        c8 = 167;
                        break;
                    }
                    break;
                case 2551:
                    c6 = 1;
                    if (str.equals("PG")) {
                        c8 = 168;
                        break;
                    }
                    break;
                case 2552:
                    c6 = 1;
                    if (str.equals("PH")) {
                        c8 = 169;
                        break;
                    }
                    break;
                case 2555:
                    c6 = 1;
                    if (str.equals("PK")) {
                        c8 = 170;
                        break;
                    }
                    break;
                case 2556:
                    c6 = 1;
                    if (str.equals("PL")) {
                        c8 = 171;
                        break;
                    }
                    break;
                case 2557:
                    c6 = 1;
                    if (str.equals("PM")) {
                        c8 = 172;
                        break;
                    }
                    break;
                case 2562:
                    c6 = 1;
                    if (str.equals("PR")) {
                        c8 = 173;
                        break;
                    }
                    break;
                case 2563:
                    c6 = 1;
                    if (str.equals("PS")) {
                        c8 = 174;
                        break;
                    }
                    break;
                case 2564:
                    c6 = 1;
                    if (str.equals("PT")) {
                        c8 = 175;
                        break;
                    }
                    break;
                case 2567:
                    c6 = 1;
                    if (str.equals("PW")) {
                        c8 = 176;
                        break;
                    }
                    break;
                case 2569:
                    c6 = 1;
                    if (str.equals("PY")) {
                        c8 = 177;
                        break;
                    }
                    break;
                case 2576:
                    c6 = 1;
                    if (str.equals("QA")) {
                        c8 = 178;
                        break;
                    }
                    break;
                case 2611:
                    c6 = 1;
                    if (str.equals("RE")) {
                        c8 = 179;
                        break;
                    }
                    break;
                case 2621:
                    c6 = 1;
                    if (str.equals("RO")) {
                        c8 = 180;
                        break;
                    }
                    break;
                case 2625:
                    c6 = 1;
                    if (str.equals("RS")) {
                        c8 = 181;
                        break;
                    }
                    break;
                case 2627:
                    c6 = 1;
                    if (str.equals("RU")) {
                        c8 = 182;
                        break;
                    }
                    break;
                case 2629:
                    c6 = 1;
                    if (str.equals("RW")) {
                        c8 = 183;
                        break;
                    }
                    break;
                case 2638:
                    c6 = 1;
                    if (str.equals("SA")) {
                        c8 = 184;
                        break;
                    }
                    break;
                case 2639:
                    c6 = 1;
                    if (str.equals("SB")) {
                        c8 = 185;
                        break;
                    }
                    break;
                case 2640:
                    c6 = 1;
                    if (str.equals("SC")) {
                        c8 = 186;
                        break;
                    }
                    break;
                case 2641:
                    c6 = 1;
                    if (str.equals("SD")) {
                        c8 = 187;
                        break;
                    }
                    break;
                case 2642:
                    c6 = 1;
                    if (str.equals("SE")) {
                        c8 = 188;
                        break;
                    }
                    break;
                case 2644:
                    c6 = 1;
                    if (str.equals("SG")) {
                        c8 = 189;
                        break;
                    }
                    break;
                case 2645:
                    c6 = 1;
                    if (str.equals("SH")) {
                        c8 = 190;
                        break;
                    }
                    break;
                case 2646:
                    c6 = 1;
                    if (str.equals("SI")) {
                        c8 = 191;
                        break;
                    }
                    break;
                case 2647:
                    c6 = 1;
                    if (str.equals("SJ")) {
                        c8 = 192;
                        break;
                    }
                    break;
                case 2648:
                    c6 = 1;
                    if (str.equals("SK")) {
                        c8 = 193;
                        break;
                    }
                    break;
                case 2649:
                    c6 = 1;
                    if (str.equals("SL")) {
                        c8 = 194;
                        break;
                    }
                    break;
                case 2650:
                    c6 = 1;
                    if (str.equals("SM")) {
                        c8 = 195;
                        break;
                    }
                    break;
                case 2651:
                    c6 = 1;
                    if (str.equals("SN")) {
                        c8 = 196;
                        break;
                    }
                    break;
                case 2652:
                    c6 = 1;
                    if (str.equals("SO")) {
                        c8 = 197;
                        break;
                    }
                    break;
                case 2655:
                    c6 = 1;
                    if (str.equals("SR")) {
                        c8 = 198;
                        break;
                    }
                    break;
                case 2656:
                    c6 = 1;
                    if (str.equals("SS")) {
                        c8 = 199;
                        break;
                    }
                    break;
                case 2657:
                    c6 = 1;
                    if (str.equals("ST")) {
                        c8 = 200;
                        break;
                    }
                    break;
                case 2659:
                    c6 = 1;
                    if (str.equals("SV")) {
                        c8 = 201;
                        break;
                    }
                    break;
                case 2661:
                    c6 = 1;
                    if (str.equals("SX")) {
                        c8 = 202;
                        break;
                    }
                    break;
                case 2662:
                    c6 = 1;
                    if (str.equals("SY")) {
                        c8 = 203;
                        break;
                    }
                    break;
                case 2663:
                    c6 = 1;
                    if (str.equals("SZ")) {
                        c8 = 204;
                        break;
                    }
                    break;
                case 2671:
                    c6 = 1;
                    if (str.equals("TC")) {
                        c8 = 205;
                        break;
                    }
                    break;
                case 2672:
                    c6 = 1;
                    if (str.equals("TD")) {
                        c8 = 206;
                        break;
                    }
                    break;
                case 2675:
                    c6 = 1;
                    if (str.equals("TG")) {
                        c8 = 207;
                        break;
                    }
                    break;
                case 2676:
                    c6 = 1;
                    if (str.equals("TH")) {
                        c8 = 208;
                        break;
                    }
                    break;
                case 2678:
                    c6 = 1;
                    if (str.equals("TJ")) {
                        c8 = 209;
                        break;
                    }
                    break;
                case 2680:
                    c6 = 1;
                    if (str.equals("TL")) {
                        c8 = 210;
                        break;
                    }
                    break;
                case 2681:
                    c6 = 1;
                    if (str.equals("TM")) {
                        c8 = 211;
                        break;
                    }
                    break;
                case 2682:
                    c6 = 1;
                    if (str.equals("TN")) {
                        c8 = 212;
                        break;
                    }
                    break;
                case 2683:
                    c6 = 1;
                    if (str.equals("TO")) {
                        c8 = 213;
                        break;
                    }
                    break;
                case 2686:
                    c6 = 1;
                    if (str.equals("TR")) {
                        c8 = 214;
                        break;
                    }
                    break;
                case 2688:
                    c6 = 1;
                    if (str.equals("TT")) {
                        c8 = 215;
                        break;
                    }
                    break;
                case 2690:
                    c6 = 1;
                    if (str.equals("TV")) {
                        c8 = 216;
                        break;
                    }
                    break;
                case 2691:
                    c6 = 1;
                    if (str.equals("TW")) {
                        c8 = 217;
                        break;
                    }
                    break;
                case 2694:
                    c6 = 1;
                    if (str.equals("TZ")) {
                        c8 = 218;
                        break;
                    }
                    break;
                case 2700:
                    c6 = 1;
                    if (str.equals("UA")) {
                        c8 = 219;
                        break;
                    }
                    break;
                case 2706:
                    c6 = 1;
                    if (str.equals("UG")) {
                        c8 = 220;
                        break;
                    }
                    break;
                case 2718:
                    c6 = 1;
                    if (str.equals("US")) {
                        c8 = 221;
                        break;
                    }
                    break;
                case 2724:
                    c6 = 1;
                    if (str.equals("UY")) {
                        c8 = 222;
                        break;
                    }
                    break;
                case 2725:
                    c6 = 1;
                    if (str.equals("UZ")) {
                        c8 = 223;
                        break;
                    }
                    break;
                case 2731:
                    c6 = 1;
                    if (str.equals("VA")) {
                        c8 = 224;
                        break;
                    }
                    break;
                case 2733:
                    c6 = 1;
                    if (str.equals("VC")) {
                        c8 = 225;
                        break;
                    }
                    break;
                case 2735:
                    c6 = 1;
                    if (str.equals("VE")) {
                        c8 = 226;
                        break;
                    }
                    break;
                case 2737:
                    c6 = 1;
                    if (str.equals("VG")) {
                        c8 = 227;
                        break;
                    }
                    break;
                case 2739:
                    c6 = 1;
                    if (str.equals("VI")) {
                        c8 = 228;
                        break;
                    }
                    break;
                case 2744:
                    c6 = 1;
                    if (str.equals("VN")) {
                        c8 = 229;
                        break;
                    }
                    break;
                case 2751:
                    c6 = 1;
                    if (str.equals("VU")) {
                        c8 = 230;
                        break;
                    }
                    break;
                case 2767:
                    c6 = 1;
                    if (str.equals("WF")) {
                        c8 = 231;
                        break;
                    }
                    break;
                case 2780:
                    c6 = 1;
                    if (str.equals("WS")) {
                        c8 = 232;
                        break;
                    }
                    break;
                case 2803:
                    c6 = 1;
                    if (str.equals("XK")) {
                        c8 = 233;
                        break;
                    }
                    break;
                case 2828:
                    c6 = 1;
                    if (str.equals("YE")) {
                        c8 = 234;
                        break;
                    }
                    break;
                case 2843:
                    c6 = 1;
                    if (str.equals("YT")) {
                        c8 = 235;
                        break;
                    }
                    break;
                case 2855:
                    c6 = 1;
                    if (str.equals("ZA")) {
                        c8 = 236;
                        break;
                    }
                    break;
                case 2867:
                    c6 = 1;
                    if (str.equals("ZM")) {
                        c8 = 237;
                        break;
                    }
                    break;
                case 2877:
                    c6 = 1;
                    if (str.equals("ZW")) {
                        c8 = 238;
                        break;
                    }
                    break;
                default:
                    c6 = 1;
                    break;
            }
            switch (c8) {
                case 0:
                case 4:
                case 17:
                case 29:
                case '2':
                case '9':
                case 'q':
                case 't':
                case 202:
                case 225:
                    iArr = new int[]{1, 2, 0, 0, 2, 2};
                    break;
                case 1:
                    iArr = new int[]{1, 4, 2, 3, 4, 1};
                    break;
                case 2:
                case 204:
                    iArr = new int[]{4, 4, 3, 4, 2, 2};
                    break;
                case 3:
                case ')':
                    iArr = new int[]{2, 4, 3, 4, 2, 2};
                    break;
                case 5:
                    iArr = new int[]{1, 1, 1, 2, 2, 2};
                    break;
                case 6:
                case 165:
                    iArr = new int[]{2, 3, 2, 3, 2, 2};
                    break;
                case 7:
                    iArr = new int[]{3, 4, 4, 3, 2, 2};
                    break;
                case '\b':
                case '?':
                case 162:
                case 186:
                case 190:
                    iArr = new int[]{4, 2, 2, 2, 2, 2};
                    break;
                case '\t':
                    iArr = new int[]{2, 2, 2, 2, 1, 2};
                    break;
                case '\n':
                    iArr = new int[]{2, 2, 3, 3, 2, 2};
                    break;
                case 11:
                case '=':
                case ']':
                case 'f':
                case 127:
                case 145:
                case 188:
                    iArr = new int[]{0, 0, 0, 0, 0, 2};
                    break;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    iArr = new int[]{0, 3, 1, 1, 3, 0};
                    break;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    iArr = new int[]{2, 2, 3, 4, 2, 2};
                    break;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                case '3':
                case 'y':
                case 144:
                case 172:
                case 195:
                case 224:
                    iArr = new int[]{0, 2, 2, 2, 2, 2};
                    break;
                case AbstractC12295c.f51960e /* 15 */:
                case '7':
                case 128:
                case 194:
                    iArr = new int[]{4, 2, 3, 3, 2, 2};
                    break;
                case 16:
                case 'j':
                case 214:
                    iArr = new int[]{1, 1, 1, 1, 2, 2};
                    break;
                case 18:
                    iArr = new int[]{2, 1, 3, 2, 4, 2};
                    break;
                case 19:
                    iArr = new int[]{0, 0, 1, 0, 1, 2};
                    break;
                case 20:
                case 187:
                case 203:
                case 206:
                    iArr = new int[]{4, 3, 4, 4, 2, 2};
                    break;
                case 21:
                case 175:
                case 191:
                    iArr = new int[]{0, 0, 0, 0, 1, 2};
                    break;
                case 22:
                    iArr = new int[]{1, 3, 1, 3, 4, 2};
                    break;
                case 23:
                case 'T':
                case '\\':
                case 154:
                case 226:
                case 234:
                    iArr = new int[]{4, 4, 4, 4, 2, 2};
                    break;
                case 24:
                    iArr = new int[]{4, 4, 2, 3, 2, 2};
                    break;
                case 25:
                case 141:
                case 177:
                    iArr = new int[]{1, 2, 2, 2, 2, 2};
                    break;
                case 26:
                    iArr = new int[]{0, 2, 0, 0, 2, 2};
                    break;
                case 27:
                    iArr = new int[]{3, 2, 0, 0, 2, 2};
                    break;
                case 28:
                    iArr = new int[]{1, 2, 4, 4, 2, 2};
                    break;
                case 30:
                    iArr = new int[]{1, 1, 1, 1, 2, 4};
                    break;
                case 31:
                    iArr = new int[]{3, 2, 1, 1, 2, 2};
                    break;
                case ' ':
                    iArr = new int[]{3, 1, 2, 2, 3, 2};
                    break;
                case '!':
                    iArr = new int[]{3, 2, 1, 0, 2, 2};
                    break;
                case '\"':
                    iArr = new int[]{1, 2, 3, 3, 2, 2};
                    break;
                case '#':
                case '*':
                    iArr = new int[]{2, 2, 2, 1, 2, 2};
                    break;
                case '$':
                case 219:
                    iArr = new int[]{0, 2, 1, 2, 3, 3};
                    break;
                case '%':
                case 137:
                    iArr = new int[]{3, 3, 2, 2, 2, 2};
                    break;
                case '&':
                    iArr = new int[]{4, 2, 4, 2, 2, 2};
                    break;
                case '\'':
                case '>':
                case 134:
                    iArr = new int[]{3, 4, 3, 3, 2, 2};
                    break;
                case '(':
                    iArr = new int[]{0, 1, 0, 0, 0, 2};
                    break;
                case '+':
                case 208:
                    iArr = new int[]{0, 1, 2, 2, 2, 2};
                    break;
                case ',':
                case 143:
                    iArr = new int[]{4, 3, 3, 4, 2, 2};
                    break;
                case '-':
                    iArr = new int[]{2, 0, 1, 1, 3, 1};
                    break;
                case '.':
                    iArr = new int[]{2, 3, 3, 2, 2, 2};
                    break;
                case '/':
                case 157:
                    iArr = new int[]{2, 4, 4, 4, 2, 2};
                    break;
                case AbstractC12295c.f51961f /* 48 */:
                case 'o':
                case 161:
                case 210:
                    iArr = new int[]{4, 2, 4, 4, 2, 2};
                    break;
                case '1':
                    iArr = new int[]{2, 3, 0, 1, 2, 2};
                    break;
                case '4':
                    iArr = new int[]{1, 0, 1, 0, 0, 2};
                    break;
                case '5':
                    iArr = new int[]{0, 0, 2, 0, 1, 2};
                    break;
                case '6':
                    iArr = new int[]{0, 1, 4, 2, 2, 1};
                    break;
                case '8':
                    iArr = new int[]{0, 0, 2, 0, 0, 2};
                    break;
                case ':':
                case '{':
                    iArr = new int[]{3, 4, 4, 4, 2, 2};
                    break;
                case ';':
                case 209:
                    iArr = new int[]{3, 3, 4, 4, 2, 2};
                    break;
                case '<':
                    iArr = new int[]{1, 3, 2, 1, 2, 2};
                    break;
                case '@':
                    iArr = new int[]{0, 0, 0, 0, 1, 0};
                    break;
                case 'A':
                    iArr = new int[]{4, 3, 4, 4, 4, 2};
                    break;
                case 'B':
                    iArr = new int[]{0, 0, 0, 1, 0, 2};
                    break;
                case 'C':
                    iArr = new int[]{3, 2, 2, 3, 2, 2};
                    break;
                case 'D':
                case 155:
                case 192:
                    iArr = new int[]{3, 2, 2, 2, 2, 2};
                    break;
                case 'E':
                    iArr = new int[]{4, 2, 4, 0, 2, 2};
                    break;
                case 'F':
                    iArr = new int[]{0, 2, 2, 0, 2, 2};
                    break;
                case 'G':
                    iArr = new int[]{1, 1, 1, 1, 0, 2};
                    break;
                case 'H':
                    iArr = new int[]{3, 4, 0, 0, 2, 2};
                    break;
                case 'I':
                    iArr = new int[]{1, 1, 3, 2, 2, 2};
                    break;
                case 'J':
                    iArr = new int[]{2, 2, 0, 0, 2, 2};
                    break;
                case 'K':
                    iArr = new int[]{1, 1, 0, 2, 2, 2};
                    break;
                case 'L':
                    iArr = new int[]{3, 2, 3, 3, 2, 2};
                    break;
                case 'M':
                    iArr = new int[]{0, 2, 1, 1, 2, 2};
                    break;
                case 'N':
                    iArr = new int[]{3, 3, 3, 2, 2, 2};
                    break;
                case 'O':
                case 'a':
                case 'h':
                    iArr = new int[]{0, 2, 0, 1, 2, 2};
                    break;
                case 'P':
                case 130:
                    iArr = new int[]{1, 2, 2, 0, 2, 2};
                    break;
                case 'Q':
                case 199:
                    iArr = new int[]{4, 3, 2, 4, 2, 2};
                    break;
                case 'R':
                    iArr = new int[]{3, 4, 4, 2, 2, 2};
                    break;
                case 'S':
                    iArr = new int[]{2, 1, 1, 3, 2, 2};
                    break;
                case 'U':
                    iArr = new int[]{1, 0, 0, 0, 1, 2};
                    break;
                case 'V':
                    iArr = new int[]{2, 1, 2, 1, 2, 2};
                    break;
                case 'W':
                    iArr = new int[]{2, 2, 4, 3, 3, 2};
                    break;
                case 'X':
                    iArr = new int[]{4, 4, 1, 2, 2, 2};
                    break;
                case 'Y':
                    iArr = new int[]{3, 1, 1, 3, 2, 2};
                    break;
                case 'Z':
                    iArr = new int[]{0, 1, 0, 1, 1, 0};
                    break;
                case '[':
                case 's':
                    iArr = new int[]{1, 0, 0, 0, 0, 2};
                    break;
                case '^':
                    iArr = new int[]{3, 1, 3, 3, 2, 4};
                    break;
                case '_':
                    iArr = new int[]{1, 1, 1, 1, 1, 2};
                    break;
                case '`':
                    iArr = new int[]{1, 2, 2, 3, 4, 2};
                    break;
                case 'b':
                    iArr = new int[]{1, 1, 3, 2, 2, 3};
                    break;
                case 'c':
                    iArr = new int[]{3, 2, 2, 0, 2, 2};
                    break;
                case 'd':
                    iArr = new int[]{3, 2, 3, 2, 2, 2};
                    break;
                case 'e':
                    iArr = new int[]{4, 2, 3, 3, 4, 3};
                    break;
                case 'g':
                    iArr = new int[]{0, 1, 1, 2, 1, 2};
                    break;
                case 'i':
                    iArr = new int[]{2, 4, 3, 1, 2, 2};
                    break;
                case 'k':
                    iArr = new int[]{0, 3, 2, 3, 4, 2};
                    break;
                case 'l':
                    iArr = new int[]{3, 2, 1, 1, 1, 2};
                    break;
                case 'm':
                    iArr = new int[]{2, 1, 1, 2, 2, 2};
                    break;
                case 'n':
                    iArr = new int[]{1, 0, 4, 2, 2, 2};
                    break;
                case 'p':
                case 230:
                    iArr = new int[]{4, 3, 3, 2, 2, 2};
                    break;
                case 'r':
                    iArr = new int[]{0, 2, 2, 4, 4, 4};
                    break;
                case 'u':
                    iArr = new int[]{2, 1, 2, 2, 3, 2};
                    break;
                case 'v':
                    iArr = new int[]{1, 2, 1, 3, 2, 2};
                    break;
                case 'w':
                    iArr = new int[]{3, 1, 1, 2, 2, 2};
                    break;
                case 'x':
                    iArr = new int[]{2, 2, 1, 1, 2, 2};
                    break;
                case 'z':
                case 138:
                    iArr = new int[]{3, 2, 3, 3, 4, 2};
                    break;
                case '|':
                case 168:
                    iArr = new int[]{4, 3, 3, 3, 2, 2};
                    break;
                case '}':
                    iArr = new int[]{0, 1, 0, 1, 0, 2};
                    break;
                case '~':
                    iArr = new int[]{4, 0, 3, 2, 1, 3};
                    break;
                case 129:
                    iArr = new int[]{3, 3, 1, 1, 2, 2};
                    break;
                case 131:
                    iArr = new int[]{1, 0, 0, 0, 2, 2};
                    break;
                case 132:
                    iArr = new int[]{2, 0, 0, 1, 3, 2};
                    break;
                case 133:
                    iArr = new int[]{1, 2, 2, 3, 2, 2};
                    break;
                case 135:
                case 211:
                case 216:
                case 231:
                    iArr = new int[]{4, 2, 2, 4, 2, 2};
                    break;
                case 136:
                    iArr = new int[]{1, 0, 0, 1, 3, 2};
                    break;
                case 139:
                    iArr = new int[]{2, 0, 2, 2, 2, 2};
                    break;
                case 140:
                    iArr = new int[]{0, 2, 4, 4, 3, 1};
                    break;
                case 142:
                    iArr = new int[]{2, 1, 2, 3, 2, 2};
                    break;
                case 146:
                    iArr = new int[]{3, 1, 0, 2, 2, 2};
                    break;
                case 147:
                    iArr = new int[]{3, 2, 1, 3, 4, 2};
                    break;
                case 148:
                    iArr = new int[]{3, 2, 2, 1, 2, 2};
                    break;
                case 149:
                    iArr = new int[]{2, 4, 4, 4, 3, 2};
                    break;
                case 150:
                    iArr = new int[]{1, 0, 4, 1, 1, 0};
                    break;
                case 151:
                case 232:
                    iArr = new int[]{3, 1, 2, 2, 2, 2};
                    break;
                case 152:
                    iArr = new int[]{3, 4, 3, 2, 2, 2};
                    break;
                case 153:
                case 235:
                    iArr = new int[]{2, 3, 3, 4, 2, 2};
                    break;
                case 156:
                    iArr = new int[]{3, 4, 2, 1, 2, 2};
                    break;
                case 158:
                    iArr = new int[]{2, 1, 4, 3, 0, 4};
                    break;
                case 159:
                    iArr = new int[]{0, 0, 3, 0, 0, 2};
                    break;
                case 160:
                    iArr = new int[]{2, 2, 4, 3, 2, 2};
                    break;
                case 163:
                    iArr = new int[]{0, 0, 1, 2, 4, 2};
                    break;
                case 164:
                    iArr = new int[]{2, 3, 1, 2, 4, 2};
                    break;
                case 166:
                    iArr = new int[]{1, 2, 4, 4, 3, 2};
                    break;
                case 167:
                    iArr = new int[]{2, 2, 3, 1, 2, 2};
                    break;
                case 169:
                    iArr = new int[]{2, 1, 2, 3, 2, 1};
                    break;
                case 170:
                    iArr = new int[]{3, 3, 3, 3, 2, 2};
                    break;
                case 171:
                    iArr = new int[]{1, 0, 2, 2, 4, 4};
                    break;
                case 173:
                    iArr = new int[]{2, 0, 2, 1, 2, 0};
                    break;
                case 174:
                    iArr = new int[]{3, 4, 1, 3, 2, 2};
                    break;
                case 176:
                    iArr = new int[]{2, 2, 4, 1, 2, 2};
                    break;
                case 178:
                    iArr = new int[]{1, 4, 4, 4, 4, 2};
                    break;
                case 179:
                    iArr = new int[]{0, 3, 2, 3, 1, 2};
                    break;
                case 180:
                    iArr = new int[]{0, 0, 1, 1, 3, 2};
                    break;
                case 181:
                    iArr = new int[]{1, 0, 0, 1, 2, 2};
                    break;
                case 182:
                    iArr = new int[]{1, 0, 0, 1, 3, 3};
                    break;
                case 183:
                    iArr = new int[]{3, 3, 2, 0, 2, 2};
                    break;
                case 184:
                    iArr = new int[]{3, 1, 1, 2, 2, 0};
                    break;
                case 185:
                case 238:
                    iArr = new int[]{4, 2, 4, 3, 2, 2};
                    break;
                case 189:
                    iArr = new int[]{2, 3, 3, 3, 1, 1};
                    break;
                case 193:
                    iArr = new int[]{0, 1, 1, 1, 2, 2};
                    break;
                case 196:
                    iArr = new int[]{4, 4, 3, 2, 2, 2};
                    break;
                case 197:
                    iArr = new int[]{2, 2, 3, 4, 4, 2};
                    break;
                case 198:
                    iArr = new int[]{2, 4, 4, 1, 2, 2};
                    break;
                case 200:
                    iArr = new int[]{2, 2, 1, 2, 2, 2};
                    break;
                case 201:
                    iArr = new int[]{2, 3, 2, 1, 2, 2};
                    break;
                case 205:
                    iArr = new int[]{3, 2, 1, 2, 2, 2};
                    break;
                case 207:
                    iArr = new int[]{3, 4, 1, 0, 2, 2};
                    break;
                case 212:
                    iArr = new int[]{3, 1, 1, 1, 2, 2};
                    break;
                case 213:
                    iArr = new int[]{3, 2, 4, 3, 2, 2};
                    break;
                case 215:
                    iArr = new int[]{2, 4, 1, 0, 2, 2};
                    break;
                case 217:
                    iArr = new int[]{0, 0, 0, 0, 0, 0};
                    break;
                case 218:
                    iArr = new int[]{3, 4, 2, 1, 3, 2};
                    break;
                case 220:
                    iArr = new int[]{3, 3, 2, 3, 4, 2};
                    break;
                case 221:
                    iArr = new int[]{2, 2, 4, 1, 3, 1};
                    break;
                case 222:
                    iArr = new int[]{2, 1, 1, 2, 1, 2};
                    break;
                case 223:
                    iArr = new int[]{1, 2, 3, 4, 3, 2};
                    break;
                case 227:
                    iArr = new int[]{2, 2, 1, 1, 2, 4};
                    break;
                case 228:
                    iArr = new int[]{0, 2, 1, 2, 2, 2};
                    break;
                case 229:
                    iArr = new int[]{0, 0, 1, 2, 2, 2};
                    break;
                case 233:
                    iArr = new int[]{1, 2, 1, 1, 2, 2};
                    break;
                case 236:
                    iArr = new int[]{2, 4, 2, 1, 1, 2};
                    break;
                case 237:
                    iArr = new int[]{4, 4, 4, 3, 2, 2};
                    break;
                default:
                    iArr = new int[]{2, 2, 2, 2, 2, 2};
                    break;
            }
            if (i8 != 2) {
                if (i8 == 3) {
                    longValue = ((Long) f2527q.get(iArr[c6])).longValue();
                } else if (i8 == 4) {
                    longValue = ((Long) f2528r.get(iArr[2])).longValue();
                } else if (i8 == 5) {
                    longValue = ((Long) f2529s.get(iArr[3])).longValue();
                } else if (i8 != 7) {
                    longValue = i8 != 9 ? i8 != 10 ? 1000000L : ((Long) f2530t.get(iArr[4])).longValue() : ((Long) f2531u.get(iArr[5])).longValue();
                }
                l8 = Long.valueOf(longValue);
            }
            longValue = ((Long) f2526p.get(iArr[0])).longValue();
            l8 = Long.valueOf(longValue);
        }
        if (l8 == null) {
            l8 = 1000000L;
        }
        return l8.longValue();
    }

    /* renamed from: f */
    public final void m1588f(int i8, long j8, long j9) {
        int i9;
        long j10;
        long j11;
        if (i8 == 0 && j8 == 0 && j9 == this.f2545m) {
            return;
        }
        this.f2545m = j9;
        Iterator it = ((CopyOnWriteArrayList) this.f2535c.f1553n).iterator();
        while (it.hasNext()) {
            C0721c c0721c = (C0721c) it.next();
            if (c0721c.f2518c) {
                i9 = i8;
                j10 = j8;
                j11 = j9;
            } else {
                i9 = i8;
                j10 = j8;
                j11 = j9;
                c0721c.f2516a.post(new RunnableC0720b(c0721c, i9, j10, j11, 0));
            }
            i8 = i9;
            j8 = j10;
            j9 = j11;
        }
    }

    @Override // p037E2.InterfaceC0722d
    /* renamed from: a */
    public final InterfaceC5874I mo1581a() {
        return this;
    }
}
