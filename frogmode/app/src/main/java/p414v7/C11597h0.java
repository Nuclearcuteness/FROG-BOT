package p414v7;

import java.util.Arrays;
import p041E6.C0922u;
import p195W6.AbstractC5444k;

/* renamed from: v7.h0 */
/* loaded from: classes3.dex */
public final class C11597h0 extends AbstractC11575T {

    /* renamed from: a */
    public int[] f49237a;

    /* renamed from: b */
    public int f49238b;

    public C11597h0(int[] iArr) {
        this.f49237a = iArr;
        this.f49238b = iArr.length;
        mo18837b(10);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: a */
    public final Object mo18836a() {
        int[] copyOf = Arrays.copyOf(this.f49237a, this.f49238b);
        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
        return new C0922u(copyOf);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: b */
    public final void mo18837b(int i8) {
        int[] iArr = this.f49237a;
        if (iArr.length < i8) {
            int length = iArr.length * 2;
            if (i8 < length) {
                i8 = length;
            }
            int[] copyOf = Arrays.copyOf(iArr, i8);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            this.f49237a = copyOf;
        }
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: d */
    public final int mo18838d() {
        return this.f49238b;
    }

    /* renamed from: e */
    public final void m18863e(int i8) {
        mo18837b(mo18838d() + 1);
        int[] iArr = this.f49237a;
        int i9 = this.f49238b;
        this.f49238b = i9 + 1;
        iArr[i9] = i8;
    }
}
