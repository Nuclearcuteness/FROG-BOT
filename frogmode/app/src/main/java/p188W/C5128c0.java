package p188W;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;
import p241b7.AbstractC6437i;
import p277g0.AbstractC7342B;
import p277g0.AbstractC7343C;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7361n;
import p277g0.InterfaceC7363p;

/* renamed from: W.c0 */
/* loaded from: classes.dex */
public final class C5128c0 extends AbstractC7342B implements Parcelable, InterfaceC7363p, InterfaceC5122Z, InterfaceC5113U0 {
    public static final Parcelable.Creator<C5128c0> CREATOR = new C5126b0(0);

    /* renamed from: n */
    public C5086G0 f20663n;

    public C5128c0(float f8) {
        C5086G0 c5086g0 = new C5086G0(f8);
        if (AbstractC7361n.f30184a.m11304u() != null) {
            C5086G0 c5086g02 = new C5086G0(f8);
            c5086g02.f30126a = 1;
            c5086g0.f30127b = c5086g02;
        }
        this.f20663n = c5086g0;
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: a */
    public final AbstractC7343C mo8334a() {
        return this.f20663n;
    }

    @Override // p277g0.InterfaceC7363p
    /* renamed from: c */
    public final InterfaceC5094K0 mo8385c() {
        return C5112U.f20651r;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* renamed from: f */
    public final float m8386f() {
        return ((C5086G0) AbstractC7361n.m12731u(this.f20663n, this)).f20583c;
    }

    /* renamed from: g */
    public final void m8387g(float f8) {
        AbstractC7354g m12721k;
        C5086G0 c5086g0 = (C5086G0) AbstractC7361n.m12719i(this.f20663n);
        float f9 = c5086g0.f20583c;
        if (Build.VERSION.SDK_INT >= 23) {
            if (f9 == f8) {
                return;
            }
        } else if (!AbstractC6437i.m11019I(f9) && !AbstractC6437i.m11019I(f8) && f9 == f8) {
            return;
        }
        C5086G0 c5086g02 = this.f20663n;
        synchronized (AbstractC7361n.f30185b) {
            m12721k = AbstractC7361n.m12721k();
            ((C5086G0) AbstractC7361n.m12726p(c5086g02, this, m12721k, c5086g0)).f20583c = f8;
        }
        AbstractC7361n.m12725o(m12721k, this);
    }

    @Override // p188W.InterfaceC5113U0
    public final /* bridge */ /* synthetic */ Object getValue() {
        return AbstractC4069E1.m7216b(this);
    }

    @Override // p277g0.AbstractC7342B, p277g0.InterfaceC7341A
    /* renamed from: h */
    public final AbstractC7343C mo8388h(AbstractC7343C abstractC7343C, AbstractC7343C abstractC7343C2, AbstractC7343C abstractC7343C3) {
        float f8 = ((C5086G0) abstractC7343C2).f20583c;
        float f9 = ((C5086G0) abstractC7343C3).f20583c;
        if (Build.VERSION.SDK_INT >= 23) {
            if (f8 != f9) {
                return null;
            }
        } else if (AbstractC6437i.m11019I(f8) || AbstractC6437i.m11019I(f9) || f8 != f9) {
            return null;
        }
        return abstractC7343C2;
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: j */
    public final void mo8337j(AbstractC7343C abstractC7343C) {
        AbstractC5444k.m9026f(abstractC7343C, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f20663n = (C5086G0) abstractC7343C;
    }

    @Override // p188W.InterfaceC5122Z
    public final /* bridge */ /* synthetic */ void setValue(Object obj) {
        AbstractC4069E1.m7219e(this, obj);
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((C5086G0) AbstractC7361n.m12719i(this.f20663n)).f20583c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeFloat(m8386f());
    }
}
