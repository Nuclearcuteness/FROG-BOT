package p068H7;

import java.io.IOException;
import p016B7.AbstractC0387c;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;

/* renamed from: H7.m */
/* loaded from: classes.dex */
public final class C1503m implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f5270m = 0;

    /* renamed from: n */
    public final Object f5271n;

    /* renamed from: o */
    public final /* synthetic */ Object f5272o;

    public C1503m(InterfaceC5042c interfaceC5042c, String str) {
        this.f5271n = interfaceC5042c;
        this.f5272o = str;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f5270m) {
            case 0:
                C1508r c1508r = (C1508r) this.f5272o;
                C1512v c1512v = (C1512v) this.f5271n;
                try {
                } catch (IOException e3) {
                    c1508r.m3231b(2, 2, e3);
                } catch (Throwable th) {
                    c1508r.m3231b(3, 3, null);
                    AbstractC0387c.m934d(c1512v);
                    throw th;
                }
                if (!c1512v.m3241b(true, this)) {
                    throw new IOException("Required SETTINGS preface not received");
                }
                while (c1512v.m3241b(false, this)) {
                }
                c1508r.m3231b(1, 9, null);
                AbstractC0387c.m934d(c1512v);
                return C0900B.f3255a;
            default:
                ((InterfaceC5042c) this.f5271n).mo350c((String) this.f5272o);
                return C0900B.f3255a;
        }
    }

    public C1503m(C1508r c1508r, C1512v c1512v) {
        this.f5272o = c1508r;
        this.f5271n = c1512v;
    }
}
