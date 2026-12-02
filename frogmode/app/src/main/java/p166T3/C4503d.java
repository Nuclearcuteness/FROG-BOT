package p166T3;

import android.net.NetworkRequest;
import android.os.Build;
import java.util.Set;
import p008B.AbstractC0203L;
import p050F6.C1120B;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p256d4.C6841h;
import p407v.AbstractC11375i;

/* renamed from: T3.d */
/* loaded from: classes.dex */
public final class C4503d {

    /* renamed from: j */
    public static final C4503d f17435j = new C4503d();

    /* renamed from: a */
    public final int f17436a;

    /* renamed from: b */
    public final C6841h f17437b;

    /* renamed from: c */
    public final boolean f17438c;

    /* renamed from: d */
    public final boolean f17439d;

    /* renamed from: e */
    public final boolean f17440e;

    /* renamed from: f */
    public final boolean f17441f;

    /* renamed from: g */
    public final long f17442g;

    /* renamed from: h */
    public final long f17443h;

    /* renamed from: i */
    public final Set f17444i;

    public C4503d() {
        AbstractC5147m.m8455z(1, "requiredNetworkType");
        C1120B c1120b = C1120B.f3914m;
        this.f17437b = new C6841h(null);
        this.f17436a = 1;
        this.f17438c = false;
        this.f17439d = false;
        this.f17440e = false;
        this.f17441f = false;
        this.f17442g = -1L;
        this.f17443h = -1L;
        this.f17444i = c1120b;
    }

    /* renamed from: a */
    public final boolean m7557a() {
        return Build.VERSION.SDK_INT < 24 || !this.f17444i.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C4503d.class.equals(obj.getClass())) {
            return false;
        }
        C4503d c4503d = (C4503d) obj;
        if (this.f17438c == c4503d.f17438c && this.f17439d == c4503d.f17439d && this.f17440e == c4503d.f17440e && this.f17441f == c4503d.f17441f && this.f17442g == c4503d.f17442g && this.f17443h == c4503d.f17443h && AbstractC5444k.m9023c(this.f17437b.f27382a, c4503d.f17437b.f27382a) && this.f17436a == c4503d.f17436a) {
            return AbstractC5444k.m9023c(this.f17444i, c4503d.f17444i);
        }
        return false;
    }

    public final int hashCode() {
        int m18602c = ((((((((AbstractC11375i.m18602c(this.f17436a) * 31) + (this.f17438c ? 1 : 0)) * 31) + (this.f17439d ? 1 : 0)) * 31) + (this.f17440e ? 1 : 0)) * 31) + (this.f17441f ? 1 : 0)) * 31;
        long j8 = this.f17442g;
        int i8 = (m18602c + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f17443h;
        int hashCode = (this.f17444i.hashCode() + ((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31)) * 31;
        NetworkRequest networkRequest = this.f17437b.f27382a;
        return hashCode + (networkRequest != null ? networkRequest.hashCode() : 0);
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + AbstractC0203L.m498C(this.f17436a) + ", requiresCharging=" + this.f17438c + ", requiresDeviceIdle=" + this.f17439d + ", requiresBatteryNotLow=" + this.f17440e + ", requiresStorageNotLow=" + this.f17441f + ", contentTriggerUpdateDelayMillis=" + this.f17442g + ", contentTriggerMaxDelayMillis=" + this.f17443h + ", contentUriTriggers=" + this.f17444i + ", }";
    }

    public C4503d(C6841h c6841h, int i8, boolean z8, boolean z9, boolean z10, boolean z11, long j8, long j9, Set set) {
        AbstractC5444k.m9028h(c6841h, "requiredNetworkRequestCompat");
        AbstractC5147m.m8455z(i8, "requiredNetworkType");
        AbstractC5444k.m9028h(set, "contentUriTriggers");
        this.f17437b = c6841h;
        this.f17436a = i8;
        this.f17438c = z8;
        this.f17439d = z9;
        this.f17440e = z10;
        this.f17441f = z11;
        this.f17442g = j8;
        this.f17443h = j9;
        this.f17444i = set;
    }

    public C4503d(C4503d c4503d) {
        AbstractC5444k.m9028h(c4503d, "other");
        this.f17438c = c4503d.f17438c;
        this.f17439d = c4503d.f17439d;
        this.f17437b = c4503d.f17437b;
        this.f17436a = c4503d.f17436a;
        this.f17440e = c4503d.f17440e;
        this.f17441f = c4503d.f17441f;
        this.f17444i = c4503d.f17444i;
        this.f17442g = c4503d.f17442g;
        this.f17443h = c4503d.f17443h;
    }
}
