package p396t3;

import android.content.ComponentName;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: t3.z1 */
/* loaded from: classes3.dex */
public final class C11133z1 implements InterfaceC11127x1 {

    /* renamed from: k */
    public static final String f47390k;

    /* renamed from: l */
    public static final String f47391l;

    /* renamed from: m */
    public static final String f47392m;

    /* renamed from: n */
    public static final String f47393n;

    /* renamed from: o */
    public static final String f47394o;

    /* renamed from: p */
    public static final String f47395p;

    /* renamed from: q */
    public static final String f47396q;

    /* renamed from: r */
    public static final String f47397r;

    /* renamed from: s */
    public static final String f47398s;

    /* renamed from: t */
    public static final String f47399t;

    /* renamed from: a */
    public final int f47400a;

    /* renamed from: b */
    public final int f47401b;

    /* renamed from: c */
    public final int f47402c;

    /* renamed from: d */
    public final int f47403d;

    /* renamed from: e */
    public final String f47404e;

    /* renamed from: f */
    public final String f47405f;

    /* renamed from: g */
    public final ComponentName f47406g;

    /* renamed from: h */
    public final IBinder f47407h;

    /* renamed from: i */
    public final Bundle f47408i;

    /* renamed from: j */
    public final MediaSession.Token f47409j;

    static {
        String str = AbstractC5617G.f22445a;
        f47390k = Integer.toString(0, 36);
        f47391l = Integer.toString(1, 36);
        f47392m = Integer.toString(2, 36);
        f47393n = Integer.toString(3, 36);
        f47394o = Integer.toString(4, 36);
        f47395p = Integer.toString(5, 36);
        f47396q = Integer.toString(6, 36);
        f47397r = Integer.toString(7, 36);
        f47398s = Integer.toString(8, 36);
        f47399t = Integer.toString(9, 36);
    }

    public C11133z1(int i8, int i9, int i10, int i11, String str, String str2, ComponentName componentName, IBinder iBinder, Bundle bundle, MediaSession.Token token) {
        this.f47400a = i8;
        this.f47401b = i9;
        this.f47402c = i10;
        this.f47403d = i11;
        this.f47404e = str;
        this.f47405f = str2;
        this.f47406g = componentName;
        this.f47407h = iBinder;
        this.f47408i = bundle;
        this.f47409j = token;
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: a */
    public final int mo17982a() {
        return this.f47400a;
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: b */
    public final boolean mo17983b() {
        return false;
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: c */
    public final ComponentName mo17984c() {
        return this.f47406g;
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: d */
    public final Object mo17985d() {
        return this.f47407h;
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: e */
    public final String mo17986e() {
        return this.f47405f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C11133z1)) {
            return false;
        }
        C11133z1 c11133z1 = (C11133z1) obj;
        return this.f47400a == c11133z1.f47400a && this.f47401b == c11133z1.f47401b && this.f47402c == c11133z1.f47402c && this.f47403d == c11133z1.f47403d && TextUtils.equals(this.f47404e, c11133z1.f47404e) && TextUtils.equals(this.f47405f, c11133z1.f47405f) && Objects.equals(this.f47406g, c11133z1.f47406g) && Objects.equals(this.f47407h, c11133z1.f47407h) && Objects.equals(this.f47409j, c11133z1.f47409j);
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: f */
    public final int mo17987f() {
        return this.f47403d;
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: g */
    public final Bundle mo17988g() {
        Bundle bundle = new Bundle();
        bundle.putInt(f47390k, this.f47400a);
        bundle.putInt(f47391l, this.f47401b);
        bundle.putInt(f47392m, this.f47402c);
        bundle.putString(f47393n, this.f47404e);
        bundle.putString(f47394o, this.f47405f);
        bundle.putBinder(f47396q, this.f47407h);
        bundle.putParcelable(f47395p, this.f47406g);
        bundle.putBundle(f47397r, this.f47408i);
        bundle.putInt(f47398s, this.f47403d);
        MediaSession.Token token = this.f47409j;
        if (token != null) {
            bundle.putParcelable(f47399t, token);
        }
        return bundle;
    }

    @Override // p396t3.InterfaceC11127x1
    public final int getType() {
        return this.f47401b;
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: h */
    public final MediaSession.Token mo17989h() {
        return this.f47409j;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f47400a), Integer.valueOf(this.f47401b), Integer.valueOf(this.f47402c), Integer.valueOf(this.f47403d), this.f47404e, this.f47405f, this.f47406g, this.f47407h, this.f47409j);
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: q */
    public final Bundle mo17990q() {
        return new Bundle(this.f47408i);
    }

    @Override // p396t3.InterfaceC11127x1
    /* renamed from: s */
    public final String mo17991s() {
        return this.f47404e;
    }

    public final String toString() {
        return "SessionToken {pkg=" + this.f47404e + " type=" + this.f47401b + " libraryVersion=" + this.f47402c + " interfaceVersion=" + this.f47403d + " service=" + this.f47405f + " IMediaSession=" + this.f47407h + " extras=" + this.f47408i + "}";
    }
}
