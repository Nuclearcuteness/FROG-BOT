package p379r2;

import p172U1.C4711s;

/* renamed from: r2.t */
/* loaded from: classes3.dex */
public final /* synthetic */ class C10768t implements InterfaceC10772x {

    /* renamed from: a */
    public final /* synthetic */ int f45842a;

    /* renamed from: b */
    public final /* synthetic */ C4711s f45843b;

    public /* synthetic */ C10768t(int i8, C4711s c4711s) {
        this.f45842a = i8;
        this.f45843b = c4711s;
    }

    @Override // p379r2.InterfaceC10772x
    /* renamed from: a */
    public final int mo17253a(Object obj) {
        switch (this.f45842a) {
            case 0:
                try {
                    return ((C10762n) obj).m17259e(this.f45843b) ? 1 : 0;
                } catch (C10770v unused) {
                    return -1;
                }
            default:
                C10762n c10762n = (C10762n) obj;
                c10762n.getClass();
                C4711s c4711s = this.f45843b;
                String str = c4711s.f18564n;
                String str2 = c10762n.f45755b;
                return ((str2.equals(str) || str2.equals(AbstractC10773y.m17328b(c4711s))) && c10762n.m17257c(c4711s, false) && c10762n.m17258d(c4711s)) ? 1 : 0;
        }
    }
}
