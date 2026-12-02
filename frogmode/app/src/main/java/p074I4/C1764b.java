package p074I4;

import java.util.Arrays;
import p129P.AbstractC3487a;
import p241b7.C6434f;

/* renamed from: I4.b */
/* loaded from: classes3.dex */
public final class C1764b {

    /* renamed from: a */
    public final int[] f6295a;

    /* renamed from: b */
    public final int[] f6296b;

    /* renamed from: c */
    public final byte[] f6297c;

    /* renamed from: d */
    public final int[] f6298d;

    /* renamed from: e */
    public final int[] f6299e;

    /* renamed from: f */
    public final byte[] f6300f;

    /* renamed from: g */
    public final String f6301g;

    public C1764b(int[] iArr, int[] iArr2, byte[] bArr, int[] iArr3, int[] iArr4, byte[] bArr2, String str) {
        this.f6295a = iArr;
        this.f6296b = iArr2;
        this.f6297c = bArr;
        this.f6298d = iArr3;
        this.f6299e = iArr4;
        this.f6300f = bArr2;
        this.f6301g = str;
    }

    /* renamed from: a */
    public final boolean m3843a(int i8, int i9) {
        int[] iArr = this.f6295a;
        int binarySearch = Arrays.binarySearch(iArr, 0, iArr.length, i8);
        return binarySearch >= 0 && (this.f6297c[binarySearch] & i9) != 0;
    }

    /* renamed from: b */
    public final C6434f m3844b(int i8) {
        int[] iArr = this.f6295a;
        int binarySearch = Arrays.binarySearch(iArr, 0, iArr.length, i8);
        if (binarySearch < 0) {
            return null;
        }
        int[] iArr2 = this.f6298d;
        return AbstractC3487a.m6345m0(iArr2[binarySearch], iArr2[binarySearch + 1]);
    }
}
