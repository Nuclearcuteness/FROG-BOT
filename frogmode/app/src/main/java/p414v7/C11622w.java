package p414v7;

import java.util.Arrays;
import p195W6.AbstractC5444k;

/* renamed from: v7.w */
/* loaded from: classes3.dex */
public final class C11622w extends AbstractC11575T {

    /* renamed from: a */
    public float[] f49281a;

    /* renamed from: b */
    public int f49282b;

    public C11622w(float[] fArr) {
        AbstractC5444k.m9028h(fArr, "bufferWithData");
        this.f49281a = fArr;
        this.f49282b = fArr.length;
        mo18837b(10);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: a */
    public final Object mo18836a() {
        float[] copyOf = Arrays.copyOf(this.f49281a, this.f49282b);
        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: b */
    public final void mo18837b(int i8) {
        float[] fArr = this.f49281a;
        if (fArr.length < i8) {
            int length = fArr.length * 2;
            if (i8 < length) {
                i8 = length;
            }
            float[] copyOf = Arrays.copyOf(fArr, i8);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            this.f49281a = copyOf;
        }
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: d */
    public final int mo18838d() {
        return this.f49282b;
    }

    /* renamed from: e */
    public final void m18868e(float f8) {
        mo18837b(mo18838d() + 1);
        float[] fArr = this.f49281a;
        int i8 = this.f49282b;
        this.f49282b = i8 + 1;
        fArr[i8] = f8;
    }
}
