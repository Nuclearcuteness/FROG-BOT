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

/* renamed from: W.d0 */
/* loaded from: classes.dex */
public final class C5130d0 extends AbstractC7342B implements Parcelable, InterfaceC7363p, InterfaceC5122Z, InterfaceC5113U0 {
    public static final Parcelable.Creator<C5130d0> CREATOR = new C5126b0(1);

    /* renamed from: n */
    public C5088H0 f20664n;

    public C5130d0(int i8) {
        C5088H0 c5088h0 = new C5088H0(i8);
        if (AbstractC7361n.f30184a.m11304u() != null) {
            C5088H0 c5088h02 = new C5088H0(i8);
            c5088h02.f30126a = 1;
            c5088h0.f30127b = c5088h02;
        }
        this.f20664n = c5088h0;
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: a */
    public final AbstractC7343C mo8334a() {
        return this.f20664n;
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
    public final int m8389f() {
        return ((C5088H0) AbstractC7361n.m12731u(this.f20664n, this)).f20584c;
    }

    /* renamed from: g */
    public final void m8390g(int i8) {
        AbstractC7354g m12721k;
        C5088H0 c5088h0 = (C5088H0) AbstractC7361n.m12719i(this.f20664n);
        if (c5088h0.f20584c != i8) {
            C5088H0 c5088h02 = this.f20664n;
            synchronized (AbstractC7361n.f30185b) {
                m12721k = AbstractC7361n.m12721k();
                ((C5088H0) AbstractC7361n.m12726p(c5088h02, this, m12721k, c5088h0)).f20584c = i8;
            }
            AbstractC7361n.m12725o(m12721k, this);
        }
    }

    @Override // p188W.InterfaceC5113U0
    public final /* bridge */ /* synthetic */ Object getValue() {
        return AbstractC4069E1.m7217c(this);
    }

    @Override // p277g0.AbstractC7342B, p277g0.InterfaceC7341A
    /* renamed from: h */
    public final AbstractC7343C mo8388h(AbstractC7343C abstractC7343C, AbstractC7343C abstractC7343C2, AbstractC7343C abstractC7343C3) {
        if (((C5088H0) abstractC7343C2).f20584c == ((C5088H0) abstractC7343C3).f20584c) {
            return abstractC7343C2;
        }
        return null;
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: j */
    public final void mo8337j(AbstractC7343C abstractC7343C) {
        AbstractC5444k.m9026f(abstractC7343C, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f20664n = (C5088H0) abstractC7343C;
    }

    @Override // p188W.InterfaceC5122Z
    public final /* bridge */ /* synthetic */ void setValue(Object obj) {
        AbstractC4069E1.m7220f(this, obj);
    }

    public final String toString() {
        return "MutableIntState(value=" + ((C5088H0) AbstractC7361n.m12719i(this.f20664n)).f20584c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(m8389f());
    }
}
