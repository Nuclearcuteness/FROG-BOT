package p414v7;

import java.util.Arrays;
import p041E6.C0924w;
import p195W6.AbstractC5444k;

/* renamed from: v7.k0 */
/* loaded from: classes3.dex */
public final class C11603k0 extends AbstractC11575T {

    /* renamed from: a */
    public long[] f49245a;

    /* renamed from: b */
    public int f49246b;

    public C11603k0(long[] jArr) {
        this.f49245a = jArr;
        this.f49246b = jArr.length;
        mo18837b(10);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: a */
    public final Object mo18836a() {
        long[] copyOf = Arrays.copyOf(this.f49245a, this.f49246b);
        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
        return new C0924w(copyOf);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: b */
    public final void mo18837b(int i8) {
        long[] jArr = this.f49245a;
        if (jArr.length < i8) {
            int length = jArr.length * 2;
            if (i8 < length) {
                i8 = length;
            }
            long[] copyOf = Arrays.copyOf(jArr, i8);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            this.f49245a = copyOf;
        }
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: d */
    public final int mo18838d() {
        return this.f49246b;
    }

    /* renamed from: e */
    public final void m18864e(long j8) {
        mo18837b(mo18838d() + 1);
        long[] jArr = this.f49245a;
        int i8 = this.f49246b;
        this.f49246b = i8 + 1;
        jArr[i8] = j8;
    }
}
