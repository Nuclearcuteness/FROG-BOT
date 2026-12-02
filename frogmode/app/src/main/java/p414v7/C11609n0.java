package p414v7;

import java.util.Arrays;
import p041E6.C0927z;
import p195W6.AbstractC5444k;

/* renamed from: v7.n0 */
/* loaded from: classes3.dex */
public final class C11609n0 extends AbstractC11575T {

    /* renamed from: a */
    public short[] f49255a;

    /* renamed from: b */
    public int f49256b;

    public C11609n0(short[] sArr) {
        this.f49255a = sArr;
        this.f49256b = sArr.length;
        mo18837b(10);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: a */
    public final Object mo18836a() {
        short[] copyOf = Arrays.copyOf(this.f49255a, this.f49256b);
        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
        return new C0927z(copyOf);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: b */
    public final void mo18837b(int i8) {
        short[] sArr = this.f49255a;
        if (sArr.length < i8) {
            int length = sArr.length * 2;
            if (i8 < length) {
                i8 = length;
            }
            short[] copyOf = Arrays.copyOf(sArr, i8);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            this.f49255a = copyOf;
        }
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: d */
    public final int mo18838d() {
        return this.f49256b;
    }

    /* renamed from: e */
    public final void m18866e(short s7) {
        mo18837b(mo18838d() + 1);
        short[] sArr = this.f49255a;
        int i8 = this.f49256b;
        this.f49256b = i8 + 1;
        sArr[i8] = s7;
    }
}
