package p041E6;

import android.os.Parcel;
import p188W.AbstractC5147m;
import p449z7.C12476J;

/* renamed from: E6.A */
/* loaded from: classes3.dex */
public final class C0899A extends RuntimeException {
    public /* synthetic */ C0899A(String str, Throwable th) {
        super(str, th);
    }

    public C0899A(String str, Parcel parcel) {
        super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
    }

    public C0899A(String str) {
        super(str);
    }

    public C0899A(C12476J c12476j) {
        super("HTTP " + c12476j.f52603p + ": " + c12476j.f52602o);
    }

    public C0899A(String str, String str2) {
        super(AbstractC5147m.m8445p("error parsing regexp: ", str, ": `", str2, "`"));
    }

    public C0899A() {
        super("Context cannot be null");
    }

    public C0899A(Throwable th) {
        super(th);
    }
}
