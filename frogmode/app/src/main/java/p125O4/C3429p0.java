package p125O4;

import p008B.AbstractC0203L;
import p041E6.C0911j;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p172U1.C4711s;
import p172U1.C4720w0;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: O4.p0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3429p0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f12400m;

    /* renamed from: n */
    public final /* synthetic */ C4720w0 f12401n;

    public /* synthetic */ C3429p0(C4720w0 c4720w0, int i8) {
        this.f12400m = i8;
        this.f12401n = c4720w0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
    
        if (r1 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        r4 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (p266e7.AbstractC7049p.m12354c1(r1) != false) goto L17;
     */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        String m2306R0;
        Integer num = (Integer) obj;
        switch (this.f12400m) {
            case 0:
                return Integer.valueOf(this.f12401n.m7818a(num.intValue()).f18572v);
            case 1:
                num.intValue();
                return new C0911j(this.f12401n, num);
            default:
                int intValue = num.intValue();
                C4720w0 c4720w0 = this.f12401n;
                C4711s m7818a = c4720w0.m7818a(intValue);
                AbstractC5444k.m9027g(m7818a, "getTrackFormat(...)");
                String str = "unknown";
                if (c4720w0.f18698b.f18451c != 2) {
                    m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m7818a.f18552b, m7818a.f18554d}), "/", null, null, 0, null, null, 62);
                    break;
                } else {
                    int i8 = m7818a.f18572v;
                    Integer valueOf = Integer.valueOf(i8);
                    if (i8 <= 0) {
                        valueOf = null;
                    }
                    if (valueOf != null) {
                        m2306R0 = AbstractC0203L.m511l(valueOf.intValue(), "p");
                        break;
                    }
                    return str.concat(c4720w0.f18701e[intValue] ? "*" : "");
                }
        }
    }
}
