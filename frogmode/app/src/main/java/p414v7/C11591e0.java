package p414v7;

import java.util.Arrays;
import p041E6.C0920s;
import p195W6.AbstractC5444k;

/* renamed from: v7.e0 */
/* loaded from: classes3.dex */
public final class C11591e0 extends AbstractC11575T {

    /* renamed from: a */
    public byte[] f49227a;

    /* renamed from: b */
    public int f49228b;

    public C11591e0(byte[] bArr) {
        this.f49227a = bArr;
        this.f49228b = bArr.length;
        mo18837b(10);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: a */
    public final Object mo18836a() {
        byte[] copyOf = Arrays.copyOf(this.f49227a, this.f49228b);
        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
        return new C0920s(copyOf);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: b */
    public final void mo18837b(int i8) {
        byte[] bArr = this.f49227a;
        if (bArr.length < i8) {
            int length = bArr.length * 2;
            if (i8 < length) {
                i8 = length;
            }
            byte[] copyOf = Arrays.copyOf(bArr, i8);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            this.f49227a = copyOf;
        }
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: d */
    public final int mo18838d() {
        return this.f49228b;
    }

    /* renamed from: e */
    public final void m18861e(byte b8) {
        mo18837b(mo18838d() + 1);
        byte[] bArr = this.f49227a;
        int i8 = this.f49228b;
        this.f49228b = i8 + 1;
        bArr[i8] = b8;
    }
}
