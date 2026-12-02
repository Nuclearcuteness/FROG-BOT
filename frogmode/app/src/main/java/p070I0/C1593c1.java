package p070I0;

import java.util.List;
import p121O0.C3223k;
import p121O0.C3228p;
import p384s.AbstractC10831k;
import p384s.C10838r;
import p384s.C10839s;

/* renamed from: I0.c1 */
/* loaded from: classes.dex */
public final class C1593c1 {

    /* renamed from: a */
    public final C3223k f5620a;

    /* renamed from: b */
    public final C10839s f5621b;

    public C1593c1(C3228p c3228p, C10838r c10838r) {
        this.f5620a = c3228p.f11631d;
        int[] iArr = AbstractC10831k.f46054a;
        this.f5621b = new C10839s();
        List m5614h = C3228p.m5614h(c3228p, 4);
        int size = m5614h.size();
        for (int i8 = 0; i8 < size; i8++) {
            C3228p c3228p2 = (C3228p) m5614h.get(i8);
            if (c10838r.m17420b(c3228p2.f11634g)) {
                this.f5621b.m17428a(c3228p2.f11634g);
            }
        }
    }
}
