package p329l5;

import p041E6.C0900B;
import p050F6.C1157z;
import p186V6.InterfaceC5040a;
import p188W.C5136g0;
import p277g0.C7365r;
import p320k5.C9011B7;
import p320k5.C9181U7;

/* renamed from: l5.h7 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9896h7 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f42185m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f42186n;

    /* renamed from: o */
    public final /* synthetic */ String f42187o;

    public /* synthetic */ C9896h7(int i8, String str, C9181U7 c9181u7) {
        this.f42185m = i8;
        this.f42186n = c9181u7;
        this.f42187o = str;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f42185m) {
            case 0:
                C9181U7 c9181u7 = this.f42186n;
                C5136g0 c5136g0 = c9181u7.f38636E;
                String str = this.f42187o;
                c5136g0.setValue(str);
                c9181u7.m15306c(str);
                break;
            case 1:
                C9181U7 c9181u72 = this.f42186n;
                C7365r c7365r = c9181u72.f38660v;
                String str2 = this.f42187o;
                if (!c7365r.remove(str2)) {
                    c9181u72.f38660v.add(str2);
                }
                break;
            case 2:
                C9181U7 c9181u73 = this.f42186n;
                C7365r c7365r2 = c9181u73.f38660v;
                String str3 = this.f42187o;
                if (!c7365r2.remove(str3)) {
                    c9181u73.f38660v.add(str3);
                }
                break;
            case 3:
                this.f42186n.m15306c(this.f42187o);
                break;
            case 4:
                this.f42186n.f38641c.m15217p(this.f42187o, C1157z.f3959m);
                break;
            default:
                this.f42186n.m15318o(new C9011B7(this.f42187o));
                break;
        }
        return C0900B.f3255a;
    }
}
