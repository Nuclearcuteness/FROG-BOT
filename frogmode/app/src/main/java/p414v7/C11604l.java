package p414v7;

import java.util.Arrays;
import p195W6.AbstractC5444k;

/* renamed from: v7.l */
/* loaded from: classes3.dex */
public final class C11604l extends AbstractC11575T {

    /* renamed from: a */
    public char[] f49247a;

    /* renamed from: b */
    public int f49248b;

    public C11604l(char[] cArr) {
        AbstractC5444k.m9028h(cArr, "bufferWithData");
        this.f49247a = cArr;
        this.f49248b = cArr.length;
        mo18837b(10);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: a */
    public final Object mo18836a() {
        char[] copyOf = Arrays.copyOf(this.f49247a, this.f49248b);
        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: b */
    public final void mo18837b(int i8) {
        char[] cArr = this.f49247a;
        if (cArr.length < i8) {
            int length = cArr.length * 2;
            if (i8 < length) {
                i8 = length;
            }
            char[] copyOf = Arrays.copyOf(cArr, i8);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            this.f49247a = copyOf;
        }
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: d */
    public final int mo18838d() {
        return this.f49248b;
    }

    /* renamed from: e */
    public final void m18865e(char c6) {
        mo18837b(mo18838d() + 1);
        char[] cArr = this.f49247a;
        int i8 = this.f49248b;
        this.f49248b = i8 + 1;
        cArr[i8] = c6;
    }
}
