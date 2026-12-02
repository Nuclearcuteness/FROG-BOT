package p225a2;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.Map;
import java.util.TreeSet;
import p029D2.C0562c;
import p247c4.C6494c;
import p402u2.C11236h;
import p402u2.C11237i;

/* renamed from: a2.o */
/* loaded from: classes3.dex */
public final class C5891o implements InterfaceC5898v {

    /* renamed from: m */
    public int f23199m;

    /* renamed from: n */
    public int f23200n;

    /* renamed from: o */
    public boolean f23201o;

    /* renamed from: p */
    public final Object f23202p;

    public C5891o(int i8) {
        switch (i8) {
            case 1:
                this.f23202p = new TreeSet(new C0562c(21));
                m9760f();
                break;
            default:
                this.f23202p = new C6494c();
                this.f23199m = 8000;
                this.f23200n = 8000;
                break;
        }
    }

    /* renamed from: b */
    public static int m9756b(int i8, int i9) {
        int min;
        int i10 = i8 - i9;
        return (Math.abs(i10) <= 1000 || (min = (Math.min(i8, i9) - Math.max(i8, i9)) + 65535) >= 1000) ? i10 : i8 < i9 ? min : -min;
    }

    /* renamed from: a */
    public synchronized void m9757a(C11237i c11237i) {
        this.f23199m = c11237i.f47772a.f47768c;
        ((TreeSet) this.f23202p).add(c11237i);
    }

    /* renamed from: c */
    public synchronized void m9758c(C11236h c11236h, long j8) {
        if (((TreeSet) this.f23202p).size() >= 5000) {
            throw new IllegalStateException("Queue size limit of 5000 reached.");
        }
        int i8 = c11236h.f47768c;
        if (!this.f23201o) {
            m9760f();
            this.f23200n = AbstractC6577C.m11696I(i8 - 1);
            this.f23201o = true;
            m9757a(new C11237i(c11236h, j8));
            return;
        }
        if (Math.abs(m9756b(i8, C11236h.m18446a(this.f23199m))) < 1000) {
            if (m9756b(i8, this.f23200n) > 0) {
                m9757a(new C11237i(c11236h, j8));
            }
        } else {
            this.f23200n = AbstractC6577C.m11696I(i8 - 1);
            ((TreeSet) this.f23202p).clear();
            m9757a(new C11237i(c11236h, j8));
        }
    }

    @Override // p225a2.InterfaceC5883g
    /* renamed from: d */
    public InterfaceC5884h mo254d() {
        return new C5894r(this.f23199m, this.f23200n, this.f23201o, (C6494c) this.f23202p);
    }

    /* renamed from: e */
    public synchronized C11236h m9759e(long j8) {
        if (((TreeSet) this.f23202p).isEmpty()) {
            return null;
        }
        C11237i c11237i = (C11237i) ((TreeSet) this.f23202p).first();
        int i8 = c11237i.f47772a.f47768c;
        if (i8 != C11236h.m18446a(this.f23200n) && j8 < c11237i.f47773b) {
            return null;
        }
        ((TreeSet) this.f23202p).pollFirst();
        this.f23200n = i8;
        return c11237i.f47772a;
    }

    /* renamed from: f */
    public synchronized void m9760f() {
        ((TreeSet) this.f23202p).clear();
        this.f23201o = false;
        this.f23200n = -1;
        this.f23199m = -1;
    }

    /* renamed from: g */
    public void m9761g() {
        this.f23201o = true;
    }

    @Override // p225a2.InterfaceC5898v
    /* renamed from: i */
    public InterfaceC5898v mo6016i(Map map) {
        ((C6494c) this.f23202p).m11313a(map);
        return this;
    }

    @Override // p225a2.InterfaceC5898v, p225a2.InterfaceC5883g
    /* renamed from: d */
    public InterfaceC5902z mo254d() {
        return new C5894r(this.f23199m, this.f23200n, this.f23201o, (C6494c) this.f23202p);
    }
}
