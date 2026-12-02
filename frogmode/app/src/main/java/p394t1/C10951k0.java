package p394t1;

import android.os.Build;
import android.view.View;
import p304j$.util.Objects;
import p334m1.C10110b;

/* renamed from: t1.k0 */
/* loaded from: classes.dex */
public class C10951k0 {

    /* renamed from: b */
    public static final C10955m0 f46587b;

    /* renamed from: a */
    public final C10955m0 f46588a;

    static {
        int i8 = Build.VERSION.SDK_INT;
        f46587b = (i8 >= 30 ? new C10937d0() : i8 >= 29 ? new C10933b0() : new C10931a0()).mo17797b().f46590a.mo17860a().f46590a.mo17851b().f46590a.mo17852c();
    }

    public C10951k0(C10955m0 c10955m0) {
        this.f46588a = c10955m0;
    }

    /* renamed from: a */
    public C10955m0 mo17860a() {
        return this.f46588a;
    }

    /* renamed from: b */
    public C10955m0 mo17851b() {
        return this.f46588a;
    }

    /* renamed from: c */
    public C10955m0 mo17852c() {
        return this.f46588a;
    }

    /* renamed from: e */
    public C10946i mo17861e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10951k0)) {
            return false;
        }
        C10951k0 c10951k0 = (C10951k0) obj;
        return mo17844o() == c10951k0.mo17844o() && mo17854n() == c10951k0.mo17854n() && Objects.equals(mo17842k(), c10951k0.mo17842k()) && Objects.equals(mo17853i(), c10951k0.mo17853i()) && Objects.equals(mo17861e(), c10951k0.mo17861e());
    }

    /* renamed from: f */
    public C10110b mo17840f(int i8) {
        return C10110b.f43289e;
    }

    /* renamed from: g */
    public C10110b mo17841g(int i8) {
        if ((i8 & 8) == 0) {
            return C10110b.f43289e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    /* renamed from: h */
    public C10110b mo17862h() {
        return mo17842k();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(mo17844o()), Boolean.valueOf(mo17854n()), mo17842k(), mo17853i(), mo17861e());
    }

    /* renamed from: i */
    public C10110b mo17853i() {
        return C10110b.f43289e;
    }

    /* renamed from: j */
    public C10110b mo17863j() {
        return mo17842k();
    }

    /* renamed from: k */
    public C10110b mo17842k() {
        return C10110b.f43289e;
    }

    /* renamed from: l */
    public C10110b mo17864l() {
        return mo17842k();
    }

    /* renamed from: m */
    public C10955m0 mo17843m(int i8, int i9, int i10, int i11) {
        return f46587b;
    }

    /* renamed from: n */
    public boolean mo17854n() {
        return false;
    }

    /* renamed from: o */
    public boolean mo17844o() {
        return false;
    }

    /* renamed from: p */
    public boolean mo17845p(int i8) {
        return true;
    }

    /* renamed from: d */
    public void mo17839d(View view) {
    }

    /* renamed from: q */
    public void mo17846q(C10110b[] c10110bArr) {
    }

    /* renamed from: r */
    public void mo17847r(C10955m0 c10955m0) {
    }

    /* renamed from: s */
    public void mo17855s(C10110b c10110b) {
    }
}
