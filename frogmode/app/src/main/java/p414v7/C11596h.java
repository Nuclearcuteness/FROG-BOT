package p414v7;

import java.util.Arrays;
import p195W6.AbstractC5444k;

/* renamed from: v7.h */
/* loaded from: classes3.dex */
public final class C11596h extends AbstractC11575T {

    /* renamed from: a */
    public byte[] f49235a;

    /* renamed from: b */
    public int f49236b;

    public C11596h(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "bufferWithData");
        this.f49235a = bArr;
        this.f49236b = bArr.length;
        mo18837b(10);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: a */
    public final Object mo18836a() {
        byte[] copyOf = Arrays.copyOf(this.f49235a, this.f49236b);
        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: b */
    public final void mo18837b(int i8) {
        byte[] bArr = this.f49235a;
        if (bArr.length < i8) {
            int length = bArr.length * 2;
            if (i8 < length) {
                i8 = length;
            }
            byte[] copyOf = Arrays.copyOf(bArr, i8);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            this.f49235a = copyOf;
        }
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: d */
    public final int mo18838d() {
        return this.f49236b;
    }

    /* renamed from: e */
    public final void m18862e(byte b8) {
        mo18837b(mo18838d() + 1);
        byte[] bArr = this.f49235a;
        int i8 = this.f49236b;
        this.f49236b = i8 + 1;
        bArr[i8] = b8;
    }
}
