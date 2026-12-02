package p008B;

import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;

/* renamed from: B.d */
/* loaded from: classes.dex */
public final class C0224d implements InterfaceC0228f {

    /* renamed from: a */
    public final /* synthetic */ int f780a;

    /* renamed from: b */
    public final float f781b;

    public C0224d(int i8) {
        this.f780a = i8;
        switch (i8) {
            case 1:
                this.f781b = 0;
                break;
            case 2:
                this.f781b = 0;
                break;
            case 3:
                this.f781b = 0;
                break;
            default:
                this.f781b = 0;
                break;
        }
    }

    @Override // p008B.InterfaceC0226e
    /* renamed from: a */
    public final float mo534a() {
        switch (this.f780a) {
        }
        return this.f781b;
    }

    @Override // p008B.InterfaceC0226e
    /* renamed from: b */
    public final void mo535b(InterfaceC6447b interfaceC6447b, int i8, int[] iArr, EnumC6458m enumC6458m, int[] iArr2) {
        switch (this.f780a) {
            case 0:
                if (enumC6458m != EnumC6458m.f25999m) {
                    AbstractC0240l.m571b(i8, iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0240l.m571b(i8, iArr, iArr2, false);
                    break;
                }
            case 1:
                if (enumC6458m != EnumC6458m.f25999m) {
                    AbstractC0240l.m574e(i8, iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0240l.m574e(i8, iArr, iArr2, false);
                    break;
                }
            case 2:
                if (enumC6458m != EnumC6458m.f25999m) {
                    AbstractC0240l.m575f(i8, iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0240l.m575f(i8, iArr, iArr2, false);
                    break;
                }
            default:
                if (enumC6458m != EnumC6458m.f25999m) {
                    AbstractC0240l.m576g(i8, iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0240l.m576g(i8, iArr, iArr2, false);
                    break;
                }
        }
    }

    @Override // p008B.InterfaceC0232h
    /* renamed from: c */
    public final void mo558c(InterfaceC6447b interfaceC6447b, int i8, int[] iArr, int[] iArr2) {
        switch (this.f780a) {
            case 0:
                AbstractC0240l.m571b(i8, iArr, iArr2, false);
                break;
            case 1:
                AbstractC0240l.m574e(i8, iArr, iArr2, false);
                break;
            case 2:
                AbstractC0240l.m575f(i8, iArr, iArr2, false);
                break;
            default:
                AbstractC0240l.m576g(i8, iArr, iArr2, false);
                break;
        }
    }

    public final String toString() {
        switch (this.f780a) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            default:
                return "Arrangement#SpaceEvenly";
        }
    }
}
