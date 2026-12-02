package p414v7;

import java.util.Arrays;
import p195W6.AbstractC5444k;

/* renamed from: v7.I */
/* loaded from: classes3.dex */
public final class C11565I extends AbstractC11575T {

    /* renamed from: a */
    public long[] f49181a;

    /* renamed from: b */
    public int f49182b;

    public C11565I(long[] jArr) {
        AbstractC5444k.m9028h(jArr, "bufferWithData");
        this.f49181a = jArr;
        this.f49182b = jArr.length;
        mo18837b(10);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: a */
    public final Object mo18836a() {
        long[] copyOf = Arrays.copyOf(this.f49181a, this.f49182b);
        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: b */
    public final void mo18837b(int i8) {
        long[] jArr = this.f49181a;
        if (jArr.length < i8) {
            int length = jArr.length * 2;
            if (i8 < length) {
                i8 = length;
            }
            long[] copyOf = Arrays.copyOf(jArr, i8);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            this.f49181a = copyOf;
        }
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: d */
    public final int mo18838d() {
        return this.f49182b;
    }

    /* renamed from: e */
    public final void m18849e(long j8) {
        mo18837b(mo18838d() + 1);
        long[] jArr = this.f49181a;
        int i8 = this.f49182b;
        this.f49182b = i8 + 1;
        jArr[i8] = j8;
    }
}
