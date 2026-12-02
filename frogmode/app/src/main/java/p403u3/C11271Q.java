package p403u3;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
import p134P5.C3563z;
import p140Q3.InterfaceC3659d;

/* renamed from: u3.Q */
/* loaded from: classes3.dex */
public final class C11271Q implements Parcelable {
    public static final Parcelable.Creator<C11271Q> CREATOR = new C3563z(23);

    /* renamed from: n */
    public final MediaSession.Token f47922n;

    /* renamed from: o */
    public InterfaceC11289h f47923o;

    /* renamed from: m */
    public final Object f47921m = new Object();

    /* renamed from: p */
    public InterfaceC3659d f47924p = null;

    public C11271Q(MediaSession.Token token, InterfaceC11289h interfaceC11289h) {
        this.f47922n = token;
        this.f47923o = interfaceC11289h;
    }

    /* renamed from: a */
    public final InterfaceC11289h m18492a() {
        InterfaceC11289h interfaceC11289h;
        synchronized (this.f47921m) {
            interfaceC11289h = this.f47923o;
        }
        return interfaceC11289h;
    }

    /* renamed from: b */
    public final void m18493b(InterfaceC11289h interfaceC11289h) {
        synchronized (this.f47921m) {
            this.f47923o = interfaceC11289h;
        }
    }

    /* renamed from: c */
    public final void m18494c(InterfaceC3659d interfaceC3659d) {
        synchronized (this.f47921m) {
            this.f47924p = interfaceC3659d;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C11271Q) {
            return this.f47922n.equals(((C11271Q) obj).f47922n);
        }
        return false;
    }

    public final int hashCode() {
        return this.f47922n.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeParcelable(this.f47922n, i8);
    }
}
