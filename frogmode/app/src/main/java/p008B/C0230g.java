package p008B;

import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.C6450e;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p395t2.AbstractC10980c;

/* renamed from: B.g */
/* loaded from: classes.dex */
public final class C0230g implements InterfaceC0228f {

    /* renamed from: a */
    public final float f791a;

    /* renamed from: b */
    public final boolean f792b;

    /* renamed from: c */
    public final AbstractC5445l f793c;

    /* renamed from: d */
    public final float f794d;

    /* JADX WARN: Multi-variable type inference failed */
    public C0230g(float f8, boolean z8, InterfaceC5044e interfaceC5044e) {
        this.f791a = f8;
        this.f792b = z8;
        this.f793c = (AbstractC5445l) interfaceC5044e;
        this.f794d = f8;
    }

    @Override // p008B.InterfaceC0226e
    /* renamed from: a */
    public final float mo534a() {
        return this.f794d;
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [V6.e, W6.l] */
    @Override // p008B.InterfaceC0226e
    /* renamed from: b */
    public final void mo535b(InterfaceC6447b interfaceC6447b, int i8, int[] iArr, EnumC6458m enumC6458m, int[] iArr2) {
        int i9;
        int i10;
        if (iArr.length == 0) {
            return;
        }
        int mo611N = interfaceC6447b.mo611N(this.f791a);
        boolean z8 = this.f792b && enumC6458m == EnumC6458m.f26000n;
        C0222c c0222c = AbstractC0240l.f806a;
        if (z8) {
            int length = iArr.length - 1;
            i9 = 0;
            i10 = 0;
            while (-1 < length) {
                int i11 = iArr[length];
                int min = Math.min(i9, i8 - i11);
                iArr2[length] = min;
                int min2 = Math.min(mo611N, (i8 - min) - i11);
                int i12 = iArr2[length] + i11 + min2;
                length--;
                i10 = min2;
                i9 = i12;
            }
        } else {
            int length2 = iArr.length;
            int i13 = 0;
            i9 = 0;
            i10 = 0;
            int i14 = 0;
            while (i13 < length2) {
                int i15 = iArr[i13];
                int min3 = Math.min(i9, i8 - i15);
                iArr2[i14] = min3;
                int min4 = Math.min(mo611N, (i8 - min3) - i15);
                int i16 = iArr2[i14] + i15 + min4;
                i13++;
                i10 = min4;
                i9 = i16;
                i14++;
            }
        }
        int i17 = i9 - i10;
        ?? r11 = this.f793c;
        if (r11 == 0 || i17 >= i8) {
            return;
        }
        int intValue = ((Number) r11.mo3i(Integer.valueOf(i8 - i17), enumC6458m)).intValue();
        int length3 = iArr2.length;
        for (int i18 = 0; i18 < length3; i18++) {
            iArr2[i18] = iArr2[i18] + intValue;
        }
    }

    @Override // p008B.InterfaceC0232h
    /* renamed from: c */
    public final void mo558c(InterfaceC6447b interfaceC6447b, int i8, int[] iArr, int[] iArr2) {
        mo535b(interfaceC6447b, i8, iArr, EnumC6458m.f25999m, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0230g)) {
            return false;
        }
        C0230g c0230g = (C0230g) obj;
        return C6450e.m11067b(this.f791a, c0230g.f791a) && this.f792b == c0230g.f792b && AbstractC5444k.m9023c(this.f793c, c0230g.f793c);
    }

    public final int hashCode() {
        int m17930l = (AbstractC10980c.m17930l(this.f792b) + (Float.floatToIntBits(this.f791a) * 31)) * 31;
        AbstractC5445l abstractC5445l = this.f793c;
        return m17930l + (abstractC5445l == null ? 0 : abstractC5445l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f792b ? "" : "Absolute");
        sb.append("Arrangement#spacedAligned(");
        sb.append((Object) C6450e.m11068c(this.f791a));
        sb.append(", ");
        sb.append(this.f793c);
        sb.append(')');
        return sb.toString();
    }
}
