package p137Q0;

import java.util.ArrayList;
import p050F6.AbstractC1148q;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: Q0.p */
/* loaded from: classes.dex */
public final class C3635p extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f13178n;

    /* renamed from: o */
    public final /* synthetic */ C3636q f13179o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3635p(C3636q c3636q, int i8) {
        super(0);
        this.f13178n = i8;
        this.f13179o = c3636q;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        Object obj;
        Object obj2;
        switch (this.f13178n) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f13179o.f13184e;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj3 = arrayList.get(0);
                    float m6930b = ((C3638s) obj3).f13192a.f22653i.m6930b();
                    int m2344g0 = AbstractC1148q.m2344g0(arrayList);
                    int i8 = 1;
                    if (1 <= m2344g0) {
                        while (true) {
                            Object obj4 = arrayList.get(i8);
                            float m6930b2 = ((C3638s) obj4).f13192a.f22653i.m6930b();
                            if (Float.compare(m6930b, m6930b2) < 0) {
                                obj3 = obj4;
                                m6930b = m6930b2;
                            }
                            if (i8 != m2344g0) {
                                i8++;
                            }
                        }
                    }
                    obj = obj3;
                }
                C3638s c3638s = (C3638s) obj;
                return Float.valueOf(c3638s != null ? c3638s.f13192a.f22653i.m6930b() : 0.0f);
            default:
                ArrayList arrayList2 = (ArrayList) this.f13179o.f13184e;
                if (arrayList2.isEmpty()) {
                    obj2 = null;
                } else {
                    Object obj5 = arrayList2.get(0);
                    float mo6763a = ((C3638s) obj5).f13192a.mo6763a();
                    int m2344g02 = AbstractC1148q.m2344g0(arrayList2);
                    int i9 = 1;
                    if (1 <= m2344g02) {
                        while (true) {
                            Object obj6 = arrayList2.get(i9);
                            float mo6763a2 = ((C3638s) obj6).f13192a.mo6763a();
                            if (Float.compare(mo6763a, mo6763a2) < 0) {
                                obj5 = obj6;
                                mo6763a = mo6763a2;
                            }
                            if (i9 != m2344g02) {
                                i9++;
                            }
                        }
                    }
                    obj2 = obj5;
                }
                C3638s c3638s2 = (C3638s) obj2;
                return Float.valueOf(c3638s2 != null ? c3638s2.f13192a.mo6763a() : 0.0f);
        }
    }
}
