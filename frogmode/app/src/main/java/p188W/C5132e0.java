package p188W;

import android.os.Parcel;
import android.os.Parcelable;
import p159S4.AbstractC4069E1;
import p195W6.AbstractC5444k;
import p277g0.AbstractC7342B;
import p277g0.AbstractC7343C;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7361n;
import p277g0.InterfaceC7363p;

/* renamed from: W.e0 */
/* loaded from: classes.dex */
public final class C5132e0 extends AbstractC7342B implements Parcelable, InterfaceC7363p, InterfaceC5122Z, InterfaceC5113U0 {
    public static final Parcelable.Creator<C5132e0> CREATOR = new C5126b0(2);

    /* renamed from: n */
    public C5090I0 f20665n;

    public C5132e0(long j8) {
        C5090I0 c5090i0 = new C5090I0(j8);
        if (AbstractC7361n.f30184a.m11304u() != null) {
            C5090I0 c5090i02 = new C5090I0(j8);
            c5090i02.f30126a = 1;
            c5090i0.f30127b = c5090i02;
        }
        this.f20665n = c5090i0;
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: a */
    public final AbstractC7343C mo8334a() {
        return this.f20665n;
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
    public final long m8391f() {
        return ((C5090I0) AbstractC7361n.m12731u(this.f20665n, this)).f20585c;
    }

    /* renamed from: g */
    public final void m8392g(long j8) {
        AbstractC7354g m12721k;
        C5090I0 c5090i0 = (C5090I0) AbstractC7361n.m12719i(this.f20665n);
        if (c5090i0.f20585c != j8) {
            C5090I0 c5090i02 = this.f20665n;
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                ((C5090I0) AbstractC7361n.m12726p(c5090i02, this, m12721k, c5090i0)).f20585c = j8;
            }
            AbstractC7361n.m12725o(m12721k, this);
        }
    }

    @Override // p188W.InterfaceC5113U0
    public final /* bridge */ /* synthetic */ Object getValue() {
        return AbstractC4069E1.m7218d(this);
    }

    @Override // p277g0.AbstractC7342B, p277g0.InterfaceC7341A
    /* renamed from: h */
    public final AbstractC7343C mo8388h(AbstractC7343C abstractC7343C, AbstractC7343C abstractC7343C2, AbstractC7343C abstractC7343C3) {
        if (((C5090I0) abstractC7343C2).f20585c == ((C5090I0) abstractC7343C3).f20585c) {
            return abstractC7343C2;
        }
        return null;
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: j */
    public final void mo8337j(AbstractC7343C abstractC7343C) {
        AbstractC5444k.m9026f(abstractC7343C, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f20665n = (C5090I0) abstractC7343C;
    }

    @Override // p188W.InterfaceC5122Z
    public final /* bridge */ /* synthetic */ void setValue(Object obj) {
        AbstractC4069E1.m7221g(this, obj);
    }

    public final String toString() {
        return "MutableLongState(value=" + ((C5090I0) AbstractC7361n.m12719i(this.f20665n)).f20585c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeLong(m8391f());
    }
}
