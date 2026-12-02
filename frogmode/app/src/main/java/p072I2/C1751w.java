package p072I2;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p172U1.C4667S;
import p172U1.InterfaceC4666Q;
import p191W2.C5226e;
import p191W2.C5232k;
import p199X1.AbstractC5617G;

/* renamed from: I2.w */
/* loaded from: classes3.dex */
public final class C1751w {

    /* renamed from: c */
    public static final Pattern f6255c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a */
    public int f6256a = -1;

    /* renamed from: b */
    public int f6257b = -1;

    /* renamed from: a */
    public final boolean m3834a(String str) {
        Matcher matcher = f6255c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String group = matcher.group(1);
            String str2 = AbstractC5617G.f22445a;
            int parseInt = Integer.parseInt(group, 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.f6256a = parseInt;
            this.f6257b = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public final void m3835b(C4667S c4667s) {
        int i8 = 0;
        while (true) {
            InterfaceC4666Q[] interfaceC4666QArr = c4667s.f18235a;
            if (i8 >= interfaceC4666QArr.length) {
                return;
            }
            InterfaceC4666Q interfaceC4666Q = interfaceC4666QArr[i8];
            if (interfaceC4666Q instanceof C5226e) {
                C5226e c5226e = (C5226e) interfaceC4666Q;
                if ("iTunSMPB".equals(c5226e.f21059c) && m3834a(c5226e.f21060d)) {
                    return;
                }
            } else if (interfaceC4666Q instanceof C5232k) {
                C5232k c5232k = (C5232k) interfaceC4666Q;
                if ("com.apple.iTunes".equals(c5232k.f21072b) && "iTunSMPB".equals(c5232k.f21073c) && m3834a(c5232k.f21074d)) {
                    return;
                }
            } else {
                continue;
            }
            i8++;
        }
    }
}
