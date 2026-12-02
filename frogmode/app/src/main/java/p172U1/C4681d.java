package p172U1;

import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import p199X1.AbstractC5617G;

/* renamed from: U1.d */
/* loaded from: classes3.dex */
public final class C4681d {

    /* renamed from: h */
    public static final C4681d f18301h = new C4681d(0, 0, 1, 1, 0, false);

    /* renamed from: i */
    public static final String f18302i;

    /* renamed from: j */
    public static final String f18303j;

    /* renamed from: k */
    public static final String f18304k;

    /* renamed from: l */
    public static final String f18305l;

    /* renamed from: m */
    public static final String f18306m;

    /* renamed from: n */
    public static final String f18307n;

    /* renamed from: a */
    public final int f18308a;

    /* renamed from: b */
    public final int f18309b;

    /* renamed from: c */
    public final int f18310c;

    /* renamed from: d */
    public final int f18311d;

    /* renamed from: e */
    public final int f18312e;

    /* renamed from: f */
    public final boolean f18313f;

    /* renamed from: g */
    public C4674Z f18314g;

    static {
        String str = AbstractC5617G.f22445a;
        f18302i = Integer.toString(0, 36);
        f18303j = Integer.toString(1, 36);
        f18304k = Integer.toString(2, 36);
        f18305l = Integer.toString(3, 36);
        f18306m = Integer.toString(4, 36);
        f18307n = Integer.toString(5, 36);
    }

    public C4681d(int i8, int i9, int i10, int i11, int i12, boolean z8) {
        this.f18308a = i8;
        this.f18309b = i9;
        this.f18310c = i10;
        this.f18311d = i11;
        this.f18312e = i12;
        this.f18313f = z8;
    }

    /* renamed from: a */
    public static C4681d m7760a(Bundle bundle) {
        String str = f18302i;
        int i8 = bundle.containsKey(str) ? bundle.getInt(str) : 0;
        String str2 = f18303j;
        int i9 = bundle.containsKey(str2) ? bundle.getInt(str2) : 0;
        String str3 = f18304k;
        int i10 = bundle.containsKey(str3) ? bundle.getInt(str3) : 1;
        String str4 = f18305l;
        int i11 = bundle.containsKey(str4) ? bundle.getInt(str4) : 1;
        String str5 = f18306m;
        int i12 = bundle.containsKey(str5) ? bundle.getInt(str5) : 0;
        String str6 = f18307n;
        return new C4681d(i8, i9, i10, i11, i12, bundle.containsKey(str6) ? bundle.getBoolean(str6) : false);
    }

    /* renamed from: b */
    public final C4674Z m7761b() {
        if (this.f18314g == null) {
            C4674Z c4674z = new C4674Z();
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f18308a).setFlags(this.f18309b).setUsage(this.f18310c);
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 29) {
                usage.setAllowedCapturePolicy(this.f18311d);
            }
            if (i8 >= 32) {
                usage.setSpatializationBehavior(this.f18312e);
                usage.setIsContentSpatialized(this.f18313f);
            }
            c4674z.f18262a = usage.build();
            this.f18314g = c4674z;
        }
        return this.f18314g;
    }

    /* renamed from: c */
    public final Bundle m7762c() {
        Bundle bundle = new Bundle();
        bundle.putInt(f18302i, this.f18308a);
        bundle.putInt(f18303j, this.f18309b);
        bundle.putInt(f18304k, this.f18310c);
        bundle.putInt(f18305l, this.f18311d);
        bundle.putInt(f18306m, this.f18312e);
        bundle.putBoolean(f18307n, this.f18313f);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4681d.class == obj.getClass()) {
            C4681d c4681d = (C4681d) obj;
            if (this.f18308a == c4681d.f18308a && this.f18309b == c4681d.f18309b && this.f18310c == c4681d.f18310c && this.f18311d == c4681d.f18311d && this.f18312e == c4681d.f18312e && this.f18313f == c4681d.f18313f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((527 + this.f18308a) * 31) + this.f18309b) * 31) + this.f18310c) * 31) + this.f18311d) * 31) + this.f18312e) * 31) + (this.f18313f ? 1 : 0);
    }
}
