package p414v7;

import java.util.Arrays;
import p195W6.AbstractC5444k;

/* renamed from: v7.e */
/* loaded from: classes3.dex */
public final class C11590e extends AbstractC11575T {

    /* renamed from: a */
    public boolean[] f49225a;

    /* renamed from: b */
    public int f49226b;

    public C11590e(boolean[] zArr) {
        AbstractC5444k.m9028h(zArr, "bufferWithData");
        this.f49225a = zArr;
        this.f49226b = zArr.length;
        mo18837b(10);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: a */
    public final Object mo18836a() {
        boolean[] copyOf = Arrays.copyOf(this.f49225a, this.f49226b);
        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: b */
    public final void mo18837b(int i8) {
        boolean[] zArr = this.f49225a;
        if (zArr.length < i8) {
            int length = zArr.length * 2;
            if (i8 < length) {
                i8 = length;
            }
            boolean[] copyOf = Arrays.copyOf(zArr, i8);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            this.f49225a = copyOf;
        }
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: d */
    public final int mo18838d() {
        return this.f49226b;
    }

    /* renamed from: e */
    public final void m18860e(boolean z8) {
        mo18837b(mo18838d() + 1);
        boolean[] zArr = this.f49225a;
        int i8 = this.f49226b;
        this.f49226b = i8 + 1;
        zArr[i8] = z8;
    }
}
