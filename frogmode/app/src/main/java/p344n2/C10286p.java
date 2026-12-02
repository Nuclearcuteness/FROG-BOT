package p344n2;

import java.util.Map;
import p003A2.C0086o0;
import p037E2.C0723e;
import p172U1.C4667S;
import p172U1.C4701n;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p191W2.C5234m;
import p335m2.C10132m;
import p335m2.InterfaceC10135p;

/* renamed from: n2.p */
/* loaded from: classes3.dex */
public final class C10286p extends C0086o0 {

    /* renamed from: H */
    public final Map f43871H;

    /* renamed from: I */
    public C4701n f43872I;

    public C10286p(C0723e c0723e, InterfaceC10135p interfaceC10135p, C10132m c10132m, Map map) {
        super(c0723e, interfaceC10135p, c10132m);
        this.f43871H = map;
    }

    @Override // p003A2.C0086o0
    /* renamed from: p */
    public final C4711s mo308p(C4711s c4711s) {
        C4701n c4701n;
        C4701n c4701n2 = this.f43872I;
        if (c4701n2 == null) {
            c4701n2 = c4711s.f18568r;
        }
        if (c4701n2 != null && (c4701n = (C4701n) this.f43871H.get(c4701n2.f18404o)) != null) {
            c4701n2 = c4701n;
        }
        C4667S c4667s = c4711s.f18562l;
        C4667S c4667s2 = null;
        if (c4667s != null) {
            InterfaceC4666Q[] interfaceC4666QArr = c4667s.f18235a;
            int length = interfaceC4666QArr.length;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    i9 = -1;
                    break;
                }
                InterfaceC4666Q interfaceC4666Q = interfaceC4666QArr[i9];
                if ((interfaceC4666Q instanceof C5234m) && "com.apple.streaming.transportStreamTimestamp".equals(((C5234m) interfaceC4666Q).f21080b)) {
                    break;
                }
                i9++;
            }
            if (i9 != -1) {
                if (length != 1) {
                    InterfaceC4666Q[] interfaceC4666QArr2 = new InterfaceC4666Q[length - 1];
                    while (i8 < length) {
                        if (i8 != i9) {
                            interfaceC4666QArr2[i8 < i9 ? i8 : i8 - 1] = interfaceC4666QArr[i8];
                        }
                        i8++;
                    }
                    c4667s2 = new C4667S(interfaceC4666QArr2);
                }
            }
            if (c4701n2 == c4711s.f18568r || c4667s != c4711s.f18562l) {
                C4709r m7810a = c4711s.m7810a();
                m7810a.f18484q = c4701n2;
                m7810a.f18478k = c4667s;
                c4711s = new C4711s(m7810a);
            }
            return super.mo308p(c4711s);
        }
        c4667s = c4667s2;
        if (c4701n2 == c4711s.f18568r) {
        }
        C4709r m7810a2 = c4711s.m7810a();
        m7810a2.f18484q = c4701n2;
        m7810a2.f18478k = c4667s;
        c4711s = new C4711s(m7810a2);
        return super.mo308p(c4711s);
    }
}
