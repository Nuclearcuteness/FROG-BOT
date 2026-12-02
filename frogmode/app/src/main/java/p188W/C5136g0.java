package p188W;

import android.os.Parcel;
import android.os.Parcelable;
import p195W6.AbstractC5444k;
import p277g0.AbstractC7342B;
import p277g0.AbstractC7343C;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7361n;
import p277g0.InterfaceC7363p;

/* renamed from: W.g0 */
/* loaded from: classes.dex */
public final class C5136g0 extends AbstractC7342B implements Parcelable, InterfaceC7363p {
    public static final Parcelable.Creator<C5136g0> CREATOR = new C5134f0();

    /* renamed from: n */
    public final InterfaceC5094K0 f20674n;

    /* renamed from: o */
    public C5092J0 f20675o;

    public C5136g0(Object obj, InterfaceC5094K0 interfaceC5094K0) {
        this.f20674n = interfaceC5094K0;
        C5092J0 c5092j0 = new C5092J0(obj);
        if (AbstractC7361n.f30184a.m11304u() != null) {
            C5092J0 c5092j02 = new C5092J0(obj);
            c5092j02.f30126a = 1;
            c5092j0.f30127b = c5092j02;
        }
        this.f20675o = c5092j0;
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: a */
    public final AbstractC7343C mo8334a() {
        return this.f20675o;
    }

    @Override // p277g0.InterfaceC7363p
    /* renamed from: c */
    public final InterfaceC5094K0 mo8385c() {
        return this.f20674n;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p188W.InterfaceC5113U0
    public final Object getValue() {
        return ((C5092J0) AbstractC7361n.m12731u(this.f20675o, this)).f20587c;
    }

    @Override // p277g0.AbstractC7342B, p277g0.InterfaceC7341A
    /* renamed from: h */
    public final AbstractC7343C mo8388h(AbstractC7343C abstractC7343C, AbstractC7343C abstractC7343C2, AbstractC7343C abstractC7343C3) {
        if (this.f20674n.mo8376a(((C5092J0) abstractC7343C2).f20587c, ((C5092J0) abstractC7343C3).f20587c)) {
            return abstractC7343C2;
        }
        return null;
    }

    @Override // p277g0.InterfaceC7341A
    /* renamed from: j */
    public final void mo8337j(AbstractC7343C abstractC7343C) {
        AbstractC5444k.m9026f(abstractC7343C, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f20675o = (C5092J0) abstractC7343C;
    }

    @Override // p188W.InterfaceC5122Z
    public final void setValue(Object obj) {
        AbstractC7354g m12721k;
        C5092J0 c5092j0 = (C5092J0) AbstractC7361n.m12719i(this.f20675o);
        if (this.f20674n.mo8376a(c5092j0.f20587c, obj)) {
            return;
        }
        C5092J0 c5092j02 = this.f20675o;
        synchronized (AbstractC7361n.f30185b) {
            m12721k = AbstractC7361n.m12721k();
            ((C5092J0) AbstractC7361n.m12726p(c5092j02, this, m12721k, c5092j0)).f20587c = obj;
        }
        AbstractC7361n.m12725o(m12721k, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((C5092J0) AbstractC7361n.m12719i(this.f20675o)).f20587c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int i9;
        parcel.writeValue(getValue());
        C5112U c5112u = C5112U.f20648o;
        InterfaceC5094K0 interfaceC5094K0 = this.f20674n;
        if (AbstractC5444k.m9023c(interfaceC5094K0, c5112u)) {
            i9 = 0;
        } else if (AbstractC5444k.m9023c(interfaceC5094K0, C5112U.f20651r)) {
            i9 = 1;
        } else {
            if (!AbstractC5444k.m9023c(interfaceC5094K0, C5112U.f20649p)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i9 = 2;
        }
        parcel.writeInt(i9);
    }
}
