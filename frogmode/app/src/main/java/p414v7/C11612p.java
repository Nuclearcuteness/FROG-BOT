package p414v7;

import java.util.Arrays;
import p195W6.AbstractC5444k;

/* renamed from: v7.p */
/* loaded from: classes3.dex */
public final class C11612p extends AbstractC11575T {

    /* renamed from: a */
    public double[] f49259a;

    /* renamed from: b */
    public int f49260b;

    public C11612p(double[] dArr) {
        AbstractC5444k.m9028h(dArr, "bufferWithData");
        this.f49259a = dArr;
        this.f49260b = dArr.length;
        mo18837b(10);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: a */
    public final Object mo18836a() {
        double[] copyOf = Arrays.copyOf(this.f49259a, this.f49260b);
        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: b */
    public final void mo18837b(int i8) {
        double[] dArr = this.f49259a;
        if (dArr.length < i8) {
            int length = dArr.length * 2;
            if (i8 < length) {
                i8 = length;
            }
            double[] copyOf = Arrays.copyOf(dArr, i8);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            this.f49259a = copyOf;
        }
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: d */
    public final int mo18838d() {
        return this.f49260b;
    }

    /* renamed from: e */
    public final void m18867e(double d8) {
        mo18837b(mo18838d() + 1);
        double[] dArr = this.f49259a;
        int i8 = this.f49260b;
        this.f49260b = i8 + 1;
        dArr[i8] = d8;
    }
}
