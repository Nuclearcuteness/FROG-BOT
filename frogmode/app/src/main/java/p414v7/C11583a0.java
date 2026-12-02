package p414v7;

import java.util.Arrays;
import p195W6.AbstractC5444k;

/* renamed from: v7.a0 */
/* loaded from: classes3.dex */
public final class C11583a0 extends AbstractC11575T {

    /* renamed from: a */
    public short[] f49215a;

    /* renamed from: b */
    public int f49216b;

    public C11583a0(short[] sArr) {
        AbstractC5444k.m9028h(sArr, "bufferWithData");
        this.f49215a = sArr;
        this.f49216b = sArr.length;
        mo18837b(10);
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: a */
    public final Object mo18836a() {
        short[] copyOf = Arrays.copyOf(this.f49215a, this.f49216b);
        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: b */
    public final void mo18837b(int i8) {
        short[] sArr = this.f49215a;
        if (sArr.length < i8) {
            int length = sArr.length * 2;
            if (i8 < length) {
                i8 = length;
            }
            short[] copyOf = Arrays.copyOf(sArr, i8);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            this.f49215a = copyOf;
        }
    }

    @Override // p414v7.AbstractC11575T
    /* renamed from: d */
    public final int mo18838d() {
        return this.f49216b;
    }

    /* renamed from: e */
    public final void m18859e(short s7) {
        mo18837b(mo18838d() + 1);
        short[] sArr = this.f49215a;
        int i8 = this.f49216b;
        this.f49216b = i8 + 1;
        sArr[i8] = s7;
    }
}
