package p307j1;

import android.app.Notification;
import android.os.Parcel;
import p188W.AbstractC5147m;
import p233b.C6277a;
import p233b.InterfaceC6279c;

/* renamed from: j1.p */
/* loaded from: classes3.dex */
public final class C8904p {

    /* renamed from: a */
    public final String f37236a;

    /* renamed from: b */
    public final int f37237b;

    /* renamed from: c */
    public final String f37238c;

    /* renamed from: d */
    public final Notification f37239d;

    public C8904p(String str, int i8, String str2, Notification notification) {
        this.f37236a = str;
        this.f37237b = i8;
        this.f37238c = str2;
        this.f37239d = notification;
    }

    /* renamed from: a */
    public final void m14851a(InterfaceC6279c interfaceC6279c) {
        String str = this.f37236a;
        int i8 = this.f37237b;
        String str2 = this.f37238c;
        C6277a c6277a = (C6277a) interfaceC6279c;
        c6277a.getClass();
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC6279c.f25437c);
            obtain.writeString(str);
            obtain.writeInt(i8);
            obtain.writeString(str2);
            Notification notification = this.f37239d;
            if (notification != null) {
                obtain.writeInt(1);
                notification.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            c6277a.f25435e.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.f37236a);
        sb.append(", id:");
        sb.append(this.f37237b);
        sb.append(", tag:");
        return AbstractC5147m.m8448s(sb, this.f37238c, "]");
    }
}
