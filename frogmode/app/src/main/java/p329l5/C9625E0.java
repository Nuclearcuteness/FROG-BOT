package p329l5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p277g0.C7365r;
import p320k5.C9181U7;

/* renamed from: l5.E0 */
/* loaded from: classes3.dex */
public final class C9625E0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f40591m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f40592n;

    /* renamed from: o */
    public final /* synthetic */ String f40593o;

    public /* synthetic */ C9625E0(int i8, String str, C9181U7 c9181u7) {
        this.f40591m = i8;
        this.f40592n = c9181u7;
        this.f40593o = str;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f40591m) {
            case 0:
                this.f40592n.m15306c(this.f40593o);
                break;
            case 1:
                this.f40592n.m15326w(this.f40593o);
                break;
            case 2:
                this.f40592n.m15324u(this.f40593o);
                break;
            case 3:
                C9181U7 c9181u7 = this.f40592n;
                c9181u7.f38636E.setValue(null);
                c9181u7.m15306c(this.f40593o);
                break;
            case 4:
                C9181U7 c9181u72 = this.f40592n;
                C7365r c7365r = c9181u72.f38654p;
                String str = this.f40593o;
                if (!c7365r.remove(str)) {
                    c9181u72.f38654p.add(str);
                }
                break;
            case 5:
                this.f40592n.m15306c(this.f40593o);
                break;
            default:
                this.f40592n.m15324u(this.f40593o);
                break;
        }
        return C0900B.f3255a;
    }
}
