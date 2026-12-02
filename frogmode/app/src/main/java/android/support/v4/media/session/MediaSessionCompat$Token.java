package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import p140Q3.InterfaceC3659d;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes3.dex */
public final class MediaSessionCompat$Token implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new C6061y(2);

    /* renamed from: n */
    public final Object f24057n;

    /* renamed from: o */
    public InterfaceC6040d f24058o;

    /* renamed from: m */
    public final Object f24056m = new Object();

    /* renamed from: p */
    public InterfaceC3659d f24059p = null;

    public MediaSessionCompat$Token(Object obj, BinderC6056t binderC6056t) {
        this.f24057n = obj;
        this.f24058o = binderC6056t;
    }

    /* renamed from: a */
    public final InterfaceC6040d m9952a() {
        InterfaceC6040d interfaceC6040d;
        synchronized (this.f24056m) {
            interfaceC6040d = this.f24058o;
        }
        return interfaceC6040d;
    }

    /* renamed from: b */
    public final void m9953b(InterfaceC6040d interfaceC6040d) {
        synchronized (this.f24056m) {
            this.f24058o = interfaceC6040d;
        }
    }

    /* renamed from: c */
    public final void m9954c(InterfaceC3659d interfaceC3659d) {
        synchronized (this.f24056m) {
            this.f24059p = interfaceC3659d;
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
        if (!(obj instanceof MediaSessionCompat$Token)) {
            return false;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) obj;
        Object obj2 = this.f24057n;
        if (obj2 == null) {
            return mediaSessionCompat$Token.f24057n == null;
        }
        Object obj3 = mediaSessionCompat$Token.f24057n;
        if (obj3 == null) {
            return false;
        }
        return obj2.equals(obj3);
    }

    public final int hashCode() {
        Object obj = this.f24057n;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeParcelable((Parcelable) this.f24057n, i8);
    }
}
