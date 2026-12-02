package com.google.android.gms.internal.cast;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
import p008B.AbstractC0203L;
import p187V7.C5050b;
import p188W.AbstractC5147m;
import p349o.AbstractC10303E;

/* renamed from: com.google.android.gms.internal.cast.b2 */
/* loaded from: classes3.dex */
public class C6680b2 implements Iterable, Serializable {

    /* renamed from: o */
    public static final C6680b2 f26963o = new C6680b2(AbstractC6732o2.f27141b);

    /* renamed from: m */
    public int f26964m = 0;

    /* renamed from: n */
    public final byte[] f26965n;

    static {
        int i8 = AbstractC6670Z1.f26932a;
    }

    public C6680b2(byte[] bArr) {
        bArr.getClass();
        this.f26965n = bArr;
    }

    /* renamed from: j */
    public static void m11912j(int i8) {
        if (((i8 - 47) | 47) < 0) {
            throw new IndexOutOfBoundsException(AbstractC10303E.m16467u(i8, "End index: 47 >= "));
        }
    }

    /* renamed from: a */
    public byte mo11909a(int i8) {
        return this.f26965n[i8];
    }

    /* renamed from: b */
    public byte mo11910b(int i8) {
        return this.f26965n[i8];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof C6680b2) && mo11911h() == ((C6680b2) obj).mo11911h()) {
            if (mo11911h() == 0) {
                return true;
            }
            if (!(obj instanceof C6680b2)) {
                return obj.equals(this);
            }
            C6680b2 c6680b2 = (C6680b2) obj;
            int i8 = this.f26964m;
            int i9 = c6680b2.f26964m;
            if (i8 == 0 || i9 == 0 || i8 == i9) {
                int mo11911h = mo11911h();
                if (mo11911h > c6680b2.mo11911h()) {
                    throw new IllegalArgumentException("Length too large: " + mo11911h + mo11911h());
                }
                if (mo11911h > c6680b2.mo11911h()) {
                    throw new IllegalArgumentException(AbstractC0203L.m509j(mo11911h, c6680b2.mo11911h(), "Ran off end of other: 0, ", ", "));
                }
                int i10 = 0;
                int i11 = 0;
                while (i10 < mo11911h) {
                    if (this.f26965n[i10] == c6680b2.f26965n[i11]) {
                        i10++;
                        i11++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public int mo11911h() {
        return this.f26965n.length;
    }

    public final int hashCode() {
        int i8 = this.f26964m;
        if (i8 != 0) {
            return i8;
        }
        int mo11911h = mo11911h();
        Charset charset = AbstractC6732o2.f27140a;
        int i9 = mo11911h;
        for (int i10 = 0; i10 < mo11911h; i10++) {
            i9 = (i9 * 31) + this.f26965n[i10];
        }
        int i11 = i9 != 0 ? i9 : 1;
        this.f26964m = i11;
        return i11;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C5050b(this);
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int mo11911h = mo11911h();
        if (mo11911h() <= 50) {
            concat = AbstractC6569A.m11649a0(this);
        } else {
            m11912j(mo11911h());
            concat = AbstractC6569A.m11649a0(new C6675a2(this.f26965n)).concat("...");
        }
        return AbstractC5147m.m8448s(AbstractC5147m.m8450u("<ByteString@", mo11911h, hexString, " size=", " contents=\""), concat, "\">");
    }
}
