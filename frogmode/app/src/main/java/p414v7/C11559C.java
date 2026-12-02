package p414v7;

import java.util.Arrays;
import p195W6.AbstractC5444k;

/* renamed from: v7.C */
/* loaded from: classes3.dex */
public final class C11559C extends AbstractC11575T {

    /* renamed from: a */
    public int[] f49170a;

    /* renamed from: b */
    public int f49171b;

    public C11559C(int[] iArr) {
        AbstractC5444k.m9028h(iArr, "bufferWithData");
        this.f49170a = iArr;
        this.f49171b = iArr.length;
        mo18837b(10);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: a */
    public final Object mo18836a() {
        int[] copyOf = Arrays.copyOf(this.f49170a, this.f49171b);
        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: b */
    public final void mo18837b(int i8) {
        int[] iArr = this.f49170a;
        if (iArr.length < i8) {
            int length = iArr.length * 2;
            if (i8 < length) {
                i8 = length;
            }
            int[] copyOf = Arrays.copyOf(iArr, i8);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            this.f49170a = copyOf;
        }
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: d */
    public final int mo18838d() {
        return this.f49171b;
    }

    /* renamed from: e */
    public final void m18839e(int i8) {
        mo18837b(mo18838d() + 1);
        int[] iArr = this.f49170a;
        int i9 = this.f49171b;
        this.f49171b = i9 + 1;
        iArr[i9] = i8;
    }
}
