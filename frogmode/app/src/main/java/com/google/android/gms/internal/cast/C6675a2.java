package com.google.android.gms.internal.cast;

import p008B.AbstractC0203L;
import p349o.AbstractC10303E;

/* renamed from: com.google.android.gms.internal.cast.a2 */
/* loaded from: classes3.dex */
public final class C6675a2 extends C6680b2 {

    /* renamed from: p */
    public final int f26952p;

    public C6675a2(byte[] bArr) {
        super(bArr);
        C6680b2.m11912j(bArr.length);
        this.f26952p = 47;
    }

    @Override // com.google.android.gms.internal.cast.C6680b2
    /* renamed from: a */
    public final byte mo11909a(int i8) {
        int i9 = this.f26952p;
        if (((i9 - (i8 + 1)) | i8) >= 0) {
            return this.f26965n[i8];
        }
        if (i8 < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC10303E.m16467u(i8, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "Index > length: ", ", "));
    }

    @Override // com.google.android.gms.internal.cast.C6680b2
    /* renamed from: b */
    public final byte mo11910b(int i8) {
        return this.f26965n[i8];
    }

    @Override // com.google.android.gms.internal.cast.C6680b2
    /* renamed from: h */
    public final int mo11911h() {
        return this.f26952p;
    }
}
