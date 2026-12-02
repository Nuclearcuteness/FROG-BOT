package p441z;

import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.Iterator;
import p017C.C0396I;
import p017C.C0423w;
import p017C.C0424x;
import p044F0.InterfaceC0998K;
import p129P.AbstractC3487a;
import p432y.EnumC11999d0;

/* renamed from: z.b */
/* loaded from: classes3.dex */
public final class C12279b implements InterfaceC12291n {

    /* renamed from: a */
    public final /* synthetic */ C0396I f51875a;

    public C12279b(C0396I c0396i) {
        this.f51875a = c0396i;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // p441z.InterfaceC12291n
    /* renamed from: a */
    public final float mo19496a(float f8, float f9) {
        float abs = Math.abs(f9);
        C0423w m966h = this.f51875a.m966h();
        int i8 = 0;
        if (!m966h.f1487j.isEmpty()) {
            ?? r02 = m966h.f1487j;
            int size = r02.size();
            Iterator it = ((Iterable) r02).iterator();
            while (it.hasNext()) {
                i8 += ((C0424x) it.next()).f1511q;
            }
            i8 /= size;
        }
        float f10 = abs - i8;
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        return Math.signum(f9) * f10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a3, code lost:
    
        if (java.lang.Math.abs(r8) <= java.lang.Math.abs(r7)) goto L28;
     */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    @Override // p441z.InterfaceC12291n
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float mo19497b(float f8) {
        C0396I c0396i = this.f51875a;
        ?? r22 = c0396i.m966h().f1487j;
        int size = r22.size();
        float f9 = Float.NEGATIVE_INFINITY;
        float f10 = Float.POSITIVE_INFINITY;
        for (int i8 = 0; i8 < size; i8++) {
            C0424x c0424x = (C0424x) r22.get(i8);
            C0423w m966h = c0396i.m966h();
            EnumC11999d0 enumC11999d0 = m966h.f1491n;
            EnumC11999d0 enumC11999d02 = EnumC11999d0.f50656m;
            InterfaceC0998K interfaceC0998K = m966h.f1494q;
            int m6332g = (int) (enumC11999d0 == enumC11999d02 ? AbstractC3487a.m6332g(interfaceC0998K.mo970k(), interfaceC0998K.mo969d()) & 4294967295L : AbstractC3487a.m6332g(interfaceC0998K.mo970k(), interfaceC0998K.mo969d()) >> 32);
            int i9 = -c0396i.m966h().f1488k;
            int i10 = c0396i.m966h().f1492o;
            int i11 = c0424x.f1511q;
            int i12 = c0424x.f1510p;
            int i13 = c0396i.m966h().f1490m;
            float f11 = i12 - ((((m6332g - i9) - i10) / 2) - (i11 / 2));
            if (f11 <= 0.0f && f11 > f9) {
                f9 = f11;
            }
            if (f11 >= 0.0f && f11 < f10) {
                f10 = f11;
            }
        }
        int m11630H = AbstractC6569A.m11630H(f8, ((C0423w) c0396i.f1346f.getValue()).f1485h);
        if (m11630H != 0) {
            if (m11630H != 1) {
                if (m11630H != 2) {
                    f9 = 0.0f;
                }
            }
            f9 = f10;
        }
        if (f9 == Float.POSITIVE_INFINITY || f9 == Float.NEGATIVE_INFINITY) {
            return 0.0f;
        }
        return f9;
    }
}
